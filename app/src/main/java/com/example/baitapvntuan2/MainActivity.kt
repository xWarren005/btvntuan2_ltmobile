package com.example.baitapvntuan2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baitapvntuan2.ui.theme.BaitapVNtuan2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BaitapVNtuan2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KiemTraTuoiScreen()
                }
            }
        }
    }
}

@Composable
fun KiemTraTuoiScreen() {
    var ten by remember { mutableStateOf("") }
    var tuoi by remember { mutableStateOf("") }
    var ketQua by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "THỰC HÀNH 01", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = ten,
            onValueChange = { ten = it },
            label = { Text("Họ và tên") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = tuoi,
            onValueChange = { tuoi = it },
            label = { Text("Tuổi") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            if (tuoi.isNotEmpty()) {
                val age = tuoi.toInt()
                ketQua = when {
                    age < 2 -> "Em bé"
                    age in 2..6 -> "Trẻ em"
                    age in 7..65 -> "Người lớn"
                    else -> "Người già"
                }
            } else {
                ketQua = "Vui lòng nhập tuổi!"
            }
        }) {
            Text("Kiểm tra")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (ketQua.isNotEmpty()) {
            Text(text = "Kết quả: $ten là $ketQua", fontSize = 18.sp)
        }
    }
}
