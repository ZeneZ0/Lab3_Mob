package com.example.lab3_mob

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_mob.model.*
import com.example.lab3_mob.ui.theme.Lab3_MobTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3_MobTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MovieApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieApp() {
    var movieTitle by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(ContentType.MOVIE) }
    var selectedStatus by remember { mutableStateOf(WatchStatus.WANT_TO_WATCH) }

    val movies = remember { mutableStateListOf<MovieItem>() }

    // Добавляем несколько примеров для демострации
    LaunchedEffect(Unit) {
        if (movies.isEmpty()) {
            movies.addAll(
                listOf(
                    MovieItem(1, "Интерстеллар", ContentType.MOVIE, WatchStatus.WATCHED),
                    MovieItem(2, "Игра престолов", ContentType.SERIES, WatchStatus.WANT_TO_WATCH),
                    MovieItem(3, "Острые козырьки", ContentType.SERIES, WatchStatus.WATCHED)
                )
            )
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Мои фильмы и сериалы",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // Поле ввода для названия
            OutlinedTextField(
                value = movieTitle,
                onValueChange = { movieTitle = it },
                label = { Text("Введите название фильма или сериала") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // RadioButton для выбора типа контента
            Text("Тип контента:", style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedType == ContentType.MOVIE,
                        onClick = { selectedType = ContentType.MOVIE }
                    )
                    Text("Фильм", modifier = Modifier.padding(start = 4.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedType == ContentType.SERIES,
                        onClick = { selectedType = ContentType.SERIES }
                    )
                    Text("Сериал", modifier = Modifier.padding(start = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // RadioButton для статуса просмотра
            Text("Статус просмотра:", style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedStatus == WatchStatus.WANT_TO_WATCH,
                        onClick = { selectedStatus = WatchStatus.WANT_TO_WATCH }
                    )
                    Text("Хочу посмотреть", modifier = Modifier.padding(start = 4.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedStatus == WatchStatus.WATCHED,
                        onClick = { selectedStatus = WatchStatus.WATCHED }
                    )
                    Text("Просмотрено", modifier = Modifier.padding(start = 4.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Кнопка добавления
            Button(
                onClick = {
                    if (movieTitle.isNotBlank()) {
                        val newMovie = MovieItem(
                            id = if (movies.isEmpty()) 1 else movies.maxOf { it.id } + 1,
                            title = movieTitle,
                            type = selectedType,
                            status = selectedStatus
                        )
                        movies.add(newMovie)
                        movieTitle = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = movieTitle.isNotBlank()
            ) {
                Text("Добавить в список")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Список фильмов/сериалов
            Text(
                "Мой список (${movies.size}):",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            if (movies.isEmpty()) {
                Text(
                    "Список пустой. Добавьте первый фильм или сериал!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(
                        items = movies,
                        key = { it.id }
                    ) { movie ->
                        MovieItemCard(
                            movie = movie,
                            onRemove = { movies.remove(movie) },
                            onStatusChange = { newStatus ->
                                val index = movies.indexOf(movie)
                                movies[index] = movie.copy(status = newStatus)
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieItemCard(
    movie: MovieItem,
    onRemove: () -> Unit,
    onStatusChange: (WatchStatus) -> Unit
) {
    Card(
        onClick = {
            // Переключение статуса по клику
            onStatusChange(
                if (movie.status == WatchStatus.WANT_TO_WATCH) WatchStatus.WATCHED
                else WatchStatus.WANT_TO_WATCH
            )
        },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (movie.status) {
                WatchStatus.WANT_TO_WATCH -> MaterialTheme.colorScheme.secondaryContainer
                WatchStatus.WATCHED -> MaterialTheme.colorScheme.primaryContainer
            }
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    movie.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                // Бейдж типа контента
                Text(
                    when (movie.type) {
                        ContentType.MOVIE -> "ФИЛЬМ"
                        ContentType.SERIES -> "СЕРИАЛ"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    when (movie.status) {
                        WatchStatus.WANT_TO_WATCH -> "Хочу посмотреть"
                        WatchStatus.WATCHED -> "Просмотрено"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = when (movie.status) {
                        WatchStatus.WANT_TO_WATCH -> MaterialTheme.colorScheme.secondary
                        WatchStatus.WATCHED -> MaterialTheme.colorScheme.primary
                    }
                )

                // Кнопка удаления
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Удалить",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MovieAppPreview() {
    Lab3_MobTheme {
        MovieApp()
    }
}