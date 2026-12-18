package com.applestoree.whatsapp.data

/**
 * Contract for the MVP data layer.
 *
 * The live adapter is intentionally not enabled yet: the current Supabase audit found
 * public read access to WhatsApp contact/message tables and an unauthenticated send
 * endpoint. Do not bypass this gate by embedding privileged credentials in the APK.
 */
interface WhatsAppRepository {
    suspend fun loadInbox(): List<Conversation>
    suspend fun loadMessages(contactId: String): List<ChatMessage>
    suspend fun sendText(contactId: String, text: String): SendResult
}

data class Conversation(
    val contactId: String,
    val displayName: String,
    val lastMessage: String?,
    val lastMessageAt: String?,
    val unreadCount: Int = 0
)

data class ChatMessage(
    val id: String,
    val text: String?,
    val direction: Direction,
    val status: String,
    val timestamp: String?
)

enum class Direction { INBOUND, OUTBOUND }

data class SendResult(val accepted: Boolean, val message: String? = null)

class BackendSecurityGateException :
    IllegalStateException("WhatsApp backend integration is disabled pending security remediation.")
