/**
 * HANDWRITTEN
 *
 * Example: Apple
 *
 * ---
 *
 * - Tun Tun has 5 apples, and his friend Kyaw Kyaw has 7 more apples than Tom. How many apples does the two friends have in totals?
 *
 * @author https://github.com/thetforge
 */

fun main() {
    println("How many Apple does Tun Tun have?")
    val x = readln().toInt()
    println("Tun Tun: $x")
    println("How many Apple does Kyaw Kyaw have?")
    val y = x + readln().toInt()
    println("Kyaw Kyaw: $y")
    println("How many Apple both have?")
    val sum = x + y
    println("Total: $sum")
}