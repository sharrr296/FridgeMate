package salsabila.talitha.fridgemate

sealed interface ChatItem {
    data class User(val text: String) : ChatItem
    data class Assistant(val text: String, val recipes: List<Recipe> = emptyList()) : ChatItem
    object Typing : ChatItem
}

/** What the assistant sends back for one turn. */
data class AssistantReply(
    val text: String,
    val recipes: List<Recipe> = emptyList(),
    /** True when the user asked about something other than cooking. */
    val offTopic: Boolean = false
)
