package com.madept.datastorepreferenceapp.data.model

data class UserModel(
    val status: Int,
    val msg: String,
    val salt_token: String,
    val token: String,
    val email_id: String,
    val expirytime: String,
    val profile_image: String,
    val name: String,
    val user_id: Int,
    val authcode: String,
    val acc_verify_status: Int,
    val signup_type: Int,
    val first_time: Int,
    val update_profile: Int
)