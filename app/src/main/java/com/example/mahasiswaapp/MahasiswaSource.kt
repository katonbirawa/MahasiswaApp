package com.example.mahasiswaapp

import com.example.mahasiswaapp.R
import com.example.mahasiswaapp.model.Mahasiswa

class MahasiswaSource {
    fun loadMahasiswa() : List<Mahasiswa> {
        return listOf<Mahasiswa> (
            Mahasiswa(R.string.Mbape, R.drawable.image1, R.string.email_Katon),
            Mahasiswa(R.string.Ronaldo, R.drawable.image2, R.string.email_Halland),
            Mahasiswa(R.string.Halland, R.drawable.image1, R.string.email_Mbape),
            Mahasiswa(R.string.Alexander, R.drawable.image2, R.string.email_Ronaldo),
            Mahasiswa(R.string.Katon, R.drawable.image1, R.string.email_Alexander)
        )
    }
}