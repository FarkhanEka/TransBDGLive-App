package com.example.transbdglive.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.transbdglive.LoginActivity
import com.example.transbdglive.databinding.FragmentProfileBinding
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private lateinit var mAuth: FirebaseAuth
    private var currentUser: FirebaseUser? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mAuth = FirebaseAuth.getInstance()
        currentUser = mAuth.currentUser

        // Tampilkan data pengguna
        updateUI(currentUser)

        setupButtons()
    }

    private fun setupButtons() {
        // Verifikasi email
        binding.btnEmailVerify.setOnClickListener {
            currentUser?.sendEmailVerification()
                ?.addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(
                            context,
                            "Email verifikasi telah dikirim!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            context,
                            "Gagal mengirim email verifikasi.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
        // Logout
        // Logout
        binding.btnLogout.setOnClickListener {
            // Sign out dari Firebase
            mAuth.signOut()
            Toast.makeText(context, "Berhasil logout", Toast.LENGTH_SHORT).show()

            // Navigasi ke LoginActivity
            val intent = Intent(requireActivity(), LoginActivity::class.java)
            // Agar user tidak bisa kembali ke fragment/halaman sebelumnya
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }


    }


    private fun updateUI(user: FirebaseUser?) {
        user?.let {
            binding.tvEmail.text = it.email
            // Ambil full name dari Firestore
            val uid = it.uid
            val firestore = FirebaseFirestore.getInstance()
            firestore.collection("users").document(uid).get()
                .addOnSuccessListener { document ->
                    if (document != null && document.exists()) {
                        val fullname = document.getString("fullname")
                        binding.edtName.setText(fullname)
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(context, "Gagal mengambil data profile", Toast.LENGTH_SHORT).show()
                }

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
