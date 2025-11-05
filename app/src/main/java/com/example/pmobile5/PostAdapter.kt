package com.example.pmobile5

import android.content.Context
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val context: Context,
    private val postList: MutableList<Post>,
    private val listener: OnPostActionListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    interface OnPostActionListener {
        fun onEdit(position: Int)
        fun onDelete(position: Int)
    }

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfile: ImageView = itemView.findViewById(R.id.imgProfile)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
        val btnMenu: ImageButton = itemView.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view =
            LayoutInflater.from(context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        holder.tvUsername.text = post.username
        holder.imgProfile.setImageResource(post.profileImageResId)

        if(post.postImageResId != 0) {
            holder.imgPost.visibility = View.VISIBLE
            holder.imgPost.setImageResource(post.postImageResId)
        } else {
            holder.imgPost.visibility = View.GONE
        }

        holder.tvCaption.text = post.caption

        holder.btnMenu.setOnClickListener { view ->
            val popup = PopupMenu(context, view)
            popup.inflate(R.menu.menu_post)
            popup.setOnMenuItemClickListener { item: MenuItem ->
                when (item.itemId) {
                    R.id.action_edit -> {
                        listener.onEdit(position)
                        true
                    }
                    R.id.action_delete -> {
                        listener.onDelete(position)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    override fun getItemCount(): Int = postList.size
}