package com.hindumantras.sangrah

object MantraDatabase {

    val mantras = listOf(
        // ============ GANESHA MANTRAS ============
        Mantra(
            id = 1,
            title = "Ganesh Beej Mantra",
            deity = "Ganesha",
            deityIcon = "🐘",
            occasion = "Daily",
            purpose = "Remove Obstacles",
            type = "Beej Mantra",
            sanskritText = "ॐ गं गणपतये नमः",
            hinglishText = "Om Gam Ganapataye Namaha",
            englishText = "Om Gam Ganapataye Namaha",
            hinglishMeaning = "Main Bhagwan Ganesha ko pranam karta hoon",
            englishMeaning = "I bow to Lord Ganesha",
            benefits = "• Removes obstacles\n• Brings success\n• Improves wisdom\n• Grants prosperity",
            howToChant = "Chant 108 times daily, preferably in the morning. Sit facing east with eyes closed.",
            tags = listOf("Ganesha", "Daily", "Obstacles", "Success")
        ),

        Mantra(
            id = 2,
            title = "Vakratunda Mahakaya",
            deity = "Ganesha",
            deityIcon = "🐘",
            occasion = "Before Starting Work",
            purpose = "Success in New Beginning",
            type = "Prayer",
            sanskritText = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।\nनिर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
            hinglishText = "Vakratunda Mahakaya Suryakoti Samaprabha\nNirvighnam Kuru Me Deva Sarva-Kaaryeshu Sarvada",
            englishText = "Vakratunda Mahakaya Suryakoti Samaprabha\nNirvighnam Kuru Me Deva Sarva-Kaaryeshu Sarvada",
            hinglishMeaning = "Vakra sund aur vishal sharir wale, crore surya ke samaan tej wale Prabhu, mere sabhi kaaryon mein vighn door kijiye",
            englishMeaning = "O Lord with curved trunk and massive body, whose brilliance equals million suns, please make all my endeavors obstacle-free",
            benefits = "• Success in new ventures\n• Protection during travel\n• Mental clarity\n• Confidence",
            howToChant = "Recite before starting any important work. Can be chanted 11 times.",
            tags = listOf("Ganesha", "New Beginning", "Work", "Travel")
        ),

        // ============ SHIVA MANTRAS ============
        Mantra(
            id = 3,
            title = "Om Namah Shivaya",
            deity = "Shiva",
            deityIcon = "🔱",
            occasion = "Daily",
            purpose = "Inner Peace",
            type = "Panchakshari Mantra",
            sanskritText = "ॐ नमः शिवाय",
            hinglishText = "Om Namah Shivaya",
            englishText = "Om Namah Shivaya",
            hinglishMeaning = "Main Shiv ko pranam karta hoon",
            englishMeaning = "I bow to Lord Shiva",
            benefits = "• Inner transformation\n• Destruction of ego\n• Peace of mind\n• Spiritual awakening\n• Mental clarity",
            howToChant = "Can be chanted anytime. Ideal during meditation. Repeat 108 or 1008 times.",
            tags = listOf("Shiva", "Daily", "Meditation", "Peace")
        ),

        Mantra(
            id = 4,
            title = "Mahamrityunjaya Mantra",
            deity = "Shiva",
            deityIcon = "🔱",
            occasion = "Health Issues",
            purpose = "Healing",
            type = "Maha Mantra",
            sanskritText = "ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम्।\nउर्वारुकमिव बन्धनान्मृत्योर्मुक्षीय माऽमृतात्॥",
            hinglishText = "Om Tryambakam Yajamahe Sugandhim Pushtivardhanam\nUrvarukamiva Bandhanan Mrityor Mukshiya Maamritat",
            englishText = "Om Tryambakam Yajamahe Sugandhim Pushtivardhanam\nUrvarukamiva Bandhanan Mrityor Mukshiya Maamritat",
            hinglishMeaning = "Hum teen netron wale Shiv ki aradhana karte hain jo sugandh se poorn hain. Jaise kakdi apni bel se kat jati hai, waise hi hume mrityu ke bandhan se mukt kar amrit ki ore le chaliye",
            englishMeaning = "We worship the three-eyed Lord Shiva who is fragrant and nourishes all. Like ripe cucumber severed from bondage, liberate us from death for immortality",
            benefits = "• Health and healing\n• Protection from accidents\n• Longevity\n• Spiritual liberation\n• Inner peace",
            howToChant = "Chant 108 times daily. Best during sunrise. Powerful during illness.",
            tags = listOf("Shiva", "Healing", "Health", "Protection", "Longevity")
        ),

        Mantra(
            id = 5,
            title = "Shiva Gayatri Mantra",
            deity = "Shiva",
            deityIcon = "🔱",
            occasion = "Daily",
            purpose = "Wisdom & Knowledge",
            type = "Gayatri Mantra",
            sanskritText = "ॐ तत्पुरुषाय विद्महे महादेवाय धीमहि।\nतन्नो रुद्रः प्रचोदयात्॥",
            hinglishText = "Om Tatpurushaya Vidmahe Mahadevaya Dhimahi\nTanno Rudrah Prachodayat",
            englishText = "Om Tatpurushaya Vidmahe Mahadevaya Dhimahi\nTanno Rudrah Prachodayat",
            hinglishMeaning = "Main us purush swaroop ko janta hoon, Mahadev ka dhyan karta hoon, Rudra mere buddhi ko prerna de",
            englishMeaning = "I know the Supreme Purusha, I meditate on Mahadev, may Rudra inspire my intellect",
            benefits = "• Increases wisdom\n• Purifies mind\n• Spiritual empowerment\n• Controls anger",
            howToChant = "Chant 108 times daily. Sit in meditation. Monday is especially effective.",
            tags = listOf("Shiva", "Gayatri", "Wisdom", "Monday")
        ),

        // ============ VISHNU MANTRAS ============
        Mantra(
            id = 6,
            title = "Om Namo Narayanaya",
            deity = "Vishnu",
            deityIcon = "🪷",
            occasion = "Daily",
            purpose = "Protection",
            type = "Ashtakshari Mantra",
            sanskritText = "ॐ नमो नारायणाय",
            hinglishText = "Om Namo Narayanaya",
            englishText = "Om Namo Narayanaya",
            hinglishMeaning = "Main Bhagwan Narayan ko pranam karta hoon",
            englishMeaning = "I bow to Lord Narayana",
            benefits = "• Protection from negativity\n• Peace and harmony\n• Prosperity\n• Mental stability",
            howToChant = "Chant 108 times. Best in morning after bath. Creates protective shield.",
            tags = listOf("Vishnu", "Daily", "Protection", "Peace")
        ),

        Mantra(
            id = 7,
            title = "Om Namo Bhagavate Vasudevaya",
            deity = "Vishnu",
            deityIcon = "🪷",
            occasion = "Thursday",
            purpose = "Protection & Peace",
            type = "Dwadakshari Mantra",
            sanskritText = "ॐ नमो भगवते वासुदेवाय",
            hinglishText = "Om Namo Bhagavate Vasudevaya",
            englishText = "Om Namo Bhagavate Vasudevaya",
            hinglishMeaning = "Main Vasudev (Vishnu/Krishna) ko naman karta hoon",
            englishMeaning = "I bow to Lord Vasudeva (Vishnu/Krishna)",
            benefits = "• Protection and sustenance\n• Life stability\n• Success in work\n• Peace and prosperity",
            howToChant = "Chant 108 times daily. Best on Thursdays. Use Tulsi mala.",
            tags = listOf("Vishnu", "Thursday", "Protection", "Peace")
        ),

        // ============ LAKSHMI MANTRAS ============
        Mantra(
            id = 8,
            title = "Lakshmi Beej Mantra",
            deity = "Lakshmi",
            deityIcon = "💰",
            occasion = "Friday",
            purpose = "Wealth",
            type = "Beej Mantra",
            sanskritText = "ॐ श्रीं ह्रीं श्रीं कमले कमलालये प्रसीद प्रसीद।\nॐ श्रीं ह्रीं श्रीं महालक्ष्म्यै नमः॥",
            hinglishText = "Om Shreem Hreem Shreem Kamale Kamalalaye Prasida Prasida\nOm Shreem Hreem Shreem Mahalakshmyai Namaha",
            englishText = "Om Shreem Hreem Shreem Kamale Kamalalaye Prasida Prasida\nOm Shreem Hreem Shreem Mahalakshmyai Namaha",
            hinglishMeaning = "Hey Kamal par baithne wali Maa Lakshmi, prasann hoiye aur apna ashirvad dijiye",
            englishMeaning = "O Goddess Lakshmi seated on lotus, please be pleased and bestow your blessings",
            benefits = "• Attracts wealth\n• Financial stability\n• Business success\n• Removes poverty\n• Good fortune",
            howToChant = "Chant 108 times on Friday mornings. Light lamp and offer flowers.",
            tags = listOf("Lakshmi", "Wealth", "Friday", "Prosperity")
        ),

        Mantra(
            id = 9,
            title = "Lakshmi Gayatri Mantra",
            deity = "Lakshmi",
            deityIcon = "💰",
            occasion = "Friday",
            purpose = "Wealth & Prosperity",
            type = "Gayatri Mantra",
            sanskritText = "ॐ महालक्ष्म्यै च विद्महे विष्णुपत्न्यै च धीमहि।\nतन्नो लक्ष्मीः प्रचोदयात्॥",
            hinglishText = "Om Mahalakshmyai Cha Vidmahe Vishnupatnyai Cha Dhimahi\nTanno Lakshmih Prachodayat",
            englishText = "Om Mahalakshmyai Cha Vidmahe Vishnupatnyai Cha Dhimahi\nTanno Lakshmih Prachodayat",
            hinglishMeaning = "Main Maha Lakshmi ko janti hoon, Vishnu ki patni ka dhyan karti hoon, Lakshmi ji meri buddhi ko prerna dein",
            englishMeaning = "I know Goddess Mahalakshmi, I meditate on the consort of Vishnu, may Lakshmi inspire my intellect",
            benefits = "• Financial gains\n• Success achievement\n• Home abundance\n• Mental satisfaction\n• Rising fortune",
            howToChant = "Chant 108 times on Fridays. After morning bath. Offer turmeric and vermillion.",
            tags = listOf("Lakshmi", "Gayatri", "Wealth", "Friday")
        ),

        // ============ SARASWATI MANTRAS ============
        Mantra(
            id = 10,
            title = "Saraswati Vandana",
            deity = "Saraswati",
            deityIcon = "📚",
            occasion = "Before Studies",
            purpose = "Knowledge",
            type = "Vandana",
            sanskritText = "या कुन्देन्दु तुषारहार धवला या शुभ्र वस्त्रावृता।\nया वीणा वरदण्ड मण्डित करा या श्वेत पद्मासना॥",
            hinglishText = "Ya Kundendu Tushara Hara Dhavala Ya Shubhra Vastravruta\nYa Veena Varadanda Manditakara Ya Shweta Padmasana",
            englishText = "Ya Kundendu Tushara Hara Dhavala Ya Shubhra Vastravruta\nYa Veena Varadanda Manditakara Ya Shweta Padmasana",
            hinglishMeaning = "Jo kund ke phool, chandra aur barf ki tarah ujjwal hain, safed vastra pehne hain, haath mein veena aur pustak hain, safed kamal par विराजमान hain",
            englishMeaning = "Who is fair like jasmine, moon and snow, wearing white garments, holding veena, seated on white lotus",
            benefits = "• Academic success\n• Enhanced memory\n• Artistic talents\n• Speech improvement\n• Wisdom",
            howToChant = "Chant before studying or creative work. Best in morning.",
            tags = listOf("Saraswati", "Knowledge", "Studies", "Students")
        ),

        Mantra(
            id = 11,
            title = "Saraswati Beej Mantra",
            deity = "Saraswati",
            deityIcon = "📚",
            occasion = "Before Studies",
            purpose = "Knowledge & Learning",
            type = "Beej Mantra",
            sanskritText = "ॐ ऐं सरस्वत्यै नमः",
            hinglishText = "Om Aim Sarasvatyai Namah",
            englishText = "Om Aim Sarasvatyai Namah",
            hinglishMeaning = "Main Saraswati Maa ko pranam karti hoon",
            englishMeaning = "I bow to Goddess Saraswati",
            benefits = "• Sharpens intellect\n• Improves memory\n• Enhances speaking\n• Creative power",
            howToChant = "Chant 108 times in morning. While studying. Best for students.",
            tags = listOf("Saraswati", "Education", "Students", "Beej")
        ),

        // ============ HANUMAN MANTRAS ============
        Mantra(
            id = 12,
            title = "Hanuman Beej Mantra",
            deity = "Hanuman",
            deityIcon = "🙏",
            occasion = "Tuesday/Saturday",
            purpose = "Strength",
            type = "Beej Mantra",
            sanskritText = "ॐ हं हनुमते नमः",
            hinglishText = "Om Ham Hanumate Namaha",
            englishText = "Om Ham Hanumate Namaha",
            hinglishMeaning = "Main Hanuman ji ko pranam karta hoon",
            englishMeaning = "I bow to Lord Hanuman",
            benefits = "• Physical strength\n• Mental courage\n• Protection from evil\n• Removes fear\n• Success in challenges",
            howToChant = "Chant 108 times on Tuesdays and Saturdays. Very powerful.",
            tags = listOf("Hanuman", "Strength", "Courage", "Protection")
        ),

        Mantra(
            id = 13,
            title = "Hanuman Chalisa Opening",
            deity = "Hanuman",
            deityIcon = "🙏",
            occasion = "Tuesday/Saturday",
            purpose = "Protection & Strength",
            type = "Chalisa",
            sanskritText = "श्रीगुरु चरन सरोज रज, निजमनु मुकुरु सुधारि।\nबरनउँ रघुबर बिमल जसु, जो दायकु फल चारि॥",
            hinglishText = "Shri Guru Charan Saroj Raj, Nij Manu Mukuru Sudhaari\nBaranaun Raghubara Bimala Jasu, Jo Daayaku Phala Chaari",
            englishText = "Shri Guru Charan Saroj Raj, Nij Manu Mukuru Sudhaari\nBaranaun Raghubara Bimala Jasu, Jo Daayaku Phala Chaari",
            hinglishMeaning = "Guru ke charan kamal ki dhool se apne mann ki darpan ko saaf karke, Shri Ram ji ke nirmala yash ka varnan karta hoon",
            englishMeaning = "Cleansing mirror of my mind with dust of Guru's lotus feet, I describe pure glory of Lord Rama",
            benefits = "• Freedom from troubles\n• Removes fear and disease\n• Mental strength\n• Enemy protection\n• Fulfills desires",
            howToChant = "Tuesdays and Saturdays. Morning or evening. Complete Chalisa recitation.",
            tags = listOf("Hanuman", "Chalisa", "Popular", "Protection")
        ),

        // ============ DURGA MANTRAS ============
        Mantra(
            id = 14,
            title = "Durga Beej Mantra",
            deity = "Durga",
            deityIcon = "⚔️",
            occasion = "Navratri/Friday",
            purpose = "Protection",
            type = "Beej Mantra",
            sanskritText = "ॐ दुं दुर्गायै नमः",
            hinglishText = "Om Dum Durgayei Namaha",
            englishText = "Om Dum Durgayei Namaha",
            hinglishMeaning = "Main Maa Durga ko pranam karti/karta hoon",
            englishMeaning = "I bow to Goddess Durga",
            benefits = "• Protection from enemies\n• Removes negativity\n• Courage and strength\n• Victory over difficulties",
            howToChant = "Chant 108 times. Powerful during Navratri. Best on Fridays.",
            tags = listOf("Durga", "Protection", "Strength", "Navratri")
        ),

        Mantra(
            id = 15,
            title = "Ya Devi Sarva Bhuteshu",
            deity = "Durga",
            deityIcon = "⚔️",
            occasion = "Navratri",
            purpose = "Protection & Strength",
            type = "Stuti",
            sanskritText = "या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता।\nनमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥",
            hinglishText = "Ya Devi Sarvabhuteshu Shakti Rupena Samsthita\nNamastasyai Namastasyai Namastasyai Namo Namah",
            englishText = "Ya Devi Sarvabhuteshu Shakti Rupena Samsthita\nNamastasyai Namastasyai Namastasyai Namo Namah",
            hinglishMeaning = "Jo Devi sabhi jeevon mein shakti ke roop mein sthit hain, unhe baar baar naman",
            englishMeaning = "To the Goddess who resides in all beings as power, I bow to Her again and again",
            benefits = "• All types of strength\n• Destroys obstacles\n• Removes fear\n• Supreme power",
            howToChant = "Daily during Navratri. Chant 108 times. Start on Tuesday.",
            tags = listOf("Durga", "Navratri", "Popular", "Powerful")
        ),

        // ============ KRISHNA MANTRAS ============
        Mantra(
            id = 16,
            title = "Krishna Beej Mantra",
            deity = "Krishna",
            deityIcon = "🦚",
            occasion = "Daily",
            purpose = "Love & Happiness",
            type = "Beej Mantra",
            sanskritText = "ॐ क्लीं कृष्णाय नमः",
            hinglishText = "Om Kleem Krishnaya Namah",
            englishText = "Om Kleem Krishnaya Namah",
            hinglishMeaning = "Main Shri Krishna ko pranam karta hoon",
            englishMeaning = "I bow to Lord Krishna",
            benefits = "• Brings love and joy\n• Cheerful mind\n• Sweet relationships\n• Success and prosperity",
            howToChant = "Chant 108 times daily. Especially on Krishna Janmashtami. Offer butter.",
            tags = listOf("Krishna", "Love", "Beej", "Popular")
        ),

        Mantra(
            id = 17,
            title = "Hare Krishna Maha Mantra",
            deity = "Krishna",
            deityIcon = "🦚",
            occasion = "Anytime",
            purpose = "Divine Love",
            type = "Maha Mantra",
            sanskritText = "हरे कृष्ण हरे कृष्ण कृष्ण कृष्ण हरे हरे।\nहरे राम हरे राम राम राम हरे हरे॥",
            hinglishText = "Hare Krishna Hare Krishna Krishna Krishna Hare Hare\nHare Rama Hare Rama Rama Rama Hare Hare",
            englishText = "Hare Krishna Hare Krishna Krishna Krishna Hare Hare\nHare Rama Hare Rama Rama Rama Hare Hare",
            hinglishMeaning = "Hey Krishna, Hey Rama, mujhe apni bhakti mein lagaye rakhiye",
            englishMeaning = "O Lord Krishna, O Lord Rama, engage me in Your devotional service",
            benefits = "• Spiritual bliss\n• Inner peace\n• Divine love\n• Mind purification\n• Liberation",
            howToChant = "Chant continuously. No time restriction. Can be chanted anywhere, anytime.",
            tags = listOf("Krishna", "Rama", "Bhakti", "Liberation")
        ),

        // ============ RAMA MANTRA ============
        Mantra(
            id = 18,
            title = "Ram Beej Mantra",
            deity = "Rama",
            deityIcon = "🏹",
            occasion = "Daily",
            purpose = "Righteousness & Truth",
            type = "Beej Mantra",
            sanskritText = "ॐ रां रामाय नमः",
            hinglishText = "Om Raam Ramaya Namah",
            englishText = "Om Raam Ramaya Namah",
            hinglishMeaning = "Main Shri Ram ko pranam karta hoon",
            englishMeaning = "I bow to Lord Rama",
            benefits = "• Dharma and truth\n• Courage and ethics\n• Family happiness\n• Freedom from disease",
            howToChant = "Chant 108 times daily. Especially on Ram Navami. With Tulsi mala. During sunrise.",
            tags = listOf("Rama", "Dharma", "Truth", "Daily")
        ),

        // ============ NAVAGRAHA MANTRAS ============
        Mantra(
            id = 19,
            title = "Surya (Sun) Mantra",
            deity = "Surya",
            deityIcon = "☀️",
            occasion = "Sunday",
            purpose = "Health & Energy",
            type = "Navagraha Mantra",
            sanskritText = "ॐ सूर्याय नमः",
            hinglishText = "Om Suryaya Namah",
            englishText = "Om Suryaya Namah",
            hinglishMeaning = "Main Surya Dev ko pranam karta hoon",
            englishMeaning = "I bow to the Sun God",
            benefits = "• Health and energy\n• Removes Sun afflictions\n• Increases confidence\n• Brings success",
            howToChant = "Daily during sunrise. Chant 108 times. Face east. Especially on Sundays.",
            tags = listOf("Navagraha", "Surya", "Health", "Sunday")
        ),

        Mantra(
            id = 20,
            title = "Chandra (Moon) Mantra",
            deity = "Chandra",
            deityIcon = "🌙",
            occasion = "Monday",
            purpose = "Mental Peace",
            type = "Navagraha Mantra",
            sanskritText = "ॐ चन्द्राय नमः",
            hinglishText = "Om Chandraya Namah",
            englishText = "Om Chandraya Namah",
            hinglishMeaning = "Main Chandra Dev ko pranam karta hoon",
            englishMeaning = "I bow to the Moon God",
            benefits = "• Mental peace\n• Removes Moon afflictions\n• Emotional stability\n• Better relationships",
            howToChant = "Chant 108 times on Mondays. After moon sighting. Wear white. Offer milk.",
            tags = listOf("Navagraha", "Chandra", "Peace", "Monday")
        ),

        Mantra(
            id = 21,
            title = "Mangal (Mars) Mantra",
            deity = "Mangal",
            deityIcon = "🔴",
            occasion = "Tuesday",
            purpose = "Marriage & Courage",
            type = "Navagraha Mantra",
            sanskritText = "ॐ क्रां क्रीं क्रौं सः भौमाय नमः",
            hinglishText = "Om Kraam Kreem Kraum Sah Bhaumaya Namah",
            englishText = "Om Kraam Kreem Kraum Sah Bhaumaya Namah",
            hinglishMeaning = "Main Mangal Dev ko pranam karta hoon",
            englishMeaning = "I bow to Lord Mars",
            benefits = "• Removes Mars afflictions\n• Helps marriage\n• Courage and strength\n• Better sibling relations\n• Land gains",
            howToChant = "Chant 108 times on Tuesdays. Wear red. Offer red flowers. Observe Tuesday fast.",
            tags = listOf("Navagraha", "Mangal", "Marriage", "Tuesday")
        ),

        Mantra(
            id = 22,
            title = "Budh (Mercury) Mantra",
            deity = "Budha",
            deityIcon = "💚",
            occasion = "Wednesday",
            purpose = "Intelligence & Business",
            type = "Navagraha Mantra",
            sanskritText = "ॐ ब्रां ब्रीं ब्रौं सः बुधाय नमः",
            hinglishText = "Om Braam Breem Braum Sah Budhaya Namah",
            englishText = "Om Braam Breem Braum Sah Budhaya Namah",
            hinglishMeaning = "Main Budh Dev ko pranam karta hoon",
            englishMeaning = "I bow to Lord Mercury",
            benefits = "• Removes Mercury afflictions\n• Sharpens intellect\n• Business success\n• Communication skills\n• Study excellence",
            howToChant = "Chant 108 times on Wednesdays. Wear green. Offer green moong. Best for students.",
            tags = listOf("Navagraha", "Budha", "Intelligence", "Wednesday")
        ),

        Mantra(
            id = 23,
            title = "Guru (Jupiter) Mantra",
            deity = "Brihaspati",
            deityIcon = "💛",
            occasion = "Thursday",
            purpose = "Wisdom & Fortune",
            type = "Navagraha Mantra",
            sanskritText = "ॐ ग्रां ग्रीं ग्रौं सः गुरवे नमः",
            hinglishText = "Om Gram Greem Graum Sah Gurave Namah",
            englishText = "Om Gram Greem Graum Sah Gurave Namah",
            hinglishMeaning = "Main Guru (Brihaspati) Dev ko pranam karta hoon",
            englishMeaning = "I bow to Lord Jupiter",
            benefits = "• Removes Jupiter afflictions\n• Knowledge and prosperity\n• Marriage help\n• Conception\n• Improves fortune",
            howToChant = "Chant 108 times on Thursdays. Wear yellow. Offer yellow gram. Apply saffron.",
            tags = listOf("Navagraha", "Guru", "Wisdom", "Thursday")
        ),

        Mantra(
            id = 24,
            title = "Shukra (Venus) Mantra",
            deity = "Shukra",
            deityIcon = "🤍",
            occasion = "Friday",
            purpose = "Love & Prosperity",
            type = "Navagraha Mantra",
            sanskritText = "ॐ द्रां द्रीं द्रौं सः शुक्राय नमः",
            hinglishText = "Om Draam Dreem Draum Sah Shukraya Namah",
            englishText = "Om Draam Dreem Draum Sah Shukraya Namah",
            hinglishMeaning = "Main Shukra Dev ko pranam karta hoon",
            englishMeaning = "I bow to Lord Venus",
            benefits = "• Removes Venus afflictions\n• Love life happiness\n• Increases beauty\n• Business gains\n• Artistic abilities",
            howToChant = "Chant 108 times on Fridays. Wear white. Offer white flowers and sweets.",
            tags = listOf("Navagraha", "Shukra", "Love", "Friday")
        ),

        Mantra(
            id = 25,
            title = "Shani (Saturn) Mantra",
            deity = "Shani",
            deityIcon = "⚫",
            occasion = "Saturday",
            purpose = "Protection from Hardships",
            type = "Navagraha Mantra",
            sanskritText = "ॐ शं शनैश्चराय नमः",
            hinglishText = "Om Sham Shanaishcharaya Namah",
            englishText = "Om Sham Shanaishcharaya Namah",
            hinglishMeaning = "Main Shani Dev ko pranam karta hoon",
            englishMeaning = "I bow to Lord Shani (Saturn)",
            benefits = "• Removes Saturn afflictions\n• Sade Sati protection\n• Justice prevails\n• Reduces sufferings",
            howToChant = "Chant 108 times on Saturdays. Offer black sesame oil. Wear black. Under Peepal tree.",
            tags = listOf("Navagraha", "Shani", "Protection", "Saturday")
        ),

        Mantra(
            id = 26,
            title = "Rahu Mantra",
            deity = "Rahu",
            deityIcon = "🌑",
            occasion = "Saturday",
            purpose = "Success & Fortune",
            type = "Navagraha Mantra",
            sanskritText = "ॐ भ्रां भ्रीं भ्रौं सः राहवे नमः",
            hinglishText = "Om Bhraam Bhreem Bhraum Sah Rahave Namah",
            englishText = "Om Bhraam Bhreem Bhraum Sah Rahave Namah",
            hinglishMeaning = "Main Rahu ko pranam karta hoon",
            englishMeaning = "I bow to Rahu",
            benefits = "• Removes Rahu afflictions\n• Solves mysterious problems\n• Political success\n• Foreign connections\n• Sudden gains",
            howToChant = "Chant 108 times on Saturdays. Wear blue. Donate sesame. Effective during Rahu Kaal.",
            tags = listOf("Navagraha", "Rahu", "Fortune", "Saturday")
        ),

        Mantra(
            id = 27,
            title = "Ketu Mantra",
            deity = "Ketu",
            deityIcon = "🌫️",
            occasion = "Tuesday",
            purpose = "Spiritual Growth",
            type = "Navagraha Mantra",
            sanskritText = "ॐ स्रां स्रीं स्रौं सः केतवे नमः",
            hinglishText = "Om Sraam Sreem Sraum Sah Ketave Namah",
            englishText = "Om Sraam Sreem Sraum Sah Ketave Namah",
            hinglishMeaning = "Main Ketu ko pranam karta hoon",
            englishMeaning = "I bow to Ketu",
            benefits = "• Removes Ketu afflictions\n• Spiritual progress\n• Liberation\n• Hidden enemy protection\n• Increases knowledge",
            howToChant = "Chant 108 times on Tuesdays. Wear white/black. Feed dogs. Practice meditation.",
            tags = listOf("Navagraha", "Ketu", "Spiritual", "Tuesday")
        ),

        // ============ UNIVERSAL MANTRAS ============
        Mantra(
            id = 28,
            title = "Gayatri Mantra",
            deity = "Universal",
            deityIcon = "☀️",
            occasion = "Daily - Sunrise",
            purpose = "Enlightenment",
            type = "Vedic Mantra",
            sanskritText = "ॐ भूर्भुवः स्वः।\nतत्सवितुर्वरेण्यं भर्गो देवस्य धीमहि।\nधियो यो नः प्रचोदयात्॥",
            hinglishText = "Om Bhur Bhuvah Swaha\nTat Savitur Varenyam Bhargo Devasya Dhimahi\nDhiyo Yo Nah Prachodayat",
            englishText = "Om Bhur Bhuvah Swaha\nTat Savitur Varenyam Bhargo Devasya Dhimahi\nDhiyo Yo Nah Prachodayat",
            hinglishMeaning = "Hum us Paramatma ki upasana karte hain jo srishti ka nirman karta hai, jo poojniya hai, jo gyan aur prakash ka swaroop hai",
            englishMeaning = "We meditate on glory of Creator who created Universe, who is worthy of worship, embodiment of knowledge and light",
            benefits = "• Intellectual brilliance\n• Spiritual awakening\n• Positive energy\n• Universal protection\n• Mental clarity",
            howToChant = "Best at sunrise facing east. Chant 108 times. Can practice 3 times daily.",
            tags = listOf("Universal", "Vedic", "Enlightenment", "Daily")
        ),

        Mantra(
            id = 29,
            title = "Om - Pranava Mantra",
            deity = "Universal",
            deityIcon = "🕉️",
            occasion = "Meditation",
            purpose = "Universal Connection",
            type = "Beej Mantra",
            sanskritText = "ॐ",
            hinglishText = "Om / Aum",
            englishText = "Om / Aum",
            hinglishMeaning = "Brahmand ki mool dhwani",
            englishMeaning = "The primordial sound of universe",
            benefits = "• Deep meditation\n• Spiritual connection\n• Mental peace\n• Universal energy\n• Chakra activation",
            howToChant = "Begin and end any mantra with Om. Chant during meditation.",
            tags = listOf("Universal", "Om", "Meditation", "Pranava")
        ),

        Mantra(
            id = 30,
            title = "Shanti Mantra",
            deity = "Universal",
            deityIcon = "☮️",
            occasion = "After Prayers",
            purpose = "World Peace",
            type = "Vedic Prayer",
            sanskritText = "ॐ सर्वे भवन्तु सुखिनः।\nसर्वे सन्तु निरामयाः।\nसर्वे भद्राणि पश्यन्तु।\nमा कश्चिद् दुःख भाग्भवेत्॥\nॐ शान्तिः शान्तिः शान्तिः॥",
            hinglishText = "Om Sarve Bhavantu Sukhinah\nSarve Santu Niramayah\nSarve Bhadrani Pashyantu\nMa Kashchid Duhkha Bhagbhavet\nOm Shanti Shanti Shanti",
            englishText = "Om Sarve Bhavantu Sukhinah\nSarve Santu Niramayah\nSarve Bhadrani Pashyantu\nMa Kashchid Duhkha Bhagbhavet\nOm Shanti Shanti Shanti",
            hinglishMeaning = "Sabhi sukhi hon, sabhi nishchint hon, sabhi mangalmay dekhen, koi bhi dukh na bhoge",
            englishMeaning = "May all be happy, free from disease, see auspiciousness, none suffer. Peace Peace Peace",
            benefits = "• Universal compassion\n• Inner peace\n• Positive vibrations\n• Collective wellbeing\n• Harmony",
            howToChant = "Chant for world peace. After other mantras. Very calming.",
            tags = listOf("Universal", "Peace", "Shanti", "Prayer")
        ),

        // ============ SPECIAL PURPOSE MANTRAS ============
        Mantra(
            id = 31,
            title = "Dhanvantari Mantra",
            deity = "Dhanvantari",
            deityIcon = "⚕️",
            occasion = "Dhanteras",
            purpose = "Health & Longevity",
            type = "Healing Mantra",
            sanskritText = "ॐ नमो भगवते वासुदेवाय धन्वन्तरये अमृतकलश हस्ताय सर्वामय विनाशनाय त्रैलोक्यनाथाय श्री महाविष्णवे नमः",
            hinglishText = "Om Namo Bhagavate Vasudevaya Dhanvantaraye Amritakalasha Hastaya Sarvamaya Vinashanaya Trailokyanaathaya Sri Mahavishnave Namah",
            englishText = "Om Namo Bhagavate Vasudevaya Dhanvantaraye Amritakalasha Hastaya Sarvamaya Vinashanaya Trailokyanaathaya Sri Mahavishnave Namah",
            hinglishMeaning = "Main Bhagwan Dhanvantari ko naman karta hoon, jo amrit kalash haath mein dharte hain aur sabhi rogo ko nasht karte hain",
            englishMeaning = "I bow to Lord Dhanvantari, who holds pot of nectar and destroys all diseases",
            benefits = "• Freedom from diseases\n• Improves health\n• Longevity\n• Wellness\n• Good for doctors",
            howToChant = "Chant 108 times daily morning. 3 times during illness. Special on Dhanteras.",
            tags = listOf("Dhanvantari", "Healing", "Health", "Dhanteras")
        ),

        Mantra(
            id = 32,
            title = "Kuber Mantra",
            deity = "Kubera",
            deityIcon = "💎",
            occasion = "Diwali",
            purpose = "Wealth & Prosperity",
            type = "Dhana Mantra",
            sanskritText = "ॐ यक्षाय कुबेराय वैश्रवणाय धनधान्याधिपतये।\nधनधान्यसमृद्धिं मे देहि दापय स्वाहा॥",
            hinglishText = "Om Yakshaya Kuberaya Vaishravanaya Dhanadhanyadhipataye\nDhanadhanyasamriddhim Me Dehi Dapaya Svaha",
            englishText = "Om Yakshaya Kuberaya Vaishravanaya Dhanadhanyadhipataye\nDhanadhanyasamriddhim Me Dehi Dapaya Svaha",
            hinglishMeaning = "Hey dhan ke adhipati Kuber, mujhe dhan-dhanya ki samriddhi pradaan karein",
            englishMeaning = "O Lord Kubera, lord of wealth, grant me abundance of wealth and prosperity",
            benefits = "• Financial gain\n• Business prosperity\n• Freedom from debt\n• Asset increase",
            howToChant = "Chant 108 times on Diwali. Especially on Dhanteras. Daily on Fridays. After cleaning.",
            tags = listOf("Kubera", "Wealth", "Diwali", "Prosperity")
        ),

        Mantra(
            id = 33,
            title = "Santoshi Maa Mantra",
            deity = "Santoshi Maa",
            deityIcon = "🙏",
            occasion = "Friday",
            purpose = "Family Happiness",
            type = "Stuti",
            sanskritText = "ॐ श्री सन्तोषी माता नमः",
            hinglishText = "Om Shri Santoshi Mata Namah",
            englishText = "Om Shri Santoshi Mata Namah",
            hinglishMeaning = "Main Santoshi Maa ko pranam karti hoon",
            englishMeaning = "I bow to Goddess Santoshi",
            benefits = "• Contentment and happiness\n• Family peace\n• Children's welfare\n• Wishes fulfilled\n• Household harmony",
            howToChant = "Chant 108 times on Fridays. Observe Friday fast. Offer jaggery. Avoid sour food. For 16 Fridays.",
            tags = listOf("Santoshi Maa", "Family", "Friday", "Contentment")
        ),

        Mantra(
            id = 34,
            title = "Kali Mantra",
            deity = "Kali",
            deityIcon = "🗡️",
            occasion = "Kali Puja",
            purpose = "Protection & Strength",
            type = "Beej Mantra",
            sanskritText = "ॐ क्रीं कालिकायै नमः",
            hinglishText = "Om Kreem Kalikayai Namah",
            englishText = "Om Kreem Kalikayai Namah",
            hinglishMeaning = "Main Maa Kali ko pranam karti hoon",
            englishMeaning = "I bow to Goddess Kali",
            benefits = "• Protection from evil\n• Destroys fear and darkness\n• Strength and courage\n• Victory over enemies",
            howToChant = "Tuesday/Saturday night. Chant 108 times. Before Kali's image. Offer red flowers.",
            tags = listOf("Kali", "Protection", "Powerful", "Tantric")
        ),

        Mantra(
            id = 35,
            title = "Kartikeya Mantra",
            deity = "Kartikeya",
            deityIcon = "🦚",
            occasion = "Tuesday",
            purpose = "Victory & Courage",
            type = "Beej Mantra",
            sanskritText = "ॐ शरवणभवाय नमः",
            hinglishText = "Om Sharavanabhavaya Namah",
            englishText = "Om Sharavanabhavaya Namah",
            hinglishMeaning = "Main Kartikeya (Murugan) ko pranam karta hoon",
            englishMeaning = "I bow to Lord Kartikeya (Murugan)",
            benefits = "• Courage and strength\n• Knowledge attainment\n• Achieves victory\n• Removes planetary afflictions",
            howToChant = "Chant 108 times on Tuesdays. After morning bath. Offer red flowers. South Indian tradition.",
            tags = listOf("Kartikeya", "Victory", "South Indian", "Tuesday")
        ),

        Mantra(
            id = 36,
            title = "Guru Mantra",
            deity = "Guru",
            deityIcon = "👨‍🏫",
            occasion = "Guru Purnima",
            purpose = "Wisdom & Guidance",
            type = "Stuti",
            sanskritText = "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।\nगुरुः साक्षात् परब्रह्म तस्मै श्री गुरवे नमः॥",
            hinglishText = "Gurur Brahma Gurur Vishnu Gurur Devo Maheshvarah\nGuruh Sakshat Parabrahma Tasmai Shri Gurave Namah",
            englishText = "Gurur Brahma Gurur Vishnu Gurur Devo Maheshvarah\nGuruh Sakshat Parabrahma Tasmai Shri Gurave Namah",
            hinglishMeaning = "Guru Brahma hain, Guru Vishnu hain, Guru Shiva hain. Guru sakshat Parabrahma hain, aise Guru ko main naman karta hoon",
            englishMeaning = "Guru is Brahma, Guru is Vishnu, Guru is Shiva. Guru is verily Supreme Absolute. To such Guru, I offer salutations",
            benefits = "• Guru's grace\n• Attainment of knowledge\n• Spiritual progress\n• Life guidance",
            howToChant = "Especially on Guru Purnima. Daily while remembering Guru. Chant 11 times. Before Guru's picture.",
            tags = listOf("Guru", "Gratitude", "Knowledge", "Guru Purnima")
        ),

        Mantra(
            id = 37,
            title = "Annapurna Mantra",
            deity = "Annapurna",
            deityIcon = "🍚",
            occasion = "Daily",
            purpose = "Food & Abundance",
            type = "Stuti",
            sanskritText = "ॐ अन्नपूर्णे सदापूर्णे शङ्करप्राणवल्लभे।\nज्ञानवैराग्यसिद्ध्यर्थं भिक्षां देहि च पार्वति॥",
            hinglishText = "Om Annapurne Sadapurne Shankarapranavallabhe\nJnanavairagyasiddhyartham Bhiksham Dehi Cha Parvati",
            englishText = "Om Annapurne Sadapurne Shankarapranavallabhe\nJnanavairagyasiddhyartham Bhiksham Dehi Cha Parvati",
            hinglishMeaning = "He Maa Annapurna, sadaa poorna rehne wali, Shankar ki priya, mujhe gyan aur vairagya ki siddhi ke liye bhiksha pradan karo",
            englishMeaning = "O Goddess Annapurna, ever complete, beloved of Lord Shiva, grant me alms for attainment of knowledge and detachment",
            benefits = "• Never shortage of food\n• Abundant food at home\n• South Indian tradition\n• Family prosperity",
            howToChant = "Before cooking daily. Especially on Akshaya Tritiya. Chant 21 times. Maintain kitchen purity.",
            tags = listOf("Annapurna", "Food", "Abundance", "Daily")
        ),

        Mantra(
            id = 38,
            title = "Santana Gopala Mantra",
            deity = "Krishna",
            deityIcon = "👶",
            occasion = "Krishna Janmashtami",
            purpose = "Childbirth & Family",
            type = "Santana Mantra",
            sanskritText = "ॐ देवकीसुत गोविंद वासुदेव जगत्पते।\nदेहि मे तनयं कृष्ण त्वामहं शरणं गतः॥",
            hinglishText = "Om Devakisuta Govinda Vasudeva Jagatpate\nDehi Me Tanayam Krishna Tvamaham Sharanam Gatah",
            englishText = "Om Devakisuta Govinda Vasudeva Jagatpate\nDehi Me Tanayam Krishna Tvamaham Sharanam Gatah",
            hinglishMeaning = "He Devaki ke putra, Govind, Vasudev, jagat ke pati Krishna, mujhe santan pradaan karein, main aapki sharan mein hoon",
            englishMeaning = "O son of Devaki, Govinda, Vasudeva, Lord of universe Krishna, grant me child, I have taken refuge in You",
            benefits = "• Conception of child\n• Safe pregnancy\n• Healthy childbirth\n• Removes child problems",
            howToChant = "Chant 108 times daily. Both husband wife together. Start from Krishna Janmashtami. For 41 days. Offer butter.",
            tags = listOf("Krishna", "Childbirth", "Family", "Special")
        ),

        Mantra(
            id = 39,
            title = "Navagraha Combined Mantra",
            deity = "Navagraha",
            deityIcon = "🌌",
            occasion = "Sunday",
            purpose = "Planetary Peace",
            type = "Navagraha Mantra",
            sanskritText = "आदित्याय च सोमाय मंगलाय बुधाय च।\nगुरु शुक्र शनिभ्यश्च राहवे केतवे नमः॥",
            hinglishText = "Adityaya Cha Somaya Mangalaya Budhaya Cha\nGuru Shukra Shanibhyashcha Rahave Ketave Namah",
            englishText = "Adityaya Cha Somaya Mangalaya Budhaya Cha\nGuru Shukra Shanibhyashcha Rahave Ketave Namah",
            hinglishMeaning = "Main Surya, Chandra, Mangal, Budh, Guru, Shukra, Shani, Rahu aur Ketu - nau grahon ko pranam karta hoon",
            englishMeaning = "I bow to the nine planets - Sun, Moon, Mars, Mercury, Jupiter, Venus, Saturn, Rahu, and Ketu",
            benefits = "• Removes all planetary afflictions\n• Peace in horoscope\n• Balance in life\n• Brings auspicious results",
            howToChant = "Chant 27 times daily. Start on Sunday. Offer 9 colored flowers. As per astrologer's advice.",
            tags = listOf("Navagraha", "Astrology", "Balance", "Sunday")
        ),

        Mantra(
            id = 40,
            title = "Bagalamukhi Mantra",
            deity = "Bagalamukhi",
            deityIcon = "💛",
            occasion = "Court Cases",
            purpose = "Victory & Protection",
            type = "Tantric Mantra",
            sanskritText = "ॐ ह्लीं बगलामुखी सर्वदुष्टानां वाचं मुखं पदं स्तम्भय जिह्वां कीलय बुद्धिं विनाशय ह्लीं ॐ स्वाहा",
            hinglishText = "Om Hleem Bagalamukhi Sarvadushtanam Vacham Mukham Padam Stambhaya Jihvam Kilaya Buddhim Vinashaya Hleem Om Svaha",
            englishText = "Om Hleem Bagalamukhi Sarvadushtanam Vacham Mukham Padam Stambhaya Jihvam Kilaya Buddhim Vinashaya Hleem Om Svaha",
            hinglishMeaning = "He Bagalamukhi Maa, sab dushton ki vani, mukh aur pair ko stambhit kar do, unki jeebh ko band kar do",
            englishMeaning = "O Goddess Bagalamukhi, paralyze the speech, face and steps of all evil ones, lock their tongues",
            benefits = "• Protection from enemies\n• Victory in arguments\n• Win court cases\n• Control over evil\n• Protection from black magic",
            howToChant = "Tuesday/Friday. Wear yellow. Offer turmeric. Chant 1000 times. Take initiation from Guru.",
            tags = listOf("Bagalamukhi", "Protection", "Legal", "Advanced")
        ),

        Mantra(
            id = 41,
            title = "Panchamukhi Hanuman Mantra",
            deity = "Hanuman",
            deityIcon = "🔥",
            occasion = "Tuesday/Saturday",
            purpose = "Protection & Strength",
            type = "Tantric Mantra",
            sanskritText = "ॐ ह्रीं क्षीं ह्रीं नृसिंहाय भीषणाय भीषणोद्गाराय दिगदिगन्तोच्चारणाय सर्वविघ्नहराय सर्वदुष्टानां छेदनाय फट्",
            hinglishText = "Om Hreem Kshreem Hreem Nrisimhaya Bhishanaya Bhishanodgaraya Digdigantochcharanaya Sarvavighnaharaya Sarvadushtanam Chhedanaya Phat",
            englishText = "Om Hreem Kshreem Hreem Nrisimhaya Bhishanaya Bhishanodgaraya Digdigantochcharanaya Sarvavighnaharaya Sarvadushtanam Chhedanaya Phat",
            hinglishMeaning = "Panch mukh wale Hanuman, jo Nrisimha roop mein bhi hain, sabhi vighnon ko door karein aur dushton ka nash karein",
            englishMeaning = "Five-faced Hanuman, who also has Narasimha form, remove all obstacles and destroy evil ones",
            benefits = "• Most powerful protection\n• Freedom from evil spirits\n• Removes all fears\n• Protection from calamities\n• Guards against tantric attacks",
            howToChant = "Tuesday/Saturday. Chant 108 times. Offer red vermillion. Before five-faced Hanuman. Evening is best.",
            tags = listOf("Hanuman", "Powerful", "Protection", "Tantric")
        ),

        Mantra(
            id = 42,
            title = "Shiva Panchakshari Stotram",
            deity = "Shiva",
            deityIcon = "🔱",
            occasion = "Monday",
            purpose = "Spiritual Liberation",
            type = "Stotram",
            sanskritText = "नागेन्द्रहाराय त्रिलोचनाय भस्माङ्गरागाय महेश्वराय।\nनित्याय शुद्धाय दिगम्बराय तस्मै न काराय नमः शिवाय॥",
            hinglishText = "Nagendraharaya Trilochanaya Bhasmangaraagaya Maheshvaraya\nNityaya Shuddhaya Digambaraya Tasmai Na Karaya Namah Shivaya",
            englishText = "Nagendraharaya Trilochanaya Bhasmangaraagaya Maheshvaraya\nNityaya Shuddhaya Digambaraya Tasmai Na Karaya Namah Shivaya",
            hinglishMeaning = "Jo saanp ki mala pehente hain, teen netra wale hain, bhasma lagaye hue hain, Maheshwar hain, nitya, shuddh aur digambar hain, unhe main naman karta hoon",
            englishMeaning = "To Him who wears serpent garland, has three eyes, body smeared with ashes, the great Lord, eternal, pure, unclad, to that Shiva I bow",
            benefits = "• Supreme peace\n• Path to liberation\n• Destroys sins\n• Shiva's grace\n• Makes one ascetic",
            howToChant = "Recite once daily. Especially Mondays. During Pradosh vrat. Wear Rudraksh. At Shiva temple.",
            tags = listOf("Shiva", "Powerful", "Spiritual", "Monday")
        ),

        Mantra(
            id = 43,
            title = "Vishnu Sahasranama Opening",
            deity = "Vishnu",
            deityIcon = "🪷",
            occasion = "Thursday",
            purpose = "Protection & Peace",
            type = "Dhyana Shloka",
            sanskritText = "शुक्लाम्बरधरं विष्णुं शशिवर्णं चतुर्भुजम्।\nप्रसन्नवदनं ध्यायेत् सर्वविघ्नोपशान्तये॥",
            hinglishText = "Shuklaambaradharam Vishnum Shashivarnam Chaturbhujam\nPrasannavadanam Dhyaayet Sarvavighnopashantaye",
            englishText = "Shuklaambaradharam Vishnum Shashivarnam Chaturbhujam\nPrasannavadanam Dhyaayet Sarvavighnopashantaye",
            hinglishMeaning = "Safed vastra dharan karne wale, chandra ki tarah varna wale, char bhuja wale, prasanna mukh wale Vishnu ka dhyan karna chahiye",
            englishMeaning = "One should meditate on Lord Vishnu, who wears white garments, has moon-like complexion, four arms, and pleasant face, for removal of obstacles",
            benefits = "• Destroys all obstacles\n• Peace and prosperity\n• Vishnu's grace\n• Protective shield\n• Prepares for Sahasranama",
            howToChant = "Before Vishnu Sahasranama. On Ekadashi. On Thursdays. Chant 11 times.",
            tags = listOf("Vishnu", "Protection", "Opening", "Thursday")
        )
    )

