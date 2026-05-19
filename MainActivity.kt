package com.nim2430511016.registrasiseminar

import android.content.Intent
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FormRegistrasiScreen(
                        onSubmit = { nama, nim, semester, prodi, email ->
                            val intent = Intent(this, HasilActivity::class.java).apply {
                                putExtra("NAMA", nama)
                                putExtra("NIM", nim)
                                putExtra("SEMESTER", semester)
                                putExtra("PRODI", prodi)
                                putExtra("EMAIL", email)
                            }
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FormRegistrasiScreen(
    onSubmit: (String, String, String, String, String) -> Unit
) {

    var nama     by remember { mutableStateOf("") }
    var nim      by remember { mutableStateOf("") }
    var semester by remember { mutableStateOf("") }
    var prodi    by remember { mutableStateOf("") }
    var email    by remember { mutableStateOf("") }


    var warningMessage    by remember { mutableStateOf("") }
    var showConfirmDialog by remember { mutableStateOf(false) }
    var showResetDialog   by remember { mutableStateOf(false) }


    fun resetForm() {
        nama     = ""
        nim      = ""
        semester = ""
        prodi    = ""
        email    = ""
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text  = "Form Registrasi Seminar Mahasiswa",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(2.dp))

        OutlinedTextField(
            value         = nama,
            onValueChange = { nama = it },
            label         = { Text("Nama Mahasiswa") },
            modifier      = Modifier.fillMaxWidth(),
            singleLine    = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value           = nim,
            onValueChange   = { nim = it },
            label           = { Text("NIM") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value           = semester,
            onValueChange   = { semester = it },
            label           = { Text("Semester") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value         = prodi,
            onValueChange = { prodi = it },
            label         = { Text("Program Studi") },
            modifier      = Modifier.fillMaxWidth(),
            singleLine    = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value           = email,
            onValueChange   = { email = it },
            label           = { Text("Email") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    when {
                        nama.isBlank()     -> warningMessage = "Nama Mahasiswa wajib diisi."
                        nim.isBlank()      -> warningMessage = "NIM wajib diisi."
                        semester.isBlank() -> warningMessage = "Semester wajib diisi."
                        prodi.isBlank()    -> warningMessage = "Program Studi wajib diisi."
                        email.isBlank()    -> warningMessage = "Email wajib diisi."
                        else               -> showConfirmDialog = true
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Daftar Seminar")
            }

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(
                onClick  = { showResetDialog = true },
                modifier = Modifier.weight(1f),
                colors   = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Reset")
            }
        }
    }

    if (warningMessage.isNotEmpty()) {
        AlertDialog(
            onDismissRequest = { warningMessage = "" },
            title            = { Text("Peringatan") },
            text             = { Text(warningMessage) },
            confirmButton    = {
                TextButton(onClick = { warningMessage = "" }) {
                    Text("OK")
                }
            }
        )
    }
    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false },
            title            = { Text("Konfirmasi") },
            text             = { Text("Apakah data registrasi seminar akan dikirim?") },
            confirmButton    = {
                TextButton(
                    onClick = {
                        showConfirmDialog = false
                        onSubmit(nama, nim, semester, prodi, email)
                    }
                ) {
                    Text("Ya")
                }
            },
            dismissButton    = {
                TextButton(onClick = { showConfirmDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title            = { Text("Konfirmasi Reset") },
            text             = { Text("Semua data yang telah diisi akan dihapus. Lanjutkan?") },
            confirmButton    = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        resetForm()
                    }
                ) {
                    Text(
                        text  = "Ya, Reset",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton    = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFormRegistrasiScreen() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color    = MaterialTheme.colorScheme.background
        ) {
            FormRegistrasiScreen(
                onSubmit = { _, _, _, _, _ -> }
            )
        }
    }
}