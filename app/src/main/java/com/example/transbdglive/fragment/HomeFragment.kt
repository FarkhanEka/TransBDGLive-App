package com.example.transbdglive.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.transbdglive.R
import com.example.transbdglive.adapter.HalteAdapter
import com.example.transbdglive.model.Halte
import com.google.firebase.firestore.FirebaseFirestore

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private val halteList = mutableListOf<Halte>()
    private lateinit var adapter: HalteAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        searchView = view.findViewById(R.id.searchViewHalte)
        recyclerView = view.findViewById(R.id.recyclerViewHalte)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = HalteAdapter(halteList)
        recyclerView.adapter = adapter

        loadData()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                adapter.filter(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter(newText ?: "")
                return true
            }
        })

        return view
    }

    private fun loadData() {
        val db = FirebaseFirestore.getInstance()
        db.collection("halte_bandung")
            .get()
            .addOnSuccessListener { documents ->
                halteList.clear()
                for (doc in documents) {
                    val halte = doc.toObject(Halte::class.java)
                    halteList.add(halte)
                }
                adapter.updateData(halteList)
            }
            .addOnFailureListener { e ->
                e.printStackTrace()
            }
    }
}

