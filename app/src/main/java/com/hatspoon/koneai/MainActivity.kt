package com.hatspoon.koneai

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import com.google.ai.edge.litertlm.Engine
import com.google.ai.edge.litertlm.EngineConfig
import com.hatspoon.koneai.ai.modelName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import android.util.Base64
import androidx.compose.runtime.mutableStateOf
import com.hatspoon.koneai.nav.ScreensStation
import com.hatspoon.koneai.ai.ModelInMachineState
import com.hatspoon.koneai.ai.UserMachineInternetState
import com.hatspoon.koneai.ai.hugging_face_get_token_download_model
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.UUID
var modelInMachineState = mutableStateOf( ModelInMachineState.MODEL_NOT_IN_STORAGE )
val random_code_verifier = Base64.encodeToString(ByteArray(32).also { SecureRandom().nextBytes(it) }, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
val state =  UUID.randomUUID().toString()
//array represents the different chunks of text within the url, its an array to reduce memory usage
//for each of the strings, aswell as reduce the RAM access by having each pointer(string) be in the same cacheline
//index 0 = hugging_face_clientid| index 1 = hugging_face_redirect_uri| index 2 = hash_of_random_code_verifier, index 3 = state
val url_information_array = arrayOf("889f8018-1edb-429b-99ba-5244df54710c","koneai://oauth/huggingface/comebackhere",
    Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(random_code_verifier.toByteArray()), Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING),
    state)

var userInternetSTate: UserMachineInternetState = UserMachineInternetState.HAS_INTERNET
class MainActivity : ComponentActivity() {
    val rejected_model_downlaod = mutableStateOf(false)
    val fileSystemPath by lazy { File(applicationContext.filesDir, modelName) }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        val array_of_values_back_from_hugging_face =
            arrayOf(intent.data?.getQueryParameter("code"), intent.data?.getQueryParameter("state"))

        hugging_face_get_token_download_model(array_of_values_back_from_hugging_face, fileSystemPath, lifecycleScope, this.rejected_model_downlaod)

        }
    override fun onCreate(savedInstanceState: Bundle?) {
        var runtime: Engine? = null

        val huggingFaceLoginUri: String = "https://huggingface.co/oauth/authorize?client_id=${url_information_array[0]}&redirect_uri=${url_information_array[1]}&scope=openid%20gated-repos&response_type=code&state=${url_information_array[3]}&code_challenge=${url_information_array[2]}&code_challenge_method=S256"

            lifecycleScope.launch {
              val does_ai_model_file_exist = withContext(Dispatchers.IO) {
                   fileSystemPath.exists()
              }
                    if (does_ai_model_file_exist == true) {
                        modelInMachineState.value = ModelInMachineState.MODEL_IN_STORAGE
                        val runtimeConfig = EngineConfig(modelPath = fileSystemPath.absolutePath)
                        runtime = Engine(runtimeConfig)
                        runtime.initialize()
                    } else {
                        modelInMachineState.value = ModelInMachineState.MODEL_NOT_IN_STORAGE
                    }
                }
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                ScreensStation(huggingfaceurl = huggingFaceLoginUri, modelInMachineState = modelInMachineState.value, rejected_model_downlaod =
                    rejected_model_downlaod.value)
            }
        }
    }
