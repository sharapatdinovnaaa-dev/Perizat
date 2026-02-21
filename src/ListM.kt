import java.util.Scanner

fun main() {
    val input = Scanner(System.`in`)

    /*
    //111
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n) {
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (x in mList) ans.add(x)

    for (i in mList) {
        if (i % 2 == 1) ans.add(i)
    }

    println(ans.size)
    println(ans.joinToString())
    */
    /*
    //110
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (i in mList){
        if (i % 2 == 0) ans.add(i)
    }

    println(ans.joinToString())
    */
    /*
    //109
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (i in mList){
        ans.add(i)
        if (i < 0) ans.add(0)
    }

    println(ans.joinToString())
    */
    /*
    //108
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (i in mList){
        if (i > 0) ans.add(0)
        ans.add(i)
    }

    println(ans.joinToString())
    */
    /*
    //107
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (x in mList) ans.add(x)

    for (i in 1 ..< mList.size step 2){
        ans.add(mList[i])
    }

    println(ans.size)
    println(ans.joinToString())
    */
    /*
    //106
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val ans = mutableListOf<Int>()

    for (i in 0 ..< mList.size step 2){
        ans.add(mList[i])
    }

    println(ans.size)
    println(ans.joinToString())
    */
    /*
    //105
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val k = input.nextInt()
    val m = input.nextInt()

    repeat(m) {
        mList.add(k + 1, 0)
    }

    println(mList.joinToString())
    */
    /*
    //104
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }
    val k = input.nextInt()
    val m = input.nextInt()

    repeat(m) {
        mList.add(k, 0)
    }

    println(mList.joinToString())
    */
    /*
    //103
    val n = input.nextInt()
    val m = mutableListOf<Int>()

    repeat(n){
        m.add(input.nextInt())
    }

    var min = 0
    var max = 0

    for (i in 1 until m.size){
        if (m[i] < m[min]) min =i
        if (m[i] > m[max]) max =i
    }
    m.add(max + 1, 0)

    if (min > max) min++
    m.add(min, 0)

    println(m.joinToString())
    */
    /*
    //102
    val n = input.nextInt()
    val m = mutableListOf<Int>()

    repeat(n){
        m.add(input.nextInt())
    }
    val k = input.nextInt()

    m.add(k + 1, 0)
    println(m.joinToString())
    */
    /*
    //101
    val n = input.nextInt()
    val m = mutableListOf<Int>()

    repeat(n){
        m.add(input.nextInt())
    }
    val k = input.nextInt()

    m.add(k, 0)
    println(m.joinToString())
    */
    /*
    //100
    val n = input.nextInt()
    val mlist = mutableListOf<Int>()

    repeat(n){
        mlist.add(input.nextInt())
    }

    var i = 0
    while (i < mlist.size){
        var c = 1
        var ind = -1
        for (j in 0 ..< mlist.size){
            if (mlist[i] == mlist[j] && i != j){
                c++
                ind = j
            }
        }

        if (c == 2){
            mlist.removeAt(ind)
            mlist.removeAt(i)
        }
        i++
    }

    println(mlist.size)
    println(mlist.joinToString())
    */
    /*
    //99
    val n = input.nextInt()
    val mlist = mutableListOf<Int>()

    repeat(n){
        mlist.add(input.nextInt())
    }

    var i = 0
    while (i < mlist.size){
        var c = 0
        for (j in 0 ..< mlist.size){
            if (mlist[i] == mlist[j]){
                c++
            }
        }

        if (c > 2){
            val x = mlist[i]
            var k = 0
            while (k < mlist.size){
                if (mlist[k] == x){
                    mlist.removeAt(k)
                }
                k++
            }
        }
        i++
    }

    println(mlist.size)
    println(mlist.joinToString())
    */
    /*
    //98
    val n = input.nextInt()
    val mlist = mutableListOf<Int>()

    repeat(n){
        mlist.add(input.nextInt())
    }

    var i = 0
    while (i < mlist.size){
        var c = 1
        var ind2 = -1
        for (j in 0 ..< mlist.size){
            if (mlist[i] == mlist[j] && i != j){
                c++
                ind2 = j
            }
        }

        when(c){
            1 -> mlist.removeAt(i)
            2 -> {
                mlist.removeAt(ind2)
                mlist.removeAt(i)
            }
            3 -> i++
        }
    }

    println(mlist.size)
    println(mlist.joinToString())
    */
    /*
    //97
    val n = input.nextInt()
    val mlist = mutableListOf<Int>()

    repeat(n){
        mlist.add(input.nextInt())
    }

    var i = mlist.size - 1
    while (i >= 0){
        var j = i - 1
        while (j >= 0){
            if (mlist[i] == mlist[j]){
                mlist.removeAt(j)
                i--
            }
            j--
        }
        i--
    }

    println(mlist.joinToString())
    */
    /*
    //96
    val n = input.nextInt()
    val mlist = mutableListOf<Int>()

    repeat(n){
        mlist.add(input.nextInt())
    }

    var i = 0
    while (i < mlist.size){
        var j = i + 1
        while (j < mlist.size){
            if (mlist[i] == mlist[j]){
                mlist.removeAt(j)
            }
            j++
        }
        i++
    }

    println(mlist.joinToString())
    */
    /*
    //95
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }

    var i = 0
    while (i < mList.size - 1){
        if (mList[i] == mList[i + 1]){
            mList.removeAt(i + 1)
        }
        i++
    }

    println(mList.joinToString())
    */
    /*
    //94
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    } //6  0 1 2 3 4 5    0 2 4
    var m = n - 1
    if(n % 2 == 1) m --
    for (i in m downTo 0 step 2){
        mList.removeAt(i)
    }
    println(mList.size)
    println(mList.joinToString())
    */
    /*
    //93
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }

    for (i in mList.size - 1 downTo 0 step 2){
        mList.removeAt(i)
    }
    println(mList.size)
    println(mList.joinToString())
    */
    /*
    //92
    val n = input.nextInt()
    val mList = mutableListOf<Int>()

    repeat(n){
        mList.add(input.nextInt())
    }

    for (i in mList.size - 1 downTo 0){
        if (mList[i] % 2 == 1){
            mList.removeAt(i)
        }
    }
    println(mList.size)
    println(mList.joinToString())
    */
    /*
    //91
    val mList = mutableListOf<Int>()

    val n = input.nextInt()
    val k = input.nextInt()
    val m = input.nextInt()

    repeat(n){
        mList.add(input.nextInt())
    }

    for (i in m downTo k){
        mList.removeAt(i)
    }
    println(mList.size)
    println(mList.joinToString())
    */
    /*
    //90
    val mList = mutableListOf<Int>()

    val n = input.nextInt()
    val k = input.nextInt()
    repeat(n){
        mList.add(input.nextInt())
    }

    println(mList)

    mList.removeAt(k)
    println(mList.joinToString())
    */
    /*
    val m = input.nextInt();  val j = input.nextInt()

    val k = intArrayOf(3, 4, 6, 7,)
    val mList = mutableListOf<Int>(1, 2, 3, 4, 5, 6)
    mList.add(12)
    mList.add(0, 1)
    mList.remove(24)
    mList.removeAt(3)

    println(mList)
    println(mList.joinToString())
    */
}