    // Category Methods
    fun getDeityCategories() = listOf(
        CategoryItem("Ganesha", "Lord Ganesha", "🐘"),
        CategoryItem("Shiva", "Lord Shiva", "🔱"),
        CategoryItem("Vishnu", "Lord Vishnu", "🪷"),
        CategoryItem("Lakshmi", "Goddess Lakshmi", "💰"),
        CategoryItem("Saraswati", "Goddess Saraswati", "📚"),
        CategoryItem("Hanuman", "Lord Hanuman", "🙏"),
        CategoryItem("Durga", "Goddess Durga", "⚔️"),
        CategoryItem("Krishna", "Lord Krishna", "🦚"),
        CategoryItem("Rama", "Lord Rama", "🏹"),
        CategoryItem("Surya", "Sun God", "☀️"),
        CategoryItem("Chandra", "Moon God", "🌙"),
        CategoryItem("Mangal", "Mars", "🔴"),
        CategoryItem("Budha", "Mercury", "💚"),
        CategoryItem("Brihaspati", "Jupiter", "💛"),
        CategoryItem("Shukra", "Venus", "🤍"),
        CategoryItem("Shani", "Saturn", "⚫"),
        CategoryItem("Rahu", "Rahu", "🌑"),
        CategoryItem("Ketu", "Ketu", "🌫️"),
        CategoryItem("Navagraha", "Nine Planets", "🌌"),
        CategoryItem("Dhanvantari", "God of Medicine", "⚕️"),
        CategoryItem("Kubera", "God of Wealth", "💎"),
        CategoryItem("Santoshi Maa", "Goddess Santoshi", "🙏"),
        CategoryItem("Kali", "Goddess Kali", "🗡️"),
        CategoryItem("Kartikeya", "Lord Kartikeya", "🦚"),
        CategoryItem("Guru", "Guru", "👨‍🏫"),
        CategoryItem("Annapurna", "Goddess Annapurna", "🍚"),
        CategoryItem("Bagalamukhi", "Goddess Bagalamukhi", "💛"),
        CategoryItem("Universal", "Universal Mantras", "🕉️")
    )

