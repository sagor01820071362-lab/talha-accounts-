
package com.talha.accounting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Dashboard()
            }
        }
    }
}

@Composable
fun Dashboard() {
    val green = Color(0xFF176B45)

    Scaffold(
        topBar = {
            Surface(color = green) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "তালহা রাইস এজেন্সি",
                        color = Color.White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Accounting Management System",
                        color = Color.White
                    )
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Text(
                "হিসাবের ড্যাশবোর্ড",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryCard("মোট পাওনা", "৳ ০", Modifier.weight(1f))
                SummaryCard("মোট দেনা", "৳ ০", Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryCard("মোট বিক্রয়", "৳ ০", Modifier.weight(1f))
                SummaryCard("মোট ক্রয়", "৳ ০", Modifier.weight(1f))
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "দ্রুত কাজ",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            listOf(
                "➕ নতুন ভাউচার",
                "👥 ব্যক্তি ও প্রতিষ্ঠানের হিসাব",
                "💰 বাকি আদায়",
                "💳 বাকি পরিশোধ",
                "🌾 পণ্য ব্যবস্থাপনা",
                "🚚 গাড়ি ভাড়া হিসাব",
                "📊 সকল হিসাবের রিপোর্ট",
                "🖨️ ভাউচার প্রিন্ট",
                "⚙️ সেটিংস ও ব্যাকআপ"
            ).forEach { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    onClick = {}
                ) {
                    Text(
                        item,
                        modifier = Modifier.padding(18.dp),
                        fontSize = 16.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "Talha Accounting v1.0",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color.Gray
            )
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    amount: String,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.height(110.dp)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                amount,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF176B45)
            )
        }
    }
}
