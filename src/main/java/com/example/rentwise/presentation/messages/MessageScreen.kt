package com.example.rentwise.presentation.messages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rentwise.ui.components.RentWiseScaffold

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF142B4A)

private data class Conversation(
    val id: Int,
    val landlordName: String,
    val propertyName: String,
    val lastMessage: String,
    val time: String,
    val unread: Int
)

private data class ChatMessage(
    val text: String,
    val isSent: Boolean,
    val time: String
)

@Composable
fun MessagesScreen(
    onTabSelected: (String) -> Unit = {}
) {

    var selectedConversation by remember {
        mutableStateOf<Conversation?>(null)
    }

    var messageInput by remember {
        mutableStateOf("")
    }

    val conversations = remember {
        listOf(
            Conversation(
                1,
                "James Mwangi",
                "Modern Bedsitter - Njoro",
                "The house is still available.",
                "10:30 AM",
                2
            ),
            Conversation(
                2,
                "Mary Wanjiku",
                "One Bedroom Apartment",
                "You can visit tomorrow.",
                "Yesterday",
                0
            ),
            Conversation(
                3,
                "Peter Kamau",
                "Two Bedroom House",
                "Thank you for your interest.",
                "Monday",
                0
            )
        )
    }

    val messages = remember {
        mutableStateMapOf<Int, MutableList<ChatMessage>>().apply {
            put(
                1,
                mutableStateListOf(
                    ChatMessage(
                        "Hello, I am interested in your bedsitter.",
                        true,
                        "10:15 AM"
                    ),
                    ChatMessage(
                        "Hello! Thank you for reaching out.",
                        false,
                        "10:20 AM"
                    ),
                    ChatMessage(
                        "The house is still available.",
                        false,
                        "10:30 AM"
                    )
                )
            )

            put(
                2,
                mutableStateListOf(
                    ChatMessage(
                        "Is the apartment still available?",
                        true,
                        "Yesterday"
                    ),
                    ChatMessage(
                        "Yes, it is. You can visit tomorrow.",
                        false,
                        "Yesterday"
                    )
                )
            )

            put(
                3,
                mutableStateListOf(
                    ChatMessage(
                        "I would like to know more about the house.",
                        true,
                        "Monday"
                    ),
                    ChatMessage(
                        "Thank you for your interest.",
                        false,
                        "Monday"
                    )
                )
            )
        }
    }

    RentWiseScaffold(
        title = if (selectedConversation == null) "Messages" else "Conversation",
        selectedTab = "Messages",
        onTabSelected = { tab ->
            selectedConversation = null
            onTabSelected(tab)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
        ) {

            if (selectedConversation == null) {

                // MESSAGES LIST

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Your Conversations",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Communicate with property landlords.",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(conversations) { conversation ->

                            ConversationCard(
                                conversation = conversation,
                                onClick = {
                                    selectedConversation = conversation
                                }
                            )
                        }
                    }
                }

            } else {

                // CHAT SCREEN

                val conversation = selectedConversation!!
                val conversationMessages = messages[conversation.id] ?: mutableListOf()

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    // LANDLORD INFORMATION

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "‹",
                                fontSize = 35.sp,
                                color = PrimaryBlue,
                                modifier = Modifier.clickable {
                                    selectedConversation = null
                                }
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = conversation.landlordName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    color = DarkNavy
                                )

                                Text(
                                    text = conversation.propertyName,
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                messageInput =
                                    "Hello, I would like to request a viewing of ${conversation.propertyName}. When would you be available?"
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFE5EDFF),
                                contentColor = PrimaryBlue
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Request Property Viewing")
                        }
                    }

                    HorizontalDivider(color = Color(0xFFEEEEEE))

                    // CHAT MESSAGES

                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        reverseLayout = false,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(conversationMessages) { message ->

                            MessageBubble(message)
                        }
                    }

                    HorizontalDivider(color = Color(0xFFEEEEEE))

                    // MESSAGE INPUT

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        BasicTextField(
                            value = messageInput,
                            onValueChange = { messageInput = it },
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    Color(0xFFF1F4F9),
                                    RoundedCornerShape(24.dp)
                                )
                                .padding(
                                    horizontal = 16.dp,
                                    vertical = 14.dp
                                ),
                            singleLine = true,
                            decorationBox = { innerTextField ->

                                Box {
                                    if (messageInput.isEmpty()) {
                                        Text(
                                            "Type a message...",
                                            color = Color.Gray,
                                            fontSize = 14.sp
                                        )
                                    }

                                    innerTextField()
                                }
                            }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {

                                if (messageInput.isNotBlank()) {

                                    conversationMessages.add(
                                        ChatMessage(
                                            text = messageInput.trim(),
                                            isSent = true,
                                            time = "Now"
                                        )
                                    )

                                    messageInput = ""
                                }
                            },
                            shape = CircleShape,
                            contentPadding = PaddingValues(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryBlue
                            )
                        ) {
                            Text("➤")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConversationCard(
    conversation: Conversation,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(
            modifier = Modifier.padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        Color(0xFFE5EDFF),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = conversation.landlordName.first().toString(),
                    color = PrimaryBlue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = conversation.landlordName,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavy
                )

                Text(
                    text = conversation.propertyName,
                    fontSize = 12.sp,
                    color = PrimaryBlue
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = conversation.lastMessage,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    maxLines = 1
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {

                Text(
                    text = conversation.time,
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                if (conversation.unread > 0) {

                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .background(
                                PrimaryBlue,
                                CircleShape
                            )
                            .padding(
                                horizontal = 8.dp,
                                vertical = 4.dp
                            )
                    ) {
                        Text(
                            text = conversation.unread.toString(),
                            color = Color.White,
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ChatMessage) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isSent) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {

        Column(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .background(
                    color = if (message.isSent) {
                        PrimaryBlue
                    } else {
                        Color(0xFFF1F4F9)
                    },
                    shape = RoundedCornerShape(14.dp)
                )
                .padding(12.dp)
        ) {

            Text(
                text = message.text,
                color = if (message.isSent) {
                    Color.White
                } else {
                    DarkNavy
                },
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = message.time,
                color = if (message.isSent) {
                    Color.White.copy(alpha = 0.7f)
                } else {
                    Color.Gray
                },
                fontSize = 10.sp
            )
        }
    }
}