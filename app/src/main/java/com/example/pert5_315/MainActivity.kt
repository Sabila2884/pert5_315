package com.example.pert5_315


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar



class MainActivity : AppCompatActivity() {
    private lateinit var postAdapter: PostAdapter
    private val profiles = listOf(
        Profile("Lulu_23", R.drawable.outline_account_circle_24),
        Profile("oniel_505", R.drawable.outline_account_circle_24),
        Profile("shn_gracia", R.drawable.outline_account_circle_24),
        Profile("indah_,S.Pd", R.drawable.outline_account_circle_24),
        Profile("kath.inc", R.drawable.outline_account_circle_24),
        Profile("fureyaa_king", R.drawable.outline_account_circle_24)
    )

    private val posts = mutableListOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerProfiles = findViewById<RecyclerView>(R.id.recyclerProfiles)
        val recyclerPosts = findViewById<RecyclerView>(R.id.recyclerPosts)
        val btnAddPost = findViewById<FloatingActionButton>(R.id.btnAddPost)

        recyclerProfiles.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerProfiles.adapter = ProfileAdapter(profiles)

        postAdapter = PostAdapter(posts) { index, post ->
            val dialog = AddEditPostDialog(post) { updated ->
                posts[index] = updated
                postAdapter.notifyItemChanged(index)
                Snackbar.make(recyclerPosts, "Post diperbarui!", Snackbar.LENGTH_SHORT).show()
            }
            dialog.show(supportFragmentManager, "editPost")
        }
        recyclerPosts.adapter = postAdapter

        btnAddPost.setOnClickListener {
            val dialog = AddEditPostDialog(null) { newPost ->
                posts.add(0, newPost)
                postAdapter.notifyItemInserted(0)
            }
            dialog.show(supportFragmentManager, "addPost")
        }
    }
}

