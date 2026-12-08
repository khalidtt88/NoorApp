package com.example.data

import com.example.model.CitySchedule
import com.example.model.DhikrCategory
import com.example.model.DhikrItem
import com.example.model.PrayerIconType
import com.example.model.PrayerTime
import com.example.model.Surah
import com.example.model.TasbihPreset

object NoorMockData {

    val citySchedules: List<CitySchedule> = listOf(
        CitySchedule(
            id = "casablanca",
            cityName = "الدار البيضاء",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:42",
            nextPrayerCountdown = "بعد 2 س 14 د",
            qiblaDegree = 94,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:44", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:18", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:42", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "18:04", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:27", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "rabat",
            cityName = "الرباط",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:39",
            nextPrayerCountdown = "بعد 2 س 11 د",
            qiblaDegree = 95,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:42", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:15", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:39", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "18:00", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:24", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "marrakesh",
            cityName = "مراكش",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:46",
            nextPrayerCountdown = "بعد 2 س 18 د",
            qiblaDegree = 91,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:44", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:20", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:46", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "18:09", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:31", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "fes",
            cityName = "فاس",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:31",
            nextPrayerCountdown = "بعد 2 س 03 د",
            qiblaDegree = 95,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:34", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:08", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:31", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "17:52", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:16", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "tangier",
            cityName = "طنجة",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:31",
            nextPrayerCountdown = "بعد 2 س 03 د",
            qiblaDegree = 97,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:42", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:11", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:31", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "17:51", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:17", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "agadir",
            cityName = "أكادير",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:54",
            nextPrayerCountdown = "بعد 2 س 26 د",
            qiblaDegree = 89,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:49", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:27", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:54", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "18:18", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:39", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "meknes",
            cityName = "مكناس",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:33",
            nextPrayerCountdown = "بعد 2 س 05 د",
            qiblaDegree = 95,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:36", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:10", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:33", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "17:54", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:18", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "oujda",
            cityName = "وجدة",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:18",
            nextPrayerCountdown = "بعد 1 س 50 د",
            qiblaDegree = 97,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:22", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "12:55", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:18", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "17:39", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:03", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "tetouan",
            cityName = "تطوان",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "15:29",
            nextPrayerCountdown = "بعد 2 س 01 د",
            qiblaDegree = 97,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:40", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:09", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "15:29", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "17:49", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:15", iconType = PrayerIconType.ISHA)
            )
        ),
        CitySchedule(
            id = "laayoune",
            cityName = "العيون",
            country = "المغرب",
            hijriDate = "28 جمادى الآخرة 1448 هـ",
            gregorianDate = "الثلاثاء، 8 ديسمبر 2026",
            nextPrayerName = "العصر",
            nextPrayerTime = "16:12",
            nextPrayerCountdown = "بعد 2 س 44 د",
            qiblaDegree = 84,
            qiblaCardinal = "شرق",
            prayers = listOf(
                PrayerTime("الفجر", "Fajr", "06:58", isCompleted = true, iconType = PrayerIconType.FAJR),
                PrayerTime("الظهر", "Dhuhr", "13:41", isCompleted = true, iconType = PrayerIconType.DHUHR),
                PrayerTime("العصر", "Asr", "16:12", isNext = true, iconType = PrayerIconType.ASR),
                PrayerTime("المغرب", "Maghrib", "18:38", iconType = PrayerIconType.MAGHRIB),
                PrayerTime("العشاء", "Isha", "19:56", iconType = PrayerIconType.ISHA)
            )
        )
    )

    val surahs: List<Surah> = listOf(
        Surah(1, "Al-Fatihah", "الفاتحة"),
        Surah(2, "Al-Baqarah", "البقرة"),
        Surah(3, "Ali 'Imran", "آل عمران"),
        Surah(4, "An-Nisa", "النساء"),
        Surah(5, "Al-Ma'idah", "المائدة"),
        Surah(6, "Al-An'am", "الأنعام"),
        Surah(7, "Al-A'raf", "الأعراف"),
        Surah(8, "Al-Anfal", "الأنفال"),
        Surah(9, "At-Tawbah", "التوبة"),
        Surah(10, "Yunus", "يونس"),
        Surah(11, "Hud", "هود"),
        Surah(12, "Yusuf", "يوسف"),
        Surah(13, "Ar-Ra'd", "الرعد"),
        Surah(14, "Ibrahim", "إبراهيم"),
        Surah(15, "Al-Hijr", "الحجر"),
        Surah(16, "An-Nahl", "النحل"),
        Surah(17, "Al-Isra", "الإسراء"),
        Surah(18, "Al-Kahf", "الكهف"),
        Surah(19, "Maryam", "مريم"),
        Surah(20, "Taha", "طه"),
        Surah(21, "Al-Anbya", "الأنبياء"),
        Surah(22, "Al-Hajj", "الحج"),
        Surah(23, "Al-Mu'minun", "المؤمنون"),
        Surah(24, "An-Nur", "النور"),
        Surah(25, "Al-Furqan", "الفرقان"),
        Surah(26, "Ash-Shu'ara", "الشعراء"),
        Surah(27, "An-Naml", "النمل"),
        Surah(28, "Al-Qasas", "القصص"),
        Surah(29, "Al-'Ankabut", "العنكبوت"),
        Surah(30, "Ar-Rum", "الروم"),
        Surah(31, "Luqman", "لقمان"),
        Surah(32, "As-Sajdah", "السجدة"),
        Surah(33, "Al-Ahzab", "الأحزاب"),
        Surah(34, "Saba", "سبأ"),
        Surah(35, "Fatir", "فاطر"),
        Surah(36, "Ya-Sin", "يس"),
        Surah(37, "As-Saffat", "الصافات"),
        Surah(38, "Sad", "ص"),
        Surah(39, "Az-Zumar", "الزمر"),
        Surah(40, "Ghafir", "غافر"),
        Surah(41, "Fussilat", "فصلت"),
        Surah(42, "Ash-Shuraa", "الشورى"),
        Surah(43, "Az-Zukhruf", "الزخرف"),
        Surah(44, "Ad-Dukhan", "الدخان"),
        Surah(45, "Al-Jathiyah", "الجاثية"),
        Surah(46, "Al-Ahqaf", "الأحقاف"),
        Surah(47, "Muhammad", "محمد"),
        Surah(48, "Al-Fath", "الفتح"),
        Surah(49, "Al-Hujurat", "الحجرات"),
        Surah(50, "Qaf", "ق"),
        Surah(51, "Adh-Dhariyat", "الذاريات"),
        Surah(52, "At-Tur", "الطور"),
        Surah(53, "An-Najm", "النجم"),
        Surah(54, "Al-Qamar", "القمر"),
        Surah(55, "Ar-Rahman", "الرحمن"),
        Surah(56, "Al-Waqi'ah", "الواقعة"),
        Surah(57, "Al-Hadid", "الحديد"),
        Surah(58, "Al-Mujadila", "المجادلة"),
        Surah(59, "Al-Hashr", "الحشر"),
        Surah(60, "Al-Mumtahanah", "الممتحنة"),
        Surah(61, "As-Saf", "الصف"),
        Surah(62, "Al-Jumu'ah", "الجمعة"),
        Surah(63, "Al-Munafiqun", "المنافقون"),
        Surah(64, "At-Taghabun", "التغابن"),
        Surah(65, "At-Talaq", "الطلاق"),
        Surah(66, "At-Tahrim", "التحريم"),
        Surah(67, "Al-Mulk", "الملك"),
        Surah(68, "Al-Qalam", "القلم"),
        Surah(69, "Al-Haqqah", "الحاقة"),
        Surah(70, "Al-Ma'arij", "المعارج"),
        Surah(71, "Nuh", "نوح"),
        Surah(72, "Al-Jinn", "الجن"),
        Surah(73, "Al-Muzzammil", "المزمل"),
        Surah(74, "Al-Muddaththir", "المدثر"),
        Surah(75, "Al-Qiyamah", "القيامة"),
        Surah(76, "Al-Insan", "الإنسان"),
        Surah(77, "Al-Mursalat", "المرسلات"),
        Surah(78, "An-Naba", "النبأ"),
        Surah(79, "An-Nazi'at", "النازعات"),
        Surah(80, "'Abasa", "عبس"),
        Surah(81, "At-Takwir", "التكوير"),
        Surah(82, "Al-Infitar", "الانفطار"),
        Surah(83, "Al-Mutaffifin", "المطففين"),
        Surah(84, "Al-Inshiqaq", "الانشقاق"),
        Surah(85, "Al-Buruj", "البروج"),
        Surah(86, "At-Tariq", "الطارق"),
        Surah(87, "Al-A'la", "الأعلى"),
        Surah(88, "Al-Ghashiyah", "الغاشية"),
        Surah(89, "Al-Fajr", "الفجر"),
        Surah(90, "Al-Balad", "البلد"),
        Surah(91, "Ash-Shams", "الشمس"),
        Surah(92, "Al-Layl", "الليل"),
        Surah(93, "Ad-Duhaa", "الضحى"),
        Surah(94, "Ash-Sharh", "الشرح"),
        Surah(95, "At-Tin", "التين"),
        Surah(96, "Al-'Alaq", "العلق"),
        Surah(97, "Al-Qadr", "القدر"),
        Surah(98, "Al-Bayyinah", "البينة"),
        Surah(99, "Az-Zalzalah", "الزلزلة"),
        Surah(100, "Al-'Adiyat", "العاديات"),
        Surah(101, "Al-Qari'ah", "القارعة"),
        Surah(102, "At-Takathur", "التكاثر"),
        Surah(103, "Al-'Asr", "العصر"),
        Surah(104, "Al-Humazah", "الهمزة"),
        Surah(105, "Al-Fil", "الفيل"),
        Surah(106, "Quraysh", "قريش"),
        Surah(107, "Al-Ma'un", "الماعون"),
        Surah(108, "Al-Kawthar", "الكوثر"),
        Surah(109, "Al-Kafirun", "الكافرون"),
        Surah(110, "An-Nasr", "النصر"),
        Surah(111, "Al-Masad", "المسد"),
        Surah(112, "Al-Ikhlas", "الإخلاص"),
        Surah(113, "Al-Falaq", "الفلق"),
        Surah(114, "An-Nas", "الناس")
    )

    val tasbihPresets: List<TasbihPreset> = listOf(
        TasbihPreset("subhanallah", "سبحان الله", "سُبْحَانَ اللَّهِ", 33),
        TasbihPreset("alhamdulillah", "الحمد لله", "الْحَمْدُ لِلَّهِ", 33),
        TasbihPreset("allahuakbar", "الله أكبر", "اللَّهُ أَكْبَرُ", 33),
        TasbihPreset("astaghfirullah", "أستغفر الله", "أَسْتَغْفِرُ اللَّهَ", 100)
    )

    val adhkarList: List<DhikrItem> = listOf(
        // Morning Adhkar
        DhikrItem(
            id = "m_1",
            category = DhikrCategory.MORNING,
            title = "ذكر الصباح",
            arabicText = "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            transliteration = "",
            translation = "",
            targetCount = 1
        ),
        DhikrItem(
            id = "m_2",
            category = DhikrCategory.MORNING,
            title = "سيد الاستغفار",
            arabicText = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ",
            transliteration = "",
            translation = "",
            targetCount = 1
        ),
        DhikrItem(
            id = "m_3",
            category = DhikrCategory.MORNING,
            title = "الحفظ باسم الله",
            arabicText = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            transliteration = "",
            translation = "",
            targetCount = 3
        ),
        DhikrItem(
            id = "m_4",
            category = DhikrCategory.MORNING,
            title = "الرضا بالله والإسلام",
            arabicText = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا",
            transliteration = "",
            translation = "",
            targetCount = 3
        ),
        DhikrItem(
            id = "m_5",
            category = DhikrCategory.MORNING,
            title = "التسبيح والتحميد",
            arabicText = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            transliteration = "",
            translation = "",
            targetCount = 100
        ),

        // Evening Adhkar
        DhikrItem(
            id = "e_1",
            category = DhikrCategory.EVENING,
            title = "ذكر المساء",
            arabicText = "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            transliteration = "",
            translation = "",
            targetCount = 1
        ),
        DhikrItem(
            id = "e_2",
            category = DhikrCategory.EVENING,
            title = "التوكل على الله",
            arabicText = "حَسْبِيَ اللَّهُ لَا إِلَهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ",
            transliteration = "",
            translation = "",
            targetCount = 7
        ),
        DhikrItem(
            id = "e_3",
            category = DhikrCategory.EVENING,
            title = "سؤال العافية",
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي دِينِي وَدُنْيَايَ وَأَهْلِي وَمَالِي",
            transliteration = "",
            translation = "",
            targetCount = 1
        ),
        DhikrItem(
            id = "e_4",
            category = DhikrCategory.EVENING,
            title = "الاستعاذة من شر ما خلق",
            arabicText = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            transliteration = "",
            translation = "",
            targetCount = 3
        ),
        DhikrItem(
            id = "e_5",
            category = DhikrCategory.EVENING,
            title = "الصلاة على النبي ﷺ",
            arabicText = "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ",
            transliteration = "",
            translation = "",
            targetCount = 10
        )
    )
}
