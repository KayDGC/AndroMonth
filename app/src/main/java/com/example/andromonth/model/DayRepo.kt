package com.example.andromonth.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.andromonth.R

data class DIA(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val descRes: Int
)

object DayRepo {
    val days = listOf(
        DIA(R.drawable.img0, R.string.title0, R.string.desc0),
        DIA(R.drawable.img0, R.string.title1, R.string.desc1),
        DIA(R.drawable.img0, R.string.title2, R.string.desc2),
        DIA(R.drawable.img0, R.string.title3, R.string.desc3),
        DIA(R.drawable.img0, R.string.title4, R.string.desc4),
        DIA(R.drawable.img0, R.string.title5, R.string.desc5),
        DIA(R.drawable.img0, R.string.title6, R.string.desc6),
        DIA(R.drawable.img0, R.string.title7, R.string.desc7),
        DIA(R.drawable.img0, R.string.title8, R.string.desc8),
        DIA(R.drawable.img0, R.string.title9, R.string.desc9),
        DIA(R.drawable.img0, R.string.title10, R.string.desc10),
        DIA(R.drawable.img0, R.string.title11, R.string.desc11),
        DIA(R.drawable.img0, R.string.title12, R.string.desc12),
        DIA(R.drawable.img0, R.string.title13, R.string.desc13),
        DIA(R.drawable.img0, R.string.title14, R.string.desc14),
        DIA(R.drawable.img0, R.string.title15, R.string.desc15),
        DIA(R.drawable.img0, R.string.title16, R.string.desc16),
        DIA(R.drawable.img0, R.string.title17, R.string.desc17),
        DIA(R.drawable.img0, R.string.title18, R.string.desc18),
        DIA(R.drawable.img0, R.string.title19, R.string.desc19),
        DIA(R.drawable.img0, R.string.title20, R.string.desc20),
        DIA(R.drawable.img0, R.string.title21, R.string.desc21),
        DIA(R.drawable.img0, R.string.title22, R.string.desc22),
        DIA(R.drawable.img0, R.string.title23, R.string.desc23),
        DIA(R.drawable.img0, R.string.title24, R.string.desc24),
        DIA(R.drawable.img0, R.string.title25, R.string.desc25),
        DIA(R.drawable.img0, R.string.title26, R.string.desc26),
        DIA(R.drawable.img0, R.string.title27, R.string.desc27),
        DIA(R.drawable.img0, R.string.title28, R.string.desc28),
        DIA(R.drawable.img0, R.string.title29, R.string.desc29)
    )
}