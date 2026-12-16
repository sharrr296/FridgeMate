package salsabila.talitha.fridgemate

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import salsabila.talitha.fridgemate.databinding.ItemChatAssistantBinding
import salsabila.talitha.fridgemate.databinding.ItemChatTypingBinding
import salsabila.talitha.fridgemate.databinding.ItemChatUserBinding
import salsabila.talitha.fridgemate.databinding.ItemRecipeBinding

class ChatAdapter(
    private val onRecipeClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val items = mutableListOf<ChatItem>()

    fun add(item: ChatItem) {
        items.add(item)
        notifyItemInserted(items.lastIndex)
    }

    fun removeTyping() {
        val index = items.indexOfFirst { it is ChatItem.Typing }
        if (index >= 0) {
            items.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    override fun getItemCount() = items.size

    override fun getItemViewType(position: Int) = when (items[position]) {
        is ChatItem.User -> USER
        is ChatItem.Assistant -> ASSISTANT
        ChatItem.Typing -> TYPING
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            USER -> UserHolder(ItemChatUserBinding.inflate(inflater, parent, false))
            ASSISTANT -> AssistantHolder(ItemChatAssistantBinding.inflate(inflater, parent, false))
            else -> TypingHolder(ItemChatTypingBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is ChatItem.User -> (holder as UserHolder).binding.tvUserMessage.text = item.text
            is ChatItem.Assistant -> (holder as AssistantHolder).bind(item)
            ChatItem.Typing -> Unit
        }
    }

    private class UserHolder(val binding: ItemChatUserBinding) : RecyclerView.ViewHolder(binding.root)
    private class TypingHolder(binding: ItemChatTypingBinding) : RecyclerView.ViewHolder(binding.root)

    private inner class AssistantHolder(
        val binding: ItemChatAssistantBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ChatItem.Assistant) {
            binding.tvAssistantMessage.text = item.text
            binding.tvAssistantMessage.visibility = if (item.text.isBlank()) View.GONE else View.VISIBLE
            binding.recipesContainer.removeAllViews()
            val inflater = LayoutInflater.from(binding.root.context)
            item.recipes.forEach { recipe ->
                val row = ItemRecipeBinding.inflate(inflater, binding.recipesContainer, false)
                row.tvRecipeName.text = recipe.name
                row.tvRecipeMeta.text = "${recipe.cookingTime}, ${recipe.difficulty.lowercase()}"
                row.tvRecipeIngredients.text = recipe.ingredients.joinToString(", ")
                row.root.setOnClickListener { onRecipeClick(recipe) }
                binding.recipesContainer.addView(row.root)
            }
        }
    }

    private companion object {
        const val USER = 0
        const val ASSISTANT = 1
        const val TYPING = 2
    }
}
