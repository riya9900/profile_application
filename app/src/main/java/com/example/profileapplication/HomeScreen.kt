package com.example.profileapplication


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileapplication.ui.theme.Blue
import com.example.profileapplication.ui.theme.darkGray
import com.example.profileapplication.ui.theme.lightGray
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import com.example.profileapplication.ui.theme.lightGray3

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
            .verticalScroll(state = rememberScrollState())
            .padding(top = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ProfileHeader()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionTitle(title = "Bio")

            ContentCard {
                Text(
                    text = "Hi, I am Riya, I am a professional app developer, I have developed multiple industry level apps.",
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    color = darkGray
                )
            }

            SectionTitle(title = "Education")

            ContentCard {
                Column {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "BTECH IN CSE",
                            color = Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "LOVELY PROFESSIONAL UNIVERSITY",
                            color = darkGray,
                            fontSize = 14.sp
                        )

                        Text(
                            text = "2025-2028",
                            color = Gray,
                            fontSize = 14.sp
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = lightGray3
                    )

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Android App Certification",
                            color = Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Humble Coders",
                            color = darkGray,
                            fontSize = 14.sp
                        )

                        Text(
                            text = "2026",
                            color = Gray,
                            fontSize = 14.sp
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = lightGray3
                    )

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Kotlin Masterclass",
                            color = Black,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Humble Coders",
                            color = darkGray,
                            fontSize = 14.sp
                        )

                        Text(
                            text = "2027",
                            color = Gray,
                            fontSize = 14.sp
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = lightGray3
                    )
                }
            }

            SectionTitle(title = "Achievements")

            ContentCard {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "->",
                            fontSize = 16.sp,
                            color = Black,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "Completed 200+ Leetcode problems",
                            fontSize = 16.sp,
                            color = Black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "->",
                            fontSize = 16.sp,
                            color = Black,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "Completed 200+ Leetcode problems",
                            fontSize = 16.sp,
                            color = Black
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "->",
                            fontSize = 16.sp,
                            color = Black,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "Completed 200+ Leetcode problems",
                            fontSize = 16.sp,
                            color = Black
                        )
                    }
                }
            }
        }
    }
}