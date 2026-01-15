
package com.example.minicalculatrice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.minicalculatrice.ui.theme.MinicalculatriceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MinicalculatriceTheme {
                MiniCalculatriceScreen()
            }
        }
    }
}

@Composable
fun MiniCalculatriceScreen() {


    var affichage by remember { mutableStateOf("0") }
    var resultat by remember { mutableDoubleStateOf(0.0) }
    var derniereOperation by remember { mutableStateOf("+") }
    var historique by remember { mutableStateOf("") }
    val colors = MaterialTheme.colorScheme

    fun appuyerChiffre(ch: String) {
        affichage =
            if (affichage == "0" || affichage == "Erreur") ch
            else affichage + ch
    }

    fun appuyerOperation(op: String) {
        val nombre = affichage.toDouble()
        historique += "$affichage $op "

        when (derniereOperation) {
            "+" -> resultat += nombre
            "-" -> resultat -= nombre
            "X" -> resultat *= nombre
            "/" -> {
                if (nombre == 0.0) {
                    affichage = "Erreur"
                    resultat = 0.0
                    derniereOperation = "+"
                    return
                }
                resultat /= nombre
            }
        }

        derniereOperation = op
        affichage = "0"
    }

    fun calculer() {
        val nombre = affichage.toDouble()

        when (derniereOperation) {
            "+" -> resultat += nombre
            "-" -> resultat -= nombre
            "X" -> resultat *= nombre
            "/" -> {
                if (nombre == 0.0) {
                    affichage = "Erreur"
                    resultat = 0.0
                    derniereOperation = "+"
                    return
                }
                resultat /= nombre
            }
        }

        affichage =
            if (resultat % 1 == 0.0)
                resultat.toInt().toString()
            else resultat.toString()

        historique += "$nombre ="
        resultat = 0.0
        derniereOperation = "+"
    }

    fun effacerTout() {
        affichage = "0"
        resultat = 0.0
        derniereOperation = "+"
        historique = ""
    }

    fun effacerDernier() {
        affichage =
            if (affichage.length > 1) affichage.dropLast(1)
            else "0"
    }

    fun ajouterPoint() {
        if (!affichage.contains(".")) affichage += "."
    }

    fun rendreNegatif() {
        if (affichage != "0" && affichage != "Erreur") {
            affichage =
                if (affichage.startsWith("-")) affichage.drop(1)
                else "-$affichage"
        }
    }

    // INTERFACE
    Column(modifier = Modifier.fillMaxSize()
        .background(colors.background)
    ) {

        Box(modifier = Modifier.weight(3f).fillMaxWidth()) {
            Column(
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
            ) {
                Text(historique, fontSize = 24.sp, color = Color.Black)
                Text(
                    affichage,
                    fontSize = 56.sp,
                    textAlign = TextAlign.End
                )
            }
        }
        Column(modifier = Modifier.weight(4f).padding(8.dp)) {
            @Composable
            fun btn(txt: String, action: () -> Unit, highlight: Boolean = false) {
                ActionMiniCalculatrice(
                    modifier = Modifier.weight(1f).padding(4.dp),
                    character = txt,
                    isHighlights = highlight,
                    onActionMiniCalculatriceClick = action
                )
            }

            Row { btn("CA", ::effacerTout, true); btn("/", { appuyerOperation("/") }, true); btn("X", { appuyerOperation("X") }, true); btn("←", ::effacerDernier, true) }
            Row { btn("7", { appuyerChiffre("7") }); btn("8", { appuyerChiffre("8") }); btn("9", { appuyerChiffre("9") }); btn("-", { appuyerOperation("-") }, true) }
            Row { btn("4", { appuyerChiffre("4") }); btn("5", { appuyerChiffre("5") }); btn("6", { appuyerChiffre("6") }); btn("+", { appuyerOperation("+") }, true) }
            Row {
                Column(modifier = Modifier.weight(3f)) {
                    Row { btn("1", { appuyerChiffre("1") }); btn("2", { appuyerChiffre("2") }); btn("3", { appuyerChiffre("3") }) }
                    Row { btn("00", { appuyerChiffre("00") }); btn("0", { appuyerChiffre("0") }); btn(".", ::ajouterPoint) }
                }
                Column(modifier = Modifier.weight(1f)) {
                    btn("+/-", ::rendreNegatif, true)
                    btn("=", ::calculer, true)
                }
            }
        }
    }
}

@Composable
fun ActionMiniCalculatrice(
    modifier: Modifier,
    character: String,
    isHighlights: Boolean = false,
    onActionMiniCalculatriceClick: () -> Unit
    //val colors = MaterialTheme.colorScheme
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(45))
            .background(if (isHighlights) Color(0xFF007FFF) else Color(0xFFF0F0F0))
            .clickable { onActionMiniCalculatriceClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = character,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = if (isHighlights) Color.White else Color.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        MiniCalculatriceScreen()
    }
}