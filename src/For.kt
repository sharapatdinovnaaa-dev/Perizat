fun main(){

//40-esap
    /*
        val a = readln().toInt()
        val b = readln().toInt()


        for(i in a .. b){
            for(j in a .. i){
                print("$i")
            }
            println()
        }
    */

//39-esap
    /*
        val a = readln().toInt()
        val b = readln().toInt()


        for(i in a .. b){
            for(j in 1 .. i){
                print("$i")
            }
            println()
        }
    */

//38-esap

    /*  val n = readln().toInt()

       var s = 0.0
       var m = n

       for(i in 1 .. n) {
           var p = 1.0
           for (j in 1..m) {
               p *= i
           }
           m --
           s += p
       }
       println(s)
    */


//37-esap
    /*
        val n = readln().toInt()
        var s = 0

        for (i in 1..n) {
            var p = 1
            for (j in 1..i) {
                p *= i
            }
            s += p

            println(s)
        }
        println(s)
    */
//36-esap
    /*   val n = readln().toInt()
       val k = readln().toInt()
       var s = 0
       for (i in 1 .. n){
           var p = 1
          for(j in 1 .. k){
              p *= i
          }
       s += p
       }
    println(s)
    */


//35-esap
    /*
        val n = readln().toInt()
        var a1 = 1.0
        println(a1)
        var a2 = 2.0
        println(a2)
        var a3 = 3.0
        println(a3)

        for(k in 1 ..< n){
            var a = a1 + a2 - 2* a3
            println(a)

            a1 = a2
            a2 = a3
            a3 = a
        }
    */

//34-esap
    /*
        val n = readln().toInt()
        var a1 = 1
        println(a1)
        var a2 = 2
        println(a2)

        for(k in 1 ..< n){
            var a = (a2 + 2 * a1)/3
            println(a)

            a1 = a2
            a2 = a
        }

    */

//33-esap
    /*
        val n = readln().toInt()
        var F1 = 1.0
        var F2 = 1.0

        for(k in 1 ..< n){
            var F = F2 + F1
            println(F)
            F1 = F2
            F2 = F
        }

    */
//32-esap
    /*
        val n = readln().toInt()
        var a = 1.0 //a0
        println(a)

        for( k in 1 ..< n){
            var newA = (a + 1)/k
            a = newA
            println(a)
        }
        */
//31-esap
    /*
        val n = readln().toInt()
        var a = 2.0 //a0
        println(a)

        for( k in 1 ..< n){
            var newA = 2 + 1.0 / a
             a = newA
            println(a)
        }
        */

//30-esap
    /*
        val n = readln().toInt()
        val a = readln().toDouble()
        val b = readln().toDouble()

        val k = (b - a) / n
        var f = 1.0
        var last = a

        for(i in 1.. n) {
            last += k

            f = 1 - Math.sin(last)
        }

    println(f)

    */
//29-esap

    /*  val n = readln().toInt()
      val a = readln().toDouble()
      val b = readln().toDouble()

      val k = (b - a) / n
      var last = a
      for(i in 1.. n) {
          last += k


          println(last)
      }
    */
////////25-28-esaplardi shigariw shart emes///////////////
//24-esap

//    val n = readln().toInt()
//    val x = readln().toDouble()
//    var f = 1
//    var sum = 1.0
//
//    for(i in 1 .. n){
//        for(j in i + 1 .. 2 * i){
//            f *= j
//
//            sum += (-1.0).pow(i) * x.pow(2*i)/f
//        }
//    }
//    println(sum)


//23-esap
    /*

        val n = readln().toInt()
        val x = readln().toDouble()
        var f = 1
        var sum = 0.0

        for(i in 0 .. n){
            for(j in i + 1 .. 2 * i + 1){
                f *= j

                sum += (-1.0).pow(i) * x.pow(2*i +1)/f
            }
        }
        println(sum)*/


    //22-esap
    /*
        val n = readln().toInt()
        val x = readln().toDouble()

        var f = 1.0
        var sum = 1.0
        var c = 1.0

        for(i in 1 .. n){
            f *= i
            c *= x
            sum += c /(f)

        }
        println(sum)
    */
    //21-esap
    /*
    val n = readln().toInt()
    var sum = 1.0
    var f = 1.0

    for(i in 1 .. n){
        f *= i
        sum += 1/f
    }
    println(sum)

     */

    //20-esap
    /* val n = readln().toInt()

    var sum = 0.0
    var f = 1.0

    for(i in 1 .. n){
        f *= i
        sum += f
    }
    println(sum)*/


//19-esap
    /*
        val n = readln().toInt()

        var f = 1.0

        for(i in 1 .. n ){
            f *= i
        }
      println(f)

        */


//18-esap
    /* val n = readln().toInt()
     val a = readln().toDouble()
     var sum = 1.0
     var pow = 1.0

     for(i in 1 ..n) {
         pow *= a
         sum += Math.pow(-1.0, i + 1.0) * (i + 10)

     }
     println(sum)
    */

//17-esap
    /* val n = readln().toInt()
     val a = readln().toDouble()
     var sum = 1.0
     var pow = 1.0

     for(i in 1 ..n) {
         pow *= a
         sum += pow

         println(sum)

     }*/


//16-esap
    /*val n = readln().toInt()
    val a = readln().toDouble()
    var sum = 1.0

    for(i in 1 ..n) {
        sum *= a

        println(sum)

    }
    */


//15-esap
    /*
        val n = readln().toInt()
        val a = readln().toDouble()
        var sum = 1.0

        for(i in 1 ..n){
            sum *= a

        }
        println(sum)*/

//14-esap

    /*val n = readln().toInt()
    var sum = 0

    for(i in 1 .. n){

        sum += (2 * i -1)

        println(sum)
    }
    */

//13-esap
    /*
        val n = readln().toInt()
        var sum = 0.0

        for(i in 1 .. n){
            sum += Math.pow(-1.0, i + 1.0) * (i + 10)/10.0
        }
        println(sum)
        */

//12-esap

    /* val n = readln().toInt()
     var sum = 1.0

     for(i in 1 .. n){
         sum *= 1 + i/10.0
     }
     println(sum)
    */


//11-esap
    /*
        val n = readln().toInt()
        var S = 0.0


        for(i in 0 .. n){

            S += Math.pow((n + i.toDouble()), 2.0).toInt()

        }
        println(S)
    */
//10-esap

    /*val n = readln().toInt()
    var S = 0.0


    for(i in 1 .. n){
         S += 1.0 / i
        println(S)
    }
    */

//9-esap

    /*val a = readln().toInt()
    val b = readln().toInt()

    var sum = 0

    for(i in a .. b){

        sum += i * i
    }
    println(sum)*/


//8-esap

    /*val a = readln().toInt()
    val b = readln().toInt()
    var sum = 1
    for(i in a .. b){
        sum *= i
    }
    println(sum)*/


//7-esap

    /* val a = readln().toInt()
     val b = readln().toInt()
     var sum = 0
     for(i in a .. b){
         sum += i
     }
     println(sum)*/


//6-esap
    /*val a = readln().toDouble()


    for(i in 10 .. 20){
        if(i % 2 == 0)
        println("${i/10.0} kg konfet ${i * a /10.0}")
    }*/


//5-esap

    /* val a = readln().toDouble()


     for(i in 1 .. 10){
         println("${i/10.0} kg konfet ${i * a/10.0} sum")
     }*/


//4-esap


    /* val a = readln().toDouble()


     for(i in 1 .. 10){
         println("$i kg konfet ${i * a} sum")
     }*/


//3-esap

    /*val a = readln().toInt()
      val b = readln().toInt()
      var counter = 0

      for(i in b - 1 downTo a - 1 ){
          counter++

          println("$i , $counter")
      }*/


//2-esap

    /* val a = readln().toInt()
     val b = readln().toInt()
     var counter = 0

     for(i in a .. b){
         counter++
          println("$i , $counter")
     }*/


//1-esap


    /*val k = readln().toInt()
    val n = readln().toInt()

    for(i in 1 .. n){
        println(k)

        println("i = $i")
    }*/

}