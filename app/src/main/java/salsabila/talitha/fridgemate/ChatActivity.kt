package salsabila.talitha.fridgemate

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import salsabila.talitha.fridgemate.databinding.ActivityChatBinding

/** Opens after a scan: asks the assistant for recipes, then lets the user keep asking about food. */
class ChatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatBinding
    private lateinit var adapter: ChatAdapter
    private lateinit var assistant: RecipeAssistant
    private var waiting = false

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        val ingredients = intent.getStringArrayListExtra(EXTRA_INGREDIENTS).orEmpty()
        // TODO: replace FakeRecipeAssistant with the Gemini implementation.
        assistant = FakeRecipeAssistant(ingredients)

        adapter = ChatAdapter { recipe -> startActivity(RecipeDetailActivity.intentFor(this, recipe)) }
        binding.rvChat.layoutManager = LinearLayoutManager(this)
        binding.rvChat.adapter = adapter

        binding.btnBackChat.setOnClickListener { finish() }
        binding.tvUsing.text = if (ingredients.isEmpty()) getString(R.string.chat_no_ingredients)
        else getString(R.string.chat_using, ingredients.joinToString(", "))

        binding.btnSend.setOnClickListener { sendTyped() }
        binding.etMessage.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) { sendTyped(); true } else false
        }
        binding.chipOther.setOnClickListener { ask(getString(R.string.chip_other)) }
        binding.chipFaster.setOnClickListener { ask(getString(R.string.chip_faster)) }
        binding.chipMild.setOnClickListener { ask(getString(R.string.chip_mild)) }

        if (savedInstanceState == null) {
            if (ingredients.isEmpty()) {
                adapter.add(ChatItem.Assistant(getString(R.string.chat_ask_ingredients)))
            } else {
                request("I have: ${ingredients.joinToString(", ")}. What can I cook?")
            }
        }
    }

    private fun sendTyped() {
        val text = binding.etMessage.text.toString().trim()
        if (text.isNotEmpty()) ask(text)
    }

    /** A message typed or tapped by the user. */
    private fun ask(text: String) {
        if (waiting) return
        binding.etMessage.text?.clear()
        adapter.add(ChatItem.User(text))
        scrollToEnd()
        request(text)
    }

    private fun request(message: String) {
        setWaiting(true)
        adapter.add(ChatItem.Typing)
        scrollToEnd()
        assistant.send(message) { reply ->
            adapter.removeTyping()
            adapter.add(ChatItem.Assistant(reply.text, reply.recipes))
            setWaiting(false)
            scrollToEnd()
        }
    }

    private fun setWaiting(value: Boolean) {
        waiting = value
        binding.btnSend.alpha = if (value) 0.4f else 1f
    }

    private fun scrollToEnd() {
        binding.rvChat.scrollToPosition(adapter.itemCount - 1)
    }

    override fun onDestroy() {
        assistant.cancel()
        super.onDestroy()
    }

    companion object {
        const val EXTRA_INGREDIENTS = "ingredients"
    }
}
