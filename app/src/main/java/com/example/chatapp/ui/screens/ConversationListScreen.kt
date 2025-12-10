package com.example.chatapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatapp.data.Conversation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConversationListScreen(
    conversations: List<Conversation>,
    onConversationClick: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // Top App Bar (Bigger title)
        TopAppBar(
            title = { Text("Messages", fontSize = 24.sp, fontWeight = FontWeight.Bold) }
        )

        // Search Bar (bigger text)
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Search...", fontSize = 16.sp) },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = null)
            },
            singleLine = true,
            textStyle = LocalTextStyle.current.copy(fontSize = 35.sp)
        )

        // Conversation List
        LazyColumn {
            items(conversations) { conversation ->
                ConversationItem(
                    conversation = conversation,
                    onClick = { onConversationClick(conversation.id) }
                )
            }
        }
    }
}

@Composable
fun ConversationItem(
    conversation: Conversation,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar with online indicator
        Box {
            Surface(
                modifier = Modifier.size(55.dp),    // Bigger avatar
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = conversation.name.first().toString(),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 22.sp,   // Bigger letter
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            if (conversation.isOnline) {
                Surface(
                    modifier = Modifier
                        .size(18.dp)
                        .align(Alignment.BottomEnd),
                    shape = CircleShape,
                    color = Color(0xFF4CAF50)
                ) {}
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        // Name and last message
        Column(modifier = Modifier.weight(1f)) {

            // Contact Name Bigger
            Text(
                text = conversation.name,
                fontSize = 19.sp,
                fontWeight = FontWeight.SemiBold
            )

            // Last Message Bigger
            Text(
                text = conversation.lastMessage,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }

        // Time + unread badge
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = conversation.time,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (conversation.unread > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Badge {
                    Text(conversation.unread.toString(), fontSize = 14.sp)
                }
            }
        }
    }
}
