package com.example.transbdglive.model

import com.google.firebase.firestore.GeoPoint

data class Halte(
    val bps_kode_kabupaten_kota: Long = 0,
    val bps_kode_kecamatan: Long = 0,
    val bps_nama_kabupaten_kota: String = "",
    val bps_nama_kecamatan: String = "",
    val id: Long = 0,
    val kemendagri_kode_kecamatan: String = "",
    val kemendagri_nama_kecamatan: String = "",
    val keterangan: String = "",
    val kode_provinsi: Long = 0,
    val nama_provinsi: String = "",
    val ruas_jalan: String = "",
    val tahun: Long = 0,
    val titik_lokasi: String = ""
)

