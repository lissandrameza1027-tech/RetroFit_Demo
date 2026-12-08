package udg.cuvalles.retrofit_demo

import retrofit2.http.GET

interface ApiService {
    @GET("hot")
    suspend fun getItems(): List<ApiItem>
}