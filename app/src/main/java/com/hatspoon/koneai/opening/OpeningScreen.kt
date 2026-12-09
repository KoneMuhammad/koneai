package com.hatspoon.koneai.opening

import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hatspoon.koneai.R
import com.hatspoon.koneai.ai.states.ModelDownloadPhase
import com.hatspoon.koneai.ai.screen.SearchScreen
import com.hatspoon.koneai.ui.theme.appColors
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun opening_screen(controller: NavHostController, modelDownloadPhase: ModelDownloadPhase, HuggingFaceUri: String, rejected_model_downlaod: Boolean){
    val textFirst = remember {"shh no one can hear us\n" +
            "this is a local llm\n" +
            "only on your phone\n" +
            "its just us"}
    val textSecond =  remember {
        "you dont have\n" +
                "a local model yet"
    }
    // check before routing to the screen ie in nav
    // then do navigations to each screen
    val openingScreenVisible by remember { mutableStateOf(true) }
    var isOpeningTextAnimationFinished by remember { mutableStateOf(true) }
    var visibleCount by remember { mutableIntStateOf(0) }
    val context = LocalContext.current

    if (modelDownloadPhase == ModelDownloadPhase.NOT_PRESENT){
        Column(modifier = Modifier.fillMaxSize()
            .background(appColors.background_DarkMode),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.weight(0.2f))
            AnimatedVisibility(
                visible = openingScreenVisible,
                enter = fadeIn()
            ) {
                Icon(
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .fillMaxHeight(0.15f),
                    painter = painterResource(R.drawable.brand_icon),
                    contentDescription = "brand Icon"
                )
            }
            Spacer(modifier = Modifier.weight(0.1f))
            if (isOpeningTextAnimationFinished == true){

                 if(rejected_model_downlaod == true){
                     AnimatedVisibility(
                         visible = openingScreenVisible,
                         enter = fadeIn()
                     ) {
                         Text("Why you reject it, its no fluff, im downloading the private local ai model," +
                                 "so you can use it dont be scared")
                     }
                 }
                LaunchedEffect(Unit) {
                    visibleCount = 0
                    while (visibleCount < textSecond.length ){
                        delay(50)
                        visibleCount++
                    }
                }
                Text(textSecond.take(visibleCount),
                    style = TextStyle(
                        fontSize = 36.sp,
                    ))
                AnimatedVisibility(
                    visible = openingScreenVisible,
                    enter = fadeIn()
                ) {
                    Button(
                        onClick = {
                                CustomTabsIntent.Builder().build()
                                    .launchUrl(context, Uri.parse(HuggingFaceUri))

                        },
                        modifier = Modifier
                            .fillMaxWidth(0.48f)
                            .fillMaxHeight(0.063f)
                            .align(Alignment.CenterHorizontally),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFA660E8)
                        ),
                        border = BorderStroke(
                            1.dp,
                            Color(0xFFE6E3E8)
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Download")
                    }
                }
            }else {
                LaunchedEffect(Unit) {
                    while (visibleCount < textFirst.length) {
                        delay(50)
                        visibleCount++
                    }
                    if (visibleCount == textFirst.length) {
                        delay(200)
                        isOpeningTextAnimationFinished = true
                    }
                }
                Text(
                    text = textFirst.take(visibleCount),
                    style = TextStyle(
                        fontSize = 36.sp,
                    )
                )
            }
        }
    } else{
        SearchScreen()
    }
}
