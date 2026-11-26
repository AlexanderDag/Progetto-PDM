
package com.example.vapor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    gameViewModel: GameViewModel = viewModel()
) {

    // OSSERVAZIONE DEL DATABASE ATTRAVERSO IL VIEWMODEL
    val games by gameViewModel.games.collectAsState()
    val savedGames by gameViewModel.savedGames.collectAsState()
    val errorMessage by gameViewModel.errorMessage.collectAsState()
    val isRefreshing by gameViewModel.isRefreshing.collectAsState()

    // STATI DELLA SCHERMATA
    var searchText by remember {
        mutableStateOf("")
    }

    var selectedGame by remember {
        mutableStateOf<GameEntity?>(null)
    }

    var selectedTab by remember {
        mutableIntStateOf(0)
    }

    // FILTRO DI RICERCA
    val filteredGames = games.filter { game ->

        game.name.contains(searchText, ignoreCase = true) ||

                game.tags.any {
                    it.contains(searchText, ignoreCase = true)
                } ||

                game.platform.any {
                    it.contains(searchText, ignoreCase = true)
                }
    }

    val primaryColor = Color(0xFF536DFE)
    val backgroundColor = Color(0xFFF5F6FA)

    Scaffold(

        containerColor = backgroundColor,

        // TOP BAR
        topBar = {

            if (selectedGame != null) {

                TopAppBar(

                    title = {
                        Text("Dettaglio gioco")
                    },

                    navigationIcon = {

                        IconButton(
                            onClick = {
                                selectedGame = null
                            }
                        ) {

                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Indietro"
                            )
                        }
                    },

                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = backgroundColor
                    )
                )
            }
        },

        // BOTTOM NAVIGATION
        bottomBar = {

            NavigationBar(
                containerColor = Color.White
            ) {

                NavigationBarItem(

                    selected = selectedTab == 0,

                    onClick = {
                        selectedTab = 0
                        selectedGame = null
                    },

                    icon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Cerca"
                        )
                    },

                    label = {
                        Text("Cerca")
                    }
                )

                NavigationBarItem(

                    selected = selectedTab == 1,

                    onClick = {
                        selectedTab = 1
                        selectedGame = null
                        searchText = ""
                    },

                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },

                    label = {
                        Text("Home")
                    }
                )
            }
        }

    ) { innerPadding ->

        // DETTAGLIO GIOCO
        if (selectedGame != null) {

            val currentGame = selectedGame!!

            GameDetailScreen(

                game = currentGame.toGame(),

                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),

                isSaved = savedGames.any {
                    it.index == currentGame.index
                },

                onSaveClick = {
                    gameViewModel.toggleSaved(currentGame)
                }
            )

        }

        // HOME: GIOCHI SALVATI
        else if (selectedTab == 1) {

            SavedGamesScreen(

                games = savedGames,

                onGameClick = { game ->
                    selectedGame = game
                },

                onDelete = { index ->

                    val game = savedGames.find {
                        it.index == index
                    }

                    if (game != null) {
                        gameViewModel.toggleSaved(game)
                    }
                },

                modifier = Modifier.padding(innerPadding)
            )

        }

        // CERCA
        else {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp)

            ) {

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Benvenuto!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF20243A)
                )

                Text(
                    text = "Scegli il gioco che vuoi esplorare",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 6.dp)
                )

                Spacer(Modifier.height(24.dp))

                // BARRA DI RICERCA
                OutlinedTextField(

                    value = searchText,

                    onValueChange = {
                        searchText = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Cerca un gioco...")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = primaryColor
                        )
                    },

                    trailingIcon = {

                        if (searchText.isNotEmpty()) {

                            IconButton(
                                onClick = {
                                    searchText = ""
                                }
                            ) {

                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Cancella"
                                )
                            }
                        }
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(16.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor = primaryColor,

                        unfocusedBorderColor = Color.Transparent,

                        focusedContainerColor = Color.White,

                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(Modifier.height(24.dp))

                // TITOLO LISTA
                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Text(
                        text = "I tuoi giochi",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF20243A)
                    )

                    Text(
                        text = "${filteredGames.size} disponibili",
                        fontSize = 12.sp,
                        color = primaryColor
                    )
                }

                Spacer(Modifier.height(12.dp))

                // CONTENUTO
                when {

                    isRefreshing && games.isEmpty() -> {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = primaryColor
                            )
                        }
                    }

                    errorMessage != null && games.isEmpty() -> {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {

                            Text(
                                text = "Impossibile caricare i giochi",
                                color = Color.Red,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = errorMessage ?: "",
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.height(12.dp))

                            Button(
                                onClick = {
                                    gameViewModel.refreshGames()
                                }
                            ) {
                                Text("Riprova")
                            }
                        }
                    }

                    filteredGames.isEmpty() -> {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "Nessun gioco trovato",
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    else -> {

                        LazyColumn(

                            modifier = Modifier.weight(1f),

                            verticalArrangement = Arrangement.spacedBy(12.dp),

                            contentPadding = PaddingValues(bottom = 20.dp)

                        ) {

                            items(
                                items = filteredGames,
                                key = { it.index }
                            ) { game ->

                                GameCard(

                                    game = game.toGame(),

                                    onClick = {
                                        selectedGame = game
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
