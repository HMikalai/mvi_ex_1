package com.hembitski.mviexample1.presentation.ui.compose

import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Small phone", widthDp = 320, heightDp = 568)
@Preview(name = "Medium phone", widthDp = 360, heightDp = 740)
@Preview(name = "Large phone", widthDp = 411, heightDp = 891)
@Preview(name = "Phablet", widthDp = 480, heightDp = 960)
@Preview(name = "Foldable", widthDp = 673, heightDp = 841)
@Preview(name = "Tablet 7\"", widthDp = 600, heightDp = 960)
@Preview(name = "Tablet 10\"", widthDp = 800, heightDp = 1280)
annotation class ScreenPreview

@Preview(name = "Small phone", widthDp = 320, heightDp = 568)
@Preview(name = "Medium phone", widthDp = 360, heightDp = 740)
@Preview(name = "Large phone", widthDp = 411, heightDp = 891)
annotation class ScreenPreviewPhone
