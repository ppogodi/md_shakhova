package com.example.cats_v_2.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.graphics.Color

import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cats_v_2.viewmodel.UserViewModel
import com.example.cats_v_2.ui.theme.AuthScreen
import androidx.compose.runtime.collectAsState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cats_v_2Theme {
                val userViewModel: UserViewModel = viewModel()
                val isLoggedIn by userViewModel.isLoggedIn.collectAsState()

                if (!isLoggedIn) {
                    AuthScreen(
                        onAuthSuccess = { /* Авторизация прошла успешно */ }
                    )
                } else {
                    // логика приложения
                    var currentScreen by remember { mutableStateOf("setup") }

                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        when (currentScreen) {
                            "setup" -> SetupScreen(
                                modifier = Modifier.padding(innerPadding),
                                onStartClicked = {
                                    currentScreen = "main"
                                    println("🚀 Переходим на главный экран!")
                                }
                            )
                            "main" -> MainScreen(
                                modifier = Modifier.padding(innerPadding),
                                onCollectionClicked = {
                                    currentScreen = "collection"
                                }
                            )
                            "collection" -> CollectionScreen(
                                modifier = Modifier.padding(innerPadding),
                                onBackClicked = {
                                    currentScreen = "main"
                                }
                            )
                            else -> SetupScreen(
                                modifier = Modifier.padding(innerPadding),
                                onStartClicked = { currentScreen = "main" }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SetupScreen(
    modifier: Modifier = Modifier,
    onStartClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Заголовок
        Text(
            text = "KITTEN FOCUS",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.ui.graphics.Color(0xFF5D9C7A)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Собирайте котят за продуктивность",
            fontSize = 16.sp,
            color = androidx.compose.ui.graphics.Color(0xFF6B7A65)
        )

        Spacer(modifier = Modifier.height(60.dp))

        // Блок приложений
        Text(
            text = "Какие приложения блокируем?",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = androidx.compose.ui.graphics.Color(0xFF2D3B2F)
        )

        Spacer(modifier = Modifier.height(20.dp))

        AppCheckbox(text = "Instagram", checked = true)
        AppCheckbox(text = "TikTok", checked = true)
        AppCheckbox(text = "YouTube", checked = true)
        AppCheckbox(text = "Игры", checked = true)

        Spacer(modifier = Modifier.height(40.dp))

        // Цель
        Text(
            text = "Цель: 7 дней",
            fontSize = 18.sp,
            color = androidx.compose.ui.graphics.Color(0xFF2D3B2F)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Кнопка
        Button(
            onClick = onStartClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Text(
                text = "НАЧАТЬ СБОР КОТЯТ! 🐱",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AppCheckbox(text: String, checked: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        androidx.compose.material3.ListItem(
            headlineContent = {
                Text(
                    text = text,
                    fontSize = 16.sp
                )
            },
            leadingContent = {
                androidx.compose.material3.Checkbox(
                    checked = checked,
                    onCheckedChange = { /* пока без логики */ }
                )
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SetupScreenPreview() {
    Cats_v_2Theme {
        SetupScreen(onStartClicked = {})
    }
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onCollectionClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Шапка с прогрессом
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("День 1 из 7")
            Text("🔥 Серия: 1 день")
        }

        Spacer(modifier = Modifier.height(80.dp))

        // Большой котик
        Text(
            text = "😺",
            fontSize = 120.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Мур-мур! Ты молодец!",
            fontSize = 16.sp,
            color = androidx.compose.ui.graphics.Color(0xFF6B7A65)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Прогресс-бар
        LinearProgressIndicator(
            progress = { 0.14f }, // 1/7
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = androidx.compose.ui.graphics.Color(0xFF7FB069)
        )

        Spacer(modifier = Modifier.height(60.dp))

        // Кнопки
        Button(
            onClick = onCollectionClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("МОИ КОТЯТА")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { /* Проверить прогресс */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = androidx.compose.ui.graphics.Color(0xFF6BA3BF)
            )
        ) {
            Text("ПРОВЕРИТЬ ПРОГРЕСС")
        }
    }
}

@Preview
@Composable
fun MainScreenPreview() {
    Cats_v_2Theme {
        MainScreen(onCollectionClicked = {})
    }
}

@Composable
fun CollectionScreen(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        // Шапка
        Text(
            text = "Мои котята",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2D3B2F)
        )

        Text(
            text = "Коллекция: 1/10",
            fontSize = 16.sp,
            color = Color(0xFF6B7A65)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Сетка котиков 3x3
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(10) { index ->
                KittenCard(
                    unlocked = index < 3, // Первые 3 котика разблокированы
                    dayRequired = index + 1,
                    emoji = when (index) {
                        0 -> "😺"
                        1 -> "😸"
                        2 -> "😹"
                        3 -> "😻"
                        4 -> "😼"
                        5 -> "😽"
                        6 -> "🙀"
                        7 -> "😿"
                        8 -> "😾"
                        else -> "🐱"
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Кнопка назад
        Button(
            onClick = onBackClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("НАЗАД")
        }
    }
}

@Composable
fun KittenCard(unlocked: Boolean, dayRequired: Int, emoji: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .height(120.dp)
            .padding(8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(80.dp)
                .background(
                    color = if (unlocked) Color(0xFFE8F5E8) else Color(0xFFF5F5F5),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
                )
        ) {
            if (unlocked) {
                Text(
                    text = emoji,
                    fontSize = 36.sp
                )
            } else {
                Text(
                    text = "🔒",
                    fontSize = 24.sp,
                    color = Color(0xFFA8B5A3)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (unlocked) "День $dayRequired" else "???",
            fontSize = 12.sp,
            color = if (unlocked) Color(0xFF5D9C7A) else Color(0xFFA8B5A3)
        )
    }
}

@Preview
@Composable
fun CollectionScreenPreview() {
    Cats_v_2Theme {
        CollectionScreen(onBackClicked = {})
    }
}