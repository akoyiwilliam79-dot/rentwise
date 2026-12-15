package com.example.rentwise.data.remote

import android.util.Log
import io.github.jan.supabase.postgrest.from

object SupabaseConnectionTest {

    suspend fun testConnection(): Boolean {
        return try {
            SupabaseClient.client
                .from("properties")
                .select()

            Log.d("RENTWISE_SUPABASE", "Database connection successful!")

            true
        } catch (e: Exception) {
            Log.e(
                "RENTWISE_SUPABASE",
                "Database connection failed: ${e.message}",
                e
            )

            false
        }
    }
}