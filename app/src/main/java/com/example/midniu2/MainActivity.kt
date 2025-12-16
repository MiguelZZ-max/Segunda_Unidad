package com.example.midniu2

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private val TAG = "MIDNI_U2"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate()")

        setContent {
            MaterialTheme {
                Surface {
                    MiDniScreen()
                }
            }
        }
    }

    // (Unidad 2) Ciclo de vida + Logcat
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart()") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume()") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause()") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop()") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy()") }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiDniScreen() {
    val context = LocalContext.current

    var dniVisible by rememberSaveable { mutableStateOf(false) }
    var secondsLeft by rememberSaveable { mutableStateOf(0) }

    // Cuando se activa, cuenta 60s y luego oculta (como la figura)
    LaunchedEffect(dniVisible) {
        if (dniVisible) {
            secondsLeft = 6
            while (secondsLeft > 0) {
                delay(1000)
                secondsLeft--
            }
            dniVisible = false
            Toast.makeText(context, context.getString(R.string.toast_hidden), Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.midni_topbar)
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Regresar", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    // Requisito: nombre alumno desde strings.xml
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.title_midni),
                            color = colorResource(R.color.midni_title),
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.alumno_nombre),
                            color = colorResource(R.color.midni_subtitle),
                            fontSize = 12.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            )
        },
        bottomBar = {
            if (dniVisible) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colorResource(R.color.midni_info_bar))
                        .padding(vertical = 10.dp, horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${stringResource(R.string.info_bar_prefix)} $secondsLeft ${stringResource(R.string.info_bar_suffix)}",
                        color = colorResource(R.color.midni_info_text),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(R.color.midni_background))
                .padding(inner)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            // Tarjeta tipo DNI (Image desde recursos)
            DniCard()

            Spacer(modifier = Modifier.height(12.dp))

            // Botón
            Button(
                onClick = {
                    if (!dniVisible) {
                        dniVisible = true
                        Toast.makeText(context, context.getString(R.string.toast_visible), Toast.LENGTH_SHORT).show()
                    } else {
                        dniVisible = false
                        secondsLeft = 0
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.midni_button),
                    contentColor = colorResource(R.color.midni_button_text)
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = if (!dniVisible) stringResource(R.string.btn_show_dni) else stringResource(R.string.btn_hide_dni),
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Datos personales (desde strings.xml)
            PersonalData(visible = dniVisible)
        }
    }
}

@Composable
fun DniCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.midni_card_bg)),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // (REQUISITO) Imagen desde recursos: res/drawable/foto_dni.png
            Image(
                painter = painterResource(id = R.drawable.foto_dni),
                contentDescription = "Foto DNI",
                modifier = Modifier
                    .size(width = 90.dp, height = 110.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Estados Unidos Mexicanos",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = colorResource(R.color.midni_value)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Documento Nacional de Identidad",
                    fontSize = 12.sp,
                    color = colorResource(R.color.midni_label)
                )
            }
        }
    }
}

@Composable
fun PersonalData(visible: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        InfoLine(
            label = stringResource(R.string.lbl_dni),
            value = stringResource(R.string.dni_value),
            visible = visible
        )
        Divider(color = colorResource(R.color.midni_divider))

        InfoLine(
            label = stringResource(R.string.lbl_apellidos),
            value = stringResource(R.string.apellidos_value),
            visible = visible
        )
        Divider(color = colorResource(R.color.midni_divider))

        InfoLine(
            label = stringResource(R.string.lbl_nombre),
            value = stringResource(R.string.nombre_value),
            visible = visible
        )
        Divider(color = colorResource(R.color.midni_divider))

        InfoLine(
            label = stringResource(R.string.lbl_nacimiento),
            value = stringResource(R.string.nacimiento_value),
            visible = visible
        )
        Divider(color = colorResource(R.color.midni_divider))

        InfoLine(
            label = stringResource(R.string.lbl_sexo),
            value = stringResource(R.string.sexo_value),
            visible = visible
        )
        Divider(color = colorResource(R.color.midni_divider))

        InfoLine(
            label = stringResource(R.string.lbl_validez),
            value = stringResource(R.string.validez_value),
            visible = visible
        )
    }
}

@Composable
fun InfoLine(label: String, value: String, visible: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = colorResource(R.color.midni_label),
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = if (visible) value else stringResource(R.string.hidden_value),
            fontSize = 18.sp,
            color = colorResource(R.color.midni_value),
            fontWeight = FontWeight.SemiBold
        )
    }
}
