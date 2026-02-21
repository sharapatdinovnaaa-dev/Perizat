import java.util.Scanner
import kotlin.math.abs
import kotlin.math.max

fun main() {
    val input = Scanner(System.`in`)

    //113

    /*
    //112
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    a.sort()

    for (x in a) print("$x ")
    */
    /*
    //112
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n){
        for (j in 0 until n - 1){
            if (a[j] > a[j + 1]){
                val t = a[j]
                a[j] = a[j + 1]
                a[j + 1] = t
            }
        }
    }
    for (x in a) print("$x ")
    */
    //////////////90nin izi ListM.kt faylnda bar//////////////
    /*
    //90
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()

    for (i in k until n - 2){
        a[i] = a[i + 1]
    }

    for (i in 0 .. n - 2) print("${a[i]} ")
    */
    /*
    //89
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in 0 until n - 1){
        if (a[i] > a[i + 1]){
            val x = a[i]

            var j = i
            while (j + 1 < n && a[j + 1] < x) {
                a[j] = a[j + 1]
                j++
            }
            a[j] = x
            break
        }
    }
    for (num in a) print("$num ")
    */
    /*
    //88
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    val last = a[n - 1]
    var i = n - 2

    while (i >=0 && a[i] > last) {
        a[i + 1] = a[i]
        i--
    }

    a[i + 1] = last

    for (x in a) print("$x ")
    */
    /* //87  2-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    val first = a[0]
    var i = 1

    while (i < n && a[i] < first) {
        a[i - 1] = a[i]
        i++
    }
    a[i - 1] = first

    for (x in a) print("$x ")
    */
    /* //87  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    var exactPlace = 0
    //6   1 3 5 7 9 10
    for (i in 1 until n - 1){
        if (a[0] > a[i] && a[0] < a[i + 1]){
            exactPlace = i  //3
            break
        }
    }
    val ans = IntArray(n)
    ans[exactPlace] = a[0] // 0 0 0 6 0 0 0
    var j = 1
    for (i in 0 until exactPlace){
        ans[i] = a[j]
        j++
    } //1 3 5 6 0 0 0

    for (i in exactPlace + 1 until n){
        ans[i] = a[j]
        j++
    }
    for (x in ans) print("$x ")
    */
    /*
    //86
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()
    val temp = IntArray(k)

    for (i in 0 until k){
        temp[i] = a[i]
    }

    for (i in 0 until  n - k){
        a[i] = a[i + k]
    }

    for (i in 0 until k){
        a[n - k + i] = temp[i]
    }

    for (x in a) print("$x ")
    */
    /*
    //85
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()
    val temp = IntArray(k)

    for (i in 0 until k){
        temp[i] = a[n - k + i]
    }

    for (i in n - 1 downTo k){
        a[i] = a[i - k]
    }

    for (i in 0 until k){
        a[i] = temp[i]
    }

    for (x in a) print("$x ")
    */
    /*
    //84
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val first = a[0]

    for (i in 0 until n - 1){
        a[i] = a[i + 1]
    }

    a[n - 1] = first

    for (x in a) print("$x ")
    */
    /*
    //83
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val last = a[n - 1]

    for (i in n - 1 downTo 1){
        a[i] = a[i - 1]
    }

    a[0] = last

    for (x in a) print("$x ")
    */
    /*
    //82
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()

    for (i in 0 until n - k){
        a[i] = a[i + k]
    }

    for (i in n - k until n){
        a[i] = 0
    }

    for (x in a) print("$x ")
    */
    /*
    //81
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()

    for (i in n - 1 downTo k){
        a[i] = a[i - k]
    }

    for (i in 0 until k){
        a[i] = 0
    }

    for (x in a) print("$x ")
    */
    /*
    //80
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n - 1){
        a[i] = a[i + 1]
    }
    a[n - 1] = 0

    for (x in a) print("$x ")
    */
    /* //79  2-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in n - 1 downTo 1){
        b[i] = a[i - 1]
    }
    a[0] = 0
    for (x in b) print("$x ")
    */
    /* //79  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)

    b[0] = 0

    for (i in 1 until n){
        b[i] = a[i - 1]
    }
    for (x in b) print("$x ")
    */
    /*
    //78
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)

    for (i in 1 until n - 1){
        a[i] = (a[i] + a[i + 1]) / 2
    }
    b[n - 1] = a[n - 1]

    for (x in a) print("$x ")
    */
    /*
    //77
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 1 until n - 1){
        if (a[i] < a[i - 1] && a[i] < a[i + 1]){
            a[i] = a[i] * a[i]
        }
    }
    for (x in a) print("$x ")
    */
    /*
    //76
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 1 until n - 1){
        if (a[i] > a[i - 1] && a[i] < a[i + 1]){
            a[i] = 0
        }
    }
    for (x in a) print("$x ")
    */
    /* //75  2-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    var min = 0
    var max = 0
    for (i in 1 until n) {
        if (a[i] < a[min]) min = i
        if (a[i] > a[max]) max = i
    }
    for (i in 0..(max - min) / 2) {
        a[i + min] = a[max - i].also { a[max - i] = a[i + min] }
    }
    for (i in a) {
        print("$i ")
    }
    */
    /* //75  1-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var minIndex = 0
    var maxIndex = 0
    for (i in 1 until n) {
        if (a[i] < a[minIndex]) minIndex = i
        if (a[i] > a[maxIndex]) maxIndex = i
    }

    var left = 0
    var right = 0

    if (minIndex < maxIndex) {
        left = minIndex
        right = maxIndex
    } else {
        left = maxIndex
        right = minIndex
    }

    while (left < right){
        val temp = a[left]
        a[left] = a[right]
        a[right] = temp
        left++
        right--
    }

    for (x in a) print("$x ")
    */
    /*
    //74
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var minIndex = 0
    var maxIndex = 0

    for (i in 1 until n) {
        if (a[i] < a[minIndex]) minIndex = i
        if (a[i] > a[maxIndex]) maxIndex = i
    }

    var start = 0
    var end = 0

    if (minIndex < maxIndex) {
        start = minIndex + 1
        end = maxIndex
    } else {
        start = maxIndex + 1
        end = minIndex
    }

    for (i in start until end) {
        a[i] = 0
    }

    for (x in a) print("$x ")
    */
    /*
    //73
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    var k = input.nextInt()
    var h = input.nextInt()
    k++
    h--

    while (k < h){
        val temp = a[k]
        a[k] = a[h]
        a[h] = temp
        k++
        h--
    }
    for (x in a) print("$x ")
    */
    /*
    //72
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    var k = input.nextInt()
    var h = input.nextInt()

    while (k < h){
        val temp = a[k]
        a[k] = a[h]
        a[h] = temp
        k++
        h--
    }
    for (x in a) print("$x ")
    */
    /*
    //71
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n / 2){
        val temp = a[i]
        a[i] = a[n - 1 - i]
        a[n - 1 - i] = temp
    }
    for (x in a) print("$x ")
    */
    /*
    //70
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    var half = n / 2

    for (i in 0 until half){
        val temp = a[i]
        a[i] = a[i + half]
        a[i + half] = temp
    }
    for (x in a) print("$x ")
    */
    /*
    //69
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in 0 until n step 2) {
        val temp = a[i]
        a[i] = a[i + 1]
        a[i + 1] = temp
    }

    for (x in a) print("$x ")
    */
    /* //68  2-usil
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    var max = 0
    var min = 0
    for (i in 0 until n){
        if (a[i] > a[max]) max = i

        if (a[i] < a[min]) min = i
    }
    var temp = a[min]
    a[min] = a[max]
    a[max] = temp

    //a[max] = a[min].also {a[min] = a[max]}
    */
    /* //68  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE
    var minIndex = 0
    var maxIndex = 0

    for (i in 0 until n) {
        if (a[i] < min) {
            min = a[i]
            minIndex = i
        }
        if (a[i] > max) {
            max = a[i]
            maxIndex = i
        }
    }
    val temp = a[minIndex]
    a[minIndex] = a[maxIndex]
    a[maxIndex] = temp

    for (x in a) print("$x ")
    */
    /* //67  2-usil
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}

    var taq = 1
    for (i in n - 1 downTo  0){
        if (a[i] % 2 == 1){
            if (taq == 1) taq = a[i]
            a[i] += taq
        }
    }
    for (i in a) { print("$i ") }
    */
    /* //67  1-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    var taq = 0
    var ans = false

    repeat(n){
        for (i in n - 1 downTo  0) {
            if (a[i] % 2 == 1) {
                taq = a[i]
                ans = true
                break
            }
        }
    }
    if (ans){
        for (i in 0 until n){
            if (a[i] % 2 == 1){
                a[i] += taq
            }
        }
    }
    for(i in a) print("$i ")
    */
    /*
    //66
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    //7: 1 2 3 4 5 6 8
    //2 1 4 3 6 5 8 10
    var jup = 0
    var ans = false

    repeat(n){
        for (i in 0 until n) {
            if (a[i] % 2 == 0) {
                jup = a[i]
                ans = true
                break
            }
        }
    }
    if (ans){
        for (i in 0 until n){
            if (a[i] % 2 == 0){
                a[i] += jup
            }
        }
    }
    for(i in a) print("$i ")
    */
    /*
    //65
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val k = input.nextInt()  //0 until n
    //5: 1 2 3 4 5
    //k = 3  5 6 7 8 9

    for(i in 0 until n){
        a[i] += a[k]
        //a = a + 2
    }
    for(i in a) print("$i ")
    */
    /* //64  3-usil
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    val b = IntArray(n){input.nextInt()}
    val c = IntArray(n){input.nextInt()}
    val d = IntArray(3*n)
    var j = 0
    for (i in 0 until n){
        d[j] = a[i]
        d[j + n] = b[i]
        d[j + 2 * n] = c[i]
        j++
    }
    d.sort()

    for (i in d) { print("$i ") }
    */
    /* //64  2-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    val b = IntArray(n) { input.nextInt() }
    val c = IntArray(n) { input.nextInt() }
    val d = IntArray(3 * n)

    for (i in 0 until n) d[i] = a[i]

    for (i in 0 until n) d[n + i] = b[i]

    for (i in 0 until n) d[2 * n + i] = c[i]

    for (i in 0 until 3 * n - 1) {
        for (j in i + 1 until 3 * n) {
            if (d[i] > d[j]) {
                val t = d[i]
                d[i] = d[j]
                d[j] = t
            }
        }
    }
    for (x in d) print("$x ")
    */
    /* //64  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n){ input.nextInt() }
    val c = IntArray(n){ input.nextInt() }
    val d = IntArray(3 * n)

    var i = 0
    var j = 0
    var k = 0
    var l = 0

    while (i < n || j < n || k < n){

        var min = Int.MAX_VALUE
        var from = 0

        if (i < n && a[i] < min) {
            min = a[i]
            from = 1
        }
        if (j < n && b[j] < min) {
            min = b[j]
            from = 2
        }
        if (k < n && c[k] < min) {
            min = c[k]
            from = 3
        }

        d[l] = min
        l++

        if (from == 1) i++
        else if (from == 2) j++
        else k++
    }
    for (x in d) print("$x ")
    */
    /*
    //63
    val a = IntArray(5){ input.nextInt() }
    val b = IntArray(5){ input.nextInt() }
    val c = IntArray(10)

    var i = 0
    var j = 0
    var k = 0

    while (i < 5 && j < 5) {
        if (a[i] <= b[j]) c[k++] = a[i++]
        else c[k++] = b[j++]
    }

    while (i < 5) c[k++] = a[i++]
    while (j < 5) c[k++] = b[j++]

    for (x in c) print("$x ")
    */
    /*
    //62
    val n = input.nextInt()
    val a = IntArray(n)

    var countPlus = 0
    var countMinus = 0

    for(i in 0 until n){
        val x = input.nextInt()
        if(x > 0) countPlus++
        if(x < 0) countMinus++

        a[i] = x
    }

    val b = IntArray(countPlus)
    val c = IntArray(countMinus)
    var j = 0
    var k = 0

    for(i in a){
        if(i > 0) {
            b[j] = i
            j++
        }
        if(i < 0){
            c[k] = i
            k++
        }
    }

    for(i in b) print("$i ")
    println()
    for(i in c) print("$i ")
    */
    /*
    //61
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)

    for (k in 0 until n){
        var sum = 0
        for (i in k until n){
            sum += a[i]
        }
        b[k] = sum / (n - k)
    }
    for (x in b) print("$x ")
    */
    /*
    //60
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)

    for (k in 0 until n){
        var sum = 0
        for (i in k until n){
            sum += a[i]
        }
        b[k] = sum
    }
    for (x in b) print("$x ")
    */
    /*
    //59
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)
    b[0] = a[0]

    for (i in 1 until n){
        b[i] = (b[i - 1] * i + a[i]) / (i + 1)
    }
    for (x in b) print("$x ")
    */
    /*
    //58
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)
    b[0] = a[0]

    for (i in 1 until n){
        b[i] = b[i - 1] + a[i]
    }
    for (x in b) print("$x ")
    */
    /*
    //57
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)
    var k = 0

    for (j in 1 until n step 2) {
        b[k] = a[j]
        k++
    }
    for (i in 0 until n step 2) {
        b[k] = a[i]
        k++
    }
    for (i in 0 until k) print("${b[i]} ")
    */
    /*
    //56
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    val size = n / 3
    val b = IntArray(size)
    var count = 0

    for (i in 2 until n step 3){
        b[count] = a[i]
        count++
    }
    println(size)
    for (j in b) print("$j ")
    */
    /*
    //55
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    val size = n / 2
    val b = IntArray(size)
    var count = 0

    for (i in 1 until n step 2) {
        b[count] = a[i]
        count++
    }
    println(size)
    for (j in b) print("$j ")
    */
    /*
    //54
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)
    var count = 0

    for (i in 0 until n){
        if (a[i] % 2 == 0){
            b[count] = a[i]
            count++
        }
    }
    println("Jup sanlar sani:$count")
    for (i in 0 until count) print("${b[i]} ")
    */
    /*
    //53  2-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n){ input.nextInt() }
    val c = IntArray(n)

    for (i in 0 until n){
        c[i] = max(a[i], b[i])
    }
    for (i in 0 until n) print("${c[i]} ")
    //for (x in c) print("$x ")
    */
    /* //53  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n){ input.nextInt() }
    val c = IntArray(n)

    for (i in 0 until n){
        if (a[i] > b[i]) c[i] = a[i]
        else c[i] = b[i]
    }
    for (i in 0 until n) print("${c[i]} ")
    */
    /*
    //52
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val b = IntArray(n)

    for (i in 0 until n){
        if (a[i] < 5) b[i] = 2 * a[i]
        else b[i] = a[i] / 2
    }
    for (i in 0 until n) print("${b[i]} ")
    */
    /*
    //51
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    val b = IntArray(n){input.nextInt()}

    for(i in 0 until n){
        val t = a[i]
        a[i] = b[i]
        b[i] = t
    }
    for (i in a) print("$i ")
    println()
    for (j in b) print("$j ")
    */
    /*
    //50
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    var count = 0

    for (i in 0 until n - 1){
        if (a[i] > a[i + 1]) count++
    }
    println(count)
    */
    /*
    //49
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in 0 until n) {
        if (a[i] < 1 || a[i] > n) {
            println(i)
            return
        }
        var count = 0
        for (j in 0 until n) {
            if (a[i] == a[j]) count++
        }
        if (count > 1) {
            println(i)
            return
        }
    }
    println(0)
    */
    /*
    //48
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    var maxCount = 0

    for (i in 0 until n){
        var count = 0
        for (j in 0 until n){
            if (a[i] == a[j]) count++
        }
        if (count > maxCount) maxCount = count
    }
    println(maxCount)
    */
    /* //47  2-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n){
        var ans = false

        for (j in 0 until i){
            if (a[i] == a[j]){
                ans = true
                break
            }
        }
        if (!ans) print("${a[i]} ")
    }
    */
    /* //47  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n){
        var ans = 0
        for (j in 0 until i){
            if (a[i] == a[j]){
                ans++
            }
        }
        if (ans == 0) print("${a[i]} ")
    }
    */
    /*
    //46
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }
    val r = input.nextInt()

    var bestI = a[0]
    var bestJ = a[1]
    var minDiff = abs((a[0] + a[1]) - r)

    for (i in 0 until n - 1){
        for (j in i + 1 until n) {
            val diff = abs((a[i] + a[j]) - r)
            if (diff < minDiff){
                minDiff = diff
                bestI = i
                bestJ = j
            }
        }
    }
    println("${a[bestI]} ${a[bestJ]}")
    */
    /*
    //45
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    var min = abs(a[1] - a[0])
    var i1 = 0
    var i2 = 1
    for (i in 2 until n) {
        val l = abs(a[i] - a[i - 1])
        if(l < min) {
            min = l
            i1 = i - 1
            i2 = i
        }
    }
    println("$i1 $i2 arasi $min")
    */
    /*
    //44
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    for (i in 0 until n){
        for (j in i + 1 until n){
            if (a[i] == a[j]){
                println("$i $j")
                return
            }
        }
    }
    */
    /* //43  2-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    if (n > 0) {
        var counter = 1
        print("${a[0]} ")

        for (i in 1 until n) {
            if (a[i] != a[i - 1]) {
                counter++
                print("${a[i]} ")
            }
        }
        println("\n$counter dana har qiyli san bar")
    }
    */
    /* //43  1-usil
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    //2 5 5 6 6 6 7 8 9

    var i = 1
    var counter = 1
    print("${a[0]} ")

    while (i < n){
        if(a[i] != a[i - 1]){
            counter++
            print("${a[i]} ")
        }
        i++
    }
    println("\n$counter dana har qiyli san bar")
    */
    /*
    //42
    val n = input.nextInt()
    val r = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    var bestIndex = 0
    var minDiff = abs(a[0] + a[1])

    for (i in 1 until n - 1){
        val diff = abs(a[i] + a[i + 1] - r)
        if (diff < minDiff){
            minDiff = diff
            bestIndex = i
        }
    }
    println("${a[bestIndex]} ${a[bestIndex + 1]}")
    */
    /*
    //41
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var maxSum = a[0] + a[1]
    var iMax = 0

    for (i in 1 until n - 1) {
        val sum = a[i] + a[i + 1]
        if (sum > maxSum) {
            maxSum = sum
            iMax = i
        }
    }
    println("${a[iMax]} ${a[iMax + 1]}")
    */
    /*
    //40
    val n = input.nextInt()
    val r = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    var value = a[0]
    var min = abs(a[0] - r)

    for (i in 1 until n){
        val current = abs(a[i] - r)

        if (current < min){
            min = current
            value = a[i]
        }
    }
    println("$r -> en jaqin san:$value")
    */
    /*
    //39
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    if (n < 2) {
        println(0)
        return
    }

    var count = 0
    var trend = 0

    for (i in 0 until n - 1){
        if (a[i] < a[i + 1]){
            if (trend != 1){
                count++
                trend = 1
            }
        } else if (a[i] > a[i + 1]){
            if (trend != -1){
                count++
                trend = -1
            }
        }else {
            trend = 0
        }
    }
    println("Monoton araliqlar sani:$count")
    */
    /*
    //38
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    if (n < 2) {
        println(0)
        return
    }

    var count = 0
    var ans = false

    for (i in 0 until n - 1){
        if (a[i] > a[i + 1]){
            if (!ans){
                ans = true
                count++
            }
        } else {
            ans = false
        }
    }
    println("Monoton kemeyiwshi araliqlar sani:$count")
    */
    /*
    //37
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    if (n < 2) {
        println(0)
        return
    }

    var count = 0
    var ans = false

    for (i in 0 until n - 1){
        if (a[i] < a[i + 1]){
            if (!ans){
                ans = true
                count++
            }
        } else {
            ans = false
        }
    }
    println("Monoton osiwshi araliqlar sani:$count")
    */
    /*
    //36
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var max = Int.MIN_VALUE

    for (i in 1 until n - 1) {
        val Min = a[i] < a[i - 1] && a[i] < a[i + 1]
        val Max = a[i] > a[i - 1] && a[i] > a[i + 1]

        if (!Min && !Max && a[i] > max) {
            max = a[i]
        }
    }
    if (max == Int.MIN_VALUE)
        println(0)
    else
        println(max)
    */
    /* //35  2-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var min = Int.MAX_VALUE

    for (i in 1 until n - 1)
        if (a[i] > a[i - 1] && a[i] > a[i + 1] && a[i] < min)
            min = a[i]

    if (min != Int.MAX_VALUE)
        println(min)
    */
    /* //35  1-usil
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var min = Int.MAX_VALUE
    var ans = false

    for (i in 1 until n - 1) {
        if (a[i] > a[i - 1] && a[i] > a[i + 1]) {
            if (!ans || a[i] < min) {
                min = a[i]
                ans = true
            }
        }
    }
    if (ans) {
        println(min)
    }
    */
    /*
    ///////////////////////
    println("IELTS na`tiyjesi: ")
    print("Reading: ")
    val r = input.nextDouble()
    print("Writing: ")
    val w = input.nextDouble()
    print("Listening: ")
    val l = input.nextDouble()
    print("Speaking: ")
    val s = input.nextDouble()

    val ball = (r + w + l + s) / 4.0

    println("Result: $ball")
    ///////////////////////
    */
    /*
    //34
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var max = Int.MIN_VALUE
    var ans = false

    for (i in 1 until n - 1) {
        if (a[i] < a[i - 1] && a[i] < a[i + 1]) {
            if (!ans || a[i] > max) {
                max = a[i]
                ans = true
            }
        }
    }
    if (ans) {
        println(max)
    }
    */
    /*
    //33
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in n - 2 downTo 1) {
        if (a[i] > a[i - 1] && a[i] > a[i + 1]) {
            println(i)
            return
        }
    }
    */
    /*
    //32
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in 1 until n - 1) {
        if (a[i] < a[i - 1] && a[i] < a[i + 1]) {
            println(i)
            return
        }
    }
    */
    /*
    //31
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var count = 0

    for (i in n - 1 downTo  1) {
        if (a[i] > a[i - 1]) {
            print("$i ")
            count++
        }
    }
    println()
    println("Sani:$count")
    */
    /*
    //30
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var count = 0

    for (i in 0 until n - 1) {
        if (a[i] > a[i + 1]) {
            print("$i ")
            count++
        }
    }
    println()
    println("Sani:$count")
    */
    /*
///////////////////////////////
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    var count = 1
    var maxCount = 1

    for (i in 1 until n) {
        if (a[i] == a[i - 1]) count++
        else count = 1

        if (count > maxCount) maxCount = count
    }
    println(maxCount)
////////////////////////////////
    */
    /*
    //29
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    var max = Int.MIN_VALUE
    for (i in 1 until n step 2) {
        if (a[i] > max) max = a[i]
    }
    println("max:$max")
    */
    /*
    //28
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    var min = Int.MAX_VALUE

    for (i in 0 until n step 2) {
        if (a[i] < min) min = a[i]
    }
    println("min:$min")
    */
    /*
    //27
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }

    for (i in 1 until n) {
        if (a[i] == 0 || a[i - 1] == 0) {
            println(i)
            return
        }

        if (a[i] * a[i - 1] > 0) {
            println(i)
            return
        }
    }
    println(0)
    */
    /*
    //26
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    for (i in 1 until n){
        if (a[i] % 2 == a[i - 1] % 2) {
            println(i)
            return
        }
    }
    println(0)
    */
    /*
    //25
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    if (n < 2 || a[0] == 0) println(0)

    val q = a[1] / a[0]
    var geo = true
    for (i in 2 until n){
        if (a[i - 1] == 0 || a[i] / a[i - 1] != q)
            geo = false
        break
    }
    if (geo)println("geometik progressiya sani:$q")
    else println(0)
    */
    /*
    //24
    val n = input.nextInt()
    val a = IntArray(n){ input.nextInt() }

    if (n < 2) println(0)

    val d = a[1] - a[0]
    var arif = true
    for (i in 2 until n){
        if (a[i] - a[i - 1] != d)
            arif = false
        break
    }
    if (arif)println("arifmetik progressiya sani:$d")
    else println(0)
    */
    /*
    //23
    val n = input.nextInt()
    val k = input.nextInt()
    val l = input.nextInt()

    val a = IntArray(n) { input.nextInt() }

    var sum = 0
    for (i in 0 until k) {
        sum += a[i]
    }
    for (i in l + 1 until  n) {
        sum += a[i]
    }
    val count = (l - k + 1)
    val ortasha = sum / count.toDouble()
    println("ortasha manisi:$ortasha")
    */
    /*
    //22
    val n = input.nextInt()
    val k = input.nextInt()
    val l = input.nextInt()

    val a = IntArray(n) { input.nextInt() }

    var sum = 0
    for (i in 0 until k) {
        sum += a[i]
    }
    for (i in l + 1 until  n) {
        sum += a[i]
    }
    println(sum)
    */
    /*
    //21
    val n = input.nextInt()
    val k = input.nextInt()
    val l = input.nextInt()

    val a = IntArray(n) { input.nextInt() }

    var sum = 0.0
    //var c = 0
    for (i in k..l) {
        sum += a[i]
        //c++
    }
    val count = (l - k + 1)
    val ortasha = sum / count.toDouble()
    println("ortasha manisi:$ortasha")
    */
    /*
    //20
    val n = input.nextInt()
    val k = input.nextInt()
    val l = input.nextInt()

    val a = IntArray(n) { input.nextInt() }

    var sum = 0
    for (i in k..l) {
        sum += a[i]
    }
    println("jiyindisi:$sum")
    */
    /*
    //19
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    var index = 0
    for (i in 0 until n-1){
        if (a[i] < a[n - 1] && a[i] > a[0]){
            index = i
        }
    }
    println(index)
    */
    /*
    //////////////////en' kishisin tabiw//////////
        val n = input.nextInt()
        val a = IntArray(n){input.nextInt()}
        var min = a[0]
        for (i in 0 until n){
            if (a[i] < min){
                min = a[i]
            }
        }
        println("$min")
    /////////////////////////////////////////////
    */
    /*
    //18
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    var checker = false
    var ans = 0
    for (i in 0 until n - 1){
        if (a[n-1] > a[i]){
            ans = a[i]
            checker = true
            break
        }
    }
    if (checker){
        println(ans)
    }else println(0)
    */
    /*
    //17
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}

    var shep = 0
    var on = n - 1

    while (shep < on){
        if (shep + 1 <= on){
            print("${a[shep]} ${a[shep + 1]} ")
        }
        if (on - 1 > shep){
            print("${a[on]} ${a[on - 1]} ")
        }

        shep += 2
        on -= 2
    }
    if (shep == on){
        print("${a[on]} ")
    }
    */
    /*
    //16
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    for (i in 0 ..< (n + 1)/2){
        print("${a[i]} ${a[n-i-1]} ")
        if (n-i-1 != i){
            print("${a[n-i-1]} ")
        }
    }
    */
    /*
    //15
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    for (i in 0 until n step 2) {
        print("${a[i]}")
    }
    println()
    for (i in n - 1 downTo 0 step 2) {
        print("${a[i]}")
    }
    */
    /*
    //14
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    for (j in 1 until n step 2) {
        print("${a[j]}")
    }
    println()

    for (i in 0 until n step 2) {
        print("${a[i]}")
    }
    */
    /*
    //13
    val n = input.nextInt()
    val a = IntArray(n){input.nextInt()}
    for( i in n - 1 downTo 0 step 2){
        print("${a[i]}")
    }
    */
    /*
    //12
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    for (i in 0 until n step 2) {
        print("${a[i]}")
    }
    */
    /*
    //11
    val n = input.nextInt()
    val k = input.nextInt()

    val a = IntArray(n) { input.nextInt() }
    for (i in k until n step k){
        println("${a[i] }")
    }
    */
    /*
    ///////
    val n = input.nextInt()
    val a = IntArray(n) { input.nextInt() }
    for (i in a){
        println(i)
    }
    ///////
    */
    /*
    //10
    val n = readln().toInt()
    val a = IntArray(n)
    repeat(n) {
        val x = input.nextInt()
        a[it] = x
        if (x % 2 == 0) {
            print("$x ")
        }
    }
    for (i in n-1 downTo 0) {
        if (a[i] % 2 == 1) {
            print("${a[i]} ")
        }
    }
    */
    /*
    //9
    val n = readln().toInt()
    val a = IntArray(n)
    var count = 0
    for(i in 0..<n ){
        val x = input.nextInt()
        a[i] = x
    }
    for (i in n - 1 downTo 0) {
        if (a[i] % 2 == 0) {
            print("${a[i]} ")
            count++
        }
    }
    print("jup sanlar sani $count ")

     */
    /*
    //8
    val n = readln().toInt()
    val a = IntArray(n)
    var count = 0
    repeat(n){
        val x = input.nextInt().toInt()
        if (x % 2 == 1) {
            print("$x ")
            count++
        }
    }
    print("taq sanlar sani:$count ")
    */
    /*
    //7  2-usil
    val n = input.nextInt()
    val array = IntArray(n)

    repeat(n){
        array[it] = input.nextInt()
    }

    for(i in n - 1 downTo 0){
        print("${array[i]} ")
    }
    */
    /*
    //7  1-usil

    val n = input.nextInt()
    val array = IntArray(n)

    repeat(n){
        array[it] = input.nextInt()
    }
    n -= 1
    while (n >= 0){
       print("${array[n]} ")
        n--
    }
    */
    /*
    //6  2-usil
    val k = input.nextInt()

    val array = IntArray(k)

    array[0] = input.nextInt()
    array[1] = input.nextInt()
    print("${array[0]} ${array[1]} ")

    var sum = array[0] + array[1]

    for (i in 2 until k) {
        array[i] = sum
        sum += array[i]
        print("${array[i]} ")
    }
    */
    /* //6  1-usil
    val a = input.nextInt()
    val b = input.nextInt()
    val k = input.nextInt()

    val array = IntArray(k)

    array[0] = a
    array[1] = b

    for (i in 2 until k) {
        array[i] = array[i - 1] + array[i - 2]
    }
    for (i in array)
        println(i)
    */
    /*
    //5
    val n = input.nextInt()
    val array = IntArray(n)

    array[0] = 1
    array[1] = 1
    print("${array[0]} ${array[1]}")
    for (i in 2 until n){
        array[i] = array[i - 1] + array[i - 2]

        print(" ${array[i]}")
    }
    */
    /*
    //4
    val a = input.nextInt()
    val d = input.nextInt()
    val n = input.nextInt()

    val array = IntArray(n)

    if (n > 0) array[0] = a

    for (i in 1 until n) {
        array[i] = array[i - 1] * d
    }
    for (i in array) {
        println(i)
    }
    */
    /*
    //3
    val a = input.nextInt()
    val d = input.nextInt()
    val n = input.nextInt()

    val array = IntArray(n)

    if (n > 0) array[0] = a

    for (i in 1 until n) {
        array[i] = array[i - 1] + d
    }
    for (i in array) {
        println(i)
    }
    */
    /*
    //2
    val n = input.nextInt()
    val array = IntArray(n)

    if (n > 0) array[0] = 1

    for (i in 1 until n) {
        array[i] = array[i - 1] * 2
    }
    for (i in array) {
        println(i)
    }
    */
    /*
    //1
    val n = input.nextInt()
    val array = IntArray(n){1}
    print("${array[0]} ")
    for (i in 1 until n){
        array[i] = array[i - 1] + 2
        print("${array[i]} ")
    }
    */
}