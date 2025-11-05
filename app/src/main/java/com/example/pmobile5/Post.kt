package com.example.pmobile5

data class Post(
    var username: String,
    var profileImageResId: Int, // ID resource drawable untuk gambar profil
    var postImageResId: Int,    // ID resource drawable untuk gambar postingan
    var caption: String
)