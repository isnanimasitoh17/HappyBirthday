package pnm.tigad.happyberthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pnm.tigad.happyberthday.ui.theme.HappyBerthdayTheme // Pastikan nama tema ini sesuai dengan proyek Anda

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HappyBerthdayTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Panggil fungsi utama yang menampilkan gambar dan teks
                    GreetingImage(
                        message = stringResource(R.string.happy_birthday_text),
                        from = stringResource(R.string.signature_text)
                    )
                }
            }
        }
    }
}

// Composable untuk menampilkan teks ucapan
@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    // Column digunakan untuk menumpuk teks secara vertikal
    Column(
        verticalArrangement = Arrangement.Center, // Teks berada di tengah secara vertikal
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = message,
            fontSize = 90.sp, // Ukuran font besar untuk ucapan utama
            lineHeight = 116.sp,
            textAlign = TextAlign.Center,
            color = Color.White // Warna teks
        )
        Text(
            text = from,
            fontSize = 36.sp, // Ukuran font lebih kecil untuk pengirim
            modifier = Modifier
                .padding(top = 16.dp)
                .align(alignment = Alignment.CenterHorizontally), // Rata tengah secara horizontal
            color = Color.White // Warna teks
        )
    }
}

// Composable untuk menampilkan gambar latar belakang dan teks di atasnya
@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    // Pastikan Anda memiliki gambar bernama 'androidparty.png' di folder 'res/drawable'
    val image = painterResource(id = R.drawable.androidparty)

    // Box digunakan untuk menumpuk elemen di atas satu sama lain (gambar di belakang, teks di depan)
    Box(modifier = modifier) {
        Image(
            painter = image,
            contentDescription = null, // Deskripsi untuk aksesibilitas, bisa diisi jika perlu
            contentScale = ContentScale.Crop, // Agar gambar memenuhi seluruh layar tanpa distorsi
            alpha = 0.5F, // Membuat gambar sedikit transparan
            modifier = Modifier.fillMaxSize()
        )
        // Panggil GreetingText untuk ditampilkan di atas gambar
        GreetingText(
            message = message,
            from = from,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

// Fungsi Preview untuk melihat tampilan di Android Studio tanpa menjalankan di perangkat/emulator
@Preview(showBackground = true, name = "My Preview")
@Composable
fun BirthdayCardPreview() {
    HappyBerthdayTheme {
        GreetingImage(
            message = "Happy Birthday Sam!",
            from = "From Emma"
        )
    }
}
