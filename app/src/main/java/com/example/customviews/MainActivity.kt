package com.example.customviews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.customviews.ui.theme.CustomViewsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomViewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CustomCanvas(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CustomViewsTheme {
        Greeting("Android")
    }
}

data class Point(
    val offset: Offset,
    val isStartedPosition: Boolean
)

@Composable
fun CustomCanvas(modifier: Modifier = Modifier) {
    var currTabOffset by remember { mutableStateOf(emptyList<Point>()) }
    val path = Path()
    Column(modifier = Modifier.fillMaxSize()) {
        Canvas(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { currTabOffset += Point(it, true) }
                    ) { change, dragAmount ->
                        currTabOffset += Point(change.position, false)
                    }
                }
        ) {
            currTabOffset.forEach { point ->
                with(point) {
                    if (isStartedPosition) {
                        path.moveTo(offset.x, offset.y)
                    } else {
                        path.lineTo(offset.x, offset.y)
                    }
                }
            }
            drawPath(
                path,
                brush = Brush.linearGradient(listOf(Color.Cyan, Color.Red)),
                style = Stroke(10.dp.toPx())
            )
        }
    }


}