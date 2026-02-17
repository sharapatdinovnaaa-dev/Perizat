import kotlin.math.pow

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*
    //19
    print("Jildi kiritin: ")
    val year = readln().toInt()
    val baza = 1984

    val colorIndex = ((year - baza) % 10 + 10) % 10
    val animalIndex = ((year - baza) % 12 + 12) % 12

    val color = when (colorIndex) {
        0, 1 -> "Jasil"
        2, 3 -> "Qizil"
        4, 5 -> "Sari"
        6, 7 -> "Aq"
        8, 9 -> "Qara"
        else -> ""
    }

    val animal = when (animalIndex) {
        0 -> "tishqan"
        1 -> "siyir"
        2 -> "jolbars"
        3 -> "qoyan"
        4 -> "ajdarha"
        5 -> "jilan"
        6 -> "at"
        7 -> "qoy"
        8 -> "maymil"
        9 -> "tawiq"
        10 -> "iyt"
        11 -> "dongiz"
        else -> ""
    }
    println("$year-jil — $color $animal jili")
*/
    /*
    //18
    print("san kirit(100-999): ") //123
    val n=readln().toInt()
    val birlik=n%10 //3
    val onliq=(n/10)%10 //2
    val juzlik=n/100 //1

    var num=when(juzlik){
        1->"one hundred"
        2->"two hundred"
        3->"three hundred"
        4->"four hundred"
        5->"five hundred"
        6->"six hundred"
        7->"seven hundred"
        8->"eight hundred"
        9-> "nine hundred"
        else -> ""
    }
    num+=when(onliq){
        0->""
        1->when(birlik){
            0->" ten"
            1->" eleven"
            2->" twelve"
            3->" thirteen"
            4->" fourteen"
            5->" fifteen"
            6->" sixteen"
            7->" seventeen"
            8->" eighteen"
            9->" nineteen"
            else -> ""
        }
        2->" twenty"
        3->" thirty"
        4->" forty"
        5->" fifty"
        6-> " sixty"
        else -> ""
    }
    if (onliq != 1){
    num+=when(birlik){
        1->" one"
        2->" two"
        3->" three"
        4->" four"
        5->" five"
        6->" six"
        7->" seven"
        8->" eight"
        9-> " nine"
        else -> ""
        }
    }
    println(num)

     */
    /*
    //17
    print("san kirit(10-40): ")
    val n=readln().toInt()
    val birlik=n%10
    val onliq=n/10

    var num=when(onliq){
        1->"on"
        2->"jigirma"
        3->"otiz"
        else -> "qiriq"
    }
    num+=when(birlik){
        1->" bir masele"
        2->" eki masele"
        3->" ush mesele"
        4->" tort masele"
        5->" bes masele"
        6->" alti masele"
        7->" jeti masele"
        8->" segiz masele"
        else -> " togiz masele"
    }

   // num += " masele"
    println(num)

     */
    /*
    //16
    print("san kirit(20-69): ")
    val n=readln().toInt()
    val birlik=n%10
    val onliq=n/10

    var jas=when(onliq){
        2->"twenty"
        3->"thirty"
        4->"forty"
        5->"fifty"
        else -> "sixty"
    }
    jas+=when(birlik){
        1->" one"
        2->" two"
        3->" three"
        4->" four"
        5->" five"
        6->" six"
        7->" seven"
        8->" eight"
        else -> " nine"
    }
    println(jas)

     */
    /*
    //15
    val N=readln().toInt()
    val M=readln().toInt()

    val k1=when(N){
        6->"alti"
        7->"jeti"
        8->"segiz"
        9->"togiz"
        10->"on"
        11->"valet"
        12->"dama"
        13->"qirol"
        14->"tuz"
        else ->"Error"
    }
    val k2=when(M){
        1->"g'isht"
        2->"olma"
        3->"chillak"
        4->"qarg'a"
        else -> "Error"
    }
    println("$k1 $k2")

     */
    /*
    //14
    val input=readln().toDouble()
    val k=readln().toInt()

    val a=when(k){
        1->input //a
        2->input * 6 / Math.sqrt(3.0) //r1 -> a=r1*6/sqrt3
        3->input * 3 / Math.sqrt(3.0) //r2 -> a=r2*3/sqrt3
        else -> Math.sqrt(4 * input / Math.sqrt(3.0)) //s -> sqrt(4*s/sqrt3)
    }
    val r1=a * Math.sqrt(3.0)/6
    val r2=2*r1
    val s=a.pow(2)* Math.sqrt(3.0)/4

    when(k){
        1 -> {
            println("r1 = $r1, r2 = $r2, s = $s")
        }
        2 -> {
            println("a = $a, r2 = $r2, s = $s")
        }
        3 -> {
            println(" a = $a, r1 = $r1, s = $s")
        }
        4 -> {
            println("a = $a, r1 = $r1, r2 = $r2")
        }
    }

     */
    /*
    //13
    val input=readln().toDouble()
    val k=readln().toInt()

    val a=when(k){
        1->input //katet
        2->input / Math.sqrt(2.0)
        3->input*2/ Math.sqrt(2.0)
        else -> Math.sqrt(2*input)
    }
    val c=a * Math.sqrt(2.0)
    val h=c/2
    val s=(c*h)/2

    when(k){
        1 -> {
            println("h = $c, h = $h, s = $s")
        }
        2 -> {
            println("a = $a, h = $h, s = $s")
        }
        3 -> {
            println(" a = $a, c = $c, s = $s")
        }
        4 -> {
            println("a = $a, c = $c, h = $h")
        }
    }

     */

    /*
    //12
    val input = readln().toDouble()
    val k = readln().toInt()
    val pi = 3.14

    val r = when(k){
        1 -> input //radius
        2 -> input / 2
        3 -> input/(2*pi)
        else -> input/(Math.sqrt(input)/ pi)
    }

    val d = r *2
    val l = 2 * pi * r
    val s = pi * r * r

    when(k){
        1 -> {
            println("d = $d, l = $l, s = $s")
        }
        2 -> {
            println("r = $r, l = $l, s = $s")
        }
        3 -> {
            println(" r = $r, d = $d, s = $s")
        }
        4 -> {
            println("r = $r, d = $d, l = $l")
        }
    }
*/

    /*
    //11
    val c = readln()
    val k1 = readln().toInt()
    val k2 = readln().toInt()

    val next=when (c) {
        "s" -> {
            when (k1) {
                0 -> "shigis"
                1 -> "batıs"
                else -> "qubla"
            }
        }

        "j" -> {
            when (k1) {
                0 -> "batis"
                1 -> "shıǵıs"
                else -> "arqa"
            }
        }

        "q" -> {
            when (k1) {
                0 -> "qubla"
                1 -> "arqa"
                else -> "batis"
            }
        }

        "g" -> {
            when (k1) {
                0 -> "arqa"
                1 -> "qubla"
                else -> "shigis"
            }
        }
        else -> "error"
    }
    when (next){

        "arqa" -> {
            when (k2) {
                0 -> println("shigis")
                1 -> println("batıs")
                else -> println("qubla")
            }
        }

        "qubla" -> {
            when (k2) {
                0 -> println("batis")
                1 -> println("shıǵıs")
                else -> println("arqa")
            }
        }

        "shigis" -> {
            when (k2) {
                0 -> println("qubla")
                1 -> println("arqa")
                else -> println("batis")
            }
        }

        "batis" -> {
            when (k2) {
                0 -> println("arqa")
                1 -> println("qubla")
                else -> println("shigis")
            }
        }
        else -> println("Error")
    }
*/
    /*
    //10
    val y = readln().toString()
    val k = readln().toInt()

    when (y) {
        "s" -> {
            when (k) {
                0 -> println("arqa")
                1 -> println("batıs")
                2 -> println("shıǵıs")
            }
        }

        "j" -> {
            when (k) {
                0 -> println("qubla")
                1 -> println("shıǵıs")
                2 -> println("batıs")
            }
        }

        "q" -> {
            when (k) {
                0 -> println("shıǵıs")
                1 -> println("arqa")
                2 -> println("qubla")
            }
        }

        "g" -> {
            when (k) {
                0 -> println("batıs")
                1 -> println("qubla")
                2 -> println("shıǵıs")
            }
        }
    }

     */
