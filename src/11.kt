import kotlin.math.sqrt
fun main(){
    try
    {
        println("Введите радиус окружности R:")
        var R = readln().toDouble()
        println("Введите сторону многоугольника a:")
        var a = readln().toDouble()

        if(R <= 0)
        {
          println("Радиус должен быть больше 0!")
            return
        }

        if(a <= 0)
        {
            println("Сторона должен быть больше 0!")
            return
        }

        if (a > 2 * R)
        {
            println("Сторона не может быть больше диаметра (2R = ${2 * R})!")
            return
        }

        var part = R * R - (a * a) / 4
        var root = sqrt(part)

        var b = (2 * R * R - 2 * R * root)
        println("Сторона нового многоугольника b = $b")
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }

}