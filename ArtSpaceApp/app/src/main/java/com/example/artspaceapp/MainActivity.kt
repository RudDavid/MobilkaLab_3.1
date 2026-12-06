package com.example.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

@Composable
fun ArtSpaceApp() {
    var currentArtwork by remember { mutableStateOf(0) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        // Если ширина экрана больше 600dp, считаем его широким (планшет или альбомная ориентация)
        val isWideScreen = maxWidth > 600.dp

        if (isWideScreen) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                Image(
                    painter = painterResource(id = getImageRes(currentArtwork)),
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    ArtworkInfo(currentArtwork)

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(
                            onClick = { if (currentArtwork > 0) currentArtwork-- },
                            enabled = currentArtwork > 0
                        ) { Text(stringResource(R.string.previous)) }

                        Button(
                            onClick = { if (currentArtwork < 2) currentArtwork++ },
                            enabled = currentArtwork < 2
                        ) { Text(stringResource(R.string.next)) }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = getImageRes(currentArtwork)),
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = 16.dp)
                )

                ArtworkInfo(currentArtwork)

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = { if (currentArtwork > 0) currentArtwork-- },
                        enabled = currentArtwork > 0
                    ) { Text(stringResource(R.string.previous)) }

                    Button(
                        onClick = { if (currentArtwork < 2) currentArtwork++ },
                        enabled = currentArtwork < 2
                    ) { Text(stringResource(R.string.next)) }
                }
            }
        }
    }
}

// Функция для выбора картинки
private fun getImageRes(currentArtwork: Int): Int {
    return when (currentArtwork) {
        0 -> R.drawable.art1
        1 -> R.drawable.art2
        else -> R.drawable.art3
    }
}

// Блок с текстом (название, автор, год)
@Composable
private fun ArtworkInfo(currentArtwork: Int) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 4.dp,
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(
                    id = when (currentArtwork) {
                        0 -> R.string.art1_title
                        1 -> R.string.art2_title
                        else -> R.string.art3_title
                    }
                ),
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
            Text(
                text = stringResource(
                    id = when (currentArtwork) {
                        0 -> R.string.art1_artist
                        1 -> R.string.art2_artist
                        else -> R.string.art3_artist
                    }
                ),
                fontSize = 18.sp
            )
            Text(
                text = stringResource(
                    id = when (currentArtwork) {
                        0 -> R.string.art1_year
                        1 -> R.string.art2_year
                        else -> R.string.art3_year
                    }
                ),
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpaceAppPreview() {
    ArtSpaceAppTheme {
        ArtSpaceApp()
    }
}