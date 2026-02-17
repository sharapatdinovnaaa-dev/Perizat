import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

fun main () {

    /** WHILE **/
    /*
    //1
    /**N soni berilgan. 1 dan N gacha bo‘lgan juft sonlarni chiqarish va ularning sonini hisoblash.**/
    val n = readln().toInt()
    var i = 1
    var count = 0

    while (i <= n){
        if (i % 2 == 0){
            print("$i ")
            count++
        }
        i++
    }
    println()
    println("Jup sanlar sani:$count")
    */
    /*
    //2
    /**N soni berilgan. 1 dan N gacha bo‘lgan toq sonlar yig‘indisini topish.**/
    val n = readln().toInt()
    var i = 1
    var sum = 0

    while (i <= n){
        if (i % 2 == 1){
            sum += i
        }
        i++
    }
    println("Taq sanlar jiyindisi:$sum")
    */
    /*
    //3
    /** N soni berilgan. N dan 1 gacha 3 ga bo‘linadigan sonlarni chiqarish.**/
    val n = readln().toInt()
    var i = n
    while (i >= 1){
        if (i % 3 == 0){
            print("$i ")
        }
        i--
    }
    */
    /*
    //4
    /**N soni berilgan. Undagi raqamlar sonini hisoblash.**/
    var n = readln().toInt()
    var count = 0

    if (n == 0) {
        count = 1
    } else {
        while (n != 0) {
            count++
            n /= 10
        }
    }
    println("Cifrlar sani:$count")
    */
    /*
    //5
    /**N soni berilgan. Uning raqamlari yig‘indisini topish.**/
    var n = readln().toInt()
    var sum = 0

    while (n > 0) {
        sum += n % 10
        n /= 10
    }
    println("Cifrlar jiyindisi:$sum")
    */
    /*
    //6
    /**N soni berilgan. 1 dan N gacha bo‘lgan juft bo‘lmagan sonlarni chiqarish.**/
    val n = readln().toInt()
    var i = 1

    while (i <= n){
        if (i % 2 != 0){
            print("$i ")
        }
        i++
    }
    */
    /*
    //7
    /**N soni berilgan. 1 dan N gacha bo‘lgan juft sonlar ko‘paytmasini topish.**/
    val n = readln().toInt()
    var sum = 1
    var i = 1

    while (i <= n){
        if (i % 2 == 0){
            sum *= i
        }
        i++
    }
    println("Jup sanlar kobeymesi:$sum")
    */
    /*
    //8
    /**N soni berilgan. Uning raqamlari orasida 5 bor-yo‘qligini aniqlash.**/
    var n = readln().toInt()

    while (n > 0){
        if (n % 10 == 5){
            println("5 sani bar")
            break
        }
        n /= 10
    }
    if (n == 0)  println("5 sani joq")
    */
    /*
    //9
    /**N soni berilgan. Uning raqamlarini teskari tartibda chiqarish.**/
    var n = readln().toInt()
    var keri = 0
    while (n > 0){
        val digit = n % 10
        keri = keri * 10 + digit
        n /= 10
    }
    println("Keri san:$keri")
    */
    /*
    //10
    /** N soni berilgan. Uning eng katta raqamini topish.**/
    var n = readln().toInt()
    var max = 0

    while (n > 0){
        val digit = n % 10
        if (digit > max) max = digit
        n /= 10
    }
    println("En` u`lken cifr:$max")
    */

    /** FOR **/
    /*
    //1
    /**1 dan N gacha bo‘lgan sonlarni chiqarish va nechta juft ekanini hisoblash.**/
    val n = readln().toInt()
    var count = 0

    for (i in 1 .. n){
        print("$i ")
        if (i % 2 == 0) count++
    }
    println()
    println("Jup sanlar sani:$count")
    */
    /*
    //2
    /** 1 dan N gacha 3 ga bo‘linadigan sonlar yig‘indisini topish.**/
    val n = readln().toInt()
    var sum = 0

    for (i in 1 .. n){
        if (i % 3 == 0){
            sum += i
        }
    }
    println("3ke bolinetugin sanlar jiyindisi:$sum")
    */
    /*
    //3
    /**A dan B gacha bo‘lgan toq sonlarni chiqarish.**/
    val a = readln().toInt()
    val b = readln().toInt()

    for (i in a .. b){
        if (i % 2 == 1) {
            print("$i ")
        }
    }
    */
    /*
    //4
    /**1 dan N gacha 2 ga bo‘linadigan sonlar ko‘paytmasini topish.**/
    val n = readln().toInt()
    var sum = 1

    for (i in 2 .. n step 2){
        sum *= i
    }
    println("2ge bolinetugin sanlar kobeymesi:$sum")
    */
    /*
    //5
    /**1 dan N gacha bo‘lgan sonlarni chiqarish, juftlarini 0 ga almashtirish.**/
    val n = readln().toInt()

    for (i in 1 .. n) {
        if (i % 2 == 0) print("0 ")
        else print("$i ")
    }
    */
    /*
    //6
    /**1 dan N gacha 10 dan katta bo‘lgan sonlar sonini topish.**/
    val n = readln().toInt()
    var count = 0

    for (i in 1..n) {
        if (i > 10) {
            count++
        }
    }
    println("10nan ulken bolgan sanlar sani: $count")
    */
    /*
    //7
    /**Faqat 2 dan 10 gacha bo‘lgan juft sonlar uchun ko‘paytirish jadvalini chiqarish.**/
    for (i in 2 .. 10 step 2){
        for (j in 1 .. 10){
            print("${i * j} \t")
        }
        println()
    }
    */
    /*
    //8
    /**1 dan N gacha bo‘lgan sonlar kvadratlari yig‘indisini topish.**/
    val n = readln().toInt()
    var sum = 0
    for (i in 1 .. n){
        sum += i * i
    }
    println("sannin kvadratlar jiyindisi:$sum")
    */
    /*
    //9
    /** 1 dan N gacha 5 ga bo‘linmaydigan sonlarni chiqarish.**/
    val n = readln().toInt()

    for (i in 1 .. n){
        if (i % 5 != 0){
            print("$i ")
        }
    }
    */
    /*
    //10
    /**1 dan N gacha 7 ga bo‘linadigan birinchi sonni topish.**/
    val n = readln().toInt()
    var found = false

    for (i in 1 .. n){
        if (i % 7 == 0){
            println("7ge bolinetugin birinshi san:$i")
            found = true
            break
        }
    }
    if (!found) println("7ge bolinetugin san joq")
    */


    /*
    //50
    /**N kiriting va 2 dan N gacha barcha tub sonlarni chiqaring. Ularning sonini hisoblang**/

    val n = readln().toInt()
    var count = 0

    for (i in 2..n) {
        var x = 0

        for (j in 2 until i) {
            if (i % j == 0) {
                x = 1
                break
            }
        }

        if (x == 0) {
            print("$i ")
            count++
        }
    }

    println()
    println("Apiwayi sanlar sani: $count")
    */
    /*
    //49
    /**Son kiriting va u Armstrong soni ekanligini tekshiring (raqamlar soniga ko'tarilgan raqamlar yig'indisi).**/

    val n = readln().toInt()

    var san = 0
    var t = n
    while (t > 0) {
        san++
        t /= 10
    }

    t = n
    var sum = 0
    while (t > 0) {
        val d = t % 10
        sum += Math.pow(d.toDouble(), san.toDouble()).toInt()
        t /= 10
    }

    if (sum == n) println("Armstrong san")
    else println("Armstrong san emes")
    */
    /*
    //48
    /**Son kiriting va u mukammal son ekanligini tekshiring (o'zidan tashqari bo'luvchilar yig'indisiga teng).**/

    val n = readln().toInt()
    var sum = 0

    for (i in 1 until n) {
        if (n % i == 0) {
            sum += i
        }
    }

    if (sum == n) {
        println("Ideal son")
    } else {
        println("Ideal san emes")
    }
    */
    /*
    //47
    /**Son kiriting va uning barcha bo'luvchilarini chiqaring**/

    val n = readln().toInt()

    for (i in 1 .. n){
        if (n % i == 0){
            print("$i ")
        }
    }
    */
    /*
    //46
    /**Oy raqamini (1-12) kiriting va faslni aniqlang: qish (12,1,2), bahor (3,4,5), yoz (6,7,8), kuz (9,10,11)**/

    val ay = readln().toInt()

    val mawsim = when (ay){
        12, 1, 2 -> "Qis"
        3, 4, 5 -> "Ba`ha`r"
        6, 7, 8 -> "Jaz"
        9, 10, 11 -> "Gu`z"
        else -> "Bunday sanda ay joq"
    }
    println(mawsim)
    */
    /*
    //45
    /**Tezlik va limitni kiriting. Oshiq 20 km/soat gacha: 100000, 21-40: 300000, >40: 500000. Jarimani hisoblang**/

    val tezlik = readln().toInt()
    val limit = readln().toInt()

    val n = tezlik - limit
    var jarima = 0

    if (n <= 0) jarima = 0
    else if (n <= 20) jarima = 100000
    else if (n <= 40) jarima = 300000
    else jarima = 500000

    if (jarima == 0) println("Qag'iydabuzarliq joq")
    else println("Jarima:$jarima sum")
    */
    /*
    //44
    /**Summa va valyutani kiriting (1-USD, 2-EUR, 3-RUB). Kurslar: USD=12300, EUR=13500, RUB=130. So'mga
    o'zgartiring**/

    val summa = readln().toInt()
    val valyuta = readln().toInt()
    val sum = when (valyuta){
        1 -> summa * 12300
        2 -> summa * 13500
        3 -> summa * 130
        else -> println("Naduris kiritildi")
    }
    println("$sum sum")
    */
    /*
    //43
    /**Masofa (km) va tezlikni (km/soat) kiriting. Yo'l vaqtini soat va daqiqalarda hisoblang**/
    val s = readln().toDouble()
    val v = readln().toInt()
    val t = s / v
    val saat = t.toInt()
    val minut = ((t - saat) * 60).toInt()
    println("Jol waqiti:$saat saat $minut minut")
    */
    /*
    //42
    /**Doira radiusini kiriting. Uzunlik (2πr) va yuzi (πr²) hisoblang. π = 3.14159 ishlating**/
    val R = readln().toDouble()
    val uzinliq = 2 * 3.14 * R
    val maydan = 3.14 * (R * R)
    println("Uzinlig'i:$uzinliq, maydani:$maydan")
    */
    /*
    //41
    /**Uchburchakning asosi va balandligini kiriting. Yuzni hisoblang (S = ½ × asos × balandlik).**/

    val a = readln().toDouble()
    val h = readln().toDouble()
    val s = 1/2 * a * h
    println("U'shmu'yeshliktin' maydani:$s")
    */
    /*
    //40
    /**Kredit summasi, yillik stavka (%) va muddatni (oylar) kiriting. Oylik to'lovni hisoblang (oddiy foiz).**/

    val kredit = readln().toInt()
    val stavka = readln().toInt()
    val ay = readln().toInt()

    val payiz = kredit * stavka * ay / 12 / 100
    val jami = kredit + payiz
    val tolem = jami / ay

    println("Ayina $tolem sum tolewin`iz kerek")
    */
    /*
    //39
    /**GB trafik kiriting. 5GB gacha: 50000, 6-10GB: 80000, 11-20GB: 120000, >20GB: 150000. Narxni chiqaring.**/

    val GB = readln().toInt()
    var sum = 0

    if (GB <= 5) sum = 50000
    else if (GB <= 10) sum = 80000
    else if (GB <= 20) sum = 120000
    else sum = 150000

    println("Summa:$sum")
    */
    /*
    //38
    /**Yosh va kunni kiriting (1-ish kunlari, 2-dam olish). Ish kunlari: bolalar <12: 15000, kattalar: 25000. Dam olish:
    +5000.**/

    val jas = readln().toInt()
    val kun = readln().toInt()
    var sum = 0

    if (jas < 12) sum = 15000
    else sum = 25000

    if (kun == 2) sum = sum + 5000
    println("Bilet summasi:$sum")
    */
    /*
    //37
    /**Haftadagi ish soatlari va soatlik stavkani kiriting. Agar >40 soat bo'lsa, ortiqcha x1.5. Ish haqini hisoblang.**/

    val saat = readln().toInt()
    val stavka = readln().toInt()

    if (saat <= 40){
        val summa = saat * stavka
        println("Ayliq:$summa")
    }else{
        val sum = 40 * stavka
        val qosimshaS = saat - 40
        val qosimshaP = qosimshaS * stavka * 1.5
        val summa = sum + qosimshaP
        println("Ayliq:$summa")
    }
    */
    /*
    //36
    /**Vazn (kg) va bo'y (m) kiriting. BMI va toifani aniqlang: <18.5 ozgina, 18.5-24.9 normal, 25-29.9 ortiqcha, ≥30
    semizlik.**/

    val kg = readln().toDouble()
    val m = readln().toDouble() //esletpe: boydi metrda kiritin`. misali 1.75

    val BMI = kg / (m * m)

    if (BMI < 18.5) println("Azg`in")
    else if (BMI < 25) println("Normal")
    else if (BMI < 30) println("Artiqsha")
    else println("Semiz")
    */
    /*
    //35
    /**Haroratni Selsiy darajasida kiriting va Farengeytga o'zgartiring (F = C × 9/5 + 32)**/

    val c = readln().toDouble()
    val f = c * 9/5 + 32
    println("Farengeyt:$f")
    */
    /*
    //34
    /**Pitsalar soni va o'lchamini kiriting (1-kichik 25000, 2-o'rta 40000, 3-katta 55000). Summani hisoblang.**/

    val san = readln().toInt()
    val kolem = readln().toInt()

    val sum = when (kolem){
        1 -> 25000 * san
        2 -> 40000 * san
        3 -> 55000 * san
        else -> println("Onday ko'lemde pizza joq")
    }
    println("summa:$sum")
    */
    /*
    //33
    /**Turgan soatlar sonini kiriting. Birinchi soat 3000 so'm, keyingi har bir soat 2000 so'm. Narxni hisoblang.**/

    val n = readln().toInt()
    var sum = 0
    if (n == 1) {
        sum = 3000
    }
    else {
        sum = 3000 + (n - 1) * 2000
    }
    println("summa:$sum")
    */
    /*
    //32
    /**Yoshingizni yillarda kiriting va yashagan kunlaringiz sonini hisoblang (1 yil = 365 kun)**/

    val jas = readln().toInt()
    val kun = jas * 365
    println("Siz usi waqitqa shekem $kun ku'n jasag'ansiz")
    */
    /*
    //31
    /**Xarid summasini kiriting. Chegirma: 0-5000: 0%, 5001-10000: 5%, 10001-20000: 10%, >20000: 15%. Yakuniy
    summani hisoblang**/

    val sum = readln().toInt()

    val shegirme = when (sum){
        in 0 .. 5000 -> 0.0
        in 5001 .. 10000 -> 0.05
        in 10001 .. 20000 -> 0.10
        else -> 0.15
    }
    val ans = sum * (1 - shegirme)
    println("shegirme ${shegirme * 100}%")
    println("sum:$ans")
    */
    /*
    //30
    /**Elektr sarfini (kVt⋅soat) kiriting. 100 gacha - 250 so'm/kVt⋅soat, 100 dan ortiq - 400 so'm/kVt⋅soat. Hisobkitob qiling**/

    val tolem = readln().toDouble()

    val shegara = 100.0
    val stavka1 = 250.0
    val stavka2 = 400.0

    if (tolem <= shegara) {
        val summa = tolem * stavka1
        println("To'lem:$summa sum")
    } else {
        val a1 = shegara * stavka1
        val a = tolem - shegara
        val a3 = a * stavka2
        val summa = a1 + a3
        println("To'lem: $summa sum")
    }
    */
    /*
    //29
    /**Ish haqi kiriting. Agar ish haqi > 1000000 bo'lsa, soliq 12%, aks holda 0%. Soliqdan keyingi ish haqini
    chiqaring**/

    val ayliq = readln().toDouble()
    var mugdar = 0.0

    if (ayliq > 1000000.0){
        mugdar = ayliq * 0.12
    }

    val ayliqLast = ayliq - mugdar

    println("saliq mugdari:$mugdar")
    println("saliqtan keyingi ayliq:$ayliqLast")
    */
    /*
    //28
    /**Masofa (km) va benzin narxini kiriting. Avtomobil 100 km ga 8 litr sarflaydi. Narxni hisoblang**/

    val araliq = readln().toDouble()
    val summa = readln().toDouble()
    val benzinL = (araliq / 100.0) * 8.0
    val baha = benzinL * summa
    println("$araliq kmge $benzinL litr sarplaydi")
    println("bahasi:$baha")
    */
    /*
    //27
    /**Boshlang'ich summa, foiz stavkasi va yillar sonini kiriting. Yakuniy summani hisoblang**/

    val summa = readln().toDouble()
    val payiz = readln().toDouble()
    val jil = readln().toInt()

    val ans = summa * Math.pow(1 + payiz / 100, jil.toDouble())

    println("Natiyje:$ans")
    */
    /*
    //26
    /**Oy raqamini (1-12) kiriting va uning nomi va kunlar sonini chiqaring**/

    val m = readln().toInt()

    val month = when(m){
        1 -> "Yanvar, 31 ku'n"
        2 -> "Fevral, 28 ku'n"
        3 -> "Mart, 31 ku'n"
        4 -> "Aprel, 30 ku'n"
        5 -> "May, 31 ku'n"
        6 -> "Iyun, 30 ku'n"
        7 -> "Iyul, 31 ku'n"
        8 -> "Avgust, 31 ku'n"
        9 -> "Sentyabr, 30 ku'n"
        10 -> "Oktyabr, 31 ku'n"
        11 -> "Noyabr, 30 ku'n"
        12 -> "Dekabr, 31 ku'n"
        else -> "Ay naduris kiritildi"
    }
    println(month)
    */
    /*
    //25
    /**Kun raqamini (1-7) kiriting va hafta kunining nomini chiqaring**/

    val n = readln().toInt()

    val days = when(n){
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "Bunday kun joq"
    }
    println(days)
    */
    /*
    //24
    /**N ta son kiriting va eng kattasini toping**/

    val n = readln().toInt()

    var max = Int.MIN_VALUE

    repeat(n){
        val x = readln().toInt()
        if (x > max) max = x
    }
    println(max)
    */
    /*
    //23
    /**N ta son kiriting va ularning o'rtacha arifmetigini toping**/

    val n = readln().toInt()
    var sum = 0.0

    if (n > 0){
        for (i in 1 .. n){
            val num = readln().toDouble()
            sum += num
        }
        val ans = sum / n
        println("ortashasi:$ans")
    }
    */
    /*
    //22
    /**N kiriting va birinchi N ta Fibonachchi sonlarini chiqaring**/

    val n = readln().toInt()

    var fFirst = 1
    var fSecond = 1
    var fLast = fFirst + fSecond

    if (n >= 2) {
        print("$fFirst $fSecond ")
    }else if (n == 1) {
        print("$fFirst ")
    }
    while (fLast <= n) {
        fFirst = fSecond
        fSecond = fLast
        fLast = fFirst + fSecond

        print("$fLast ")
    }
    */
    /*
    //21
    /**Son kiriting va uning raqamlari sonini hisoblang **/

    var n = readln().toInt()
    var count = 0

    while (n > 0) {
        n /= 10
        count++
    }
    println(count)
    */
    /*
    //20
    /**Son va darajani kiriting, natijani hisoblang**/

    val a = readln().toInt()
    val n = readln().toInt()
    var ans = 1

    for (i in 1 .. n){
        ans *= a
    }
    println("a^n:$ans")
    */
    /*
    //19
    /**Ikkita son kiriting va ularning eng kichik umumiy karralisini toping**/

    var a = readln().toInt()
    var b = readln().toInt()

    var c = a
    val d = b

    while (b != 0){
        c = b
        b = a % b
        a = c
    }
    val e = c * d / a
    println("EKUK:$e")*/
    /*
    //18
    /**Ikkita son kiriting va ularning eng katta umumiy bo'luvchisini toping**/

    var a = readln().toInt()
    var b = readln().toInt()

    val c = a
    val d = b

    while (b != 0){
        val c = b
        b = a % b
        a = c
    }
    println("En' u'lken bo'liwshi(EKUB):$a")
    */
    /*
    //17
    /**Son kiriting va u tub son ekanligini aniqlang**/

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
    else println("apiwayi san emes"
    */
    /*
    //16
    /**Son kiriting va u palindrom ekanligini tekshiring**/

    var n = readln().toInt()
    var keri = 0

    val n1 = n
    while (n > 0){
        val qaldiq = n % 10
        keri = keri * 10 + qaldiq
        n /= 10
    }
    if (keri == n1) println("Polindrom san")
    else println("Polindrom san emes")
    */
    /*
    //15
    /**Son kiriting va uning raqamlarini teskari tartibda chiqaring**/

    var n = readln().toInt()
    var keri = 0

    while (n > 0){
        val qaldiq = n % 10
        keri = keri * 10 + qaldiq
        n /= 10
    }
    println(keri)
    */
    /*
    //14
    /**Son kiriting va uning raqamlari yig'indisini toping**/

    var n = readln().toInt()
    var sum = 0

    while (n > 0){
        val qaldiq = n % 10
        sum += qaldiq
        n /= 10
    }
    println("jiyindisi:$sum")
    */
    /*
    //13
    /**N sonini kiriting va 1 dan N gacha barcha juft sonlarni chiqaring**/

    var n = readln().toInt()

    if (n > 0) {
        for (i in 1..n) {
            if (i % 2 == 0) {
                print("$i ")
            }
        }
    } else {
        println("San naduris kiritildi")
    }
    */
    /*
    //12
    /**1 dan 100 gacha barcha sonlarni chiqaring**/
    for (i in 1 .. 100)
        println(i)
    */
    /*
    //11
    /**Uchta son kiriting va eng kichigini chiqaring**/

    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()
    var min = a

    if (a > b && b < c) min = b
    else if (a > c && c < b) min = c

    println("kishi san:$min")
    */
    /*
    //10
    /**Yilni kiriting va u kabisa yili ekanligini aniqlang**/

    val jil = readln().toInt()

    if ((jil % 400 == 0) || (jil % 4 == 0 && jil % 100 != 0)) {
        println("Kabisa jil")
    }
    else println("Kabisa emes jil")
    */
    /*
    //9
    /**Ball (0-100) kiriting va bahoni chiqaring**/

    val ball = readln().toInt()

    val ans = when (ball){
        in 90 .. 100 -> "A"
        in 80 .. 89 -> "B"
        in 70 .. 79 -> "C"
        in 60 .. 69 -> "D"
        else -> "F"
    }
    println(ans)
    */
    /*
    //8
    /**Ikkita son va amal (+, -, *, /) kiriting va natijani chiqaring**/

    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln()

    val ans = when(c){
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        else -> 0
    }
    println("$a $c $b = $ans")
    */
    /*
    //7
    /**Son kiriting va uning faktorialini hisoblang.**/

    val n = readln().toInt()
    var f = 1

    for (i in 1 .. n){
        f *= i
    }
    println("faktorial:$f")
    */
    /*
    //6
    /**N sonini kiriting va 1 dan N gacha barcha sonlar yig'indisini toping.**/

    val n = readln().toInt()
    var s = 0

    for (i in 1 .. n){
        s = n * (n + 1) / 2
    }
    println(s)
    */
    /*
    //5
    /**Son kiriting va 1 dan 10 gacha ko'paytirish jadvalini chiqaring.**/

    val n = readln().toInt()

    for (i in 1 .. 10) {
        println("$n * $i = ${n * i}")
    }
    */
    /*
    //4
    /**Son kiriting va u musbat, manfiy yoki nolga tengligini aniqlang.**/

    val n = readln().toInt()

    if (n > 0) println("On' san")
    else if (n < 0) println("Teris san")
    else println("San no'lge ten'")
    */
    /*
    //3
    /**Ikkita son kiriting va kattasini chiqaring.**/

    val a = readln().toInt()
    val b = readln().toInt()

    if (a > b) println("ulken san:$a")
    else println("ulken san:$b")
    */
    /*
    //2
    /**Son kiriting va u juft yoki toq ekanligini aniqlang.**/

    val a = readln().toInt()

    if (a % 2 == 0) println("Jup")
    else println("Taq")
    */
    /*
    //1
    /**Ikkita butun son kiriting va ularning yig'indisini chiqaring.**/

    val a = readln().toInt()
    val b = readln().toInt()

    val ans = a + b
    println("jiyindisi:$ans")
    */

/////////////////////////////////////////////////////////////////////////
    /*
    //5
    val d = readln().toInt()
    var m = readln().toInt()

    val day = when (m) {
        1, 3, 5, 7, 8, 10, 12 -> {
            if (d in 2..31) {
                d-1
            } else if (d == 1) {
                m -= 1
                //1, 10 - 12, 7(31) 3 - 2(28) 5, 7, 10, 12 - 4, 6, 9, 11(30)
                if(m == 0) m = 12
                when(m){
                    4, 6, 9, 11 -> 30
                    2 -> 28
                    else -> 31
                }
            } else 0
        }

        2 -> {
            if (d in 2 .. 29) {
                d-1
            } else if (d == 1) {
                m -= 1
                when(m){
                    1 -> 31
                    else -> 28
                }
            } else 0
        }

        4, 6, 9, 11 -> {
            if (d in 2 .. 30) {
                d-1
            } else if (d == 1) {
                m -= 1
                when(m){
                     3, 5, 7, 8, 10, 12 -> 31
                    else -> 30
                }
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
        println("$day-$month")
    } else println(0)
    */
    /*
    //4
    var n = readln().toInt()

    while (n >= 1) {
        print(n)
        n--
    }
    */
    /*
    //3
    val x = readln().toInt()

    val dinay = x
    val moxito = x * 2
    val cola = moxito / 1.5

    val Dinay = 3 * dinay
    val Moxito = 5 * moxito
    val Cola = 10 * cola

    val jami = Dinay + Moxito + Cola

    println("Daniyar ja'mi $jami sum sariplag'an.")
    */
    /*
    //2
    val n = readln().toInt()
    var san = 0

    while ((san + 1.0).pow(2).toInt() <= n) {
        san++
    }
    println(san)
    */
    /*
    //1
    val uzs = readln().toInt()

    val usd = uzs / 12750
    val rub = uzs / 140
    val kzt = uzs / 28
    val eur = uzs / 13500

    println("USD (AQSH): $usd")
    println("RUBL (Rossiya): $rub")
    println("TEN'GE (Qazaqstan): $kzt")
    println("EURO (Evropa): $eur")
    */


    /*
    //10
    val x = readln().toInt()
    val y = readln().toInt()

    val ans = when {
        x > 0 && y > 0 -> "I quadrant"
        x < 0 && y > 0 -> "II quadrant"
        x < 0 && y < 0 -> "III quadrant"
        x > 0 && y < 0 -> "IV quadrant"
        else -> "On axis"
    }
    println(ans)

//    if (x > 0 && y > 0) println("I quadrant")
//    else if (x < 0 && y > 0) println("II quadrant")
//    else if (x < 0 && y < 0) println("III quadrant")
//    else if (x > 0 && y < 0) println("III quadrant")
//    else println("On axis")
    */
    /*
    //9
    val a =readln().toInt()
    val b =readln().toInt()
    val operator = readln()

    val ans = when (operator) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> a / b
        "%" -> a % b
        else -> 0
    }
    println(ans)
    */
    /*
    //8
    val n = readln().toInt()

    val ball = when (n) {
        1 -> "Very bad"
        2 -> "Bad"
        3 -> "Normal"
        4 -> "Good"
        5 -> "Excellent"
        else -> 0
    }
    println(ball)
    */
    /*
    //7
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    if (a + b == c || b + c == a || c + a == b) println("Yes")
    else println("No")
    */
    /*
    //6
    val n = readln().toInt()
    val last =abs(n % 10)

    val ans = when (last) {
        0 -> "Ends with 0"
        5 -> "Ends with 5"
        else -> "Other"
    }
    println(ans)
    */
    /*
    //5
    val min = readln().toInt()
    val hour = min / 60
    val qaldiq = min % 60

    println("$hour hours $qaldiq minutes")
    */
    /*
    //4
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    if (a < 0 || b < 0 || c < 0) println("Has negative")
    else println("All positive")
    */
    /*
    //3
    val n = readln().toInt()

    if (n in 10 .. 20) println("Inside")
    else println("Outside")
    */
    /*
    //2
    val a = readln().toInt()
    val b = readln().toInt()
    var ans = 0

    if (a == b) ans = 0
    else if (a - b > 0) ans = 1
    else if (a - b < 0) ans = 2

    println("ans:$ans")
    */
    /*
    //1
    var n = readln().toInt()
    var ans = 0

    if (n > 0) n + 1
    else if (n < 0) n - 2
    else n = 10

    println(n)
    */


    /*
    //10
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    if (a + b > c && b + c > a && a + c > b) println("Valid")
    else println("Invalid")
    */
    /*
    //9
    print("Baha kiritin`(0-100): ")
    val n = readln().toInt()

    when(n){
        in 90 .. 100 -> println("A")
        in 80 .. 89 -> println("B")
        in 70 .. 79 -> println("C")
        in 60 .. 69 -> println("D")
        else -> println("F")
    }
    */
    /*
    //8
    val a = readln().toInt()

    if (a % 3 == 0 && a % 5 == 0) println("FizzBuzz")
    else if (a % 3 == 0) println("Fizz")
    else if (a % 5 == 0) println("Buzz")
    else println(false)
    */
    /*
    //7
    val weather = readln().toInt()

    if (weather < 0) println("Freezing")
    else if (weather in 0..20) println("Cool")
    else if (weather in 21 .. 35) println("Warm")
    else println("Hot")
    */
    /*
    //6
    val a = readln().toInt()

    if (a % 2 == 0) println("Even last digit")
    else println("Odd last digit")
    */
    /*
    //5
    val a = readln().toInt()
    val b = readln().toInt()

    if (a % b == 0 || b % a == 0) println("Yes")
    else println("No")
    */
    /*
    //4
    val a = readln().toInt()
    val b = readln().toInt()

    if (a == b) println("Square")
    else println("Rectangle")
    */
    /*
    //3
    val a = readln().toInt()
    val b = readln().toInt()
    val c = readln().toInt()

    if (a == b && b == c) println("All equal")
    else if (a == b || b == c || c == a) println("Two equal")
    else println("All different")
    */
    /*
    //2
    val age = readln().toInt()

    if (age < 18) println("Child")
    else if (age in 18 .. 59 ) println("Adult")
    else println("Old")
    */
    /*
    //1
    val a = readln().toInt()
    val b = readln().toInt()

    if (a + b > 100) println("Big")
    else println("Small")
    */
}