/*
    //9
    val d = readln().toInt()
    var m = readln().toInt()

    val day = when (m) {
        1, 3, 5, 7, 8, 10, 12 -> {
            if (d < 31) {
                d+1
            } else if (d == 31) {
                m += 1
                1
            } else 0
        }

        2 -> {
            if (d < 28) {
                d+1
            } else if (d == 28) {
                m += 1
                1
            } else 0
        }

        4, 6, 9, 11 -> {
            if (d < 30) {
                d+1
            } else if (d == 30) {
                m += 1
                1
            } else 0
        }

        else -> 0
    }

    if (m == 13) m = 1

    if (day != 0) {
        val month = when (m) {
            1 -> "january"
            2 -> "february"
            3 -> "march"
            4 -> "april"
            5 -> "may"
            6 -> "june"
            7 -> "july"
            8 -> "avgust"
            9 -> "september"
            10 -> "october"
            11 -> "november"
            12 -> "december"

            else -> "Naduris sane kiritildi"
            }
          println("$day, $month")
     } else println(0)
*/


    //8-esap
    /*
        val m = readln().toInt()
        val d = readln().toInt()

        var day = when(m){
            2->{
                if(d < 29){
                    "$d -"
                }else{
                    ""
                }
            }
            1, 3, 5, 7, 8, 10, 12->{
                if(d < 32){
                    "$d -"
                }else{
                    ""
                }
            }
            else -> {
                if (d < 31){
                    "$d -"
                }else{
                    ""
                }
            }
        }

        if(day != ""){
            day += when(m){
                1 -> {
                    "january"
                }
                2 -> {
                    "february"
                }
                3 -> {
                    "march"
                }
                4 -> {
                    "april"
                }
                5 -> {
                    "may"
                }
                6 -> {
                    "june"
                }
                7 -> {
                    "july"
                }
                8 -> {
                    "august"
                }
                9 -> {
                    "september"
                }
                10 -> {
                    "oktober"
                }
                11 -> {
                    "november"
                }
                12 -> {
                    "december"
                }
                else -> {
                    "enter numbers 1 to 12"
                }

            }
            println(day)
        }else{
            println("")
        }
    */

    //7- esap
    /*
    val a = readln().toDouble()

    val b = when(readln().toInt()){
        1 -> a
        2 -> a * 1000000
        3 -> a * 1000
        4 -> a / 1000
        5 -> a / 100

        else -> "enter numbers 1 to 5"
    }
    println(b)
*/

    //6-esap
    /*
      val a = readln().toDouble()

      val b = when(readln().toInt()){
          1 -> a / 10
          2 -> a * 1000
          3 -> a
          4 -> a / 1000
          5 -> a / 100

          else -> "enter numbers 1 to 5"
      }
      println(b)

  */


    //5-esap
    /*
    val b = readln().toInt()
    val a = readln().toDouble()

    val c = when( readln().toInt()){
        1 -> a + b
        2 -> a - b
        3 -> a / b
        4 -> a * b
        else -> "wrong"
    }
    println(c)
    */


    //4-esap
    /*
        val month = when(readln().toInt()){
            4, 6, 9, 11-> "30 day"
            1, 3, 5, 7, 8, 10, 12 -> "31 day"
            2 -> "28 or 29 day"

            else -> "enter numbers 1 to 12"
        }
        println(month)

        */

    //3-esap
    /*
        val month = when(readln().toInt()){
            1, 2 , 12 -> "winter"
            3 , 4, 5 -> "spring"
            6, 7, 8 -> "summer"
            9, 10, 11 -> "autumn"

            else -> "enter numbers 1 to 12"
        }
        println(month)
    */



    //2- esap
    /*
        val grades = when(readln().toInt()){
            1 -> "jaman"
            2 -> "qaniqarsiz"
            3 -> "qaniqarli"
            4 -> "jaqsi"
            5 -> "zor"

            else -> "enter numbers 1 to 5"
        }
     println(grades)
    */

    //1-esap

    /*val day = when(readln().toInt()){
        1 -> "monday"
        2 -> "tuesday"
        3 -> "wednesday"
        4 -> "thursday"
        5 -> "friday"
        6 -> "saturday"
        7 -> "sunday"
        else -> "enter numbers 1 to 7"
    }
    println(day)*/


}