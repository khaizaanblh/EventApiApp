package com.example.eventapi.api

import com.example.eventapi.model.ApiResponse
import com.example.eventapi.model.Event
import retrofit2.http.*

interface ApiService {

    @GET("event-api.php")
    suspend fun getEvents(): ApiResponse<List<Event>>

    @GET("event-api.php")
    suspend fun getEventById(@Query("id") id: Int): ApiResponse<Event>

    @POST("event-api.php")
    suspend fun createEvent(@Body event: Event): ApiResponse<Event>

    @PUT("event-api.php")
    suspend fun updateEvent(
        @Query("id") id: Int,
        @Body event: Event
    ): ApiResponse<Event>

    @DELETE("event-api.php")
    suspend fun deleteEvent(@Query("id") id: Int): ApiResponse<Event>
}
