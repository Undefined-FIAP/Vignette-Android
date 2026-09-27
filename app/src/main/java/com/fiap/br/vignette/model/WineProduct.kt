package com.fiap.br.vignette.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class WineProduct(
    @field:StringRes val nameRes: Int,
    @field:StringRes val detailRes: Int,
    @field:StringRes val priceRes: Int,
    @field:DrawableRes val imageRes: Int,
    val tagRes: List<Int>
)
