package com.rentopia.app.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.rentopia.app.data.local.entity.CartItem
import com.rentopia.app.data.local.entity.Produk

data class CartItemWithProduk(
    @Embedded val cartItem: CartItem,
    @Relation(
        parentColumn = "product_id",
        entityColumn = "id"
    )
    val produk: Produk?
)
