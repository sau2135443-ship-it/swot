package swot

import kotlin.system.measureTimeMillis
import java.io.File

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        // Warmup
        val domains = listOf(
            "lreilly@stanford.edu",
            "lee@gmail.com",
            "test@sub.example.com",
            "student@mit.edu",
            "someone@ox.ac.uk",
            "bad@2011.cqut.edu.cn", // Stoplisted
            "random@unknown.com"
        )

        repeat(1000) {
            domains.forEach { isAcademic(it) }
        }

        val iterations = 10000
        val time = measureTimeMillis {
            repeat(iterations) {
                domains.forEach { isAcademic(it) }
            }
        }

        println("Time for ${iterations * domains.size} checks: ${time}ms")
    }
}
