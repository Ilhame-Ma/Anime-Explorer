package com.extra.opexplorer.data.model

import android.graphics.Bitmap
import com.google.firebase.firestore.IgnoreExtraProperties
import java.io.Serializable

@IgnoreExtraProperties
data class User(
    val uid: String = "",
    val username: String = "",
    val name: String = "",
    val description: String? = "",
    val email: String = "",
    val photoUrl: String? = "",
    @Transient
    var photoBitmap: Bitmap? = null
): Serializable

