package com.example.storybook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.storybook.ui.theme.StoryBookTheme
import com.example.uikit.components.AppBottomBar
import com.example.uikit.components.AppButton
import com.example.uikit.components.AppCard
import com.example.uikit.components.AppCheckBox
import com.example.uikit.components.AppPagination
import com.example.uikit.components.AppSelect
import com.example.uikit.components.AppTextField
import com.example.uikit.components.AppTimer
import com.example.uikit.theme.GameTimeTheme
import com.example.uikit.theme.TextRegular
import com.example.uikit.theme.Title2SemiBold

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameTimeTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("Кнопки", style = Title2SemiBold)
                    AppButton(text = "Активная", onClick = {})
                    AppButton(text = "Загрузка", onClick = {}, isLoading = true)
                    AppButton(text = "Отключена", onClick = {}, isLoading = false)

                    Text("Поля ввода", style = Title2SemiBold)
                    var text by remember { mutableStateOf("")}
                    AppTextField(value = text, onValueChange = {text= it}, placeholder = "Email")
                    AppTextField(value = "", onValueChange = {}, placeholder = "Пароль", isPassword = true)
                    AppTextField(value = "bad@", onValueChange = {}, errorText = "Неверный email")

                    Text("Чекбокс", style = Title2SemiBold)
                    var checked by remember { mutableStateOf(true)}
                    AppCheckBox(checked = checked, onCheckedChange = {checked = it}, label = "уведомлять")

                    Text("Селект", style = Title2SemiBold)
                    var selected by remember {mutableStateOf("")}
                    AppSelect(value = selected, options = listOf("image", "Circle"), onSelected = {selected = it})

                    Text("Карточка", style = Title2SemiBold)
                    AppCard(imageURL = null, title = "Game 1", subtitle = "12 Dec 2027", onClick = {})

                    Text("Пагинация", style = Title2SemiBold)
                    AppPagination(count = 3, selected = 1)

                    Text("Таймер", style = Title2SemiBold)
                    AppTimer(seconds = 10)
                    AppTimer(seconds = 5, isAccent = false)

                    Text("Bottom Bar", style = Title2SemiBold)
                    AppBottomBar(selectedIndex = 0, onItemClick = {})

                    Spacer(Modifier.height(32.dp))

                }
            }
        }
    }
}
