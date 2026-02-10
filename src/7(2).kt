import kotlin.math.*
fun main(){
    try
    {
        println("Введи x:")
        var x = readln().toDouble()
        println("Введи y:")
        var y = readln().toDouble()
        println("Введи z:")
        var z = readln().toDouble()

        var numA = 3 + exp(y - 1)
        var A = 1 + x * x * abs(y - tan(z))
        var a = numA / A

        var dif = y - x
        var b = 1 + abs(dif) + (dif * dif) / 2 + (abs(dif) * abs(dif) * abs(dif)) / 3

        println("a = $a")
        println("b = $b")
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }

}