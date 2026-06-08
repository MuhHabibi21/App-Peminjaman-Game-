package com.rentopia.app.ui.admin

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.rentopia.app.RentopiaApp
import com.rentopia.app.data.local.entity.Produk
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.GradientButton
import com.rentopia.app.ui.components.KategoriBadge
import com.rentopia.app.ui.components.RentopiaTextField
import com.rentopia.app.ui.components.formatRupiah
import com.rentopia.app.ui.theme.Emerald400
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red400
import com.rentopia.app.ui.theme.Red500
import com.rentopia.app.ui.theme.Secondary
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.viewmodel.AdminViewModel

@Composable
fun AdminProdukScreen(
    onNavigateToForm: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repository = (context.applicationContext as RentopiaApp).repository
    val viewModel: AdminViewModel = viewModel(factory = AdminViewModel.Factory(repository))
    
    val produkList by viewModel.produkList.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    
    var produkToDelete by remember { mutableStateOf<Produk?>(null) }

    LaunchedEffect(Unit) {
        viewModel.loadProduks()
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Kelola Produk", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text(text = "Daftar semua game dan aplikasi", color = Color.Gray, fontSize = 12.sp)
                }
                GradientButton(
                    text = "+ Tambah",
                    onClick = { 
                        viewModel.clearForm()
                        onNavigateToForm() 
                    }
                )
            }

            RentopiaTextField(
                value = searchQuery,
                onValueChange = { viewModel.loadProduks(it) },
                label = "Cari produk...",
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                trailingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search", tint = Primary) }
            )

            if (produkList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Belum ada produk.", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(produkList) { produk ->
                        ProdukAdminCard(
                            produk = produk,
                            onEdit = {
                                viewModel.setEditProduk(produk)
                                onNavigateToForm()
                            },
                            onDelete = { produkToDelete = produk }
                        )
                    }
                }
            }
        }
        
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }

    produkToDelete?.let { produk ->
        AlertDialog(
            onDismissRequest = { produkToDelete = null },
            title = { Text("Hapus Produk") },
            text = { Text("Yakin ingin menghapus ${produk.namaProduk}?") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteProduk(produk)
                        produkToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Red500)
                ) {
                    Text("Hapus", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { produkToDelete = null }) {
                    Text("Batal", color = Color.White)
                }
            },
            containerColor = Slate800,
            titleContentColor = Color.White,
            textContentColor = Color.LightGray
        )
    }
}

@Composable
fun ProdukAdminCard(
    produk: Produk,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(64.dp).clip(RoundedCornerShape(8.dp)).background(Slate700),
                contentAlignment = Alignment.Center
            ) {
                if (produk.gambarUri != null) {
                    AsyncImage(
                        model = produk.gambarUri,
                        contentDescription = produk.namaProduk,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text("No Img", color = Color.Gray, fontSize = 10.sp)
                }
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(text = produk.namaProduk, color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(modifier = Modifier.height(4.dp))
                KategoriBadge(kategori = produk.kategori)
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = formatRupiah(produk.hargaSewa), color = Primary, fontWeight = FontWeight.Medium, fontSize = 12.sp)
                    Text(
                        text = "Stok: ${produk.stok}",
                        color = if (produk.stok > 0) Emerald400 else Red400,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
            
            Column(modifier = Modifier.padding(start = 8.dp)) {
                IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.Edit, contentDescription = "Edit", tint = Secondary, modifier = Modifier.size(20.dp))
                }
                IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Red400, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}
