package com.adearnbd.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.ads.MobileAds

private val BrandGreen = Color(0xFF126B50)
private val PaleGreen = Color(0xFFE8F5EF)

class MainActivity : ComponentActivity() {
    private lateinit var rewardedAds: RewardedAdManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        rewardedAds = RewardedAdManager(this)
        MobileAds.initialize(this) {
            runOnUiThread { rewardedAds.load() }
        }

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = BrandGreen,
                    secondary = Color(0xFF3B8D70),
                    background = Color(0xFFF7FAF8)
                )
            ) {
                AdEarnHome(
                    onWatchAd = {
                        rewardedAds.show(
                            onReward = { points ->
                                // DEMO ONLY: local UI state. Production must credit
                                // points on a trusted backend after verified reward.
                                demoPoints.value += points
                            },
                            onNotReady = {
                                rewardedAds.load()
                            }
                        )
                    }
                )
            }
        }
    }

    companion object {
        // Temporary demo state only. Never use local state as a real wallet.
        val demoPoints = mutableIntStateOf(0)
    }
}

@Composable
private fun AdEarnHome(onWatchAd: () -> Unit) {
    val points = MainActivity.demoPoints.intValue
    var showWithdrawInfo by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = true, onClick = {}, icon = { Text("⌂") }, label = { Text("হোম") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Text("◉") }, label = { Text("রিওয়ার্ড") })
                NavigationBarItem(selected = false, onClick = { showWithdrawInfo = true }, icon = { Text("৳") }, label = { Text("উত্তোলন") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Text("☻") }, label = { Text("প্রোফাইল") })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7FAF8))
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                Text("AdEarn BD", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = BrandGreen)
                Text("দেখুন • পয়েন্ট সংগ্রহ করুন", color = Color.DarkGray)
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = BrandGreen),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("আপনার Ad Points", color = Color.White.copy(alpha = .85f))
                    Text("$points পয়েন্ট", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("এই পয়েন্ট শুধু অ্যাপের ভেতরে ব্যবহারযোগ্য; নগদে তোলা বা অন্যকে পাঠানো যাবে না।",
                        color = Color.White.copy(alpha = .9f), fontSize = 12.sp)
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("ভিডিও বিজ্ঞাপন দেখুন", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("স্বেচ্ছায় বিজ্ঞাপন দেখলে অ্যাপের ভেতরে ১০টি Ad Point পাবেন। বিজ্ঞাপন স্কিপ করলে পয়েন্ট দেওয়া হবে না।",
                        color = Color.DarkGray)
                    Button(
                        onClick = onWatchAd,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("বিজ্ঞাপন দেখুন")
                    }
                    Text("টেস্ট বিজ্ঞাপন ব্যবহৃত হচ্ছে। বাস্তব বিজ্ঞাপন চালুর আগে AdMob সেটআপ প্রয়োজন।",
                        color = Color.Gray, fontSize = 11.sp)
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = PaleGreen),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sponsor Cash", color = BrandGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("৳ ০.০০", color = BrandGreen, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                    Text("এটি স্পনসর-অর্থায়িত আলাদা ব্যালেন্স। স্পনসরের অর্থ জমা ও অ্যাডমিন যাচাই ছাড়া এখানে টাকা যোগ হবে না।",
                        color = Color.DarkGray)
                    OutlinedButton(
                        onClick = { showWithdrawInfo = true },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("বিকাশ / নগদ উত্তোলনের নিয়ম")
                    }
                }
            }

            Text("নিরাপত্তা: বিজ্ঞাপন দেখা, ক্লিক করা বা ইনস্টল করার জন্য কাউকে বাধ্য করা হবে না।",
                color = Color.Gray, fontSize = 12.sp)
        }
    }

    if (showWithdrawInfo) {
        AlertDialog(
            onDismissRequest = { showWithdrawInfo = false },
            title = { Text("Sponsor Cash উত্তোলন") },
            text = {
                Text("এই প্রাথমিক ডেমোতে পেমেন্ট চালু নেই। পরবর্তী সংস্করণে স্পনসর ফান্ড, সার্ভার যাচাই, অ্যাডমিন অনুমোদন এবং বিকাশ/নগদ পেমেন্ট প্রক্রিয়া যুক্ত হবে। Ad Points নগদে উত্তোলনযোগ্য নয়।")
            },
            confirmButton = {
                TextButton(onClick = { showWithdrawInfo = false }) { Text("ঠিক আছে") }
            }
        )
    }
}
