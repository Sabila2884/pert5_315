package com.example.pert5_315


import android.app.Dialog
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class AddEditPostDialog(
    private val post: Post?,
    private val onSave: (Post) -> Unit
) : DialogFragment() {

    private var imageUri: Uri? = null

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imageUri = it
                dialog?.findViewById<ImageView>(R.id.previewImage)?.setImageURI(it)
            }
        }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = requireActivity().layoutInflater.inflate(R.layout.dialog_add_edit_post, null)

        val inputUsername = view.findViewById<EditText>(R.id.inputUsername)
        val inputCaption = view.findViewById<EditText>(R.id.inputCaption)
        val previewImage = view.findViewById<ImageView>(R.id.previewImage)
        val btnChoose = view.findViewById<Button>(R.id.btnChooseImage)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        post?.let {
            inputUsername.setText(it.username)
            inputCaption.setText(it.caption)
            previewImage.setImageURI(Uri.parse(it.imageUri))
            imageUri = Uri.parse(it.imageUri)
        }

        btnChoose.setOnClickListener {
            pickImage.launch("image/*")
        }

        btnSave.setOnClickListener {
            val username = inputUsername.text.toString().trim()
            val caption = inputCaption.text.toString().trim()

            if (username.isEmpty() || caption.isEmpty() || imageUri == null) {
                Toast.makeText(requireContext(), "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newPost = Post(username, caption, imageUri.toString())
            onSave(newPost)
            dismiss()
        }

        return AlertDialog.Builder(requireContext())
            .setView(view)
            .create()
    }
}
