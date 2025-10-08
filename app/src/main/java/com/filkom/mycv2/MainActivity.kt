package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.ui.theme.MyCV2Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCV2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNav(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/* ------------------------------ NAVIGATION ------------------------------ */

private object Routes {
    const val Login = "login"
    const val Detail = "detail"
    const val Daftar = "daftar"
}

@Composable
private fun AppNav(modifier: Modifier = Modifier) {
    val navController = rememberNavController()


    var nim by rememberSaveable { mutableStateOf("") }
    var nama by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var alamat by rememberSaveable { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Routes.Login,
        modifier = modifier
    ) {

        composable(Routes.Login) {
            LoginScreen(
                nim = nim,
                nama = nama,
                onNimChange = { nim = it },
                onNamaChange = { nama = it },
                onLogin = {
                    // tombol LOGIN -> ke Detail
                    navController.navigate(Routes.Detail)
                },
                onDaftar = {
                    // tombol DAFTAR -> ke Daftar
                    navController.navigate(Routes.Daftar)
                }
            )
        }


        composable(Routes.Detail) {
            DetailScreen(
                nim = nim,
                nama = nama,
                email = email,
                alamat = alamat,
                onKeDaftar = {

                    navController.navigate(Routes.Daftar)
                },
                onBack = { navController.popBackStack() }
            )
        }


        composable(Routes.Daftar) {
            DaftarScreen(
                nim = nim,
                nama = nama,
                email = email,
                alamat = alamat,
                onNimChange = { nim = it },
                onNamaChange = { nama = it },
                onEmailChange = { email = it },
                onAlamatChange = { alamat = it },
                onSimpan = {

                    navController.navigate(Routes.Detail) {
                        popUpTo(Routes.Login) { inclusive = false }
                    }
                }
            )
        }
    }
}



@Composable
private fun LoginScreen(
    nim: String,
    nama: String,
    onNimChange: (String) -> Unit,
    onNamaChange: (String) -> Unit,
    onLogin: () -> Unit,
    onDaftar: () -> Unit
) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(scroll),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Halaman Login", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = nim,
            onValueChange = onNimChange,
            label = { Text("NIM") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = nama,
            onValueChange = onNamaChange,
            label = { Text("Nama") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Login ke Halaman Detail") }

        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = onDaftar,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Daftar ke Halaman Daftar") }
    }
}

@Composable
private fun DetailScreen(
    nim: String,
    nama: String,
    email: String,
    alamat: String,
    onKeDaftar: () -> Unit,
    onBack: () -> Unit
) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(scroll),
        verticalArrangement = Arrangement.Top
    ) {
        Text("Halaman Detail", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        InfoRow("NIM", nim.ifBlank { "-" })
        InfoRow("Nama", nama.ifBlank { "-" })
        InfoRow("Email", email.ifBlank { "-" })
        InfoRow("Alamat", alamat.ifBlank { "-" })

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onKeDaftar,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Daftar ke Halaman Daftar") }

        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Kembali") }
    }
}

@Composable
private fun DaftarScreen(
    nim: String,
    nama: String,
    email: String,
    alamat: String,
    onNimChange: (String) -> Unit,
    onNamaChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onAlamatChange: (String) -> Unit,
    onSimpan: () -> Unit
) {
    val scroll = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(scroll),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Halaman Daftar", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = nim,
            onValueChange = onNimChange,
            label = { Text("NIM") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = nama,
            onValueChange = onNamaChange,
            label = { Text("Nama") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = alamat,
            onValueChange = onAlamatChange,
            label = { Text("Alamat") },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 100.dp)
        )

        Spacer(Modifier.height(20.dp))
        Button(
            onClick = onSimpan,
            modifier = Modifier.fillMaxWidth()
        ) { Text("SIMPAN (ke Halaman Detail)") }
    }
}



@Composable
private fun InfoRow(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge)
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLogin() {
    MyCV2Theme { LoginScreen("", "", {}, {}, {}, {}) }
}
