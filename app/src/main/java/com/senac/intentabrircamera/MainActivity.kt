package com.senac.intentabrircamera

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.senac.intentabrircamera.ui.theme.IntentContatoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentContatoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyApplication(innerPadding)
                }
            }
        }
    }
}

@Composable
fun MyApplication(paddingValues: PaddingValues) {

    var bitmap by remember {
        mutableStateOf<Bitmap?>(null)
    }

    val cameraLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                val imageBitmap =
                    result.data?.extras?.get("data") as? Bitmap

                bitmap = imageBitmap
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {

        Button(
            onClick = {

                val intent =
                    Intent(MediaStore.ACTION_IMAGE_CAPTURE)

                cameraLauncher.launch(intent)
            }
        ) {

            Text(text = "Abrir Câmera")
        }

        bitmap?.let {

            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Foto capturada",
                modifier = Modifier
                    .padding(top = 16.dp)
                    .size(200.dp)
            )
        }
    }
}



























//fun insertContact(context: Context, name: String, email: String) {
//
//    val intent = Intent(Intent.ACTION_INSERT_OR_EDIT).apply {
//
//        type = ContactsContract.Contacts.CONTENT_ITEM_TYPE
//
//        putExtra(ContactsContract.Intents.Insert.NAME, name)
//
//        putExtra(ContactsContract.Intents.Insert.EMAIL, email)
//    }
//
//    val activity = intent.resolveActivity(context.packageManager)
//
//    println(activity)
//
//    if (activity != null) {
//        context.startActivity(intent)
//    } else {
//        println("Nenhum app compatível encontrado")
//    }
//}