fun main(){
    try
    {
        println("Введи M: ")
        var m = readln().toInt()

        println("Введи число у M номера: ")
        var Mnum = readln().toInt()

        println("Введи N: ")
        var n = readln().toInt()

        println("Введи число у N номера: ")
        var Nnum = readln().toInt()

        if(m != 0 || n != 0)
        {
            if(m < n)
            {
                var count = n - m + 1
                var d = (Nnum - Mnum) / (n -m)
                var sum = (Mnum + Nnum) * count /2
                println("сумма членов от $m до $n = $sum")
                println("кол-во членов от $m до $n = $count")
            }
            else
            {
              println("M должно быть меньше N!!!!!!!!!!")
            }
        }

        else
        {
            println("M или N не должные быть равны нулю. ")
        }
    }
    catch (e:NumberFormatException)
    {
        println("Неверный формат данных")
    }
}