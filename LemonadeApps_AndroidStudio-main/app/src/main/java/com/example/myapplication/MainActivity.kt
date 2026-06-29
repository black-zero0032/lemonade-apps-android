package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

@Composable
fun LemonWithImageAndText(
    imgResId: Int,
    imgDescResId: Int,
    textResId: Int,
    modifier: Modifier = Modifier,
    onClickHandler: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(id = imgResId),
            contentDescription = stringResource(id = imgDescResId),
            modifier = Modifier.wrapContentSize().clickable(onClick = onClickHandler)
        )
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = stringResource(textResId))
    }
}

@Composable
fun LemonApp() {
    var currentStep by remember { mutableIntStateOf(1) }
    var squeezeCount by remember { mutableIntStateOf(0) }

    Surface( modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background ) {
        when (currentStep) {
            1 -> {
                LemonWithImageAndText(
                    imgResId = R.drawable.lemon_tree,
                    imgDescResId = R.string.lemon_tree_desc,
                    textResId = R.string.lemon_tap_select_lemon,
                    onClickHandler = {
                        currentStep = 2
                        squeezeCount = (2..4).random()
                    }
                )
            }
            2 -> {
                LemonWithImageAndText(
                    imgResId = R.drawable.lemon_squeeze,
                    imgDescResId = R.string.lemon,
                    textResId = R.string.lemon_keep_tapping,
                    onClickHandler = {
                        if (squeezeCount-- == 0) {
                            currentStep = 3
                        }
                    }
                )
            }
            3 -> {
                LemonWithImageAndText(
                    imgResId = R.drawable.lemon_drink,
                    imgDescResId = R.string.glass_of_lemonade,
                    textResId = R.string.lemon_tap_to_drink,
                    onClickHandler = {
                        currentStep = 4
                    }
                )
            }
            4 -> {
                LemonWithImageAndText(
                    imgResId = R.drawable.lemon_restart,
                    imgDescResId = R.string.empty_glass,
                    textResId = R.string.lemon_tap_refill,
                    onClickHandler = {
                        currentStep = 1
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    LemonadeTheme {
        LemonApp()
    }
}