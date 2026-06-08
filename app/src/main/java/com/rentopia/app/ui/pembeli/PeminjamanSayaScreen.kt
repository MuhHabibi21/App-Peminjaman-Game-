package com.rentopia.app.ui.pembeli

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.rentopia.app.data.local.relations.PeminjamanWithDetails
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.GradientButton
import com.rentopia.app.ui.components.StatusBadge
import com.rentopia.app.ui.components.formatDateTime
import com.rentopia.app.ui.components.formatRupiah
import com.rentopia.app.ui.theme.Emerald400
import com.rentopia.app.ui.theme.Emerald500
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red500
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.Yellow500
import com.rentopia.app.ui.viewmodel.BuyerViewModel

@Composable
fun PeminjamanSayaScreen(
    viewModel: BuyerViewModel,
    userId: Long,
    onNavigateToKatalog: () -> Unit
) {
    val peminjamanList by viewModel.peminjamanList.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadPeminjaman(userId)
    }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(text = "Peminjaman Saya", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = "Pantau status dan akses link produk yang Anda sewa", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(bottom = 16.dp))

            if (peminjamanList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    GlassCard(modifier = Modifier.fillMaxWidth().padding(32.dp)) {
                        Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("📦", fontSize = 48.sp, modifier = Modifier.padding(bottom = 16.dp))
                            Text("Belum Ada Peminjaman", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text("Anda belum memiliki riwayat peminjaman.", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp), textAlign = TextAlign.Center)
                            GradientButton(text = "Sewa Game Sekarang", onClick = onNavigateToKatalog)
                        }
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(peminjamanList) { peminjaman ->
                        PeminjamanBuyerCard(
                            peminjaman = peminjaman,
                            onDownloadClick = { url ->
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                                context.startActivity(intent)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PeminjamanBuyerCard(
    peminjaman: PeminjamanWithDetails,
    onDownloadClick: (String) -> Unit
) {
    val statusColor = when (peminjaman.peminjaman.status) {
        "Menunggu" -> Yellow500
        "Disetujui" -> Emerald500
        "Ditolak" -> Red500
        else -> Slate700
    }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Indicator Bar
            Box(modifier = Modifier.width(4.dp).height(100.dp).background(statusColor))
            
            Column(modifier = Modifier.fillMaxWidth()) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth().background(Slate800.copy(alpha = 0.5f)).padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "#TRX-${peminjaman.peminjaman.id.toString().padStart(5, '0')}", color = Color.Gray, fontSize = 12.sp, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
                            Spacer(modifier = Modifier.width(8.dp))
                            StatusBadge(status = peminjaman.peminjaman.status)
                        }
                        Text(text = "Diajukan: ${formatDateTime(peminjaman.peminjaman.tanggalPinjam ?: peminjaman.peminjaman.id)}", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(top = 4.dp))
                    }

                    if (peminjaman.peminjaman.status == "Disetujui" && peminjaman.peminjaman.tanggalKembali != null) {
                        Column(horizontalAlignment = Alignment.End, modifier = Modifier.background(Slate900.copy(alpha = 0.5f), RoundedCornerShape(8.dp)).border(1.dp, Slate700, RoundedCornerShape(8.dp)).padding(8.dp)) {
                            Text("Batas Waktu Akses", color = Color.Gray, fontSize = 10.sp)
                            Text(formatDateTime(peminjaman.peminjaman.tanggalKembali), color = Emerald400, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Items
                Column(modifier = Modifier.padding(16.dp)) {
                    peminjaman.detailsWithProduk.forEach { detail ->
                        val produk = detail.produk
                        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp).background(Slate900.copy(alpha = 0.3f), RoundedCornerShape(8.dp)).border(1.dp, Slate700.copy(alpha = 0.5f), RoundedCornerShape(8.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(Slate800), contentAlignment = Alignment.Center) {
                                if (produk?.gambarUri != null) {
                                    AsyncImage(model = produk.gambarUri, contentDescription = produk.namaProduk, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                                } else {
                                    Text("Img", color = Color.Gray, fontSize = 8.sp)
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = produk?.namaProduk ?: "Produk Tidak Tersedia", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(text = "Qty: ${detail.detail.qty} × ${formatRupiah(detail.detail.hargaSewa)}", color = Color.Gray, fontSize = 12.sp)
                            }

                            // QA Gate
                            val currentTime = System.currentTimeMillis()
                            when {
                                peminjaman.peminjaman.status == "Menunggu" -> {
                                    Text("Menunggu persetujuan...", color = Yellow500, fontSize = 10.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                                }
                                peminjaman.peminjaman.status == "Ditolak" -> {
                                    Text("Ditolak admin", color = Red500, fontSize = 10.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                                }
                                peminjaman.peminjaman.status == "Disetujui" && peminjaman.peminjaman.tanggalKembali != null && currentTime <= peminjaman.peminjaman.tanggalKembali -> {
                                    if (produk?.linkAkses != null) {
                                        Button(
                                            onClick = { onDownloadClick(produk.linkAkses) },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                                            modifier = Modifier.height(36.dp)
                                        ) {
                                            Box(modifier = Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Emerald500, Color(0xFF2DD4BF))), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 12.dp)) {
                                                    Icon(Icons.Filled.Download, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text("Download", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                                }
                                            }
                                        }
                                    }
                                }
                                else -> { // Expired or Selesai
                                    Button(
                                        onClick = { },
                                        enabled = false,
                                        colors = ButtonDefaults.buttonColors(disabledContainerColor = Slate800, disabledContentColor = Color.Gray),
                                        modifier = Modifier.height(36.dp).border(1.dp, Slate700, RoundedCornerShape(8.dp))
                                    ) {
                                        Icon(Icons.Filled.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Habis", fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
