package com.titanai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TitanRed = Color(0xFFFF3038)
private val TitanBlack = Color(0xFF080808)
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
            ChatMessage("مرحباً بك. أنا TITAN AI، واجهتك الذكية قيد التطوير. اكتب سؤالك وسنجهّز ربط المحرك الذكي في المرحلة التالية.", false)
        )
    }
    var draft by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = TitanBlack) {
            Column(modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(48.dp).background(TitanRed, RoundedCornerShape(15.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("T", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Black)
                    }
                    Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                        Text("TITAN AI", color = TitanText, fontSize = 22.sp, fontWeight = FontWeight.Black)
                        Text("مساعدك الذكي", color = TitanMuted, fontSize = 12.sp)
                    }
                    Row(
                        modifier = Modifier.background(Color(0xFF241315), RoundedCornerShape(30.dp)).padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(7.dp).background(TitanRed, CircleShape))
                        Spacer(Modifier.width(6.dp))
                        Text("تجريبي", color = Color(0xFFFF9A9E), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth()
                        .background(Color(0xFF1B1011), RoundedCornerShape(22.dp))
                        .border(1.dp, Color(0xFF512125), RoundedCornerShape(22.dp))
                        .padding(18.dp)
                ) {
                    Text("فكّر بلا حدود", color = TitanText, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text(
                        "مساحتك للأسئلة والأفكار والإبداع.",
                        color = Color(0xFFD0BFC0),
                        fontSize = 13.sp,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    Text(
                        "يتم حالياً تجهيز الاتصال بمحرك الذكاء الاصطناعي.",
                        color = Color(0xFFFF8B90),
                        fontSize = 11.sp,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                Text(
                    "محادثتك",
                    color = TitanText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 20.dp, bottom = 10.dp)
                )

                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(messages) { message -> MessageBubble(message) }
                }

                Row(
                    modifier = Modifier.fillMaxWidth()
                        .background(TitanPanel, RoundedCornerShape(18.dp))
                        .border(1.dp, Color(0xFF333333), RoundedCornerShape(18.dp))
                        .padding(9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicTextField(
                        value = draft,
                        onValueChange = { draft = it },
                        modifier = Modifier.weight(1f).padding(horizontal = 10.dp, vertical = 12.dp),
                        textStyle = TextStyle(color = TitanText, fontSize = 15.sp),
                        decorationBox = { inner ->
                            Box {
                                if (draft.isEmpty()) Text("اكتب رسالتك هنا...", color = TitanMuted, fontSize = 14.sp)
                                inner()
                            }
                        }
                    )
                    Button(
                        onClick = {
                            val value = draft.trim()
                            if (value.isNotEmpty()) {
                                messages.add(ChatMessage(value, true))
                                messages.add(ChatMessage("استلمت رسالتك. هذه نسخة واجهة تجريبية؛ الرد الذكي سيتفعّل بعد ربط الخدمة الآمنة.", false))
                                draft = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = TitanRed),
                        shape = RoundedCornerShape(13.dp)
                    ) {
                        Text("إرسال", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Text(
                    "TITAN AI  •  نسخة تجريبية",
                    color = Color(0xFF686868),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 10.dp)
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
        Column(
            modifier = Modifier.fillMaxWidth(0.88f)
                .background(
                    if (message.fromUser) Color(0xFF3A1719) else TitanPanel,
                    RoundedCornerShape(17.dp)
                )
                .border(1.dp, if (message.fromUser) Color(0xFF713036) else Color(0xFF292929), RoundedCornerShape(17.dp))
                .padding(14.dp)
        ) {
            Text(
                if (message.fromUser) "أنت" else "TITAN AI",
                color = if (message.fromUser) Color(0xFFFFA0A4) else TitanRed,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                message.text,
                color = TitanText,
                fontSize = 14.sp,
                lineHeight = 22.sp,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }
}
