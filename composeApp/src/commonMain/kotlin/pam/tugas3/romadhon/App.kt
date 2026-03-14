package pam.tugas3.romadhon

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import tugas3_pam_123140031.composeapp.generated.resources.Res
import tugas3_pam_123140031.composeapp.generated.resources.foto_romadhon

@Composable
fun ProfileCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(modifier = Modifier.padding(24.dp)) {
            content()
        }
    }
}

@Composable
fun ProfileHeader(name: String, bio: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(Res.drawable.foto_romadhon),
            contentDescription = "Foto Profil",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0B2447)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = bio,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun InfoItem(emoji: String, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(text = emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            color = Color(0xFF0B2447)
        )
    }
}

@Composable
fun App() {
    MaterialTheme {
        var isContactVisible by remember { mutableStateOf(false) }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF4EAD5)),
            contentAlignment = Alignment.Center
        ) {
            ProfileCard {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ProfileHeader(
                        name = "Muhammad Romadhon Santoso",
                        bio = "Saya merupakan mahasiswa Teknik Informatika ITERA dan aktif dalam berorganisasi di HMIF ITERA"
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    AnimatedVisibility(visible = isContactVisible) {
                        Column {
                            InfoItem(emoji = "📧", text = "muhammad.123140031@student.itera.ac.id")
                            InfoItem(emoji = "📱", text = "+62 813 6880 3848")
                            InfoItem(emoji = "📍", text = "Bandar Lampung, Indonesia")
                            InfoItem(emoji = "🌐", text = "bit.ly/PortofolioRomadhon")
                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }

                    Button(
                        onClick = { isContactVisible = !isContactVisible },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF0B2447),
                            contentColor = Color.White
                        )
                    ) {
                        Text(if (isContactVisible) "Sembunyikan Kontak" else "Connect with Me")
                    }
                }
            }
        }
    }
}