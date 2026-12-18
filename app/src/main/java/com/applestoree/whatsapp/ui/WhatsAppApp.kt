package com.applestoree.whatsapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val WhatsAppGreen = Color(0xFF087F5B)
private val Muted = Color(0xFF6B7771)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatsAppApp() {
    var currentScreen by remember { mutableStateOf(Screen.INBOX) }
    var showInfo by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                        Text(
                            if (currentScreen == Screen.INBOX) "WhatsApp Cloud API" else "Conversation",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text("Apple TRX · Android", fontSize = 11.sp, color = Muted)
                    }
                },
                navigationIcon = {
                    if (currentScreen == Screen.CONVERSATION) {
                        IconButton(onClick = { currentScreen = Screen.INBOX }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { showInfo = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Information")
                    }
                }
            )
        }
    ) { padding ->
        when (currentScreen) {
            Screen.INBOX -> InboxScreen(
                modifier = Modifier.padding(padding),
                onOpenConversation = { currentScreen = Screen.CONVERSATION }
            )
            Screen.CONVERSATION -> ConversationScreen(
                modifier = Modifier.padding(padding)
            )
        }
    }

    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            icon = { Icon(Icons.Default.Lock, contentDescription = null) },
            title = { Text("Backend belum terhubung") },
            text = {
                Text(
                    "Koneksi live dinonaktifkan sampai akses data WhatsApp dan endpoint pengiriman " +
                        "diamankan. Kredensial privileged tidak pernah disimpan di aplikasi."
                )
            },
            confirmButton = {
                TextButton(onClick = { showInfo = false }) { Text("Mengerti") }
            }
        )
    }
}

private enum class Screen { INBOX, CONVERSATION }

@Composable
private fun InboxScreen(
    modifier: Modifier = Modifier,
    onOpenConversation: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            enabled = false,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            placeholder = { Text("Search conversations") },
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(20.dp))
        BackendStatusCard()
        Spacer(Modifier.height(28.dp))
        Box(
            modifier = Modifier.fillMaxWidth().weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE4F2EC)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Chat,
                        contentDescription = null,
                        tint = WhatsAppGreen,
                        modifier = Modifier.size(34.dp)
                    )
                }
                Text("Your inbox is ready", fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                Text(
                    "Connect the secured Supabase backend to load conversations.",
                    color = Muted,
                    fontSize = 13.sp
                )
                TextButton(onClick = onOpenConversation) {
                    Text("Preview conversation screen")
                }
            }
        }
        Text(
            "No messages are shown until a secured data connection is configured.",
            color = Muted,
            fontSize = 11.sp,
            modifier = Modifier.padding(bottom = 18.dp)
        )
    }
}

@Composable
private fun BackendStatusCard() {
    Surface(
        color = Color(0xFFFFF5E5),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFF9A6200))
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("Backend connection paused", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Text(
                    "Security review required before inbox and send are enabled.",
                    color = Color(0xFF76551D),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun ConversationScreen(modifier: Modifier = Modifier) {
    var message by remember { mutableStateOf("") }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = null,
                    tint = Muted,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text("Conversation unavailable", fontWeight = FontWeight.SemiBold)
                Text(
                    "Messages will appear after secure backend integration.",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
        Divider(color = Color(0xFFE4EAE6))
        Spacer(Modifier.height(10.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                enabled = false,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Message") },
                shape = RoundedCornerShape(24.dp),
                maxLines = 4
            )
            IconButton(
                onClick = {},
                enabled = false,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE4EAE6))
            ) {
                Icon(Icons.Default.Send, contentDescription = "Send message", tint = Muted)
            }
        }
        Text(
            "Sending is disabled until the backend endpoint is secured.",
            color = Muted,
            fontSize = 11.sp,
            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
        )
    }
}
