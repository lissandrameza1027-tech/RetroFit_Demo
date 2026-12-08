package udg.cuvalles.retrofit_demo

import com.google.gson.annotations.SerializedName

data class ApiItem(
    val id: Int = 0,
    @SerializedName(value = "title", alternate = ["name"])
    val title: String = "",
    @SerializedName(value = "description", alternate = ["body", "subtitle"])
    val description: String = ""
)