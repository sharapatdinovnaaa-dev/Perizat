fun main(){


    /*val a = readln().toInt()

    if(a >= 90) println("bahan` 5")
    else if( a >= 70) println(" bahan` 4")
    else if(a >= 60) println("bahan` 3")
    else(println("bahan` 2"))*/



    //30-esap

    /*val a = readln().toInt()

    if(a % 2 == 0) {
        if (a > 0 && a < 10) println("birlik jup san")
        if (a > 9 && a < 100) println("onliq jup san")
        if (a > 99 && a < 1000) println("juzlik jup san") }

    if(a % 2 == 1) {
        if (a > 0 && a < 10) println("birlik taq san")
        if (a > 9 && a < 100) println("onliq taq san")
        if (a > 99 && a < 1000) println("juzlik taq san") }*/


    //29-esap

    /*val a = readln().toInt()

     if(a > 0 && a % 2 == 1) println("on` taq san")
     else if(a < 0 && a % 2 == 0) println("teris jup san")
     else if(a > 0 && a % 2 == 0) println("on` jup san")
     else if(a < 0 && a % 2 == 1) println("teris taq san")

     else(println("san nolge ten`"))*/

    //28-esap

    /*val jil = readln().toInt()

    if((jil % 4 == 0 && jil % 100 != 0) || (jil % 400 == 0)) println("$jil jilda 366 kun bar")
    else println("$jil jilda 365 kun bar" )*/



    //27-esap

    /* val x = readln().toDouble()

     val y = if(x < 0){ 0 }
     else if(x % 2 == 0.0){1}
     else{-1 }

     println("$y")*/




    //26-esap
    /*val x = readln().toDouble()

    val y = if(x <= 0){ -x }
    else if(0 < x && x < 2){x*x}
    else(4)

    println("$y")*/



    //25-esap

    /*val x = readln().toDouble()

    val y = if(x > 2 || x < -2){ 2 * x }
    else(-3 * x)

    println("$y")*/




    // 24-esap
//    val x = readln().toDouble()
//
//    val y = if(x > 0){ 2 * Math.sin(x) }
//    else(x - 6)
//
//    println("$y")


    //23-esap
//    val x1 = readln().toInt()
//    val y1 = readln().toInt()
//    val x2 = readln().toInt()
//    val y2= readln().toInt()
//    val x3 = readln().toInt()
//    val y3 = readln().toInt()
//
//
//    val x4 = if(x1 == x2) x3
//    else if(x1 == x3) x2
//    else x1
//
//    val y4 = if(y1 == y2) y3
//    else if(y1 == y3) y2
//    else y1
//
//    println("tortinshi ushi $x4; $y4")



    //22-esap
    /*val x = readln().toInt()
    val y = readln().toInt()

    if(x > 0 && y > 0)println(" 1- sherek")
    else if(x < 0 && y > 0)println("2- sherek")
    else if(x < 0 && y < 0)println(" 3- sherek")
    else if(x > 0 && y < 0)println("4- sherek")
    */



// 14- esap
    /*val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    var max = a
    var min = b

    if(a < b && a < c){ min = a }
    if(c < b && c < b){ min = c }
    if(b > a && b > c){ max = b }
    if(c > a && c > b){ max = c}

    println(" $min; $max")*/


}