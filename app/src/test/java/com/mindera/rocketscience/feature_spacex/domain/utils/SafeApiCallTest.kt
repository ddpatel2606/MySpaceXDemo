package com.mindera.rocketscience.feature_spacex.domain.utils


import android.content.Context
import com.google.common.truth.Truth
import com.mindera.rocketscience.utils.testDispatcher
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class SafeApiCallTest {

    private fun mockContextWithMessage(message: String): Context =
        mockk { every { getString(any()) } returns message }

    private fun createSafeApiCall(message: String = "Fake error") =
        SafeApiCall(mockContextWithMessage(message), testDispatcher)

    private suspend fun runHttpExceptionTest(code: Int, expectedMessage: String): Resource.Error {
        val response = Response.error<Any>(
            code,
            "Error".toResponseBody("application/json".toMediaTypeOrNull())
        )
        val httpException = HttpException(response)

        val result = createSafeApiCall(expectedMessage).execute { throw httpException }

        Truth.assertThat(result).isInstanceOf(Resource.Error::class.java)
        return result as Resource.Error
    }

    @Test
    fun `success returns Resource_Success`() = runTest {
        val expected = "Success Data"
        val result = createSafeApiCall().execute { expected }

        Truth.assertThat(result).isInstanceOf(Resource.Success::class.java)
        Truth.assertThat((result as Resource.Success).data).isEqualTo(expected)
    }

    @Test
    fun `http 404 returns Not Found`() = runTest {
        val error = runHttpExceptionTest(404, "Not Found")
        Truth.assertThat(error.message).isEqualTo("Not Found")
    }

    @Test
    fun `http 500 returns Internal Server Error`() = runTest {
        val error = runHttpExceptionTest(500, "Internal Server Error")
        Truth.assertThat(error.message).isEqualTo("Internal Server Error")
    }

    @Test
    fun `ioException returns Something went wrong`() = runTest {
        val result = createSafeApiCall("Something went wrong").execute { throw IOException() }
        Truth.assertThat(result).isInstanceOf(Resource.Error::class.java)
        Truth.assertThat((result as Resource.Error).message).isEqualTo("Something went wrong")
    }

    @Test
    fun `generic exception returns original message`() = runTest {
        val exception = RuntimeException("Boom")
        val result = createSafeApiCall("Ignored").execute { throw exception }
        Truth.assertThat(result).isInstanceOf(Resource.Error::class.java)
        Truth.assertThat((result as Resource.Error).message).isEqualTo("Ignored")
    }

}