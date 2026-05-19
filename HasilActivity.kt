package com.nim2430511016.registrasiseminar

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class HasilActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val nama     = intent.getStringExtra("NAMA")     ?: ""
        val nim      = intent.getStringExtra("NIM")      ?: ""
        val prodi    = intent.getStringExtra("PRODI")    ?: ""
        val semester = intent.getStringExtra("SEMESTER") ?: ""
        val email    = intent.getStringExtra("EMAIL")    ?: ""

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = MaterialTheme.colorScheme.background
                ) {
                    HasilRegistrasiScreen(
                        nama     = nama,
                        nim      = nim,
                        prodi    = prodi,
                        semester = semester,
                        email    = email,
                        onOpenWebsite = {
                            val browserIntent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://ifummi.id/")
                            )
                            startActivity(browserIntent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HasilRegistrasiScreen(
    nama          : String,
    nim           : String,
    prodi         : String,
    semester      : String,
    email         : String,
    onOpenWebsite : () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text  = "Hasil Registrasi Seminar",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(10.dp))

        DataRow(label = "Nama",     value = nama)
        DataRow(label = "NIM",      value = nim)
        DataRow(label = "Prodi",    value = prodi)
        DataRow(label = "Semester", value = semester)
        DataRow(label = "Email",    value = email)

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick  = onOpenWebsite,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka Website")
        }
    }
}

@Composable
fun DataRow(label: String, value: String) {
    Row(
        modifier              = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.Top
    ) {
        Text(
            text       = label,
            style      = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            modifier   = Modifier.weight(0.3f)
        )
        Text(
            text     = ":",
            style    = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(0.03f)
        )
        Text(
            text     = value,
            style    = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(0.60f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHasilRegistrasiScreen() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color    = MaterialTheme.colorScheme.background
        ) {
            HasilRegistrasiScreen(
                nama          = "Nurrifani Herdiyanti",
                nim           = "2430511016",
                prodi         = "Teknik Informatika",
                semester      = "4",
                email         = "nurrifaniherdiyanti@ummi.ac.id",
                onOpenWebsite = {}
            )
        }
    }
}