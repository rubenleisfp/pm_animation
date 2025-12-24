package com.example.pm_animation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pm_animation.ui.theme.Pm_animationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pm_animationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AnimationExamples(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AnimationExamples(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(36.dp)) {
        AnimatedSizeButton()
        AnimatedVisibilityExample()
        AnimateContentSizeExample()
        InfiniteAnimationExample()
    }
}

@Composable
fun AnimatedVisibilityExample() {
    var visible by remember { mutableStateOf(false) }


    Column {
        Button(onClick = { visible = !visible }) {
            Text("Mostrar / Ocultar")
        }


        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Text("Texto animado", modifier = Modifier.padding(16.dp))
        }
    }
}



@Composable
fun AnimatedSizeButton() {
    var expanded by remember { mutableStateOf(false) }


    val size by animateDpAsState(
        targetValue = if (expanded) 120.dp else 80.dp,
        label = "buttonSize"
    )


    Box(
        modifier = Modifier
            .size(size)
            .background(MaterialTheme.colorScheme.primary)
            .clickable { expanded = !expanded },
        contentAlignment = Alignment.Center
    ) {
        Text("Pulsar", color = MaterialTheme.colorScheme.onPrimary)
    }
}


@Composable
fun AnimateContentSizeExample() {
    var expanded by remember { mutableStateOf(false) }


    Card(
        modifier = Modifier
            .padding(16.dp)
            .animateContentSize()
            .clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Título")
            if (expanded) {
                Text("Texto adicional que aparece al expandir la tarjeta.")
            }
        }
    }
}

@Composable
fun InfiniteAnimationExample() {
    val infiniteTransition = rememberInfiniteTransition(label = "infinite")


    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )


    Box(
        modifier = Modifier
            .size(80.dp)
            .background(
                MaterialTheme.colorScheme.primary.copy(alpha = alpha),
                shape = CircleShape
            )
    )
}




@Preview(showBackground = true)
@Composable
fun AnimatedSizeButtonPreview() {
    Pm_animationTheme {
        AnimatedSizeButton()
    }
}

@Preview(showBackground = true)
@Composable
fun AnimatedVisibilityExamplePreview() {
    Pm_animationTheme {
        AnimatedVisibilityExample()
    }
}


@Preview(showBackground = true)
@Composable
fun AnimateContentSizeExamplePreview() {
    Pm_animationTheme {
        AnimateContentSizeExample()
    }
}


@Preview(showBackground = true)
@Composable
fun InfiniteAnimationExamplePreview() {
    Pm_animationTheme {
        InfiniteAnimationExample()
    }
}