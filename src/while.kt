import kotlin.math.abs

fun main() {
    /*
    //30
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    var countA = 0
    var x = a
    while (x >= c) {
        x -= c
        countA += 1
    }
    var countB = 0
    var y = b
    while (y >= c) {
        y -= c
        countB += 1
    }
    var result = 0
    for (i in 1..countA) {
        result += countB
    }
    println(result)
    */
    /*
    //29
    val e = readln().toDouble()

    var a1 = 1.0
    var a2 = 2.0
    var k = 2

    var prev = a2
    var curr = a2

    while (true){
        val next = (a1 + 2 * a2) / 3
        k++
        prev = a2
        curr = next
        if (abs(curr - prev) < e) {
            println("k=$k")
            println("a(k)=$curr")
            println("a(k-1)=$prev")
            break
        }
        a1 = a2
        a2 = next
    }
    */
    /*
    //28
    var aPrev = 2.0
    var e = readln().toDouble()
    var k = 1

    while (true){
        val aNext = 2 + 1 / aPrev
        if(abs(aNext - aPrev) < e) break

        aPrev = aNext
        k++
    }

    println(k)
    */

    /*
    //27
    var fFirst = 1
    var fSecond = 1
    var fLast = fFirst + fSecond //3

    val n = readln().toInt()
    var c1 = 3

    while (fLast < n) {
        fFirst = fSecond //1
        fSecond = fLast //2
        fLast = fFirst +fSecond //3

        c1++

        println(fLast)

    }

    if(fLast != n) println("Kiritilgan san fibonachi sani emes")
    else println(c1)
    */

    /*
    //27
    var fFirst = 1
    var fSecond = 1
    var k = 2

    val n = readln().toInt()

    while (fSecond < n) {
        val c = fSecond
        fSecond += fFirst
        fFirst = c
        k++
    }
    if (fSecond == n) println("$n saninin' xadi: $k")
    else println("bul san $n sanini' xadi bolmaydi")
    */
    /*
    //26
    var fFirst = 1
    var fSecond = 1
    var fLast = fFirst + fSecond //2


    val n = readln().toInt()

    while (fLast < n) {
        fFirst = fSecond //1
        fSecond = fLast //2
        fLast = fFirst + fSecond //3
    }
    println(fLast)

    if(fSecond < n) println("$n nan kishi aqirgi fibonachi $fSecond")
    else println("$n nan kishi aqirgi fibonachi $fFirst")
    */

    /*
    //25
    var fFirst = 1
    var fSecond = 1
    var fLast = fFirst + fSecond //2

    val n = readln().toInt()

    while (fLast <= n) {
        fFirst = fSecond //1
        fSecond = fLast //2
        fLast = fFirst + fSecond //3

        //println(fLast)
    }
    println(fLast)

     */
    /*
    //24

    var fFirst = 1
    var fSecond = 1
    var fLast = fFirst + fSecond //2

    val n = readln().toInt()

    while (fLast < n) {
        fFirst = fSecond //1
        fSecond = fLast //2
        fLast = fFirst + fSecond //3

        println(fLast)
    }
    if(n == fLast) println("has")
    else println("not")*/

    /*
        //23

        var a = readln().toInt()
        var b = readln().toInt()

        val c = a
        val d = b


        while (a != 0){
            val c = a
            a = b % a
            b = c

            println("$a, $b")
        }
        //Evklid formulasi

        println("En' u'lken bo'liwshi:$b")
        //EUUB(15, 10) 5
        //EKUE(15, 10) 30

        //euub * ekue = a * b

    //    val e = c * d / a
    //
    //    println(e)


        var max = a
        var min = b
        if(a < b){
            max = b
            min = a
        }

        if(max % min == 0) {
            println(min)
        } else {
            var i = 2
            var ans = 1
            while (i <= min){
                if(a % i == 0 && b % i == 0){
                    ans = i
                }
                i++

                println(i)
            }

            println(ans)
        }
        */
    /*
    //23
    var a = readln().toInt()
    var b = readln().toInt()

    while (b != 0){
        val c = b
        b = a % b
        a = c
    }
    println("En' u'lken bo'liwshi:$a")

     */
    /*
    //22
    val n = readln().toInt()
    val m = Math.sqrt(n.toDouble()).toInt()

    var c = true

    var i = 2
    while(m >= i){
        if(n % i == 0){
            c = false
            break
        }
        i++

    }

    if(c) println("apiwayi san")
    else println("apiwayi san emes")

     */

    /*
    //21
    var n = readln().toInt()
    var c = 0

    while (n > 0){
        val q = n % 10
        if (q % 2 == 1) c++
        n /= 10
    }
    if (c > 0) println("$c dana taq san bar")
    else println("joq")

     */
    //20
    /*
    //1-usil
    var n = readln().toInt()
    var count = 0
    while (n > 0){
        val qaldiq = n % 10
        if (qaldiq == 2) count++
        n /= 10
    }
    if (count > 0) println("$count dana 2 bar")
    else println("joq")
    */
    /*
    //2-usil
    var n = readln().toInt()
    var count = false //Boolean true false
    while (n > 0){
        val qaldiq = n % 10
        if (qaldiq == 2) count = true
        n /= 10
    }
    if (count) println("2 bar")
    else println("joq")

     */
    /*
    //19
    var n = readln().toInt()

    var sum = 0
    var count = 0

    while (n > 0){
        val qaldiq = n % 10
        sum += qaldiq
        count++
        n /= 10
    }
    println("jiyindisi:$sum , cifri:$count ")

     */
    /*
    //18
    var n = readln().toInt()
    var keri = 0

    while (n > 0) {
        val qaldiq = n % 10
        keri = keri * 10 + qaldiq
        n /= 10
    }
    println("Keri san: $keri")


     */
    /*
    //17
    val n = readln().toInt()
    val m = readln().toInt()
    var c = n
    var bolek = 0

    while (c > m){
        c -= m
        bolek++
    }
    println(bolek)
    println("$n % $m = $c")
     */
    /*
    //16
    val p = readln().toDouble()

    var kun = 1
    var araliq = 10.0
    var jami = 0.0


    while (jami <= 200){
        araliq *= (1 + p / 100)
        jami += araliq
        kun++
    }
    println("jami kunler:$kun, juwirgan araliq:$jami km")

     */
    /*
    //15
    val s = readln().toDouble()
    val p = readln().toDouble()
    var k = s
    var m = 0

    while (k <= 2 * s){
        k += k * p / 100
        m++
    }
    println("ay:$m, summa:$k")

     */
    /*
    //14

    val n = readln().toDouble()
    var k = 0
    var s = 0.0

    while (s + 1.0/(k + 1) <= n){
        k++
        s += 1.0 / k
        println("$k, s=$s")
    }
    println(k)

     */

    /*
    //13

    val n = readln().toDouble()
    var k = 0
    var s = 0.0

    while (s < n){
        k++
        s += 1.0 / k
        println("$k, s=$s")
    }
    println(k)

     */
    /*
    //12
    val n = readln().toInt()
    var k = 0
    var s = 0

    while (s + (k + 1) <= n){
        k++
        s += k
        println("$k, s=$s")
    }
    println(k)

     */
    /*
    //11
    val n = readln().toInt()
    var k = 0
    var s = 0

    while (s < n){
        k++
        s += k
        println("$k, s=$s")
    }
    println(k)
    */
    /*
    //10
    val n = readln().toInt()
    var p = 1
    var c = 0

    while (p * 3 <= n){
        p *= 3
        c++
    }
    println("$p, $c")

     */
    /*
    //9
    val n = readln().toInt()
    var p = 1
    var c = 0

    while (p <= n){
        p *= 3
        c++
    }
    println("$p, $c")
     */
    /*
    //8
    val n = readln().toInt()
    var k = 0

    while ((k+1) * (k+1) <= n){
        k++
    }
    println("k=$k")

     */
    /*
    //7
    val n = readln().toInt()
    var k = 1

    while (k * k <= n){
        k++
    }
    println("k=$k")

     */
    /*
    //6
    val n = readln().toInt()
    var ans = 1
    var m = n

    while (m > 0){
        ans *= m
        m -= 2
    }
    println("$ans")

     */
    /*
    //5
    val n = readln().toInt()
    var k = 1
    var count = 0

    while (k < n){
        k *= 2
        count++
    }
    if (k==n) println("ekinin darejesi $count")
    else println(false)

     */
    /*
    //4
    val n = readln().toInt()
    var c = 1

    while (c < n){
        c*=3
    }
    if (c==n) println(true)
    else println(false)

     */
    /*
    //3
    val N = readln().toInt()
    val K = readln().toInt()
    var M = N
    var bolek = 0

    while (M > K){
        M -= K
        bolek++
    }
    println(M)
    println(bolek)

     */
    /*
    //1,2
    val a = readln().toInt()
    val b = readln().toInt()
    // a % b
    //a / b
    var c = a
    var bolek = 0
    while(c > b){
        c -= b
        bolek++
        println(".")
    }

    println("$a % $b = $c")

    println("$a / $b = $bolek")

     */

}
