package salsabila.talitha.fridgemate

data class Recipe(
    val id: Int,
    val name: String,
    val cookingTime: String,
    val difficulty: String,
    val ingredients: List<String>,
    val steps: List<String>
)
