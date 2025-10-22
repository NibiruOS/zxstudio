package zx.studio.impl.ui

fun String.removeExtension(extension: String) = trim()
    .run {
        if (lowercase().endsWith(".$extension"))
            substring(0, length - extension.length - 1)
        else
            this
    }