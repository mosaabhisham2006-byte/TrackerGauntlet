package org.bytebloom

fun main() {
    // اسماء المتغيرات استعنت فيهم بصديق ^_^

    // Problem 1 (Priority Dispatcher) :
    // خليني اشرحها شرح مبسط فكرتها انه بدي اشوف مضاعفات العدد 5 و 3 و الاعداد الي تعتبر من مضاعفات الاثنين
    // ارتكبت خطا بالبداية بحثت عن مضاعفات العدد 3 و بعدين مضاعفات العدد 5 و بعدين الاثنين مع بعض
    // هنا كان يعتبر العدد 15 و 30 و 45 من مضاعفات العدد 3 فقط ف عدلت الشرط وخليته يتحقق بالبداية من مضاعفات الرقمين مع بعض
    for (number in 1..50) {
        if (number % 5 == 0 && number % 3 == 0) {
            println("PriorityExpress")
        } else if (number % 3 == 0) {
            println("Express")
        } else if (number % 5 == 0) {
            println("Freight")
        } else {
            println(number)
        }
    }

    // Problem 2 (Waypoints Reverser) :
    // هذه فكرتها انه عندي نص و بدي اعكسه البداية تصير نهاية و هيك
    // اول اشي قطعت المتغير بناء على السهم (انا بالبداية كنت ملغي السهم و ملتزم بالمسافة فقط و لكن ما لاحظت فرق ف خليتها سهم عشان التزم بالمطلوب )
    // عملت بعدين متغير فاضي عشان احط فيه النص المعكوس و ما اغير على النص الاصلي
    //  عملت بعدها فور لووب بتلف على النص مش الاندكس (وهذه ميزة من كوتلن السفاحة ^_^)
    // بعدين عملت جملة شرط اذا كان النص المعكوس فاضي حط فيه اول كلمة من المقطعين
    // غير هيك في جملة ال الس حط الكلمة الحالية الي بقارنها مع السهم مع النص المعكوس
    // هيك راح يجي اول مرة يلاقيه فاضي راح يحط ال A بعدين راح يحط سهم و يكمل باقي الكلمات راح يحط بعدها ال B هيك راح تصير ال A في النهاية و ال B في المنتصف و بعدين راح يضيف ال C و راح تكون بالبداية
    val flatRouteFormat = "HubA -> HubB -> HubC"

    val wordsList = flatRouteFormat.split(" -> ")
    var reverseRouteFormat = ""

    for (currentWord in wordsList) {
        if (reverseRouteFormat == "") {
            reverseRouteFormat = currentWord
        } else {
            reverseRouteFormat = currentWord + " -> " + reverseRouteFormat
        }
    }

    println(flatRouteFormat)
    println(reverseRouteFormat)


    // Problem 3 (Max Weight Filter):
    // هنا بده يعرف ايش اكبر رقم موجود داخل مصفوفة ارقام من نوع double باحط بالبداية متغير و باخلي قيمته 0 او -1.0 عشان هو ما بده يعتبر الصناديق الي عليها -1.0 موجودة
    // و راح اقارن الرقم الحالي في اللوب الي بتلف على العناصر اكبر من الرقم الي انا حاطه في المتغير الي راح اخزن فيه اكبر رقم اذا اكبر باخزنه بدل القيمة القديمة وهيك لحد ما اخلص
    // هي الطريقة مش احسن حاجة و خصوصا مع البيانات الكبيرة كثيير مش راح تكون كويسة بتاتا ننتظر السماح باستخدام الدوال ^_^
    val numbers = doubleArrayOf(10.0, 90.3, -1.0, 96.4, 30.5, 26.1)
    var highest = 0.0
    for (current in numbers) {
        if (current != -1.0 && current > highest) {
            highest = current
        }
    }
    println(highest)


    // Problem 4 (Palindrome Transit Code):
    // هنا عندي نص و بدي افحص اذا النص متماثل ام لا يعني الحرف الي في البداية هو نفس الحرف الاخير و هكذا
    // اول اشي عشان اتفادى حاله الاحرف كبير و صغير باحول كل الاحرف ل كابيتال لاتر
    // باعمل اول اشي المتغير قيمته صفر وهو بيمثل موقع الحرف الايسر في النص و موقع الحرف الايمن بيكون طول النص ماينص 1 (عشان عد الاندكس بيبدا بصفر )
    //بالف على النص ب وايل لووب و باشوف اذا كان الحرف الاول مش زي الاخير بطبع انه النص غير متماثل اما اذا زي بعض بطبع انه النص متماثل
    val transitCodes = "tR808rT"
    var upper = transitCodes.uppercase()
    var left = 0
    var right = transitCodes.length - 1
    while (left < right) {
        if (upper[left] != upper[right]) {
            println("Not symmetrical")
        } else if (upper[left] == upper[right]) {
            (println("symmetrical"))
        }
        break
    }


    // Problem 5 (Binary Search Lookup):
    // فكرة الحل انه عندي مصفوفة مرتبة و بدي ابحث عن رقم معين فيها عن طريق خوارزمية الباينري سيرش بدون استخدام فنكشن جاهزة
    // اول اشي باعمل متغير من نوع مصفوفة انتيجر و متغير للرقم الي بادور عليه و باعمل متغير ل البداية و النهاية تبعت المصفوفة (الي هو طولها ماينص واحد )
    // هيك راح يفحص باللوب اذا كانت البداية اقل من او تساوي النهاية راح يحسب العنصر الي بالمنتصف عن طريق جمع البداية و النهاية و قسمتهم على 2
    // ونحط فيمة المنتصف من المصفوفة في المتغير و نقارنها داخل جملة شرط اذا كانت تساوي القيمة المكلوبة بنكون هيك خلصنا و بنطلع برا
    // لو طلعت هي من اول مرة بنكون وفرنا وقت بدل ما نحسبها 4 مرات جبناه من مرة واحدة مثلا
    // اذا مش هو باخلي البداية من المنتصف و بافحص اذا كان اكبر او اصغر من الرقم المطلوب اذا اكبر بروح عليمين بجعلها النهاية و بباكمل بنفس الطريقة الاولى
    // اما اذا كان اصغر بيكون في الشق الي عاليسار و باكمل بنفس طريقة الحل واول ما تلاقي الرقم راح يوقف
    // هذه  الخوارزمية بتقلل وقت البحث بدل ما الف عالمصفوفة كلها 7 مرات مثلا بالف 3 مرات تقريبا
    val sortedTrackingIds = intArrayOf(101, 204, 305, 408, 512, 630, 750)
    val targetTrackingId = 512

    var low = 0
    var high = sortedTrackingIds.size - 1
    var foundIndex = -1
    var Counter = 1

    while (low <= high) {
        val mid = (low + high) / 2
        val midValue = sortedTrackingIds[mid]

        println("Iteration No. $Counter: Checking at Index $mid, Value is $midValue")
        Counter++

        if (midValue == targetTrackingId) {
            foundIndex = mid
            break
        }

        if (midValue < targetTrackingId) {
            low = mid + 1
        } else {
            high = mid - 1
        }
    }
    // I Was take this two statment from AI ^_^
    println("Tracking ID ($targetTrackingId) Index is: $foundIndex")
    println("-> Time Complexity (Big O) for this algorithm is: O(log n)")
}