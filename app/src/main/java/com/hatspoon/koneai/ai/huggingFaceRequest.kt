package com.hatspoon.koneai.ai

import android.util.Log
import androidx.compose.runtime.MutableState
import com.hatspoon.koneai.ai.states.UserMachineInternetState
import com.hatspoon.koneai.url_information_array
import com.hatspoon.koneai.userInternetSTate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.ConnectException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun hugging_face_get_token_download_model(arrayOfString: Array<String?>,fileSystemPath: File, lifecycleScope: CoroutineScope, rejcetedModelDownload: MutableState<Boolean>): Byte {
    val code = arrayOfString[0]
    if (code == null) {
        rejcetedModelDownload.value = true
        return 0
    } else {
        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                val buffer = ByteArray(10000 * 50000)
             try {
               val token =  network_object.getToken(
                     code = code,
                     clientId = url_information_array[0],
                     redirectUri = url_information_array[1],
                     codeVerifier = url_information_array[2]
                 ).accessToken

                 val aiModel = network_object.download_on_device_ai_model(
                                                auth = "Bearer $token",
                                                file = modelName)

                 val kernelBufferStream = aiModel.byteStream()
                 var bytesIn = kernelBufferStream.read(buffer)
                 val bytesOutToStorage = fileSystemPath.outputStream()
                 while (bytesIn != -1){
                     bytesOutToStorage.write(buffer,0,bytesIn)
                     bytesIn = kernelBufferStream.read(buffer)
                 }

                 kernelBufferStream.close()
                 bytesOutToStorage.close()


             }catch (noConnectionAttempted: UnknownHostException){
                 userInternetSTate = UserMachineInternetState.NO_HAVE_INTERNET
             } catch (reached : ConnectException){
                 Log.i("Network Message","${reached.message}")
             }
                catch (longWait: SocketTimeoutException){
                    delay(300)
                    network_object.getToken(
                        code = code,
                        clientId = url_information_array[0],
                        redirectUri = url_information_array[1],
                        codeVerifier = url_information_array[2]
                    ).accessToken
                } catch(wereConnected : SocketException){
                 network_object.getToken(
                     code = code,
                     clientId = url_information_array[0],
                     redirectUri = url_information_array[1],
                     codeVerifier = url_information_array[2]
                 ).accessToken
                }
            }
            }
        return 1
        }
}

