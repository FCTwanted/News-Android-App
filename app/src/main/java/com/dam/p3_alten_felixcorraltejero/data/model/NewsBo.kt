package com.dam.p3_alten_felixcorraltejero.data.model

data class NewsBo(
    val id: String,
    val title: String,
    val description: String,
    val author: AuthorBo,
    val content: String,
    val readTime: String,
    val interests: List<InterestBo>,
    val imageUrl: String,
    val publishDate: String
)
