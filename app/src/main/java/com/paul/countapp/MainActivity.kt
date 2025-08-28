package com.paul.countapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.AlertDialogDefaults.titleContentColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.paul.countapp.ui.theme.CountAppTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CountAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize().statusBarsPadding(),
                    topBar = {
                        CenterAlignedTopAppBar(
                            colors = topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor=Color(0xffffffff)

                            ),
                            title = {
                                Text(text="Count Me", fontSize = 22.sp)
                            }
                        )

                    }
                    ) { innerPadding ->
                    CountApp()
                }
            }
        }
    }
}

@Composable
fun CountApp(){
    TextCountAndButton(modifier = Modifier.fillMaxSize().wrapContentSize())

}

@Composable
fun TextCountAndButton(modifier: Modifier=Modifier){

    var count by rememberSaveable { mutableStateOf(0) }

    Column(modifier=modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text=if(count==0) "" else if(count==100) "Happy 100" else count.toString(),
            fontSize = if(count==100) 80.sp else 160.sp
        )

        Button(colors = ButtonDefaults.buttonColors(containerColor= Color(0xffe03131), contentColor = Color(0xffffffff)),shape = MaterialTheme.shapes.small,onClick = {count++}) {
            Text("Click me", fontSize = 21.sp)
        }
        Spacer(modifier=Modifier.height(42.dp))
        Text(
            text= if(count==0)"" 
                  else if(count==1)"The Button has been clicked $count time"
                  else
                  "The Button has been clicked $count times"
            )
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CountAppTheme {
        CountApp()

    }
}