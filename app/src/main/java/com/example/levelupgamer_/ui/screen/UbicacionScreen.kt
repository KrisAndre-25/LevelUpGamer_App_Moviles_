package com.example.levelupgamer_.ui.screen

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.levelupgamer_.viewmodel.UbicacionViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionStatus
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.LocationServices

@OptIn(ExperimentalPermissionsApi::class)
@SuppressLint("MissingPermission")
@Composable
fun UbicacionScreen(
    viewModel: UbicacionViewModel = viewModel()
) {
    val contexto = LocalContext.current

    // Estado para permiso de ubicación
    val permisoUbicacion = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    val tienePermiso = permisoUbicacion.status is PermissionStatus.Granted

    if (tienePermiso) {
        // Obtener ubicación cuando permiso está concedido
        LaunchedEffect(Unit) {
            obtenerUbicacion(contexto, viewModel)
        }
    }

    Column {
        Button(onClick = {
            permisoUbicacion.launchPermissionRequest()
        }) {
            Text("Solicitar permiso de ubicación")
        }

        Text("Latitud: ${viewModel.latitud ?: "-"}")
        Text("Longitud: ${viewModel.longitud ?: "-"}")
    }
}

@SuppressLint("MissingPermission")
fun obtenerUbicacion(contexto: Context, viewModel: UbicacionViewModel) {
    val proveedorUbicacion = LocationServices.getFusedLocationProviderClient(contexto)
    proveedorUbicacion.lastLocation.addOnSuccessListener { ubicacion ->
        if (ubicacion != null) {
            viewModel.actualizarUbicacion(ubicacion.latitude, ubicacion.longitude)
        }
    }
}
