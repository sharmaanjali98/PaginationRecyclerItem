package com.example.paginationrecycleritem

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class UserRVAdapter(
    private val userList: ArrayList<UserModal>,
    private val context: Context
) : RecyclerView.Adapter<UserRVAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val userIdTV: TextView = itemView.findViewById(R.id.idTVUserId)
        val idTV: TextView = itemView.findViewById(R.id.idTVId)
        val titleTV: TextView = itemView.findViewById(R.id.idTVTitle)
        val bodyTV: TextView = itemView.findViewById(R.id.idTVBody)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.user_rv_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val user = userList[position]
        holder.userIdTV.text = "User ID: ${user.userId}"
        holder.idTV.text = "ID: ${user.id}"
        holder.titleTV.text = "Title: ${user.title}"
        holder.bodyTV.text = "Body: ${user.body}"
    }

    override fun getItemCount(): Int = userList.size

    fun addData(newUsers: List<UserModal>) {
        val startIndex = userList.size
        userList.addAll(newUsers)
        notifyItemRangeInserted(startIndex, newUsers.size)
    }
}