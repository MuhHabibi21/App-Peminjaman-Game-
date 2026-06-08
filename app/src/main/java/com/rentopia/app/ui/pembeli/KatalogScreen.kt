package com.rentopia.app.ui.pembeli

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.GradientButton
import com.rentopia.app.ui.components.KategoriBadge
import com.rentopia.app.ui.components.RentopiaTextField
import com.rentopia.app.ui.components.formatRupiah
import com.rentopia.app.ui.theme.Emerald400
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red400
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.viewmodel.BuyerViewModel

@Composable
fun KatalogScreen(
    viewModel: BuyerViewModel,
    userId: Long
) {
    val produkList by viewModel.produkList.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.loadKatalog()
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(text = "Katalog Rentopia", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Primary)
            Text(text = "Temukan dan sewa game & aplikasi android terbaik", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp))

            RentopiaTextField(
                value = searchQuery,
                onValueChange = { viewModel.loadKatalog(it) },
                label = "Cari nama produk atau kategori...",
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                trailingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search", tint = Primary) }
            )

            if (produkList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🔍", fontSize = 48.sp, modifier = Modifier.padding(bottom = 8.dp))
                        Text("Produk Tidak Ditemukan", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                        Text("Maaf, tidak ada produk yang cocok.", color = Color.Gray, fontSize = 14.sp)
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(produkList) { produk ->
                        ProdukCard(
                            produk = produk,
                            onAddToCart = { viewModel.addToCart(userId, produk.id, 1) }
                        )
                    }
                }
            }
        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
fun ProdukCard(
    produk: Produk,
    onAddToCart: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth().height(280.dp)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxWidth().height(120.dp).background(Slate700)) {
                if (produk.gambarUri != null) {
                    AsyncImage(
                        model = produk.gambarUri,
                        contentDescription = produk.namaProduk,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No Image", color = Color.Gray, fontSize = 12.sp)
                    }
                }
                KategoriBadge(kategori = produk.kategori, modifier = Modifier.padding(8.dp).align(Alignment.TopStart))
            }
            
            Column(modifier = Modifier.padding(12.dp).fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = produk.namaProduk, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(text = produk.deskripsi, color = Color.Gray, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(top = 4.dp))
                }
                
                Column {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(text = formatRupiah(produk.hargaSewa), color = Primary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = "Stok: ${produk.stok}", color = if (produk.stok > 0) Emerald400 else Red400, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    GradientButton(
                        text = if (produk.stok > 0) "Sewa Sekarang" else "Stok Habis",
                        onClick = onAddToCart,
                        modifier = Modifier.fillMaxWidth(),
                        enabled = produk.stok > 0
                    ) {
                        if (produk.stok > 0) {
                            Icon(Icons.Filled.ShoppingCart, contentDescription = null, tint = Color.White, modifier = Modifier.padding(end = 8.dp))
                            Text("Sewa Sekarang", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        } else {
                            Text("Stok Habis", color = Color.LightGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
