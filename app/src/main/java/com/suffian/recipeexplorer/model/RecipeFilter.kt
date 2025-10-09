package com.suffian.recipeexplorer.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
class RecipeFilter : Parcelable {
    val difficulty: String? = null;
    val mealType: List<String>? = null;
}
