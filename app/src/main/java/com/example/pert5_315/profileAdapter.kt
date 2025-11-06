package com.example.pert5_315


import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ProfileAdapter(private val list: List<Profile>) :
    RecyclerView.Adapter<ProfileAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val img = v.findViewById<ImageView>(R.id.imgProfile)
        val name = v.findViewById<TextView>(R.id.txtUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_profile, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.name.text = item.username
        holder.img.setImageResource(item.imageRes)
    }
}
