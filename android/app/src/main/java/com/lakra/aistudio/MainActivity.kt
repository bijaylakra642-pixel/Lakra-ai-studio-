package com.lakra.aistudio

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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LakraTheme {
                StudioScreen()
            }
        }
    }
}

@Composable
private fun LakraTheme(content: @Composable () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF090A0F), content = content)
}

@Composable
private fun StudioScreen() {
    var prompt by remember { mutableStateOf("") }
    var selectedMode by remember { mutableStateOf("Text to Video") }
    var selectedRatio by remember { mutableStateOf("16:9") }
    var generating by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(38.dp).background(
                    Brush.linearGradient(listOf(Color(0xFFC4B5FD), Color(0xFF7C3AED))),
                    CircleShape
                ),
                contentAlignment = Alignment.Center
            ) {
                Text("LA", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text("Lakra AI", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text("AI Video Studio", color = Color(0xFF9CA3AF), fontSize = 12.sp)
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Create", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Text to Video", "Image to Video").forEach { mode ->
                    Chip(mode, selectedMode == mode) { selectedMode = mode }
                }
            }
        }

        OutlinedTextField(
            value = prompt,
            onValueChange = { prompt = it },
            modifier = Modifier.fillMaxWidth().height(150.dp),
            placeholder = { Text("Describe the video you want to create...", color = Color(0xFF6B7280)) },
            textStyle = androidx.compose.ui.text.TextStyle(color = Color.White),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF8B5CF6),
                unfocusedBorderColor = Color(0xFF374151),
                focusedContainerColor = Color(0xFF11131A),
                unfocusedContainerColor = Color(0xFF11131A)
            ),
            shape = RoundedCornerShape(16.dp)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("16:9", "9:16", "1:1").forEach { ratio ->
                Chip(ratio, selectedRatio == ratio) { selectedRatio = ratio }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { generating = !generating },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = prompt.isNotBlank(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7C3AED),
                disabledContainerColor = Color(0xFF35313F)
            )
        ) {
            Text(
                if (generating) "Generating preview..." else "Generate Video",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}

@Composable
private fun Chip(text: String, selected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected) Color(0xFF7C3AED) else Color(0xFF181A23),
            contentColor = if (selected) Color.White else Color(0xFFB8BAC5)
        ),
        modifier = Modifier.height(38.dp)
    ) {
        Text(text, fontSize = 13.sp)
    }
}
