package com.example.transbdglive.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.transbdglive.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions


class MapsFragment : Fragment(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    // Daftar lokasi halte dalam bentuk LatLng
    private val locations = listOf(
        LatLng(-6.934172234959275, 107.72150148302954) to "Halte SDN Cibiru",
        LatLng(-6.931437984681825, 107.71386782604729) to "Halte SDN Cipadung",
        LatLng(-6.9265092541351505, 107.71080140567679) to "Halte Sebrang Borma Cipadung",
        LatLng(-6.958619057610643, 107.63927778827536) to "Halte Buah Batu",
        LatLng(-6.916924272873502, 107.70652879596855) to "Halte SDN Cipoeat",
        LatLng(-6.9138180586599605, 107.70282734634661) to "Terminal Ujung Berung",
        LatLng(-6.9027285249551955, 107.65604575118103) to "Terminal Cicaheum",
        LatLng(-6.904337120496436, 107.60453965526936) to "Halte Trans Metro Pasundan",
        LatLng(-6.920294271862104, 107.60800379607576) to "Halte Alun-alun Bandung",
        LatLng(-6.9545300118069555, 107.69919841905217) to "Halte Sumarecon Mal Bandung",
        LatLng(-6.936917507448046, 107.60676199929682) to "Halte Depan PT. Inti B",
        LatLng(-6.947823286180119, 107.6127701476379) to "Halte PLN UP3",
        LatLng(-6.913315856193876, 107.60813529050519) to "Halte Jln Perintis",
        LatLng(-6.8903416666894675, 107.61820520496899) to "Halte Unpad Dipatiukur",
        LatLng(-6.943425481343383, 107.64546633597735) to "Halte STT Mandala",
        LatLng(-6.923437963194553, 107.6066818051468) to "Halte Griya Kepatihan",
        LatLng(-6.914593954210636, 107.59041016834247) to "Halte SMA Trinitas",
        LatLng(-6.910504028578274, 107.61066621042231) to "Halte Bank Indonesia",
        LatLng(-6.892439767386796, 107.61615937437615) to "Halte Rumah Sakit Santo Borromeus",
        LatLng(-6.9338502112704905, 107.60654633745692) to "Halte Rumah Sakit Immanuel",
        LatLng(-6.901400088972575, 107.61174083670242) to "Halte Taman Radio"

    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Menginflate layout untuk fragment ini
        return inflater.inflate(R.layout.fragment_maps, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Menginisialisasi SupportMapFragment
        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment?
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap


        mMap.mapType = GoogleMap.MAP_TYPE_NORMAL
        mMap.uiSettings.isZoomControlsEnabled = true

        // Loop untuk menambahkan marker ke peta
        for ((posisi, nama) in locations) {
            mMap.addMarker(
                MarkerOptions()
                    .position(posisi)
                    .title(nama)
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
            )
        }

        // Lokasi default: Pusat kota Bandung
        val bandung = LatLng(-6.914744, 107.609810)

        // Memindahkan kamera ke lokasi Bandung dengan zoom level 12
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(bandung, 15f))
    }
}