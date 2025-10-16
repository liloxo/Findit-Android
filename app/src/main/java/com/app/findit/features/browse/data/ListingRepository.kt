package com.app.findit.features.browse.data

import com.app.findit.features.browse.domain.Listing
import com.app.findit.features.browse.domain.ListingStatus
import com.app.findit.features.browse.domain.ListingType
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

class ListingRepository {
    private val db = FirebaseFirestore.getInstance()
    private val listingsCollection = db.collection("listings")
    
    suspend fun getAllListings(): Result<List<Listing>> {
        return try {
            val snapshot = listingsCollection
                .whereEqualTo("status", ListingStatus.ACTIVE.name)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val listings = snapshot.toObjects(Listing::class.java)
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getListingsByType(type: ListingType): Result<List<Listing>> {
        return try {
            val snapshot = listingsCollection
                .whereEqualTo("type", type.name)
                .whereEqualTo("status", ListingStatus.ACTIVE.name)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val listings = snapshot.toObjects(Listing::class.java)
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getListingsByCity(city: String): Result<List<Listing>> {
        return try {
            val snapshot = listingsCollection
                .whereEqualTo("status", ListingStatus.ACTIVE.name)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            // Filter by city case-insensitively
            val listings = snapshot.toObjects(Listing::class.java)
                .filter { it.city.equals(city, ignoreCase = true) }
            
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun searchListings(query: String): Result<List<Listing>> {
        return try {
            val snapshot = listingsCollection
                .whereEqualTo("status", ListingStatus.ACTIVE.name)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val listings = snapshot.toObjects(Listing::class.java)
                .filter { 
                    it.title.contains(query, ignoreCase = true) || 
                    it.description.contains(query, ignoreCase = true) 
                }
            
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getListingsWithFilters(
        type: ListingType? = null,
        city: String? = null,
        category: String? = null
    ): Result<List<Listing>> {
        return try {
            var query: Query = listingsCollection
                .whereEqualTo("status", ListingStatus.ACTIVE.name)
            
            // Add type filter if specified
            if (type != null) {
                query = query.whereEqualTo("type", type.name)
            }
            
            // Add category filter if specified
            if (category != null) {
                query = query.whereEqualTo("category", category)
            }
            
            val snapshot = query
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            var listings = snapshot.toObjects(Listing::class.java)
            
            // Filter by city case-insensitively on client side
            if (city != null) {
                listings = listings.filter { 
                    it.city.equals(city, ignoreCase = true) 
                }
            }
            
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getListingsByUserId(userId: String): Result<List<Listing>> {
        return try {
            val snapshot = listingsCollection
                .whereEqualTo("userId", userId)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val listings = snapshot.toObjects(Listing::class.java)
            Result.success(listings)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updateListing(listing: Listing): Result<Unit> {
        return try {
            listingsCollection
                .document(listing.id)
                .set(listing)
                .await()
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deleteListing(listingId: String): Result<Unit> {
        return try {
            listingsCollection
                .document(listingId)
                .delete()
                .await()
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun createListing(listing: Listing): Result<String> {
        return try {
            val docRef = listingsCollection.document()
            val newListing = listing.copy(id = docRef.id)
            
            docRef.set(newListing).await()
            
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

