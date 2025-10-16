package com.example.examen_isra // Paquete del segundo archivo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen_isra.ui.theme.Examen_israTheme // Tema del segundo archivo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Se usa el tema del segundo archivo
            Examen_israTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Se llama a la pantalla principal del primer archivo
                    OnionMathScreen()
                }
            }
        }
    }
}

@Composable
fun OnionMathScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Onion Math",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentWidth(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(24.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                // Asegúrate de que R.drawable.user exista en tu proyecto
                painter = painterResource(id = R.drawable.user),
                contentDescription = "User Avatar",
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = "kyzamiz", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Grade 4", color = Color.Gray)
            }
            Spacer(modifier = Modifier.weight(1f))
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Grade Icon",
                tint = Color.Gray
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "Grade", color = Color.Gray, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(32.dp))


        Text(
            text = "Start",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFADF02D)
            )
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "Numbers", fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                        Text(text = "Hello cuddly numbers!", fontSize = 14.sp, color = Color.DarkGray)
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = { /* Acción al presionar */ },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Start", tint = Color.Black)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Start", color = Color.Black)
                        }
                    }
                    Image(
                        // Asegúrate de que R.drawable.rana exista en tu proyecto
                        painter = painterResource(id = R.drawable.rana),
                        contentDescription = "Frog Character",
                        modifier = Modifier
                            .size(130.dp)
                            .align(Alignment.Bottom)
                    )
                }
            }
        }



        Spacer(modifier = Modifier.height(32.dp))


        Text(
            text = "Courses",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))


        CourseItem(
            // Asegúrate de que R.drawable.pinguino exista en tu proyecto
            imageRes = R.drawable.pinguino,
            title = "Try for 7 Days",
            subtitle = "Start on Aug. 1st",
            newPrice = "¥9.9",
            oldPrice = "¥98"
        )
        Spacer(modifier = Modifier.height(16.dp))
        CourseItem(
            // Asegúrate de que R.drawable.jirafa exista en tu proyecto
            imageRes = R.drawable.jirafa,
            title = "Autumn Term",
            subtitle = "Start on Sep. 1st",
            newPrice = "¥398",
            oldPrice = "¥1288"
        )

    }
}


@Composable
fun CourseItem(
    imageRes: Int,
    title: String,
    subtitle: String,
    newPrice: String,
    oldPrice: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier
                .size(width = 80.dp, height = 60.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Spacer(modifier = Modifier.width(16.dp))


        Column {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = subtitle, color = Color.Gray, fontSize = 14.sp)
        }
        Spacer(modifier = Modifier.weight(1f))


        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = newPrice,
                color = Color(0xFFF44336),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Text(
                text = oldPrice,
                color = Color.Gray,
                fontSize = 14.sp,
                textDecoration = TextDecoration.LineThrough
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MathScreenPreview() {
    // Se usa el tema del segundo archivo para el Preview
    Examen_israTheme {
        OnionMathScreen()
    }
}