    fun getOccasionCategories() = listOf(
        CategoryItem("Daily", "Daily Chanting", "📿"),
        CategoryItem("Before Starting Work", "New Beginnings", "🌅"),
        CategoryItem("Health Issues", "Health & Healing", "💊"),
        CategoryItem("Friday", "Friday Special", "🌸"),
        CategoryItem("Tuesday/Saturday", "Tuesday/Saturday", "📅"),
        CategoryItem("Navratri/Friday", "Festivals", "🎊"),
        CategoryItem("Before Studies", "Study Time", "📖"),
        CategoryItem("Meditation", "Meditation", "🧘"),
        CategoryItem("After Prayers", "After Prayers", "🙏"),
        CategoryItem("Sunday", "Sunday", "☀️"),
        CategoryItem("Monday", "Monday", "🌙"),
        CategoryItem("Tuesday", "Tuesday", "🔴"),
        CategoryItem("Wednesday", "Wednesday", "💚"),
        CategoryItem("Thursday", "Thursday", "💛"),
        CategoryItem("Saturday", "Saturday", "⚫"),
        CategoryItem("Krishna Janmashtami", "Krishna Janmashtami", "🦚"),
        CategoryItem("Diwali", "Diwali", "🪔"),
        CategoryItem("Dhanteras", "Dhanteras", "💰"),
        CategoryItem("Navratri", "Navratri", "⚔️"),
        CategoryItem("Kali Puja", "Kali Puja", "🗡️"),
        CategoryItem("Guru Purnima", "Guru Purnima", "👨‍🏫"),
        CategoryItem("Court Cases", "Legal Matters", "⚖️"),
        CategoryItem("Daily - Sunrise", "Sunrise", "🌄"),
        CategoryItem("Anytime", "Anytime", "🔄")
    )

