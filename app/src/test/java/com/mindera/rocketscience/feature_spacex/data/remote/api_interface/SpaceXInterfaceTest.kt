package com.mindera.rocketscience.feature_spacex.data.remote.api_interface

import com.google.common.truth.Truth.assertThat
import com.mindera.rocketscience.BuildConfig
import com.mindera.rocketscience.feature_spacex.data.remote.models.LaunchesListModel
import com.mindera.rocketscience.utils.MockWebServerTester.generateRetrofit
import com.mindera.rocketscience.utils.MockWebServerTester.setResponse
import com.mindera.rocketscience.utils.MockWebServerTester.throwHttpException
import com.mindera.rocketscience.utils.MockWebServerTester.throwIOException
import com.mindera.rocketscience.utils.runUnconfinedTest
import okhttp3.mockwebserver.MockWebServer
import okio.IOException
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException

class SpaceXInterfaceTest {

    private val api: SpaceXInterface by lazy {
        generateRetrofit(
            mockWebServer
        )
    }
    private val mockWebServer = MockWebServer()

    @Before
    fun setup() {
        mockWebServer.start()
    }

    private val jsonForList = "response_items_list.json"

    private fun setResponseForList() = apply {
        mockWebServer.setResponse(jsonForList)
    }

    private fun throwHttpExceptionForList() = apply {
        mockWebServer.throwHttpException(jsonForList)
    }

    private fun throwIOExceptionForList() = apply {
        mockWebServer.throwIOException()
    }

    @After
    fun shutdown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `SHOULD return a list of LaunchInfoResponse WHEN request succeeds`() = runUnconfinedTest {
        // Given
        setResponseForList()

        // When
        val response = api.getLaunchesList()

        // Then
        assertThat(response).apply {
            isInstanceOf(List::class.java)
            isNotEmpty()
        }
        response.forEach {
            assertThat(it).isInstanceOf(LaunchesListModel::class.java)
        }
    }

    @Test
    fun `SHOULD throw HttpException WHEN service responds with 404`() = runUnconfinedTest {
        // Given
        throwHttpExceptionForList()

        try {
            // When
            api.getLaunchesList()
            assert(false)
        } catch (e: Exception) {
            // Then
            assertThat(e).isInstanceOf(HttpException::class.java)
            assert(true)
        }
    }

    @Test
    fun `SHOULD throw IOException WHEN request is made but server terminates connection`() =
        runUnconfinedTest {
            // Given
            throwIOExceptionForList()

            try {
                // When
                api.getLaunchesList()
                assert(false)
            } catch (e: Exception) {
                // Then
                assertThat(e).isInstanceOf(IOException::class.java)
                assert(true)
            }
        }

    @Test
    fun `test BASE_URL is correct`() {
        // Given
        val baseUrl = BuildConfig.SPACEX_BASE_URL
        // Then
        assertThat(baseUrl).isEqualTo("https://api.spacexdata.com/v3/")
    }

}