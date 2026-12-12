package com.smartgeek.jettips

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.smartgeek.jettips.components.InPutField
import com.smartgeek.jettips.components.roundIconButton
import com.smartgeek.jettips.ui.theme.JetTipsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetTipsTheme {
                Surface(
                    modifier = Modifier
                        .statusBarsPadding()
                ) {
                    MyApp()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopHeader()
        CenterBody()
    }
}

@Composable
fun TopHeader(totalPerPerson: Double = 0.0) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp, start = 20.dp, end = 20.dp)
            .height(150.dp)
            .clip(shape = RoundedCornerShape(10))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(color = 0xFF64BFD1)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        )
        {
            Text(
                text = "Total Per Person",
                color = Color.Black,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.W500
            )

            val total = "%.2f".format(totalPerPerson)
            Text(
                text = "$$total",
                color = Color.Black,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp)
            )
        }
    }

}

@Composable
fun CenterBody() {
    BillForm {billAmt ->
        Log.d("Total Amt", "Entered Amt is $billAmt")
    }
}

@Composable
fun BillForm(modifier: Modifier = Modifier,
             onValChange: (String) -> Unit = {}
){
    val totalBillAmtState = remember {
        mutableStateOf("")
    }

    val validState = remember(totalBillAmtState.value) {
        totalBillAmtState.value.trim().isNotEmpty()
    }

    val keyboardController = LocalSoftwareKeyboardController.current

    val splitCount = remember { mutableIntStateOf(1) }

    val tipShare = remember { mutableDoubleStateOf(0.0) }

    Surface (
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp, start = 20.dp, end = 20.dp),
        shape = RoundedCornerShape(10),
        border = BorderStroke(width = 2.dp, color = Color.LightGray)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            InPutField(
                modifier = Modifier
                    .background(Color.White),
                valueState = totalBillAmtState,
                labelID = "Enter Bill Amt",
                enabled = true,
                isSingleLine = true,
                onAction = KeyboardActions {
                    if (!validState) return@KeyboardActions
                    onValChange(totalBillAmtState.value.trim())

                    keyboardController?.hide()
                }
            )

//            if (validState) {
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                        .background(Color.White)
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(text = "Split Between",
                        modifier = Modifier.align(alignment = Alignment.CenterVertically),
                        color = Color.Black)

                    Spacer(modifier = Modifier.width(120.dp))

                    Row(modifier = Modifier.padding(horizontal = 3.dp),
                        horizontalArrangement = Arrangement.Center) {

                        roundIconButton(
                            imgVector = Icons.Default.Remove,
                            onClick = {
                                if (splitCount.intValue > 1){
                                    splitCount.intValue--
                                }
                            }
                        )

                        Text(text = "${splitCount.intValue}",
                            modifier = Modifier
                                .align(alignment = Alignment.CenterVertically)
                                .padding(start = 5.dp, end = 5.dp),
                            color = Color.Black)

                        roundIconButton(
                            imgVector = Icons.Default.Add,
                            onClick = { splitCount.intValue++ }
                        )
                    }
                }

            Row (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
                    .background(Color.White)
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Tip", modifier = Modifier.align(alignment = Alignment.CenterVertically)
                    .weight(1f),
                    color = Color.Black)

//                Spacer(modifier = Modifier.width(120.dp))

                Text(text = "$${tipShare.doubleValue}", modifier = Modifier.align(alignment = Alignment.CenterVertically)
                    .weight(1f),
                    textAlign = TextAlign.Center,
                    color = Color.Black )
            }

//            }
//            else {
//                Box {
//
//                }
//            }
        }
    }
}