    fun getPurposeCategories() = listOf(
        CategoryItem("Remove Obstacles", "Remove Obstacles", "🚧"),
        CategoryItem("Success in New Beginning", "New Success", "🎯"),
        CategoryItem("Healing", "Health & Healing", "❤️‍🩹"),
        CategoryItem("Inner Peace", "Inner Peace", "☮️"),
        CategoryItem("Protection", "Protection", "🛡️"),
        CategoryItem("Wealth", "Wealth & Prosperity", "💰"),
        CategoryItem("Knowledge", "Knowledge & Wisdom", "📚"),
        CategoryItem("Strength", "Strength & Courage", "💪"),
        CategoryItem("Divine Love", "Divine Love", "💖"),
        CategoryItem("Enlightenment", "Enlightenment", "✨"),
        CategoryItem("Universal Connection", "Universal Connection", "🌌"),
        CategoryItem("World Peace", "World Peace", "🕊️"),
        CategoryItem("Wisdom & Knowledge", "Wisdom", "🧠"),
        CategoryItem("Protection & Peace", "Protection & Peace", "🕊️"),
        CategoryItem("Wealth & Prosperity", "Wealth & Prosperity", "💎"),
        CategoryItem("Knowledge & Learning", "Learning", "📖"),
        CategoryItem("Love & Happiness", "Love & Joy", "💝"),
        CategoryItem("Righteousness & Truth", "Dharma", "⚖️"),
        CategoryItem("Health & Energy", "Vitality", "⚡"),
        CategoryItem("Mental Peace", "Mental Peace", "🧘"),
        CategoryItem("Marriage & Courage", "Marriage", "💑"),
        CategoryItem("Intelligence & Business", "Business", "💼"),
        CategoryItem("Wisdom & Fortune", "Fortune", "🍀"),
        CategoryItem("Love & Prosperity", "Love & Wealth", "💝"),
        CategoryItem("Protection from Hardships", "Hardship Protection", "🛡️"),
        CategoryItem("Success & Fortune", "Success", "🌟"),
        CategoryItem("Spiritual Growth", "Spirituality", "🙏"),
        CategoryItem("Health & Longevity", "Longevity", "🌿"),
        CategoryItem("Family Happiness", "Family Joy", "👨‍👩‍👧‍👦"),
        CategoryItem("Protection & Strength", "Strength & Protection", "💪"),
        CategoryItem("Victory & Courage", "Victory", "🏆"),
        CategoryItem("Wisdom & Guidance", "Guidance", "🧭"),
        CategoryItem("Food & Abundance", "Abundance", "🍚"),
        CategoryItem("Childbirth & Family", "Childbirth", "👶"),
        CategoryItem("Planetary Peace", "Planetary Harmony", "🌌"),
        CategoryItem("Victory & Protection", "Victory", "🏅"),
        CategoryItem("Spiritual Liberation", "Liberation", "🕊️")
    )

