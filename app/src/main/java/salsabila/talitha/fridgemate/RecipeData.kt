package salsabila.talitha.fridgemate

/** The 16 classes the YOLO model is trained on. */
val KNOWN_INGREDIENTS = listOf(
    "Onion", "Garlic", "Spinach", "Broccoli", "Chili", "Corn", "Ginger", "Cauliflower",
    "Potato", "Cabbage", "Pumpkin", "Cucumber", "Bitter Gourd", "Eggplant", "Tomato", "Carrot"
)

/** Placeholder data used by FakeRecipeAssistant until Gemini is connected. */
fun sampleRecipes() = listOf(
    Recipe(1, "Tomato Egg Omelette", "15 min", "Easy",
        listOf("Egg", "Tomato", "Onion", "Salt"),
        listOf("Slice the tomato and onion.", "Beat the eggs with salt.", "Cook the mixture in a pan until set.")),
    Recipe(2, "Nasi Goreng", "20 min", "Easy",
        listOf("Cooked rice", "Egg", "Garlic", "Sweet soy sauce"),
        listOf("Chop the garlic.", "Scramble the egg.", "Add rice and seasoning, then stir-fry.")),
    Recipe(3, "Vegetable Soup", "30 min", "Easy",
        listOf("Carrot", "Cabbage", "Potato", "Garlic"),
        listOf("Cut the vegetables.", "Boil water with garlic.", "Add vegetables and cook until tender.")),
    Recipe(4, "Banana Pancakes", "20 min", "Easy",
        listOf("Banana", "Egg", "Flour", "Milk"),
        listOf("Mash the banana.", "Mix with egg, flour, and milk.", "Cook small portions in a pan.")),
    Recipe(5, "Chicken Soy Sauce", "35 min", "Medium",
        listOf("Chicken", "Garlic", "Onion", "Sweet soy sauce"),
        listOf("Cut and season the chicken.", "Sauté garlic and onion.", "Add chicken and soy sauce, then simmer.")),
    Recipe(6, "Fruit Salad", "10 min", "Easy",
        listOf("Apple", "Banana", "Grapes", "Yogurt"),
        listOf("Wash and cut the fruit.", "Add yogurt.", "Mix and serve chilled."))
)
