import java.util.Scanner

fun main (){
    val input = Scanner(System.`in`)
    ////////////////////////////////////////

    /*
    //28
    var n = input.nextInt()

    var ansCount = 0
    var currCount = 0

    var ansIndex = 0
    var currIndex = 0

    var last = -1
    repeat(n) {
        val x = input.nextInt()

        if(it == 0 || (last != x && x == 0)){
            if(currCount >= ansIndex){
                ansCount = currCount
                ansIndex = currIndex
            }
            currCount = 0
            currIndex = 0
        } else if(x == 1){
            if(last == x) currCount++
            else {
                currCount = 1
                currIndex = it
            }
        }
        last = x
    }
    if(currCount >= ansIndex){
        ansCount = currCount
        ansIndex = currIndex
    }
    println("$ansIndex $ansCount")
    */
    /*
    //27
    var max = Int.MIN_VALUE
    var counter = 0
    var last = -1
    var startIndex = -1
    var currentIndex = -1

    repeat(input.nextInt()) {
        val x = input.nextInt()

        if (it == 0 || last != x) {
            if (max < counter) {
                max = counter
                startIndex = currentIndex
            }
                currentIndex = it
                counter = 1
            }else{
                counter++
        }
        last = x
    }
    if (max < counter) {
        max = counter
        startIndex = currentIndex
    }
    println("start:$startIndex, sani:$max")
    */
    /*
    //26
    val n = input.nextInt()
    var ans = -1
    var res = 1
    var i = 0
    repeat(n) {
        val x = input.nextInt()

        if (it != 0) {
            ans = x
            if (ans % 2 == 0 && res % 2 == 0) {
                i++
            }
            else 0
        }
        res = x
    }
    println("$i danajup sanlar toplami bar")
    */
    /*
    //25
    var min = Int.MAX_VALUE
    var i1 = 0
    var i2 = 0
    var last = 0

    repeat(input.nextInt()){
        val x = input.nextInt()

        if (it != 0){
            last *= x

            if (last < min){
                min = last
                i2 = it + 1
                i1 = it
            }
        }
        last = x
    }
    println("i1 = $i1, i2 = $i2")
    */
    /*
    //24
    var max = Int.MIN_VALUE
    var last = 0

    repeat(input.nextInt()){
        val x = input.nextInt()

        if (it != 0){
            last += x

            if (last > max) max = last
        }
        last = x
    }
    println(max)
    */
    /*
    //23
    var max1 = Int.MIN_VALUE
    var max2 = max1
    var max3 = max2

    repeat(input.nextInt()){
        val x = input.nextInt()

        if (x > max1){
            max3 = max2
            max2 = max1
            max1 = x
        } else if (x > max2){
            max3 = max2
            max2 = x
        } else if (x > max3)
            max3 = x
    }
    println("$max1, $max2, $max3")
    */
    /*
    //22
    var min1 = Int.MAX_VALUE
    var min2 = min1

    repeat(input.nextInt()){
        val x = input.nextInt()

        if (x < min1){
            min2 = min1
            min1 = x
        }
        else if (x < min2){
            min2 = x
        }
    }
    println("$min1, $min2")
    */
    /*
    //21
    val n = input.nextInt()

    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    var countmin = 0
    var countmax = 0
    var sum = 0

    repeat(n){
        val x = input.nextInt()

        if(x < min) {
            min = x
            countmin = 1
        }else if (x == min)
            countmin++

        if(x > max) {
            max = x
            countmax = 1
        }else if (x == max)
            countmax++

        sum += x
    }
    val ortasha = ((sum - countmin * min - countmax * max) / (n - countmin + countmax))
    println(ortasha)
    */
    /*
    //20
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var counter1 = 0
    var counter2 = 0

    repeat(n){
        val x = input.nextInt()

        if(x < min) {
            min = x
            counter1 = 1
        }else if (x == min)
            counter1 ++

        if(x > max) {
            max = x
            counter2 = 1
        }else if (x == max)
            counter2++
    }
    println("$counter1 dana kishi extremal san bar")
    println("$counter2 dana u'lken extremal san bar")
    */
    /*
    //19
    val n = input.nextInt()

    var min = Int.MAX_VALUE
    var counter = 0

    repeat(n){
        val x = input.nextInt()

        if (x < min) {
            min = x
            counter = 1
        }else if (x == min)
            counter++
    }
    println("$min, $counter")
    */
    /*
    //18
    val n = input.nextInt()

    var max = Int.MIN_VALUE
    var maxIndex1 = 0
    var maxIndex2 = 0

    repeat(n){
        val x = input.nextInt()
        if (max < x) max = x
        maxIndex1 = it

        if (x == max){
            maxIndex2 = it
        }
        println("$maxIndex1, $maxIndex2 ")
    }
    println(maxIndex2 - maxIndex1 - 1)
    */
    /*
    //17
    val n = input.nextInt()

    var max = Int.MIN_VALUE
    var maxIndex = -1

    repeat(n) {
        val x = input.nextInt()

        if (x > max){
            max = x
            maxIndex = it + 1
        }
    }
    println(n - maxIndex)
    */
    /*
    //16
    val n = input.nextInt()

    var min = Int.MAX_VALUE
    var minIndex = -1

    repeat(n) {
        val x = input.nextInt()

        if (x < min){
            min = x
            minIndex = it
        }
    }
    println(minIndex)
    */
    /*
    //15
    val b = input.nextInt()
    val c = input.nextInt()

    var max = Int.MIN_VALUE

    for(i in 1 .. 10) {
        val x = input.nextInt()

        if (x > b && x > max && c > x){
            max = x
        }
    }
    if (max == Int.MIN_VALUE)println(0)
    else println(max)
    */
    /*
    //14
    val b = input.nextInt()

    var min = Int.MAX_VALUE
    var s = 0

    for(i in 1 .. 10) {
        val x = input.nextInt()

        if ((b < x) && (x < min)) {
            min = x
            s = i
        }
    }
    if (min == Int.MAX_VALUE)println(0)
    else println(s)
    */
    /*
    //13
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var maxIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x > max) {
            max = x
            if (x % 2 == 1) {
                maxIndex = it + 1
            } else println(0)
        }
    }
    println(maxIndex)
    */
    /*
    //12
    var min = Int.MAX_VALUE

    val n = input.nextInt()

    var minIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x < min) {
            min = x
            if (x > 0) {
                minIndex = it + 1
            }
            else println(0)
        }
    }
    println(minIndex)
    */
    /*
    //11
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var minIndex = 0
    var maxIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x <= min ) {
            min = x
            minIndex = it + 1
        }

        if (x > max) {
            max = x
            maxIndex = it + 1
        }
    }
    if (maxIndex > minIndex) println(maxIndex)
    else println(minIndex)
    */
    /*
    //10
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var minIndex = 0
    var maxIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x <= min ) {
            min = x
            minIndex = it + 1
        }

        if (x > max) {
            max = x
            maxIndex = it + 1
        }
    }
    if (maxIndex > minIndex) println(minIndex)
    else println(maxIndex)
    */
    /*
    //9
    var max1 = Int.MIN_VALUE
    var max2 = Int.MIN_VALUE

    val n = input.nextInt()

    var max1Index = 0
    var max2Index = 0

    repeat(n){
        val x = input.nextInt()

        if (x >= max1 ) {
            max1 = x
            max1Index = it + 1
        }

        if (x > max2) {
            max2 = x
            max2Index = it + 1
        }
    }
    println("$max1Index, $max2Index")
    */
    /*
    //8
    var min1 = Int.MAX_VALUE
    var min2 = Int.MAX_VALUE

    val n = input.nextInt()

    var min1Index = 0
    var min2Index = 0

    repeat(n){
        val x = input.nextInt()

        if (x <= min1 ) {
            min1 = x
            min1Index = it + 1
        }

        if (x < min2) {
            min2 = x
            min2Index = it + 1
        }
    }
    println("$min1Index, $min2Index")
    */
    /*
    //7
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var minIndex = 0
    var maxIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x <= min ) {
            min = x
            minIndex = it + 1
        }

        if (x > max) {
            max = x
            maxIndex = it + 1
        }
    }
    println("$maxIndex, $minIndex")
    */
    /*
    //6
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE

    val n = input.nextInt()

    var minIndex = 0
    var maxIndex = 0

    repeat(n){
        val x = input.nextInt()

        if (x < min ) {
            min = x
            minIndex = it + 1
        }

        if (x >= max) {
            max = x
            maxIndex = it + 1
        }
    }
    println("$minIndex, $maxIndex")
    */
    /*
    //5
    val n = input.nextInt()

    var max = Double.MIN_VALUE

    repeat(n){
        val m = input.nextDouble()
        val v = input.nextDouble()

        if (v != 0.0) {
            val t = m / v
            if (t > max) max = t
        }
    }
    println("max:$max")
    */
    /*
    //4
    val n = input.nextInt()

    var min = Int.MAX_VALUE
    var minIndex = 0

    repeat(n) {
        val x = input.nextInt()

        if (x < min) {
            min = x
            minIndex = it + 1
        }
    }
    println("$min, $minIndex")
    */
    /*
    //3
    val n = input.nextInt()

    var max = Int.MIN_VALUE

    repeat(n){
        val a = input.nextInt()
        val b = input.nextInt()

        val p = 2 * (a + b)

        if (p > max) max = p
    }
    println(max)
    */
    /*
    //2
    val n = input.nextInt()

    var min = Int.MAX_VALUE

    repeat(n){
        val a = input.nextInt()
        val b = input.nextInt()

        val s = a * b

        if (s < min) min = s
    }
    println(min)
    */
    /*
    //1
    val n = input.nextInt()

   *//* for(i in 1..n){
        val x = input.nextInt()
    }*//*

    // int  - 2^31 ...0.. 2^31 - 1

    var max = Int.MIN_VALUE
    var min = Integer.MAX_VALUE

    repeat(n){
        val x = input.nextInt()
        if(x > max) max = x
        if(x < min) min = x

    }
    println("max = $max, min = $min")
    */
}