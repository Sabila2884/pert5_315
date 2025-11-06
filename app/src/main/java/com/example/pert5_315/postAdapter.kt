package com.example.pert5_315

import android.net.Uri
import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class PostAdapter(
    private val list: MutableList<Post>,
    private val onEdit: (Int, Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val username = v.findViewById<TextView>(R.id.txtUsernamePost)
        val caption = v.findViewById<TextView>(R.id.txtCaption)
        val image = v.findViewById<ImageView>(R.id.imgPost)
        val btnMore = v.findViewById<ImageView>(R.id.btnMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = list[position]
        holder.username.text = post.username
        holder.caption.text = post.caption
        holder.image.setImageURI(Uri.parse(post.imageUri))

        holder.btnMore.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.btnMore)
            popup.menu.add("Edit Postingan")
            popup.menu.add("Hapus Postingan")

            popup.setOnMenuItemClickListener { item ->
                when (item.title) {
                    "Edit Postingan" -> {
                        onEdit(position, post)
                        true
                    }
                    "Hapus Postingan" -> {
                        // ✅ Hapus dari list
                        list.removeAt(position)
                        notifyItemRemoved(position)
                        notifyItemRangeChanged(position, list.size)


                        Snackbar.make(
                            holder.itemView,
                            "Postingan dihapus!",
                            Snackbar.LENGTH_SHORT
                        ).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }
}
