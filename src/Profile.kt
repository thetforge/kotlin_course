/**
 * HANDWRITTEN
 *
 * Task: Profile
 *
 * ---
 * - The program should ask user for their name.
 * - The user enters the name, and the program prints it to the screen.
 * - After that, the program should ask the user for their age.
 * - The user enters the age, and the program prints it to the console.
 *
 * @author https://github.com/thetforge
 */
// 10:51

fun main() {
    val inputName = "Input your name"
    val askAge = "How old are you?"

    println(inputName)
    var name = readln()
    println("Your name is ${name}. \n ---")
    println(askAge)
    var age = readln().toInt()
    println("You are $age years old.")
}