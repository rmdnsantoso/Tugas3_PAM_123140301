package pam.tugas3.romadhon

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform