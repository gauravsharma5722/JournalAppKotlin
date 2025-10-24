package com.example.journalappkotlin

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.journalappkotlin.databinding.JournalRowBinding

class JournalRecyclerAdapter(val context: Context, var journalList: List<Journal>)
    : RecyclerView.Adapter<JournalRecyclerAdapter.MyViewHolder>()
{

    lateinit var  binding: JournalRowBinding

     class MyViewHolder(var binding: JournalRowBinding) : RecyclerView.ViewHolder(binding.root) {
         fun bind(journal: Journal)
         {
             binding.journal=journal
         }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
//        val view:View=LayoutInflater.from(context)
//            .inflate(R.layout.journal_row,parent,false)
        binding=JournalRowBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int=journalList.size


    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
       val journal=journalList[position]
        holder.bind(journal)

        Glide.with(context)
            .load(journal.imageUrl)                   // Firebase Storage URL
            .into(holder.binding.journalImageList)   // ImageView from binding

    }
}