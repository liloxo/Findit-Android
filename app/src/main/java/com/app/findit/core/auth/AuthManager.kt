package com.app.findit.core.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

/**
 * Manages Firebase Anonymous Authentication
 * Handles automatic sign-in for guest users
 */
class AuthManager {
    private val auth = FirebaseAuth.getInstance()
    
    /**
     * Get current user (if already signed in)
     */
    val currentUser: FirebaseUser?
        get() = auth.currentUser
    
    /**
     * Get current user ID
     */
    val currentUserId: String?
        get() = auth.currentUser?.uid
    
    /**
     * Check if user is already signed in
     */
    fun isUserSignedIn(): Boolean {
        return auth.currentUser != null
    }
    
    /**
     * Sign in anonymously
     * Returns the user ID on success
     */
    suspend fun signInAnonymously(): Result<String> {
        return try {
            val result = auth.signInAnonymously().await()
            val userId = result.user?.uid
            
            if (userId != null) {
                Result.success(userId)
            } else {
                Result.failure(Exception("Failed to get user ID"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Ensure user is signed in (either already signed in or sign in anonymously)
     * This is the main method to call at app startup
     */
    suspend fun ensureUserSignedIn(): Result<String> {
        return if (isUserSignedIn()) {
            // Already signed in, return existing user ID
            Result.success(currentUserId!!)
        } else {
            // Not signed in, sign in anonymously
            signInAnonymously()
        }
    }
    
    /**
     * Sign out (useful for testing or future features)
     */
    fun signOut() {
        auth.signOut()
    }
}

