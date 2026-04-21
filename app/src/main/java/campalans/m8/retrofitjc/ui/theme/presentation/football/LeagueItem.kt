package campalans.m8.retrofitjc.ui.theme.presentation.football

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import campalans.m8.retrofitjc.domain.model.football.LeagueData
import campalans.m8.retrofitjc.ui.theme.Typography

@Composable
fun LeagueItemView(leagueData: LeagueData) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.SportsSoccer,
            contentDescription = null,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Column {
            Text(
                text = leagueData.name,
                style = Typography.headlineMedium
            )
            Text(
                text = leagueData.slug,
                style = Typography.bodyMedium
            )
            Text(
                text = leagueData.abbr,
                style = Typography.bodyMedium
            )
            HorizontalDivider()
        }
    }
}