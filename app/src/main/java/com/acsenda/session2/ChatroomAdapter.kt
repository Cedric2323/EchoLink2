package com.acsenda.session2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatroomAdapter(private val chatrooms: MutableList<Chatroom>) : RecyclerView.Adapter<ChatroomAdapter.ChatroomViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatroomViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chatroom, parent, false)
        return ChatroomViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatroomViewHolder, position: Int) {
        holder.bind(chatrooms[position])
    }

    override fun getItemCount() = chatrooms.size

    fun updateChatrooms(newChatrooms: List<Chatroom>) {
        chatrooms.clear()
        chatrooms.addAll(newChatrooms)
        notifyDataSetChanged()
    }

    class ChatroomViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val chatroomName: TextView = itemView.findViewById(R.id.chatroom_name)

        fun bind(chatroom: Chatroom) {
            chatroomName.text = chatroom.name
        }
    }
}