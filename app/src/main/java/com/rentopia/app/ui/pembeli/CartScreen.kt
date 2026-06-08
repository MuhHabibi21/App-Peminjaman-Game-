package com.rentopia.app.ui.pembeli

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.rentopia.app.data.local.relations.CartItemWithProduk
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.GradientButton
import com.rentopia.app.ui.components.formatRupiah
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red400
import com.rentopia.app.ui.theme.Secondary
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.TextWhite
import com.rentopia.app.ui.viewmodel.BuyerViewModel

@Composable
fun CartScreen(
    viewModel: BuyerViewModel,
    userId: Long,
    onNavigateToKatalog: () -> Unit,
    onCheckoutSuccess: () -> Unit
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadCart(userId)
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    val totalItems = cartItems.sumOf { it.cartItem.qty }
    val totalAmount = cartItems.sumOf { (it.produk?.hargaSewa ?: 0.0) * it.cartItem.qty }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(text = "Keranjang Belanja", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = "Review pesanan Anda sebelum checkout", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(bottom = 16.dp))

            if (cartItems.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    GlassCard(modifier = Modifier.fillMaxWidth().padding(32.dp)) {
                        Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🛒", fontSize = 48.sp, modifier = Modifier.padding(bottom = 16.dp))
                            Text("Keranjang Masih Kosong", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text("Yuk jelajahi katalog dan temukan game favoritmu!", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp), textAlign = TextAlign.Center)
                            GradientButton(text = "Mulai Belanja", onClick = onNavigateToKatalog)
                        }
                    }
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(cartItems) { item ->
                        CartItemCard(
                            item = item,
                            onQtyChange = { qty -> viewModel.updateCartItemQty(item.cartItem.id, qty) },
                            onDelete = { viewModel.removeCartItem(item.cartItem.id) }
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Ringkasan Pesanan", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(bottom = 12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total Items", color = Color.Gray, fontSize = 14.sp)
                            Text("$totalItems items", color = Color.Gray, fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Total Pembayaran", color = Color.White, fontWeight = FontWeight.Medium)
                            Text(formatRupiah(totalAmount), color = Primary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        }
                        
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp).background(Slate900.copy(alpha = 0.5f), RoundedCornerShape(8.dp)).border(1.dp, Slate700, RoundedCornerShape(8.dp)).padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Info, contentDescription = null, tint = Secondary, modifier = Modifier.size(16.dp))
                            Text(" Masa peminjaman adalah 7 hari sejak disetujui admin.", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(start = 4.dp))
                        }
                        
                        GradientButton(
                            text = "Ajukan Peminjaman",
                            onClick = { viewModel.checkout(userId, onCheckoutSuccess) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !isLoading
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                            } else {
                                Text("Ajukan Peminjaman", color = Color.White, fontWeight = FontWeight.Bold)
                                Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = Color.White, modifier = Modifier.padding(start = 8.dp).size(18.dp))
                            }
                        }
                    }
                }
            }
        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartItemCard(
    item: CartItemWithProduk,
    onQtyChange: (Int) -> Unit,
    onDelete: () -> Unit
) {
    val produk = item.produk
    val subtotal = (produk?.hargaSewa ?: 0.0) * item.cartItem.qty

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)).background(Slate800), contentAlignment = Alignment.Center) {
                if (produk?.gambarUri != null) {
                    AsyncImage(model = produk.gambarUri, contentDescription = produk.namaProduk, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                } else {
                    Text("No Img", color = Color.Gray, fontSize = 10.sp)
                }
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(text = produk?.namaProduk ?: "Produk Tidak Tersedia", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(text = (produk?.kategori ?: "-").uppercase(), color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(bottom = 4.dp))
                Text(text = "${formatRupiah(produk?.hargaSewa ?: 0.0)} / item", color = Primary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            
            Column(horizontalAlignment = Alignment.End) {
                OutlinedTextField(
                    value = item.cartItem.qty.toString(),
                    onValueChange = { 
                        val newQty = it.toIntOrNull()
                        if (newQty != null && newQty > 0 && produk != null && newQty <= produk.stok) {
                            onQtyChange(newQty)
                        }
                    },
                    modifier = Modifier.width(60.dp).height(48.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        containerColor = Slate900,
                        unfocusedBorderColor = Slate700,
                        focusedBorderColor = Primary,
                        unfocusedTextColor = TextWhite,
                        focusedTextColor = TextWhite
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = formatRupiah(subtotal), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Filled.Delete, contentDescription = "Hapus", tint = Red400)
                }
            }
        }
    }
}
