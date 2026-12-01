package ca.gbc.comp3074.kenny_john.lab09.api

import ca.gbc.comp3074.kenny_john.lab09.model.User
import retrofit2.http.GET
import retrofit2.http.Path


interface JsonPlaceholderApi {

    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User



}
