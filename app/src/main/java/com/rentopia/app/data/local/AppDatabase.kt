package com.rentopia.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.rentopia.app.data.local.dao.AppDao
import com.rentopia.app.data.local.entity.Cart
import com.rentopia.app.data.local.entity.CartItem
import com.rentopia.app.data.local.entity.DetailPeminjaman
import com.rentopia.app.data.local.entity.Peminjaman
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.data.local.entity.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Produk::class,
        Cart::class,
        CartItem::class,
        Peminjaman::class,
        DetailPeminjaman::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "rentopia_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database.appDao())
                }
            }
        }

        suspend fun populateDatabase(dao: AppDao) {
            // Seed Admin User
            val adminId = dao.insertUser(
                User(
                    name = "Admin Rentopia",
                    email = "admin@rentgame.com",
                    password = "password",
                    role = "admin"
                )
            )

            // Seed Pembeli User
            val pembeliId = dao.insertUser(
                User(
                    name = "Pembeli Test",
                    email = "pembeli@rentgame.com",
                    password = "password",
                    role = "pembeli"
                )
            )

            // Create carts for users
            dao.insertCart(Cart(userId = adminId))
            dao.insertCart(Cart(userId = pembeliId))

            // Seed Sample Products
            dao.insertProduk(
                Produk(
                    namaProduk = "Genshin Impact",
                    deskripsi = "Open-world action RPG by miHoYo. Explore Teyvat, a fantasy world where the seven elements flow and converge.",
                    kategori = "game",
                    hargaSewa = 15000.0,
                    stok = 10,
                    linkAkses = "https://genshin.hoyoverse.com"
                )
            )
            
            dao.insertProduk(
                Produk(
                    namaProduk = "Mobile Legends: Bang Bang",
                    deskripsi = "Join your friends in a brand new 5v5 MOBA showdown against real human opponents, Mobile Legends: Bang Bang!",
                    kategori = "game",
                    hargaSewa = 10000.0,
                    stok = 15,
                    linkAkses = "https://m.mobilelegends.com"
                )
            )

            dao.insertProduk(
                Produk(
                    namaProduk = "Minecraft",
                    deskripsi = "Explore infinite worlds and build everything from the simplest of homes to the grandest of castles.",
                    kategori = "game",
                    hargaSewa = 20000.0,
                    stok = 8,
                    linkAkses = "https://minecraft.net"
                )
            )

            dao.insertProduk(
                Produk(
                    namaProduk = "VN Video Editor",
                    deskripsi = "Professional mobile video editor for content creators. Easy to use with advanced editing features.",
                    kategori = "android",
                    hargaSewa = 12000.0,
                    stok = 20,
                    linkAkses = "https://play.google.com/store/apps/details?id=com.frontrow.vlog"
                )
            )

            dao.insertProduk(
                Produk(
                    namaProduk = "Canva Pro",
                    deskripsi = "Premium graphic design tool. Create beautiful designs, videos, and presentations in minutes.",
                    kategori = "android",
                    hargaSewa = 25000.0,
                    stok = 12,
                    linkAkses = "https://canva.com"
                )
            )
        }
    }
}
