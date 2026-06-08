package com.rentopia.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rentopia.app.ui.theme.Emerald400
import com.rentopia.app.ui.theme.Emerald500
import com.rentopia.app.ui.theme.GlassBg
import com.rentopia.app.ui.theme.GlassBorder
import com.rentopia.app.ui.theme.Primary
import com.rentopia.app.ui.theme.PrimaryHover
import com.rentopia.app.ui.theme.Red400
import com.rentopia.app.ui.theme.Red500
import com.rentopia.app.ui.theme.Secondary
import com.rentopia.app.ui.theme.Slate700
import com.rentopia.app.ui.theme.Slate800
import com.rentopia.app.ui.theme.Slate900
import com.rentopia.app.ui.theme.TextWhite
import com.rentopia.app.ui.theme.Yellow400
import com.rentopia.app.ui.theme.Yellow500
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        color = GlassBg,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, GlassBorder)
    ) {
        content()
    }
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit = {
        Text(text, fontWeight = FontWeight.Bold, color = TextWhite)
    }
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .background(
                    if (enabled) Brush.horizontalGradient(listOf(Primary, Secondary))
                    else Brush.horizontalGradient(listOf(Slate700, Slate800))
                )
                .then(modifier)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                content()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentopiaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    maxLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        singleLine = singleLine,
        maxLines = maxLines,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            containerColor = Slate900.copy(alpha = 0.5f),
            unfocusedBorderColor = Slate700,
            focusedBorderColor = Primary,
            focusedLabelColor = Primary,
            cursorColor = Primary,
            unfocusedTextColor = TextWhite,
            focusedTextColor = TextWhite
        ),
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val (bgColor, textColor, icon) = when (status) {
        "Menunggu" -> Triple(Yellow500.copy(alpha = 0.2f), Yellow400, "⏳")
        "Disetujui" -> Triple(Emerald500.copy(alpha = 0.2f), Emerald400, "✅")
        "Ditolak" -> Triple(Red500.copy(alpha = 0.2f), Red400, "❌")
        "Selesai" -> Triple(Slate700.copy(alpha = 0.3f), Color.LightGray, "🔒")
        else -> Triple(Color.Transparent, TextWhite, "")
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, textColor.copy(alpha = 0.3f)),
        modifier = modifier
    ) {
        Text(
            text = "$icon ${status.uppercase()}",
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun KategoriBadge(kategori: String, modifier: Modifier = Modifier) {
    val (bgColor, textColor) = if (kategori.lowercase() == "game") {
        Pair(Primary.copy(alpha = 0.2f), PrimaryHover)
    } else {
        Pair(Emerald500.copy(alpha = 0.2f), Emerald400)
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, textColor.copy(alpha = 0.3f)),
        modifier = modifier
    ) {
        Text(
            text = kategori.uppercase(),
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

fun formatRupiah(amount: Double): String {
    val localeID = Locale("in", "ID")
    val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
    formatRupiah.maximumFractionDigits = 0
    return formatRupiah.format(amount).replace("Rp", "Rp ")
}

fun formatDate(epochMillis: Long?): String {
    if (epochMillis == null) return "-"
    val date = Date(epochMillis)
    val format = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
    return format.format(date)
}

fun formatDateTime(epochMillis: Long?): String {
    if (epochMillis == null) return "-"
    val date = Date(epochMillis)
    val format = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
    return format.format(date)
}
