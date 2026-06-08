package com.rentopia.app.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rentopia.app.RentopiaApp
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.theme.Emerald400
import com.rentopia.app.ui.theme.Emerald500
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Secondary
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.Yellow400
import com.rentopia.app.ui.theme.Yellow500
import com.rentopia.app.ui.viewmodel.AdminViewModel

@Composable
fun AdminDashboardScreen(
    onNavigateToProdukForm: () -> Unit,
    onNavigateToPeminjaman: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repository = (context.applicationContext as RentopiaApp).repository
    val viewModel: AdminViewModel = viewModel(factory = AdminViewModel.Factory(repository))
    
    val stats by viewModel.dashboardStats.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadDashboardStats()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Slate900)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Admin Command Center",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = "Selamat datang kembali, Admin",
            color = Color.Gray,
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Total Produk",
                        value = stats?.totalProduk?.toString() ?: "0",
                        subtitle = "Game & Android Apps",
                        glowColor = Primary,
                        subtitleColor = Primary
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Menunggu",
                        value = stats?.peminjamanMenunggu?.toString() ?: "0",
                        subtitle = "Perlu Persetujuan",
                        glowColor = Yellow500,
                        subtitleColor = Yellow400
                    )
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Total Pembeli",
                        value = stats?.totalPembeli?.toString() ?: "0",
                        subtitle = "User Terdaftar",
                        glowColor = Secondary,
                        subtitleColor = Secondary
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Aktif",
                        value = stats?.peminjamanAktif?.toString() ?: "0",
                        subtitle = "Sedang Berjalan",
                        glowColor = Emerald500,
                        subtitleColor = Emerald400
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Akses Cepat",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                QuickAccessItem(
                    title = "Tambah Produk Baru",
                    icon = { Icon(Icons.Filled.Add, contentDescription = null, tint = Primary) },
                    onClick = onNavigateToProdukForm
                )
                Spacer(modifier = Modifier.height(12.dp))
                QuickAccessItem(
                    title = "Kelola Peminjaman",
                    icon = { Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = Secondary) },
                    onClick = onNavigateToPeminjaman
                )
            }
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    subtitle: String,
    glowColor: Color,
    subtitleColor: Color
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp, y = (-20).dp)
                    .blur(40.dp)
                    .background(glowColor.copy(alpha = 0.3f), CircleShape)
            )
            
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = title, color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = value, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = subtitle, color = subtitleColor, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun QuickAccessItem(
    title: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Slate800)
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, color = Color.White, fontWeight = FontWeight.Medium)
        icon()
    }
}
