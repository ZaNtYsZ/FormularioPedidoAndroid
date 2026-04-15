package com.example.formulariopedido

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.formulariopedido.ui.theme.FormularioPedidoTheme
import com.example.formulariopedido.ui.theme.screen.FormularioPedidoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormularioPedidoTheme {
                FormularioPedidoScreen()
            }
        }
    }
}