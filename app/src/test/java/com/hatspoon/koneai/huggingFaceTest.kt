package com.hatspoon.koneai

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import com.hatspoon.koneai.ai.modelName
import com.hatspoon.koneai.ai.hugging_face_get_token_download_model
import org.junit.Test
import io.mockk.mockk
import org.junit.Before
import kotlinx.coroutines.test.runTest
import org.junit.rules.TemporaryFolder
import java.io.File
import org.junit.Assert.*
import org.junit.Rule

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

class HuggingFaceTest {
    @Rule
    @JvmField
    val fakeFolder = TemporaryFolder()
    lateinit var fakeFile: File
    lateinit var arrayofELements: Array<String?>
    lateinit var changeableState: MutableState<Boolean>

    @Before
    fun initializeThings(){
        val context = mockk<Context>(relaxed = true)
         fakeFile = File(fakeFolder.root, modelName)
        changeableState = mutableStateOf(false)

    }
    @Test
    fun `input is null`() {
        runTest {
            val code: String? = null
            val state: String? = null
             arrayofELements = arrayOf(code, state)
           val result =  hugging_face_get_token_download_model(arrayofELements,fakeFile, this, changeableState)
            assertEquals(0.toByte(),result)
        }
    }
}