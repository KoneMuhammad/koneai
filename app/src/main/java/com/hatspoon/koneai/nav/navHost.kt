package com.hatspoon.koneai.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.hatspoon.koneai.ai.states.ModelDownloadPhase
import com.hatspoon.koneai.opening.opening_screen
import kotlinx.serialization.Serializable

@Serializable
data class OpeningScreen(
    val huggingfaceurl: String,
    val modelInMachineState: ModelDownloadPhase,

    )
@Serializable
object speak_to_ai_screen
@Composable
fun ScreensStation(huggingfaceurl: String, modelInMachineState: ModelDownloadPhase, rejected_model_downlaod: Boolean){
    val controller = rememberNavController()
    NavHost(navController = controller, startDestination = OpeningScreen(huggingfaceurl = huggingfaceurl, modelInMachineState = modelInMachineState)){
        composable<OpeningScreen>{ entry ->
            val arguments = entry.toRoute<OpeningScreen>()
            opening_screen(
                controller = controller,
                modelDownloadPhase = arguments.modelInMachineState,
                HuggingFaceUri = arguments.huggingfaceurl,
                rejected_model_downlaod = rejected_model_downlaod
            )
        }
    }
}
