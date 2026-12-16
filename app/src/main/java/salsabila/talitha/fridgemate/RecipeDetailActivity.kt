package salsabila.talitha.fridgemate

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import salsabila.talitha.fridgemate.databinding.ActivityRecipeDetailBinding

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableLightEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarInsets()

        binding.tvDetailName.text = intent.getStringExtra("recipe_name") ?: "Recipe"
        binding.tvDetailMeta.text = intent.getStringExtra("recipe_meta").orEmpty()
        binding.tvDetailIngredients.text = intent.getStringExtra("recipe_ingredients").orEmpty()
        binding.tvDetailSteps.text = intent.getStringExtra("recipe_steps").orEmpty()
        binding.btnBackRecipeDetail.setOnClickListener { finish() }
    }

    companion object {
        fun intentFor(context: Context, recipe: Recipe) = Intent(context, RecipeDetailActivity::class.java).apply {
            putExtra("recipe_name", recipe.name)
            putExtra("recipe_meta", "${recipe.cookingTime}, ${recipe.difficulty.lowercase()}")
            putExtra("recipe_ingredients", recipe.ingredients.joinToString("\n") { "• $it" })
            putExtra("recipe_steps", recipe.steps.mapIndexed { i, step -> "${i + 1}. $step" }.joinToString("\n"))
        }
    }
}
