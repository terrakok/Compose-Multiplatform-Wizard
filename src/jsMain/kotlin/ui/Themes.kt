package ui

import mui.material.PaletteMode.Companion.dark
import mui.material.PaletteMode.Companion.light
import mui.material.styles.PaletteOptions
import mui.material.styles.ThemeOptions

object Themes {
    val Light = createTheme(
        ThemeOptions(palette = PaletteOptions(mode = light))
    )

    val Dark = createTheme(
        ThemeOptions(palette = PaletteOptions(mode = dark))
    )
}
