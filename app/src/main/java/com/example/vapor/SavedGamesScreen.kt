
package com.example.vapor

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SavedGamesScreen(
    games: List<GameEntity>,
    onGameClick: (GameEntity) -> Unit,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {

        Spacer(Modifier.height(20.dp))

        Text(
            text = "I tuoi giochi salvati",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF20243A)
        )

        Text(
            text = "Ritrova qui tutti i tuoi giochi preferiti",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(top = 6.dp)
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "${games.size} giochi salvati",
            color = Color(0xFF536DFE),
            fontSize = 13.sp
        )

        Spacer(Modifier.height(12.dp))

        if (games.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Non hai ancora salvato nessun gioco.\n\n" +
                            "Vai su Cerca e aggiungi i tuoi preferiti!",
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

        } else {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {

                items(
                    items = games,
                    key = { it.index }
                ) { game ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            onGameClick(game)
                        },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = game.name,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF20243A)
                                )

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    text = game.platform.joinToString(" • "),
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )

                                Text(
                                    text = game.tags.joinToString(" • "),
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )

                                Text(
                                    text = "Tocca per visualizzare i dettagli",
                                    fontSize = 11.sp,
                                    color = Color(0xFF536DFE),
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }

                            IconButton(
                                onClick = {
                                    onDelete(game.index)
                                }
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Rimuovi dai salvati",
                                    tint = Color(0xFFE53935)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
