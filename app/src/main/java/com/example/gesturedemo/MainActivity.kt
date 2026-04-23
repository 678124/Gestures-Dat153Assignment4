package com.example.gesturedemo


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                Headline()
                GestureDemoScreen()
        }
    }
}

//Simple headline shown on the Screen
@Composable
fun Headline() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(150.dp))

        Text(
            text = "Gestures",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun GestureDemoScreen(){

    //Creating image item shown on the screen
    val androidItem = Item(
        name = "android",
        imageRes = R.drawable.android
    )
    //Centering the image item on the screen
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center)
    {
        GestureImage(item = androidItem)

    }
}

@Composable
fun GestureImage(item: Item) {

    val context = LocalContext.current

    //State variables used to control gestures
    var offsetX by remember { mutableStateOf(0f) }      //horizontal movement (drag)
    var offsetY by remember { mutableStateOf(0f) }      //vertical movement (drag)
    var scale by remember { mutableStateOf(1f) }        //zoom level
    var rotation by remember { mutableStateOf(0f) }     // rotation angle
    var showDelete by remember { mutableStateOf(false) }  //show or hide delete icon


    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        //The image that respond to gestures
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.name,
            modifier = Modifier
                .size(160.dp)

                //applying transformation based on gesture state
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offsetX
                    translationY = offsetY
                    rotationZ = rotation
                }
                    //Gesture: drag + zoom
                .pointerInput(Unit) {
                    //detect the gesture
                    detectTransformGestures { _, pan, zoom, _ ->
                        scale *= zoom
                        offsetX += pan.x
                        offsetY += pan.y
                    }
                }
                    //Gesture tap + double tap + long press
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            Toast.makeText(
                                context,
                                "You just tapped the image",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onDoubleTap = {
                            rotation += 90f
                        },
                        onLongPress = {
                            showDelete = !showDelete
                        }
                    )
                }
        )
        //Visual delete icon shown with long press
        if(showDelete){
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Delete",
                tint = Color.Red,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 40.dp)
                    .size(60.dp)
                    .clickable {
                        showDelete = false
                    }


            )
        }

    }
}
