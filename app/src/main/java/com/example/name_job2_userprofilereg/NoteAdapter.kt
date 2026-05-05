package com.example.name_job2_userprofilereg

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.name_job2_userprofilereg.data.Note
import com.example.name_job2_userprofilereg.databinding.ItemNoteBinding

class NoteAdapter(
    private val list: List<Note>,
    private val onEdit: (Note) -> Unit,
    private val onDelete: (Note) -> Unit,
    private val onClick: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemNoteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val note = list[position]

        holder.binding.name.text = note.name
        holder.binding.address.text = note.address
        holder.binding.phone.text = note.phone
        holder.binding.gmail.text = note.gmail
        holder.binding.dob.text = note.dob

        holder.binding.root.setOnClickListener {
            onClick(note)
        }

        holder.binding.editBtn.setOnClickListener {
            onEdit(note)
        }

        holder.binding.deleteBtn.setOnClickListener {
            onDelete(note)
        }
    }

    override fun getItemCount(): Int = list.size
}
