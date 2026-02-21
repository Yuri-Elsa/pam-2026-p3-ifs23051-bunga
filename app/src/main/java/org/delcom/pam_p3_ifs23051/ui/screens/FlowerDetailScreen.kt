package org.delcom.pam_p3_ifs23051.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23051.data.DummyData
import org.delcom.pam_p3_ifs23051.data.FlowerData
import org.delcom.pam_p3_ifs23051.helper.RouteHelper
import org.delcom.pam_p3_ifs23051.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23051.ui.components.LoadingUI
import org.delcom.pam_p3_ifs23051.ui.components.TopAppBarComponent
import org.delcom.pam_p3_ifs23051.ui.theme.DelcomTheme

@Composable
fun FlowersDetailScreen(navController: NavHostController, flowerName: String) {
    var flower by remember { mutableStateOf<FlowerData?>(null) }

    LaunchedEffect(Unit) {
        flower = DummyData.getFlowersData().find { it.nama == flowerName }
        if (flower == null) RouteHelper.back(navController)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (flower != null) {
            TopAppBarComponent(navController = navController, title = flowerName, showBackButton = true)
            Box(modifier = Modifier.weight(1f)) {
                FlowersDetailUI(flower = flower!!)
            }
            BottomNavComponent(navController = navController)
        } else {
            LoadingUI()
        }
    }
}

@Composable
fun FlowersDetailUI(flower: FlowerData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Gambar & nama
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Image(
                    painter = painterResource(id = flower.gambar),
                    contentDescription = flower.nama,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = flower.nama,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Deskripsi
        DetailCard(
            icon = Icons.Filled.Eco,
            title = "Deskripsi",
            content = flower.deskripsi
        )

        // Bahasa Bunga (feature utama)
        DetailCard(
            icon = Icons.Filled.Favorite,
            title = "🌸 Bahasa Bunga",
            content = flower.bahasaBunga,
            highlight = true
        )

        // Asal Negara
        DetailCard(
            icon = Icons.Filled.Place,
            title = "Asal Negara",
            content = flower.asalNegara
        )

        // Musim Mekar
        DetailCard(
            icon = Icons.Filled.WbSunny,
            title = "Musim Mekar",
            content = flower.musimMekar
        )
    }
}

@Composable
fun DetailCard(
    icon: ImageVector,
    title: String,
    content: String,
    highlight: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (highlight)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (highlight) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (highlight) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurface
                )
            }
            HorizontalDivider(modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 8.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = if (highlight) MaterialTheme.colorScheme.onPrimaryContainer
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFlowersDetailUI() {
    DelcomTheme {
        FlowersDetailUI(flower = DummyData.getFlowersData()[0])
    }
}