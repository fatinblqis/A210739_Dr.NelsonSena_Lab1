package com.example.a210739_drnelsonsena_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EducationHomeScreen()
        }
    }
}

@Composable
fun EducationHomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F6FA))
    ) {

        HeaderSection()

        Spacer(modifier = Modifier.height(12.dp))

        SearchBar()

        CategoryChips()

        FeaturedCourses()

        OngoingSection()

        Spacer(modifier = Modifier.weight(1f))

        BottomNavigationBar()
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text("Hi Balqis 👋", color = Color.White, fontWeight = FontWeight.Bold)
            Text("Ready to learn today?", color = Color.Gray, fontSize = 12.sp)
        }

        Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
    }
}

@Composable
fun SearchBar() {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .background(Color.White, RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Search, contentDescription = null)

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            "Type name of course",
            color = Color.Gray,
            modifier = Modifier.weight(1f)
        )

        Icon(Icons.Default.Settings, contentDescription = null)
    }
}

@Composable
fun CategoryChips() {
    val categories = listOf("Design", "SMM", "Web Dev", "Programming")

    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        categories.forEach {
            Box(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .background(Color.LightGray, RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Text(it, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun FeaturedCourses() {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Featured Courses", fontWeight = FontWeight.Bold)
            Text("See All", color = Color(0xFF6C63FF))
        }

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            FeatureCard("Software Design", Color(0xFFFF8A65))
            FeatureCard("Web Development", Color(0xFF7986CB))
            FeatureCard("Programming", Color(0xFFBA68C8))
        }
    }
}

@Composable
fun FeatureCard(title: String, color: Color) {
    Card(
        modifier = Modifier
            .padding(end = 12.dp)
            .size(150.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Text("24 lessons", color = Color.White, fontSize = 12.sp)
        }
    }
}

@Composable
fun OngoingSection() {
    Column(modifier = Modifier.padding(16.dp)) {

        Text("Ongoing", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        OngoingCard("Customer Journey Maps", "8 lessons", 0.35f)
        OngoingCard("Time Management", "23 lessons", 0.15f)
    }
}

@Composable
fun OngoingCard(title: String, lessons: String, progress: Float) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            Text(title, fontWeight = FontWeight.Bold)
            Text(lessons, fontSize = 12.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress }
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text("${(progress * 100).toInt()}% complete", fontSize = 10.sp)
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Main") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Favorite, null) },
            label = { Text("Class") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.DateRange, null) },
            label = { Text("Calendar") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Settings, null) },
            label = { Text("Settings") }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomeScreen() {
    EducationHomeScreen()
}