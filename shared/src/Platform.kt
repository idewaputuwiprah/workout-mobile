package org.adit.myworkout

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
