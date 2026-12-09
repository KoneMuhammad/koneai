package com.hatspoon.koneai

import android.content.Context
import com.hatspoon.koneai.ai.modelName
import com.hatspoon.koneai.ai.hugging_face_get_token_download_model
import org.junit.Test
import io.mockk.mockk
import org.junit.Before
import kotlinx.coroutines.test.runTest
import org.junit.rules.TemporaryFolder
import java.io.File
import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */

class HuggingFaceReturn1 {
    lateinit var fakeFolder: TemporaryFolder
    lateinit var fakeFile: File
    lateinit var arrayofELements: Array<String?>
    @Before
    fun initializeThings(){
        val context = mockk<Context>(relaxed = true)
        fakeFolder = TemporaryFolder()
         fakeFile = File(fakeFolder.root, modelName)

    }
    @Test
    fun `input is null`() {
        runTest {
            val code: String? = null
            val state: String? = null
             arrayofELements = arrayOf(code, state)
           val result =  hugging_face_get_token_download_model(arrayofELements,fakeFile, this)
            assertEquals(0,result)
        }
    }
    @Test
    fun `input is text in string`() {
        runTest {
            val code: String? = null
            val state: String? = null
            arrayofELements = arrayOf(code, state)
            hugging_face_get_token_download_model(arrayofELements, fakeFile, this)
        }
    }

    @Test
    fun `input is numbers in string`() {
        runTest {
        val code: String? = null
        val state: String? = null
        arrayofELements = arrayOf(code, state)
        hugging_face_get_token_download_model(arrayofELements,fakeFile, this)
        }
    }
    @Test
    fun `input is short string`() {
        runTest {
            val code: String? = null
            val state: String? = null
            arrayofELements = arrayOf(code, state)
            hugging_face_get_token_download_model(arrayofELements, fakeFile, this)
        }
    }
}