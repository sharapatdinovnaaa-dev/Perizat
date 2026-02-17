fun main() {
    /*
    //1
    val a = readln().toInt()
    val b = readln().toInt()

    val s = Math.abs(a-b)
    println("araliq:$s")
    */
    /*
        //2
        val n = readln().toInt()
        var f = 1

        for (i in 1 .. n){
            f *= i
        }
        if (n < 1) println(1)
        println(f)
    */
    /*
        //3
        var balans = readln().toInt()
        val sum = readln().toInt()
        var i = 0
        while (balans < 10000) {
            balans += sum
            i++
        }
        println(i)
    */


    /*
    //4
    val a = readln().toInt()
    val b = readln().toInt()

    if (a - b < 5 && b - a < 5) println("Jaqin")
    else println("Uzaq")*/
    /*
        //5
        val a = readln().toInt()
        val b = readln().toInt()
        var d = 1

        for (i in 1 .. b){
            d *= a
        }
        println(d)
    */
    /*
    //6
    var a = readln().toInt()
    var b = readln().toInt()

    while (b > 0) {
        val c = b
        b = a % b
        a = c
    }
    println("${a * b / a}")
*/
    /*
    //7
    var n = readln().toInt()
    val N = n
    var a = 0
    var s = ""
    while (n > 0) {
        a = n % 10
        n /= 10
        s += a.toString()
    }
    val S = s.toInt() + N
    if (S % 2 == 0) {
        println("jup")
    }else{
        println("taq")
    }
    println("$S $N $s")
*/
    /*   //8
    val n = readln().toInt()
    for (i in 1..10) {
        println("$n * $i = ${n * i}")
    }*/

//9
    /*

    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()
    var min = a
    var max = a
    if (b < min) min = b
    if (c < min) min = c

    if (b > max) max = b
    if (c > max) max = c
    println("${(a + b + c) - (max + min)}")
    */

    /*
    //10
    val a = readln().toDouble()
    val b = readln().toDouble()
    val c = readln()

    val ans = when (c){
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        else -> false
    }
    println(ans)
    */
}