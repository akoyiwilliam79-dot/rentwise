package com.example.rentwise.data.auth

import com.example.rentwise.data.remote.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import io.github.jan.supabase.auth.auth
import kotlinx.serialization.json.jsonPrimitive
object AuthRepository {

    suspend fun registerUser(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        accountType: String,
        university: String
    ): Result<Unit> {

        return try {

            SupabaseClient.client.auth.signUpWith(Email) {

                this.email = email
                this.password = password

                data = buildJsonObject {
                    put("full_name", fullName)
                    put("phone", phone)
                    put("account_type", accountType)
                    put("university", university)
                }
            }

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }


    suspend fun loginUser(
        email: String,
        password: String
    ): Result<Unit> {

        return try {

            SupabaseClient.client.auth.signInWith(
                io.github.jan.supabase.auth.providers.builtin.Email
            ) {
                this.email = email
                this.password = password
            }

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }
    suspend fun getCurrentAccountType(): String? {
        return try {
            SupabaseClient.client.auth.currentUserOrNull()
                ?.userMetadata
                ?.get("account_type")
                ?.jsonPrimitive
                ?.content
        } catch (e: Exception) {
            null
        }
    }
}