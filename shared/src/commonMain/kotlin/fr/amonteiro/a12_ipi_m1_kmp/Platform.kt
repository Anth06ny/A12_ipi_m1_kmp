package fr.amonteiro.a12_ipi_m1_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
