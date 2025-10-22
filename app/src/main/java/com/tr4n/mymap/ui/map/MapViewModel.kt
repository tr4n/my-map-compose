package com.tr4n.mymap.ui.map

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.maplibre.android.maps.MapLibreMap

class MapViewModel : ViewModel() {

    private val _map = MutableStateFlow<MapLibreMap?>(null)
    val map = _map.asStateFlow()

    fun setMap(map: MapLibreMap) {
        _map.value = map
    }
}
