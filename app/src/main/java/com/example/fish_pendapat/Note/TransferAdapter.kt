package com.example.fish_pendapat.Note

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fish_pendapat.data.entity.TransferEntity
import com.example.fish_pendapat.databinding.ItemTransferBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

class TransferAdapter(
    private val transfers: List<TransferEntity>,
    private val fragment: FragmentNotes
) : RecyclerView.Adapter<TransferAdapter.TransferViewHolder>() {

    inner class TransferViewHolder(val binding: ItemTransferBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransferViewHolder {
        val binding = ItemTransferBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransferViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransferViewHolder, position: Int) {
        val transfer = transfers[position]

        holder.binding.apply {
            tvBankName.text = transfer.bankName
            tvAccountNumber.text = "Account: ${transfer.accountNumber}"
            tvNominal.text = formatCurrency(transfer.nominal)
            tvDate.text = formatDate(transfer.createdAt)
        }

        // Click pada item untuk menampilkan detail
        holder.itemView.setOnClickListener {
            val message = """
                Bank: ${transfer.bankName}
                Account: ${transfer.accountNumber}
                Amount: ${formatCurrency(transfer.nominal)}
            """.trimIndent()

            Snackbar.make(
                holder.itemView,
                message,
                Snackbar.LENGTH_LONG
            ).show()
        }

        // Tombol delete dengan konfirmasi
        holder.binding.btnDelete.setOnClickListener {
            MaterialAlertDialogBuilder(holder.itemView.context)
                .setTitle("Delete Transfer")
                .setMessage("Are you sure you want to delete this transfer to ${transfer.bankName}?")
                .setPositiveButton("Yes") { dialog, _ ->
                    fragment.deleteTransfer(transfer)
                    dialog.dismiss()
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    override fun getItemCount(): Int = transfers.size

    // Format nominal ke Rupiah
    private fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        return format.format(amount)
    }

    // Format tanggal
    private fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}