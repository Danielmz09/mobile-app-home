package com.fic.mobile_app_base_compose.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import com.fic.mobile_app_base_compose.R

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_main))
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = stringResource(id = R.string.home_title),
                modifier = Modifier.size(dimensionResource(id = R.dimen.icon_size))
            )

            Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.spacing_small)))

            Text(
                text = stringResource(id = R.string.home_title)
            )
        }

        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacing_medium)))

        Text(
            text = stringResource(id = R.string.home_subtitle)
        )

    }

}
