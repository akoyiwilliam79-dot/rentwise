package com.example.rentwise.data.remote

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

object SupabaseClient {

    val client = createSupabaseClient(
        supabaseUrl = "https://hbkxpjbalwsgprhglkjx.supabase.co",
        supabaseKey = "sb_publishable_zUu54_-RW3TFGQViaJnUvQ_74jJzY6L"
    ) {
        install(Auth) {
            scheme = "com.example.rentwise"
            host = "login-callback"
        }
        install(Postgrest)
        install(Storage)
    }
}