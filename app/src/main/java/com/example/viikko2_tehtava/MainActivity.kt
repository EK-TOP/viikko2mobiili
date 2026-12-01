package com.example.viikko2_tehtava

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.viikko2_tehtava.ui.theme.Viikko2_tehtavaTheme
import java.util.Locale
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikko2_tehtavaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { sisareunus ->
                    Week2Screen(
                        modifier = Modifier.padding(sisareunus),
                    )
                }
            }
        }
    }
}

@Composable
fun Week2Screen(modifier: Modifier = Modifier) {
    var kulutus by rememberSaveable { mutableStateOf("") }
    var liukusaadinHinta by rememberSaveable { mutableFloatStateOf(0.25f) }
    var alennettuAlv by rememberSaveable { mutableStateOf(false) }
    val hinta = (liukusaadinHinta * 100).roundToInt() / 100.0
    val maara = kulutus.replace(',', '.').toDoubleOrNull()
    val kelvollinenMaara = maara != null && maara.isFinite() && maara >= 0

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Cost of electricity", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = kulutus,
            onValueChange = { kulutus = it },
            label = { Text("Consumption in kWh") },
            isError = kulutus.isNotEmpty() && !kelvollinenMaara,
            supportingText = {
                if (kulutus.isNotEmpty() && !kelvollinenMaara) {
                    Text("Enter a non-negative number")
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text("Price/kWh ${String.format(Locale.US, "%.2f", hinta)} €")
        Slider(
            value = liukusaadinHinta,
            onValueChange = { liukusaadinHinta = it },
            valueRange = 0f..1f,
            steps = 99,
            modifier = Modifier.testTag("priceSlider")
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = alennettuAlv,
                onCheckedChange = { alennettuAlv = it },
                modifier = Modifier.semantics { contentDescription = "VAT 10%" }
            )
            Text("VAT 10%")
        }
        if (kelvollinenMaara) {
            val maksu = maara * hinta * if (alennettuAlv) 1.10 else 1.24
            Surface(
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = String.format(Locale.US, "%.2f €", maksu),
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Week2ScreenPreview() {
    Viikko2_tehtavaTheme {
        Week2Screen()
    }
}
