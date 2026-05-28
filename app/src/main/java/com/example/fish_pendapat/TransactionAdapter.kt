package com.example.fish_pendapat

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.core.content.ContextCompat
import com.example.fish_pendapat.databinding.ItemTransactionBinding // Pastikan binding ini tergenerate
import com.google.android.material.snackbar.Snackbar

class TransactionAdapter(
    context: Context,
    private val transactions: List<TransactionModel>)
    : ArrayAdapter<TransactionModel>(context, 0, transactions) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val binding: ItemTransactionBinding = ItemTransactionBinding.inflate(
            LayoutInflater.from(context), parent, false
        )
        val view = binding.root
        val data = transactions[position]

        binding.textTitle.text = data.title
        binding.textAmount.text = data.amount
        binding.textStatus.text = data.status
        binding.iconTransaction.setImageResource(data.iconResId)

        binding.textDescription.text = "${data.description} • ${data.date}"

        val amountColor = if (data.amount.startsWith('+')) {
            ContextCompat.getColor(context, android.R.color.holo_green_dark)
        } else {
            ContextCompat.getColor(context, android.R.color.holo_red_dark)
        }
        binding.textAmount.setTextColor(amountColor)

        val statusColor = if (data.status == "Success") {
            ContextCompat.getColor(context, android.R.color.holo_green_dark)
        } else {
            ContextCompat.getColor(context, android.R.color.holo_red_dark)
        }
        binding.textStatus.setTextColor(statusColor)

        view.setOnClickListener {
            Snackbar.make(
                parent,
                "Detail Transaksi: ${data.title} (${data.amount})",
                Snackbar.LENGTH_SHORT
            ).show()
        }

        return view
    }
}