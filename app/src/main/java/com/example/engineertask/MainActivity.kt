package com.example.mytestmobileproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreen() {
    var isLoggedIn by remember { mutableStateOf(true) }

    if (isLoggedIn) {
        MainDashboardScreen(
            onLogout = { isLoggedIn = false }
        )
    } else {
        LoginScreen(
            onLoginSuccess = { isLoggedIn = true }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(Color.Blue),
            contentAlignment = Alignment.Center
        ) {
            Text("VM", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text("Вендинг Менеджер", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Вход в систему", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null)
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (email.isNotBlank() && password.isNotBlank()) {
                    onLoginSuccess()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = email.isNotBlank() && password.isNotBlank()
        ) {
            Text("Войти", fontSize = 16.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboardScreen(onLogout: () -> Unit) {

    var expanded by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text("МОИ ЗАДАЧИ", maxLines = 1,
                    overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = {onLogout()}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Localized description"
                        )
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { expanded = true }) {
                            Icon(
                                imageVector = Icons.Filled.AccountCircle,
                                contentDescription = "Меню аккаунта"
                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.width(200.dp)
                        ) {
                            // Шапка меню с информацией о пользователе
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    "Иван Петров",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "ivan@email.com",
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }

                            Divider()

                            DropdownMenuItem(
                                text = { Text("Профиль") },
                                onClick = { expanded = false },
                                leadingIcon = {
                                    Icon(Icons.Default.Person, contentDescription = null)
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Мои задачи") },
                                onClick = { expanded = false },
                                leadingIcon = {
                                    Icon(Icons.Default.Info, contentDescription = null)
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Настройки") },
                                onClick = { expanded = false },
                                leadingIcon = {
                                    Icon(Icons.Default.Settings, contentDescription = null)
                                }
                            )

                            DropdownMenuItem(
                                text = { Text("Помощь") },
                                onClick = { expanded = false },
                                leadingIcon = {
                                    Icon(Icons.Default.Notifications, contentDescription = null)
                                }
                            )

                            Divider()

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        "Выйти",
                                        color = Color.Red
                                    )
                                },
                                onClick = {
                                    expanded = false
                                    onLogout()
                                },
                                leadingIcon = {
                                    Icon(
                                        Icons.Default.ExitToApp,
                                        contentDescription = null,
                                        tint = Color.Red
                                    )
                                }
                            )
                        }
                    }
                }

            )
        }
    )
    {innerPadding->
        Surface(modifier = Modifier.padding(innerPadding)) {
            Column(modifier = Modifier.padding(20.dp).fillMaxSize().verticalScroll(rememberScrollState()))
            {
                Row(modifier = Modifier.padding(20.dp),
                ) {
                    Card(modifier = Modifier
                        .size(80.dp, 120.dp)
                        .background(Color.Blue),
                    ){
                        Box(modifier = Modifier.fillMaxSize()){
                            Icon(Icons.Default.MailOutline,null, Modifier.align(Alignment.TopCenter).padding(top = 12.dp))
                            Text("4", Modifier.align(Alignment.Center))
                            Text("Всего", Modifier.align(Alignment.BottomCenter).padding(bottom = 15.dp))

                        }
                    }
                    Spacer(modifier = Modifier.weight(.35f))
                    Card(modifier = Modifier
                        .size(80.dp, 120.dp)
                        .background(Color.Blue),
                    ){
                        Box(modifier = Modifier.fillMaxSize()){
                            Icon(Icons.Default.Star,null, Modifier.align(Alignment.TopCenter).padding(top = 12.dp))
                            Text("1", Modifier.align(Alignment.Center))
                            Text("Новые", Modifier.align(Alignment.BottomCenter).padding(bottom = 15.dp))

                        }
                    }
                    Spacer(modifier = Modifier.weight(.35f))

                    Card(modifier = Modifier
                        .size(80.dp, 120.dp)
                        .background(Color.Blue),
                    ){
                        Box(modifier = Modifier.fillMaxSize()){
                            Icon(Icons.Default.Warning,null, Modifier.align(Alignment.TopCenter).padding(top = 12.dp))
                            Text("1", Modifier.align(Alignment.Center))
                            Text("Срочно", Modifier.align(Alignment.BottomCenter).padding(bottom = 15.dp))

                        }
                    }
                }
                Text("Активные задачи", Modifier.align(Alignment.CenterHorizontally))

                Spacer(modifier = Modifier.height(25.dp))


                Card(modifier = Modifier
                    .size(280.dp, 150.dp),
                ){
                    Box(modifier = Modifier.fillMaxSize()){
                        Text("Название: Mark-2  " +
                                "Тип: Аварийное " +
                                "Адресс: Ул. Пятигорская 64 " +
                                "Статус: Новая " +
                                "Дата: 25.05.2025 " +
                                "Приоритет: Средний", Modifier.align(Alignment.Center))
                    }
                }
                Spacer(modifier = Modifier.height(25.dp))
                Card(modifier = Modifier
                    .size(280.dp, 150.dp),
                ){
                    Box(modifier = Modifier.fillMaxSize()){
                        Text("Название: Mark-2  " +
                                "Тип: Аварийное " +
                                "Адресс: Ул. Пятигорская 64 " +
                                "Статус: Новая " +
                                "Дата: 25.05.2025 " +
                                "Приоритет: Средний", Modifier.align(Alignment.Center))
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
                Card(modifier = Modifier
                    .size(280.dp, 150.dp),
                ){
                    Box(modifier = Modifier.fillMaxSize()){
                        Text("Название: Mark-2  " +
                                "Тип: Аварийное " +
                                "Адресс: Ул. Пятигорская 64 " +
                                "Статус: Новая " +
                                "Дата: 25.05.2025 " +
                                "Приоритет: Средний", Modifier.align(Alignment.Center))
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))
                Card(modifier = Modifier
                    .size(280.dp, 150.dp),
                ){
                    Box(modifier = Modifier.fillMaxSize()){
                        Text("Название: Mark-2  " +
                                "Тип: Аварийное " +
                                "Адресс: Ул. Пятигорская 64 " +
                                "Статус: Новая " +
                                "Дата: 25.05.2025 " +
                                "Приоритет: Средний", Modifier.align(Alignment.Center))
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                Text("Выполненные задачи", Modifier.align(Alignment.CenterHorizontally))

                Spacer(modifier = Modifier.height(25.dp))

                Card(modifier = Modifier
                    .size(280.dp, 150.dp),
                ){
                    Box(modifier = Modifier.fillMaxSize()){
                        Text("Название: Mark-2  " +
                                "Тип: Аварийное " +
                                "Адресс: Ул. Пятигорская 64 " +
                                "Статус: Новая " +
                                "Дата: 25.05.2025 " +
                                "Приоритет: Средний", Modifier.align(Alignment.Center))
                    }
                }


            }
        }
    }
}
