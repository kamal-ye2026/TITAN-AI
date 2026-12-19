package com.titanai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TitanRed = Color(0xFFFF3038)
private val TitanBlack = Color(0xFF090909)
private val TitanPanel = Color(0xFF171717)
private val TitanText = Color(0xFFF5F5F5)
private val TitanMuted = Color(0xFF9A9A9A)

data class ChatMessage(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TitanApp() }
    }
}

@Composable
fun TitanApp() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("أنا TITAN AI. واجهتي الأولية جاهزة، وسيتم توصيل محرك الذكاء الاصطناعي في الخطوة التالية.", false)
        )
    }
    var draft by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = TitanBlack) {
            Column(
                modifier = Modifier.fillMaxSize().padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(44.dp).background(TitanRed, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("T", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    }
                    Column(modifier = Modifier.padding(start = 12.dp)) {
                        Text("TITAN AI", color = TitanText, fontSize = 22.sp, fontWeight = FontWeight.Black)
                        Text("ذكاء اصطناعي • النسخة الأولية", color = TitanMuted, fontSize = 12.sp)
                    }
                }
                Divider(color = Color(0xFF303030))
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "قوة التفكير تبدأ من هنا",
                        color = TitanRed,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
                    )
                    Text(
                        "اكتب رسالتك لبدء المحادثة",
                        color = TitanMuted,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(bottom = 18.dp)
                    )
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(messages) { message ->
                            MessageBubble(message)
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .background(TitanPanel, RoundedCornerShape(18.dp))
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        modifier = Modifier.weight(1f).padding(10.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(color = TitanText, fontSize = 15.sp),
                        decorationBox = { inner ->
                            Box {
                                if (draft.isEmpty()) Text("اكتب هنا...", color = TitanMuted, fontSize = 15.sp)
                                inner()
                            }
                        }
                    )
                    Button(
                        onClick = {
                            val value = draft.trim()
                            if (value.isNotEmpty()) {
                                messages.add(ChatMessage(value, true))
                                messages.add(ChatMessage("وصلت رسالتك. سيتم تفعيل الرد الذكي عند ربط خادم الذكاء الاصطناعي.", false))
                                draft = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TitanRed),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("إرسال", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Text(
                    "TITAN AI • إصدار تجريبي قيد التطوير",
                    color = Color(0xFF686868),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(0.88f)
                .background(
                    if (message.fromUser) Color(0xFF3A1719) else TitanPanel,
                    RoundedCornerShape(16.dp)
                )
                .padding(14.dp)
        ) {
            Text(
                message.text,
                color = TitanText,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )
        }
    }
}
