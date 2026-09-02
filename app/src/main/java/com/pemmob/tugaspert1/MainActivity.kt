package com.pemmob.tugaspert1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pemmob.tugaspert1.ui.theme.TugasPert1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TugasPert1Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    LayoutTentang(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LayoutTentang(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF120D17))
            .padding(
                start = 8.dp,
                end = 0.dp,
                top = 8.dp
            )
    ) {

        Image(
            painter = painterResource(
                id = R.drawable.gedung_ft
            ),
            contentDescription = "Gedung Fakultas Teknik",
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .clip(
                    RoundedCornerShape(2.dp)
                ),
            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Selamat datang di Prodi Informatika,\n" +
                    "Fakultas Teknik,\n" +
                    "Universitas Jenderal Soedirman",

            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,

            modifier = Modifier
                .fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = "Program Studi Informatika di Universitas Jenderal Soedirman " +
                    "(Unsoed) berdiri pada tahun 2008, berawal dari kebutuhan " +
                    "yang semakin mendesak akan tenaga ahli di bidang teknologi " +
                    "informasi dan komunikasi. Saat itu, perkembangan teknologi " +
                    "yang pesat di Indonesia dan dunia memerlukan adanya program " +
                    "pendidikan tinggi yang mampu mencetak lulusan dengan " +
                    "kompetensi tinggi di bidang informatika.",

            color = Color.White,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            textAlign = TextAlign.Justify,

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(6.dp)
        )

// PARAGRAF 2
        Text(
            text = "Pada tahun tersebut, Fakultas Sains dan Teknik (FST) Unsoed " +
                    "mengambil inisiatif untuk mendirikan Program Studi Informatika. " +
                    "Pembentukan program studi ini bertujuan untuk memenuhi tuntutan " +
                    "masyarakat dan industri yang membutuhkan tenaga profesional " +
                    "dalam bidang teknologi informasi. Kurikulum yang disusun " +
                    "dirancang untuk memberikan pendidikan berkualitas, " +
                    "menggabungkan aspek praktis dan teoritis dari informatika, " +
                    "seperti pemrograman, sistem informasi, jaringan komputer, " +
                    "dan kecerdasan buatan.",

            color = Color.White,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            textAlign = TextAlign.Justify,

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {

            Button(
                onClick = {
                },

                modifier = Modifier
                    .width(70.dp)
                    .height(42.dp),

                shape = RoundedCornerShape(25.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF5F2F7),
                    contentColor = Color(0xFF4A3A50)
                )
            ) {

                Text(
                    text = "NEX",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TugasPert1Theme {
        LayoutTentang()
    }
}