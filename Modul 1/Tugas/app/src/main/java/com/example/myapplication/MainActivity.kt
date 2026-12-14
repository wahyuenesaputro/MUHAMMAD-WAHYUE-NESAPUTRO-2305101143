package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDark by remember { mutableStateOf(false) }
            MyApplicationTheme(darkTheme = isDark, dynamicColor = false) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    KartuIdentitasMahasiswa(
                        nama = "MUHAMMAD WAHYUE NESAPUTRO",
                        nim = "2305101143",
                        prodi = "Teknik Informatika",
                        isDark = isDark,
                        onToggleTheme = { isDark = !isDark },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun KartuIdentitasMahasiswa(
    nama: String,
    nim: String,
    prodi: String,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Kartu Identitas Praktikum",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = nama,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(text = "NIM: $nim", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Program Studi: $prodi", style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = "Mata Kuliah: Mobile Programming",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onToggleTheme, modifier = Modifier.fillMaxWidth()) {
                    Text(if (isDark) "Ganti ke Light Theme" else "Ganti ke Dark Theme")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewKartuIdentitas() {
    MyApplicationTheme {
        KartuIdentitasMahasiswa(
            nama = "MUHAMMAD WAHYUE NESAPUTRO",
            nim = "2305101143",
            prodi = "Teknik Informatika",
            isDark = false,
            onToggleTheme = {}
        )
    }
}