    fun getTypeCategories() = listOf(
        CategoryItem("Beej Mantra", "Beej Mantras", "🌱"),
        CategoryItem("Prayer", "Prayers", "🙏"),
        CategoryItem("Maha Mantra", "Maha Mantras", "⭐"),
        CategoryItem("Panchakshari Mantra", "Panchakshari", "5️⃣"),
        CategoryItem("Ashtakshari Mantra", "Ashtakshari", "8️⃣"),
        CategoryItem("Dwadakshari Mantra", "Dwadakshari", "1️⃣2️⃣"),
        CategoryItem("Vandana", "Vandanas", "🎶"),
        CategoryItem("Vedic Mantra", "Vedic Mantras", "📜"),
        CategoryItem("Vedic Prayer", "Vedic Prayers", "🕉️"),
        CategoryItem("Gayatri Mantra", "Gayatri Mantras", "☀️"),
        CategoryItem("Navagraha Mantra", "Navagraha Mantras", "🌌"),
        CategoryItem("Healing Mantra", "Healing Mantras", "⚕️"),
        CategoryItem("Dhana Mantra", "Wealth Mantras", "💎"),
        CategoryItem("Stuti", "Stutis", "📿"),
        CategoryItem("Tantric Mantra", "Tantric Mantras", "🔥"),
        CategoryItem("Santana Mantra", "Childbirth Mantras", "👶"),
        CategoryItem("Chalisa", "Chalisas", "📖"),
        CategoryItem("Stotram", "Stotrams", "📜"),
        CategoryItem("Dhyana Shloka", "Dhyana Shlokas", "🧘")
    )

    fun getMantrasByCategory(browseType: String, categoryId: String): List<Mantra> {
        return when (browseType) {
            "deity" -> mantras.filter { it.deity.equals(categoryId, ignoreCase = true) }
            "occasion" -> mantras.filter { it.occasion.equals(categoryId, ignoreCase = true) }
            "purpose" -> mantras.filter { it.purpose.equals(categoryId, ignoreCase = true) }
            "type" -> mantras.filter { it.type.equals(categoryId, ignoreCase = true) }
            else -> emptyList()
        }
    }

    fun getMantraById(id: Int) = mantras.find { it.id == id }

    fun searchMantras(query: String): List<Mantra> {
        val lowerQuery = query.lowercase()
        return mantras.filter {
            it.title.lowercase().contains(lowerQuery) ||
                    it.deity.lowercase().contains(lowerQuery) ||
                    it.hinglishText.lowercase().contains(lowerQuery) ||
                    it.englishText.lowercase().contains(lowerQuery) ||
                    it.tags.any { tag -> tag.lowercase().contains(lowerQuery) }
        }
    }
}