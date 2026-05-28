package com.example.fish_pendapat.Note

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fish_pendapat.TransferActivity
import com.example.fish_pendapat.data.AppDatabase
import com.example.fish_pendapat.data.entity.TransferEntity
import com.example.fish_pendapat.databinding.FragmentNotesBinding
import kotlinx.coroutines.launch

class FragmentNotes : Fragment() {

    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: TransferAdapter
    private lateinit var db: AppDatabase
    private val transfers = mutableListOf<TransferEntity>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Tombol tambah transfer
        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(requireContext(), TransferActivity::class.java))
        }

        // Inisialisasi database dan adapter
        db = AppDatabase.getInstance(requireContext())
        adapter = TransferAdapter(transfers, this)

        // Setup RecyclerView
        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = adapter

        // Tambah divider
        val dividerItemDecoration = DividerItemDecoration(context, DividerItemDecoration.VERTICAL)
        binding.rvNotes.addItemDecoration(dividerItemDecoration)
    }

    private fun fetchTransfers() {
        lifecycleScope.launch {
            val data = db.transferDao().getAllTransfersList() // Query semua transfer
            transfers.clear()
            transfers.addAll(data)
            adapter.notifyDataSetChanged()
        }
    }

    override fun onResume() {
        super.onResume()
        fetchTransfers()
    }

    fun deleteTransfer(transfer: TransferEntity) {
        lifecycleScope.launch {
            db.transferDao().delete(transfer) // Hapus transfer
            fetchTransfers()                   // Fetch data terbaru
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}