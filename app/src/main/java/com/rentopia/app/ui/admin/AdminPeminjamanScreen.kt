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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rentopia.app.RentopiaApp
import com.rentopia.app.data.local.relations.PeminjamanWithDetails
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.StatusBadge
import com.rentopia.app.ui.components.formatDateTime
import com.rentopia.app.ui.theme.Emerald500
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Red500
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.TextWhite
import com.rentopia.app.ui.viewmodel.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPeminjamanScreen() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repository = (context.applicationContext as RentopiaApp).repository
    val viewModel: AdminViewModel = viewModel(factory = AdminViewModel.Factory(repository))
    
    val peminjamanList by viewModel.peminjamanList.collectAsState()
    val statusFilter by viewModel.statusFilter.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    
    var expandedFilter by remember { mutableStateOf(false) }
    var peminjamanToApprove by remember { mutableStateOf<Long?>(null) }
    var peminjamanToReject by remember { mutableStateOf<Long?>(null) }

    LaunchedEffect(Unit) {
        viewModel.loadPeminjamans()
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text(text = "Kelola Peminjaman", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = "Persetujuan dan status peminjaman user", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(bottom = 16.dp))

            ExposedDropdownMenuBox(
                expanded = expandedFilter,
                onExpandedChange = { expandedFilter = !expandedFilter },
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            ) {
                OutlinedTextField(
                    value = statusFilter ?: "Semua Status",
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedFilter) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        containerColor = Slate900.copy(alpha = 0.5f),
                        unfocusedBorderColor = Slate700,
                        focusedBorderColor = Primary,
                        unfocusedTextColor = TextWhite,
                        focusedTextColor = TextWhite
                    ),
                    shape = RoundedCornerShape(8.dp)
                )
                ExposedDropdownMenu(
                    expanded = expandedFilter,
                    onDismissRequest = { expandedFilter = false },
                    modifier = Modifier.background(Slate800)
                ) {
                    val statuses = listOf(null, "Menunggu", "Disetujui", "Ditolak", "Selesai")
                    statuses.forEach { status ->
                        DropdownMenuItem(
                            text = { Text(status ?: "Semua Status", color = Color.White) },
                            onClick = { 
                                viewModel.loadPeminjamans(status)
                                expandedFilter = false 
                            }
                        )
                    }
                }
            }

            if (peminjamanList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Belum ada data peminjaman.", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(peminjamanList) { pemin ->
                        PeminjamanAdminCard(
                            peminjaman = pemin,
                            onApprove = { peminjamanToApprove = pemin.peminjaman.id },
                            onReject = { peminjamanToReject = pemin.peminjaman.id }
                        )
                    }
                }
            }
        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }

    // Dialogs
    peminjamanToApprove?.let { id ->
        AlertDialog(
            onDismissRequest = { peminjamanToApprove = null },
            title = { Text("Setujui Peminjaman") },
            text = { Text("Yakin ingin menyetujui peminjaman ini? Stok akan berkurang dan akses diberikan 7 hari.") },
            confirmButton = {
                Button(
                    onClick = { viewModel.approvePeminjaman(id); peminjamanToApprove = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Emerald500)
                ) { Text("Setujui", color = Color.White) }
            },
            dismissButton = {
                TextButton(onClick = { peminjamanToApprove = null }) { Text("Batal", color = Color.White) }
            },
            containerColor = Slate800, titleContentColor = Color.White, textContentColor = Color.LightGray
        )
    }

    peminjamanToReject?.let { id ->
        AlertDialog(
            onDismissRequest = { peminjamanToReject = null },
            title = { Text("Tolak Peminjaman") },
            text = { Text("Yakin ingin menolak peminjaman ini?") },
            confirmButton = {
                Button(
                    onClick = { viewModel.rejectPeminjaman(id); peminjamanToReject = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Red500)
                ) { Text("Tolak", color = Color.White) }
            },
            dismissButton = {
                TextButton(onClick = { peminjamanToReject = null }) { Text("Batal", color = Color.White) }
            },
            containerColor = Slate800, titleContentColor = Color.White, textContentColor = Color.LightGray
        )
    }
}

@Composable
fun PeminjamanAdminCard(
    peminjaman: PeminjamanWithDetails,
    onApprove: () -> Unit,
    onReject: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = peminjaman.user.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                StatusBadge(status = peminjaman.peminjaman.status)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Diajukan: ${formatDateTime(peminjaman.peminjaman.tanggalPinjam ?: 0L)}", color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Detail Produk:", color = Color.LightGray, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            peminjaman.detailsWithProduk.forEach { detail ->
                Text(
                    text = "• ${detail.produk?.namaProduk ?: "Produk Dihapus"} (x${detail.detail.qty})",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            if (peminjaman.peminjaman.status == "Menunggu") {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = onReject,
                        colors = ButtonDefaults.buttonColors(containerColor = Red500.copy(alpha = 0.2f), contentColor = Red500),
                        modifier = Modifier.padding(end = 8.dp)
                    ) { Text("Tolak") }
                    Button(
                        onClick = onApprove,
                        colors = ButtonDefaults.buttonColors(containerColor = Emerald500.copy(alpha = 0.2f), contentColor = Emerald500)
                    ) { Text("Setujui") }
                }
            } else {
                Text(text = "Terkunci", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.align(Alignment.End))
            }
        }
    }
}
