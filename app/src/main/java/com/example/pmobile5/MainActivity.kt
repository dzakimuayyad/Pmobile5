package com.example.pmobile5
import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pmobile5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), PostAdapter.OnPostActionListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PostAdapter
    private val postList = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        postList.add(Post("intan_dwi", R.drawable.profile1, R.drawable.post1, "Ramen yang wenak"))
        postList.add(Post("minda_04", R.drawable.profile2, R.drawable.post2, "Hari yang menyenangkan! ☀️"))
        postList.add(Post("rubi_community", R.drawable.profile3, 0, ""))

        adapter = PostAdapter(this, postList, this)

        binding.rvPosts.layoutManager = LinearLayoutManager(this)
        binding.rvPosts.adapter = adapter
        binding.fabAdd.setOnClickListener { showPostDialog(-1) }
    }

    @SuppressLint("MissingInflatedId")
    private fun showPostDialog(position: Int) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(if (position < 0) "Tambah Postingan" else "Edit Postingan")


        val dialogView = LayoutInflater.from(this).inflate(R.layout.add_edit, null)

        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)
        val etProfileImage = dialogView.findViewById<EditText>(R.id.etProfileImage)
        val etPostImage = dialogView.findViewById<EditText>(R.id.etPostImage)

        if (position >= 0) {
            val post = postList[position]
            etUsername.setText(post.username)
            etCaption.setText(post.caption)
            etProfileImage.setText(getDrawableName(post.profileImageResId))
            etPostImage.setText(getDrawableName(post.postImageResId))
        }

        builder.setView(dialogView)

        builder.setPositiveButton("Simpan") { dialog, _ ->
            val username = etUsername.text.toString().trim()
            val caption = etCaption.text.toString().trim()
            val profileDrawableName = etProfileImage.text.toString().trim()
            val postDrawableName = etPostImage.text.toString().trim()

            // VALIDASI
            if (username.isEmpty()) {
                Toast.makeText(this, "Username harus diisi", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            val profileImgRes = getDrawableIdByName(profileDrawableName)
            val postImgRes = getDrawableIdByName(postDrawableName)

            if (position < 0) {
                // Tambah baru
                postList.add(Post(username, profileImgRes, postImgRes, caption))
            } else {
                // Edit
                val editPost = postList[position]
                editPost.username = username
                editPost.caption = caption
                editPost.profileImageResId = profileImgRes
                editPost.postImageResId = postImgRes
            }

            adapter.notifyDataSetChanged()
            dialog.dismiss()
        }

        builder.setNegativeButton("Batal") { dialog, _ -> dialog.dismiss() }

        builder.show()
    }

    override fun onEdit(position: Int) {
        showPostDialog(position)
    }

    override fun onDelete(position: Int) {
        postList.removeAt(position)
        adapter.notifyItemRemoved(position)
        Toast.makeText(this, "Postingan dihapus", Toast.LENGTH_SHORT).show()
    }

    private fun getDrawableIdByName(name: String): Int {
        if (name.isEmpty()) return 0
        val res = resources.getIdentifier(name, "drawable", packageName)
        return if (res != 0) res else 0
    }
    private fun getDrawableName(resId: Int): String {
        if (resId == 0) return ""
        try {
            val resName = resources.getResourceEntryName(resId)
            return resName
        } catch (e: Exception) {
            return ""
        }
    }
}