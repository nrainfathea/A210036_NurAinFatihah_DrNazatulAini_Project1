package com.example.a210036_nurainfatihah_drnazatulaini_project1.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a210036_nurainfatihah_drnazatulaini_project1.R
// IMPORT DATA CLASS DARI PAKEJ DATA
import com.example.a210036_nurainfatihah_drnazatulaini_project1.data.ShoppingItem
import com.example.a210036_nurainfatihah_drnazatulaini_project1.data.FoodItem
import com.example.a210036_nurainfatihah_drnazatulaini_project1.data.PantryItem
import com.example.a210036_nurainfatihah_drnazatulaini_project1.data.UserAccount
import java.text.SimpleDateFormat
import java.util.*

class PantryViewModel : ViewModel() {

    // 1: AUTHENTICATION & USER SESSION

    // Simpan nama user yang login. mutableStateOf supaya UI update bila user login/logout.
    var currentLoggedInUser by mutableStateOf("")

    // Senarai akaun yang berdaftar.
    val registeredUsers = mutableStateListOf(
        UserAccount("theaverse", "1234")
    )

    // untuk semak login. Cari user yang ID & Password match. kalau ada, simpan nama kat currentLoggedInUser.
    fun loginUser(userId: String, pass: String): Boolean {
        val user = registeredUsers.find { it.userId == userId && it.password == pass }
        return if (user != null) {
            currentLoggedInUser = user.userId
            true
        } else {
            false
        }
    }

    // Tambah user baru ke dalam senarai registeredUsers.
    fun registerUser(userId: String, pass: String): Boolean {
        if (registeredUsers.any { it.userId == userId }) return false
        registeredUsers.add(UserAccount(userId, pass))
        return true
    }


    fun logout() {
        currentLoggedInUser = ""
    }

    // 2: PANTRY MANAGEMENT
    val pantryLists = mutableStateListOf(
        PantryItem("Fridge", 2, "❄️", R.drawable.fridge_bg),
        PantryItem("Freezer", 1, "🧊", R.drawable.freezer_bg)
    )
    // Key (String) tu nama pantry, Value (List) adalah senarai FoodItem.
    val pantryItemsMap = mutableStateMapOf<String, MutableList<FoodItem>>(
        "Fridge" to mutableStateListOf(
            FoodItem(1, "Apples", 5, "Fruits & vegetables", "2026-05-10", "piece"),
            FoodItem(2, "Milk", 1, "Dairy", "2026-05-08", "bottle")
        ),
        "Freezer" to mutableStateListOf(
            FoodItem(3, "Chicken", 2, "Meat, Chicken & Seafood", "2026-06-15", "kg")
        )
    )
    fun getAllFoodItems(): List<FoodItem> = pantryItemsMap.values.flatten()
    // Kira berapa banyak barang yang dah expired
    fun getExpiredCount(): Int {
        val today = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }.time
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return getAllFoodItems().count {
            try {
                val expDate = sdf.parse(it.expiryDate)
                expDate != null && expDate.before(today)
            } catch (e: Exception) { false }
        }
    }
    // Kira berapa banyak barang yang nak expired dalam 3 hari
    fun getExpiringSoonCount(pantryName: String? = null): Int {
        val today = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
        }
        val limit = Calendar.getInstance().apply { time = today.time; add(Calendar.DATE, 3) }.time
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        val itemsToCheck = if (pantryName != null) pantryItemsMap[pantryName] ?: emptyList() else getAllFoodItems()

        return itemsToCheck.count {
            try {
                val expDate = sdf.parse(it.expiryDate)
                expDate != null && (expDate == today.time || (expDate.after(today.time) && expDate.before(limit)))
            } catch (e: Exception) { false }
        }
    }

    // Tambah pantry baru
    fun addPantryItem(name: String) {
        pantryLists.add(PantryItem(name, 0, "📦", R.drawable.fridge_bg))
        pantryItemsMap[name] = mutableStateListOf()
    }

    // tambah makanan baru dalam pantry
    fun addFoodItem(pantryName: String, name2: String, cat: String, date: String, qty: Int, unit: String) {
        val newItem = FoodItem(
            id = (System.currentTimeMillis() / 1000).toInt(),
            name = name2,
            quantity = qty,
            category = cat,
            expiryDate = date,
            unit = unit
        )
        pantryItemsMap[pantryName]?.add(newItem)
        syncCount(pantryName) // Update jumlah item kat Home Screen
    }

    fun deleteFoodItem(pantryName: String, itemId: Int) {
        pantryItemsMap[pantryName]?.removeAll { it.id == itemId }
        syncCount(pantryName)
    }

    private fun syncCount(pantryName: String) {
        val index = pantryLists.indexOfFirst { it.title == pantryName }
        if (index != -1) {
            pantryLists[index] = pantryLists[index].copy(count = pantryItemsMap[pantryName]?.size ?: 0)
        }
    }

    // 3: SHOPPING LIST LOGIC
    val shoppingItems = mutableStateListOf(
        ShoppingItem(1, "butter", 1, "250g", "🧈", R.drawable.butter_bg),
        ShoppingItem(2, "egg", 2, "110g", "🥚", R.drawable.eggs_bg)
    )

    fun addShoppingItem(name: String, emoji: String, qty: String, unit: String) {
        val newItem = ShoppingItem(
            id = (System.currentTimeMillis() / 1000).toInt(),
            name = name,
            initialQuantity = qty.toIntOrNull() ?: 1,
            weight = unit,
            emoji = emoji,
            imageRes = R.drawable.fridge_bg
        )
        shoppingItems.add(newItem)
    }

    fun updateShoppingQuantity(item: ShoppingItem, newQty: Int) {
        val index = shoppingItems.indexOfFirst { it.id == item.id }
        if (index != -1) {
            shoppingItems[index] = shoppingItems[index].copy(initialQuantity = newQty)
        }
    }

    fun removeItem(item: ShoppingItem) {
        shoppingItems.remove(item)
    }

    var selectedDiet by mutableStateOf("")
}
