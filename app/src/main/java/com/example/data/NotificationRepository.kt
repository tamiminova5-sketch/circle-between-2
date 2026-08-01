package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class AppNotification(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val body: String,
    val type: String = "Order Updates",
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

object NotificationRepository {
    private var prefs: SharedPreferences? = null
    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
    private val listType = Types.newParameterizedType(List::class.java, AppNotification::class.java)
    private val adapter = moshi.adapter<List<AppNotification>>(listType)

    private val _notifications = MutableStateFlow<List<AppNotification>>(emptyList())
    val notifications: StateFlow<List<AppNotification>> = _notifications.asStateFlow()

    fun init(context: Context) {
        if (prefs == null) {
            prefs = context.applicationContext.getSharedPreferences("notifications_prefs", Context.MODE_PRIVATE)
            loadFromPrefs()
        }
    }

    private fun loadFromPrefs() {
        val json = prefs?.getString("notifications_data", "[]") ?: "[]"
        try {
            val list = adapter.fromJson(json) ?: emptyList()
            if (list.isEmpty()) {
                val sampleNotifications = listOf(
                    AppNotification(title = "Order Delivered", body = "Your order #CBZ125487 has been delivered.", type = "Order Updates", timestamp = System.currentTimeMillis() - 86400000 * 1),
                    AppNotification(title = "50% Off Electronics", body = "Get up to 50% off on top electronics brands this weekend.", type = "Offers", timestamp = System.currentTimeMillis() - 86400000 * 2),
                    AppNotification(title = "Flash Sale Starting!", body = "Hurry up! Flash sale starts in 10 minutes.", type = "Flash Sales", timestamp = System.currentTimeMillis() - 86400000 * 3),
                    AppNotification(title = "Circle Deal Unlocked", body = "You unlocked a special Circle Deal on groceries.", type = "Circle Deals", timestamp = System.currentTimeMillis() - 86400000 * 4),
                    AppNotification(title = "New Coupon Added", body = "A new ৳500 coupon has been added to your wallet.", type = "Coupons", timestamp = System.currentTimeMillis() - 86400000 * 5),
                    AppNotification(title = "Welcome to Circle Bazar", body = "Enjoy a premium shopping experience.", type = "Announcements", timestamp = System.currentTimeMillis() - 86400000 * 6)
                ).sortedByDescending { it.timestamp }
                _notifications.value = sampleNotifications
                saveToPrefs(sampleNotifications)
            } else {
                _notifications.value = list.sortedByDescending { it.timestamp }
            }
        } catch (e: Exception) {
            _notifications.value = emptyList()
        }
    }

    private fun saveToPrefs(list: List<AppNotification>) {
        val json = adapter.toJson(list)
        prefs?.edit()?.putString("notifications_data", json)?.apply()
    }

    fun addNotification(title: String, body: String, type: String = "Announcements") {
        _notifications.update { current ->
            val newList = (listOf(AppNotification(title = title, body = body, type = type)) + current)
                .sortedByDescending { it.timestamp }
            saveToPrefs(newList)
            newList
        }
    }

    fun markAsRead(id: String) {
        _notifications.update { current ->
            val newList = current.map { if (it.id == id) it.copy(isRead = true) else it }
            saveToPrefs(newList)
            newList
        }
    }
    
    fun deleteNotification(id: String) {
        _notifications.update { current ->
            val newList = current.filter { it.id != id }
            saveToPrefs(newList)
            newList
        }
    }

    fun markAllAsRead() {
        _notifications.update { current ->
            val newList = current.map { it.copy(isRead = true) }
            saveToPrefs(newList)
            newList
        }
    }
    
    fun clearAll() {
        _notifications.update { 
            saveToPrefs(emptyList())
            emptyList()
        }
    }
}
