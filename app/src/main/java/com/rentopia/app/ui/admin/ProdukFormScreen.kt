package com.rentopia.app.ui.admin

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.rentopia.app.RentopiaApp
import com.rentopia.app.ui.components.GlassCard
import com.rentopia.app.ui.components.GradientButton
import com.rentopia.app.ui.components.RentopiaTextField
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.TextWhite
import com.rentopia.app.ui.viewmodel.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProdukFormScreen(
    onNavigateBack: () -> Unit
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repository = (context.applicationContext as RentopiaApp).repository
    val viewModel: AdminViewModel = viewModel(factory = AdminViewModel.Factory(repository))
    
    val isEditing by viewModel.isEditing.collectAsState()
    val namaProduk by viewModel.namaProduk.collectAsState()
    val deskripsi by viewModel.deskripsi.collectAsState()
    val kategori by viewModel.kategori.collectAsState()
    val hargaSewa by viewModel.hargaSewa.collectAsState()
    val stok by viewModel.stok.collectAsState()
    val linkAkses by viewModel.linkAkses.collectAsState()
    val gambarUri by viewModel.gambarUri.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var expandedKategori by remember { mutableStateOf(false) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { viewModel.updateGambarUri(it.toString()) }
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Slate900)) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
        ) {
            Text(
                text = if (isEditing) "Edit Produk" else "Tambah Produk Baru",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    RentopiaTextField(
                        value = namaProduk,
                        onValueChange = { viewModel.updateForm(nama = it) },
                        label = "Nama Produk *",
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    )

                    ExposedDropdownMenuBox(
                        expanded = expandedKategori,
                        onExpandedChange = { expandedKategori = !expandedKategori },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
                    ) {
                        OutlinedTextField(
                            value = if (kategori.isBlank()) "Pilih Kategori *" else kategori,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedKategori) },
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
                            expanded = expandedKategori,
                            onDismissRequest = { expandedKategori = false },
                            modifier = Modifier.background(Slate800)
                        ) {
                            DropdownMenuItem(
                                text = { Text("game", color = Color.White) },
                                onClick = { viewModel.updateForm(kat = "game"); expandedKategori = false }
                            )
                            DropdownMenuItem(
                                text = { Text("android", color = Color.White) },
                                onClick = { viewModel.updateForm(kat = "android"); expandedKategori = false }
                            )
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        RentopiaTextField(
                            value = hargaSewa,
                            onValueChange = { viewModel.updateForm(harga = it) },
                            label = "Harga Sewa (Rp) *",
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                        RentopiaTextField(
                            value = stok,
                            onValueChange = { viewModel.updateForm(stk = it) },
                            label = "Stok *",
                            modifier = Modifier.weight(1f),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                    }

                    RentopiaTextField(
                        value = linkAkses,
                        onValueChange = { viewModel.updateForm(link = it) },
                        label = "Link Akses *",
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri)
                    )

                    // Image Picker
                    Text("Gambar Cover", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Slate900.copy(alpha = 0.5f))
                            .border(1.dp, Slate700, RoundedCornerShape(8.dp))
                            .clickable { imagePickerLauncher.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        if (gambarUri != null) {
                            AsyncImage(
                                model = gambarUri,
                                contentDescription = "Preview",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Filled.Image, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(40.dp))
                                Text("Klik untuk upload gambar", color = Primary, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    RentopiaTextField(
                        value = deskripsi,
                        onValueChange = { viewModel.updateForm(desc = it) },
                        label = "Deskripsi Produk *",
                        modifier = Modifier.fillMaxWidth().height(120.dp),
                        singleLine = false,
                        maxLines = 5
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        Button(
                            onClick = onNavigateBack,
                            colors = ButtonDefaults.buttonColors(containerColor = Slate800),
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Text("Batal", color = Color.White)
                        }
                        GradientButton(
                            text = "Simpan",
                            onClick = { viewModel.saveProduk(onSuccess = onNavigateBack) },
                            enabled = !isLoading
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp))
                            } else {
                                Text("Simpan Produk", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
        SnackbarHost(hostState = snackbarHostState, modifier = Modifier.align(Alignment.BottomCenter))
    }
}
