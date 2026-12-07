// A made-up practice puzzle to check that Kotlin runs.
// Each line says which elf baked how many cookies.
import java.io.File

val lines = File("input_demo.txt").readText().trim().lines()

val cookies = mutableMapOf<String, Int>()
for (line in lines) {
    val (name, amount) = line.split(" ")
    cookies[name] = (cookies[name] ?: 0) + amount.toInt()
}

println("Total cookies: ${cookies.values.sum()}")            // 29
println("Baked the most: ${cookies.maxBy { it.value }.key}") // Holly
