package com.example.mahasiswaapp

import com.example.mahasiswaapp.R
import com.example.mahasiswaapp.model.Mahasiswa

class MahasiswaSource {
    fun loadMahasiswa() : List<Mahasiswa> {
        return listOf<Mahasiswa> (
            Mahasiswa(R.string.Mbape, R.drawable.image1),
            Mahasiswa(R.string.Ronaldo, R.drawable.image2),
            Mahasiswa(R.string.Halland, R.drawable.image1),
            Mahasiswa(R.string.Alexander, R.drawable.image2),
            Mahasiswa(R.string.Katon, R.drawable.image1)
        )
    }
}