/**
 * HANDWRITTEN
 *
 * Task: The program should work as follows:
 *
 * ---
 * - Input your name: (name)
 * - Clone X99B
 * - Input your age: (age)
 * - 1
 * - Input your gender: (gender)
 * - Clanker
 * - Input your height: (height)
 * - 4'
 * - Input your weight: (weight)
 * - 1 ton
 * - Name: Clone X99B Age: 1 Gender: Clanker Height: 4' Weight: 1 ton
 */

fun main() {
    val nameInput = "What's your name?"
    val ageInput = "How old are you?"
    val genderInput = "What's your gender?"
    val heightInput = "How tall are you?"
    val weightInput = "What's your weight?"

    println(nameInput)
    val name = readln()
    println(ageInput)
    val age = readln()
    println(genderInput)
    val gender = readln()
    println(heightInput)
    val height = readln()
    println(weightInput)
    val weight = readln()

    println("Hello $name \uD83D\uDC4B. You are at $age years of age. You are $gender. You are $height tall. And you weight $weight. \n Nice to meet you.")
}