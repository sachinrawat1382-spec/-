package com.example.data.catalog

import com.example.data.model.CharDhamShrine
import com.example.data.model.DistrictInfo
import com.example.data.model.Division
import com.example.data.model.Festival
import com.example.data.model.Helpline
import com.example.data.model.PahadiDish
import com.example.data.model.PahadiPhrase
import com.example.data.model.YatraChecklistItem

object UttarakhandCulture {

    val charDhamShrines: List<CharDhamShrine> = listOf(
        CharDhamShrine(
            id = "shrine_yamunotri",
            destinationId = "yamunotri",
            order = 1,
            nameHi = "यमुनोत्री",
            nameEn = "Yamunotri",
            deityHi = "माँ यमुना",
            deityEn = "Goddess Yamuna",
            riverHi = "यमुना नदी",
            riverEn = "Yamuna River",
            altitudeMeters = 3293,
            baseTownHi = "जानकी चट्टी",
            baseTownEn = "Janki Chatti",
            trekKm = 6.0,
            seasonHi = "अक्षय तृतीया से भाई दूज",
            seasonEn = "Apr/May – Oct/Nov",
            noteHi = "सूर्य कुंड के उबलते जल में चावल व आलू का प्रसाद बनता है।",
            noteEn = "First traditional stop; pilgrims offer rice cooked in hot Surya Kund."
        ),
        CharDhamShrine(
            id = "shrine_gangotri",
            destinationId = "gangotri",
            order = 2,
            nameHi = "गंगोत्री",
            nameEn = "Gangotri",
            deityHi = "माँ गंगा",
            deityEn = "Goddess Ganga",
            riverHi = "भागीरथी नदी",
            riverEn = "Bhagirathi River",
            altitudeMeters = 3100,
            baseTownHi = "हर्सिल / गंगोत्री",
            baseTownEn = "Harsil / Gangotri",
            trekKm = 0.0,
            seasonHi = "अक्षय तृतीया से दीपावली",
            seasonEn = "Apr/May – Oct/Nov",
            noteHi = "सीधा सड़क मार्ग उपलब्ध; गोमुख यहाँ से 18 किमी आगे है।",
            noteEn = "Direct road access; sacred Gaumukh Glacier lies 18 km further."
        ),
        CharDhamShrine(
            id = "shrine_kedarnath",
            destinationId = "kedarnath",
            order = 3,
            nameHi = "केदारनाथ",
            nameEn = "Kedarnath",
            deityHi = "भगवान शिव (ज्योतिर्लिंग)",
            deityEn = "Lord Shiva (Jyotirlinga)",
            riverHi = "मंदाकिनी नदी",
            riverEn = "Mandakini River",
            altitudeMeters = 3583,
            baseTownHi = "गौरीकुंड",
            baseTownEn = "Gaurikund",
            trekKm = 16.0,
            seasonHi = "मई से भाई दूज",
            seasonEn = "May – Oct/Nov",
            noteHi = "सर्दियों में उत्सव डोली उखीमठ के ओंकारेश्वर मंदिर लाई जाती है।",
            noteEn = "Winter seat shifts down to Omkareshwar Temple, Ukhimath."
        ),
        CharDhamShrine(
            id = "shrine_badrinath",
            destinationId = "badrinath",
            order = 4,
            nameHi = "बद्रीनाथ",
            nameEn = "Badrinath",
            deityHi = "भगवान विष्णु",
            deityEn = "Lord Vishnu",
            riverHi = "अलकनंदा नदी",
            riverEn = "Alaknanda River",
            altitudeMeters = 3133,
            baseTownHi = "जोशीमठ / बद्रीनाथ",
            baseTownEn = "Joshimath / Badrinath",
            trekKm = 0.0,
            seasonHi = "मई से नवंबर",
            seasonEn = "May – Nov",
            noteHi = "यात्रा का अंतिम व चौथा धाम; शीतकालीन पूजा जोशीमठ में होती है।",
            noteEn = "Final stop of the circuit; winter worship held at Joshimath."
        ),
        CharDhamShrine(
            id = "shrine_hemkund",
            destinationId = "valley_of_flowers",
            order = 5,
            nameHi = "हेमकुंड साहिब",
            nameEn = "Hemkund Sahib",
            deityHi = "गुरुद्वारा श्री हेमकुंड साहिब",
            deityEn = "Guru Gobind Singh Ji",
            riverHi = "हेमकुंड सरोवर",
            riverEn = "Hemkund Glacial Lake",
            altitudeMeters = 4329,
            baseTownHi = "घांघरिया",
            baseTownEn = "Ghangaria",
            trekKm = 19.0,
            seasonHi = "मई अंत से अक्टूबर",
            seasonEn = "Late May – Early Oct",
            noteHi = "विश्व के सर्वोच्च गुरुद्वारों में से एक, सप्तश्रृंग शिखरों से घिरा।",
            noteEn = "One of the highest Sikh shrines in the world beside an icy lake."
        )
    )

    val yatraChecklist: List<YatraChecklistItem> = listOf(
        YatraChecklistItem("chk_reg", "ऑनलाइन यात्रा पंजीकरण (QR कार्ड)", "Yatra Registration QR Pass", "पंजीकरण पोर्टल से अनिवार्य पास डाउनलोड कर ऑफलाइन रखें।", "Save a printed and offline copy of your Uttarakhand Tourist Care pass."),
        YatraChecklistItem("chk_layers", "थर्मल व गरम ऊनी कपड़े", "Thermal Layers & Fleece Jacket", "उच्च ऊँचाई पर मौसम अचानक बदल जाता है।", "Weather changes fast above 3,000 m; pack windproof layers."),
        YatraChecklistItem("chk_rain", "रेन कोट व पोंचो", "Raincoat / Poncho", "पहाड़ों में अचानक हल्की बारिश व धुंध आम है।", "Sudden alpine drizzles happen even in peak summer."),
        YatraChecklistItem("chk_shoes", "मजबूत ग्रिप वाले ट्रैकिंग जूते", "Grippy Trekking Shoes", "केदारनाथ व यमुनोत्री के पत्थर मार्ग पर फिसलन से बचाव।", "Essential for wet stone steps on Kedarnath and Yamunotri trails."),
        YatraChecklistItem("chk_meds", "फर्स्ट एड व निजी दवाइयाँ", "First Aid & Personal Medicines", "सिरदर्द, थकान, ओआरएस व नियमित दवाइयाँ साथ रखें।", "Carry ORS sachets, blister bandages, and altitude essentials."),
        YatraChecklistItem("chk_id", "आधार / मूल पहचान पत्र व नकद", "Original ID & Emergency Cash", "ऊपर के पड़ावों पर नेटवर्क न चलने पर नकद काम आता है।", "UPI can fail in remote valleys; keep modest cash on hand.")
    )

    val dishes: List<PahadiDish> = listOf(
        PahadiDish(
            id = "kafuli",
            nameHi = "काफूली",
            nameEn = "Kafuli",
            region = Division.GARHWAL,
            typeHi = "पौष्टिक मुख्य व्यंजन",
            typeEn = "Nourishing Main",
            descriptionHi = "उत्तराखंड की पहचान—पालक और मेथी के पत्तों से लोहे की कड़ाही में बनी गाढ़ी हरी सब्ज़ी जो गरमा-गरम भात के साथ परोसी जाती है।",
            descriptionEn = "Uttarakhand's signature iron-wok dish made from slow-simmered spinach and fenugreek leaves thickened with roasted rice paste.",
            ingredientsHi = listOf("पालक व मेथी के ताजे पत्ते", "चावल का पेस्ट (आलन)", "जखिया तड़का", "लहसुन व हरी मिर्च", "हल्दी, नमक व सरसों का तेल"),
            ingredientsEn = listOf("Fresh spinach & fenugreek leaves", "Rice flour slurry (Aalan)", "Jakhiya wild mustard seeds", "Garlic & green chillies", "Mustard oil & turmeric"),
            stepsHi = listOf("पालक व मेथी को धोकर उबालें और दरदरा पीस लें।", "लोहे की कड़ाही में सरसों के तेल में जखिया व लहसुन भूनें।", "पिसी सब्ज़ी डालकर धीमी आंच पर 10 मिनट पकाएँ।", "चावल का घोल मिलाकर गाढ़ा करें और भात के साथ परोसें।"),
            stepsEn = listOf("Blanch spinach and fenugreek leaves, then coarsely grind.", "Temper jakhiya seeds and crushed garlic in hot mustard oil in an iron kadhai.", "Add greens and simmer gently for 10 minutes.", "Stir in rice paste to thicken and serve hot over steamed rice."),
            accentIndex = 0
        ),
        PahadiDish(
            id = "aloo_gutke",
            nameHi = "आलू के गुटके",
            nameEn = "Aloo Ke Gutke",
            region = Division.KUMAON,
            typeHi = "पर्वतीय साइड डिश",
            typeEn = "Classic Side Dish",
            descriptionHi = "कुमाऊँ के हर घर व त्यौहार की जान—जखिया और साबुत लाल मिर्च के तड़के में भुने हुए उबले पहाड़ी आलू।",
            descriptionEn = "Crispy golden boiled Pahadi potatoes tossed with crackling jakhiya seeds, roasted coriander, and smoky red chillies.",
            ingredientsHi = listOf("उबले पहाड़ी आलू", "जखिया दाना", "धनिया पाउडर व हल्दी", "सूखी लाल मिर्च", "ताजा हरा धनिया"),
            ingredientsEn = listOf("Boiled mountain potatoes", "Jakhiya seeds", "Coriander & turmeric powder", "Whole dried red chillies", "Fresh cilantro"),
            stepsHi = listOf("उबले आलुओं को छोटे टुकड़ों में काटें।", "सरसों तेल में जखिया और सूखी लाल मिर्च चटकाएँ।", "आलू और मसाले डालकर सुनहरा होने तक मध्यम आंच पर भूनें।", "हरे धनिये से सजाकर रायता या पूरी के साथ परोसें।"),
            stepsEn = listOf("Cube boiled firm potatoes into bite-size chunks.", "Crackle jakhiya and dried red chillies in warm mustard oil.", "Toss potatoes with spices until edges turn crisp and fragrant.", "Garnish generously with fresh cilantro and serve with cucumber raita."),
            accentIndex = 1
        ),
        PahadiDish(
            id = "chainsoo",
            nameHi = "चैंसू",
            nameEn = "Chainsoo",
            region = Division.GARHWAL,
            typeHi = "प्रोटीन युक्त दाल",
            typeEn = "High-Protein Dal",
            descriptionHi = "भुनी और दरदरी पिसी काली उड़द दाल से तैयार सौंधी सुगंध वाली पारंपरिक दाल जो सर्दियों में शरीर को गर्मी देती है।",
            descriptionEn = "An earthy, smoky Garhwali delicacy crafted from dry-roasted black gram lentils ground coarsely and slow-cooked in an iron vessel.",
            ingredientsHi = listOf("काली उड़द दाल", "लहसुन व अदरक", "हींग व जीरा", "लाल मिर्च", "सरसों का तेल"),
            ingredientsEn = listOf("Whole black urad dal", "Garlic & ginger", "Asafoetida & cumin", "Red chilli powder", "Mustard oil"),
            stepsHi = listOf("उड़द दाल को सूखी कड़ाही में सुगंधित होने तक भूनें।", "ठंडा कर दरदरा पीस लें।", "तेल में हींग, जीरा व लहसुन भूनकर पिसी दाल मिलाएँ।", "गर्म पानी डालकर धीमी आंच पर गाढ़ा होने तक पकाएँ।"),
            stepsEn = listOf("Dry-roast black urad dal until deeply fragrant.", "Cool and pulse into a coarse meal.", "Temper asafoetida, cumin, and garlic in oil; stir in roasted dal.", "Pour in hot water and simmer slowly until velvety and rich."),
            accentIndex = 2
        ),
        PahadiDish(
            id = "bal_mithai",
            nameHi = "बाल मिठाई",
            nameEn = "Bal Mithai",
            region = Division.KUMAON,
            typeHi = "प्रसिद्ध मिठाई",
            typeEn = "Iconic Sweet",
            descriptionHi = "अल्मोड़ा की विश्व प्रसिद्ध भूरी खोया मिठाई जिस पर सफेद चीनी के छोटे-छोटे मोती (दाने) लिपटे रहते हैं।",
            descriptionEn = "Almora's beloved caramelized chocolate-brown khoya fudge generously coated with tiny crunchy white sugar pearls.",
            ingredientsHi = listOf("ताजा खोया (मावा)", "गन्ने की चीनी", "सफेद चीनी के दाने", "देसी घी व इलायची"),
            ingredientsEn = listOf("Fresh milk khoya", "Cane sugar", "White sugar pearls", "Desi ghee & cardamom"),
            stepsHi = listOf("खोये को कड़ाही में धीमी आंच पर गाढ़ा भूरा होने तक भूनें।", "चीनी की चाशनी मिलाकर थाली में जमाएँ।", "ठंडा होने पर चौकोर टुकड़ों में काटें।", "हर टुकड़े को सफेद चीनी के दानों में लपेट दें।"),
            stepsEn = listOf("Slow-roast khoya over low flame until rich mahogany brown.", "Fold in melted sugar syrup and press into a greased tray.", "Once set, slice neatly into bite-sized fudge rectangles.", "Coat every piece evenly with crisp white sugar pearls."),
            accentIndex = 3
        ),
        PahadiDish(
            id = "jhangora_kheer",
            nameHi = "झंगोरा की खीर",
            nameEn = "Jhangora Kheer",
            region = Division.GARHWAL,
            typeHi = "पर्वतीय मीठा",
            typeEn = "Heritage Dessert",
            descriptionHi = "स्थानीय मोटे अनाज झंगोरा (बार्नयार्ड मिलेट), गाढ़े दूध, केसर और काजू-बादाम से बनी हल्की व स्वादिष्ट खीर।",
            descriptionEn = "A fragrant, wholesome Pahadi pudding simmered from local barnyard millet (jhangora), creamy milk, saffron, and mountain nuts.",
            ingredientsHi = listOf("झंगोरा (समा चावल)", "फुल क्रीम दूध", "केसर के धागे", "गुड़ या चीनी", "सूखे मेवे व इलायची"),
            ingredientsEn = listOf("Jhangora barnyard millet", "Full-cream milk", "Saffron strands", "Jaggery or sugar", "Almonds, cashews & cardamom"),
            stepsHi = listOf("झंगोरा धोकर 15 मिनट भिगो दें।", "गाढ़े होते दूध में डालकर नरम होने तक धीमे पकाएँ।", "इलायची, केसर और चीनी/गुड़ मिलाकर कुछ मिनट और उबालें।", "मेवे डालकर गुनगुना या ठंडा परोसें।"),
            stepsEn = listOf("Rinse jhangora millet and soak briefly for 15 minutes.", "Simmer slowly in reducing milk until plump and tender.", "Add cardamom, saffron strands, and sweetener.", "Top with roasted nuts and enjoy warm or chilled."),
            accentIndex = 1
        ),
        PahadiDish(
            id = "phaanu",
            nameHi = "फाणू",
            nameEn = "Phaanu",
            region = Division.GARHWAL,
            typeHi = "पौष्टिक दाल करी",
            typeEn = "Village Lentil Stew",
            descriptionHi = "गहत और अन्य स्थानीय दालों को रातभर भिगोकर व पीसकर बनाई गई गाढ़ी पारंपरिक करी जो पूरे गढ़वाल में पसंद की जाती है।",
            descriptionEn = "A hearty Garhwali stew made by soaking and grinding heirloom mountain lentils (especially gahat) into a velvety aromatic broth.",
            ingredientsHi = listOf("गहत या मिक्स पहाड़ी दाल", "टमाटर व अदरक", "जखिया व हींग", "धनिया पाउडर", "हरा धनिया"),
            ingredientsEn = listOf("Gahat / mixed mountain lentils", "Tomatoes & ginger", "Jakhiya & asafoetida", "Ground coriander", "Fresh cilantro"),
            stepsHi = listOf("दाल को रातभर भिगोकर बारीक पीस लें।", "कड़ाही में जखिया, हींग व टमाटर का तड़का लगाएँ।", "दाल पेस्ट और पानी डालकर धीमी आंच पर पकाएँ।", "ऊपर से घी का तड़का देकर गरम चावल के साथ खाएँ।"),
            stepsEn = listOf("Soak lentils overnight and blend into a smooth paste.", "Sauté jakhiya, asafoetida, ginger, and tomatoes in oil.", "Add lentil paste and water; simmer until aromatic.", "Finish with a drizzle of warm ghee alongside rice."),
            accentIndex = 0
        )
    )

    val festivals: List<Festival> = listOf(
        Festival(
            id = "phool_dei",
            nameHi = "फूल देई",
            nameEn = "Phool Dei",
            monthHi = "मार्च (चैत्र संक्रांति)",
            monthEn = "March (Chaitra)",
            regionHi = "संपूर्ण उत्तराखंड",
            regionEn = "Across Uttarakhand",
            storyHi = "वसंत ऋतु के स्वागत में छोटे बच्चे सुबह घर-घर की देहरी पर ताजे फूल, चावल और गुड़ रखकर सुख-समृद्धि के लोकगीत गाते हैं।",
            storyEn = "Children greet spring by decorating village thresholds with freshly picked blossoms, rice, and jaggery while singing joyful folk blessings.",
            accentIndex = 0
        ),
        Festival(
            id = "harela",
            nameHi = "हरेला",
            nameEn = "Harela",
            monthHi = "जुलाई (श्रावण)",
            monthEn = "July (Monsoon)",
            regionHi = "मुख्यतः कुमाऊँ व संपूर्ण राज्य",
            regionEn = "Kumaon & Statewide",
            storyHi = "हरियाली और पर्यावरण संरक्षण का महापर्व। सात प्रकार के अनाज बोकर हरे-भरे अंकुरों को शुभ प्रतीक के रूप में सिर पर रखा जाता है और वृक्षारोपण होता है।",
            storyEn = "A cherished celebration of green harvests and ecology where seven grains are sprouted indoors, gifted as blessings, and paired with community tree planting.",
            accentIndex = 2
        ),
        Festival(
            id = "nanda_devi_raj_jat",
            nameHi = "नंदा देवी राज जात",
            nameEn = "Nanda Devi Raj Jat",
            monthHi = "हर 12 वर्ष में (भाद्रपद)",
            monthEn = "Every 12 Years (Aug–Sep)",
            regionHi = "चमोली, गढ़वाल एवं कुमाऊँ",
            regionEn = "Garhwal & Kumaon",
            storyHi = "हिमालय की सबसे अनूठी और भव्य पारंपरिक पदयात्रा जो लगभग 280 किमी की कठिन दूरी तय कर होमकुंड तक माँ नंदा देवी को विदा करती है।",
            storyEn = "One of the grandest Himalayan cultural pilgrimages—a 280 km ceremonial procession through alpine ridges bidding farewell to Goddess Nanda Devi.",
            accentIndex = 1
        ),
        Festival(
            id = "ghughutia",
            nameHi = "घुघुतिया (उत्तरायणी)",
            nameEn = "Ghughutia / Uttarayani",
            monthHi = "जनवरी (मकर संक्रांति)",
            monthEn = "January (Makar Sankranti)",
            regionHi = "कुमाऊँ मंडल",
            regionEn = "Kumaon Region",
            storyHi = "आटे और गुड़ से बने मीठे घुघुते (पक्षी आकार) की मालाएँ पहनकर बच्चे कौवों को 'काले कौवा' गीत गाकर आमंत्रित करते हैं।",
            storyEn = "Families craft garlands of sweet wheat-and-jaggery birds (ghughute) as children playfully call out folk songs to invite migratory crows at dawn.",
            accentIndex = 3
        ),
        Festival(
            id = "igas",
            nameHi = "इगास-बग्वाल",
            nameEn = "Igas-Bagwal",
            monthHi = "दीपावली के 11 दिन बाद",
            monthEn = "11 Days After Diwali",
            regionHi = "गढ़वाल मंडल",
            regionEn = "Garhwal Region",
            storyHi = "उत्तराखंड की विशेष लोक दीपावली। इस रात वीर माधो सिंह भंडारी की स्मृति में पारंपरिक 'भैलो' घुमाकर जश्न और लोकनृत्य होता है।",
            storyEn = "Uttarakhand's beloved folk Diwali marked by flaming pinewood 'bhailo' swings, brass drum rhythms, and festive village dances.",
            accentIndex = 0
        )
    )

    val districts: List<DistrictInfo> = listOf(
        // Garhwal (7)
        DistrictInfo("देहरादून", "Dehradun", Division.GARHWAL, "Dehradun", 640, "राजधानी, मसूरी व ऋषिकेश", "State capital, Mussoorie & Rishikesh"),
        DistrictInfo("हरिद्वार", "Haridwar", Division.GARHWAL, "Haridwar", 314, "हर की पौड़ी व कुंभ नगरी", "Har Ki Pauri & Kumbh heritage"),
        DistrictInfo("चमोली", "Chamoli", Division.GARHWAL, "Gopeshwar", 1550, "बद्रीनाथ, औली व फूलों की घाटी", "Badrinath, Auli & Valley of Flowers"),
        DistrictInfo("रुद्रप्रयाग", "Rudraprayag", Division.GARHWAL, "Rudraprayag", 895, "केदारनाथ व चोपता-तुंगनाथ", "Kedarnath & Chopta-Tungnath"),
        DistrictInfo("उत्तरकाशी", "Uttarkashi", Division.GARHWAL, "Uttarkashi", 1158, "गंगोत्री, यमुनोत्री व हर्सिल", "Gangotri, Yamunotri & Harsil"),
        DistrictInfo("टिहरी गढ़वाल", "Tehri Garhwal", Division.GARHWAL, "New Tehri", 1550, "टिहरी झील व धनोल्टी", "Tehri Lake & Dhanaulti"),
        DistrictInfo("पौड़ी गढ़वाल", "Pauri Garhwal", Division.GARHWAL, "Pauri", 1814, "लैंसडाउन व खिर्सू दृश्य", "Lansdowne & Khirsu ridges"),
        // Kumaon (6)
        DistrictInfo("नैनीताल", "Nainital", Division.KUMAON, "Nainital", 2084, "नैनी झील, भीमताल व कॉर्बेट", "Naini Lake, Bhimtal & Corbett"),
        DistrictInfo("अल्मोड़ा", "Almora", Division.KUMAON, "Almora", 1642, "जागेश्वर, कसार देवी व बाल मिठाई", "Jageshwar, Kasar Devi & Bal Mithai"),
        DistrictInfo("पिथौरागढ़", "Pithoragarh", Division.KUMAON, "Pithoragarh", 1627, "मुनस्यारी व आदि कैलाश", "Munsiyari & Adi Kailash"),
        DistrictInfo("बागेश्वर", "Bageshwar", Division.KUMAON, "Bageshwar", 1004, "बैजनाथ व पिंडारी ग्लेशियर", "Baijnath & Pindari Glacier"),
        DistrictInfo("चंपावत", "Champawat", Division.KUMAON, "Champawat", 1615, "लोहाघाट व मायावती आश्रम", "Lohaghat & Mayawati Ashram"),
        DistrictInfo("ऊधम सिंह नगर", "Udham Singh Nagar", Division.KUMAON, "Rudrapur", 210, "पंतनगर, नानकमत्ता व तराई क्षेत्र", "Pantnagar, Nanakmatta & Terai plains")
    )

    val pahadiPhrases: List<PahadiPhrase> = listOf(
        PahadiPhrase("p1", "Kumaoni / Garhwali", "जय बद्री विशाल / नमस्कार", "Jai Badri Vishal", "पवित्र अभिवादन", "Sacred greeting"),
        PahadiPhrase("p2", "Kumaoni", "पैलाग / प्रणाम", "Pailag", "बड़ों को आदरपूर्वक प्रणाम", "Respectful greeting to elders"),
        PahadiPhrase("p3", "Garhwali", "कन छ? / ठीक छ?", "Kan chha?", "आप कैसे हैं?", "How are you?"),
        PahadiPhrase("p4", "Garhwali", "बहुत भलु!", "Bahut bhalu!", "बहुत अच्छा!", "Very good / wonderful!"),
        PahadiPhrase("p5", "Kumaoni", "भल हुनो?", "Bhal huno?", "सब कुशल है?", "Is everything well?"),
        PahadiPhrase("p6", "Garhwali", "बाठो कख जांद?", "Baatho kakh jaand?", "यह रास्ता कहाँ जाता है?", "Where does this trail lead?")
    )

    val helplines: List<Helpline> = listOf(
        Helpline("h1", "आपातकालीन सेवा (पुलिस / अग्नि / चिकित्सा)", "National Emergency (Police/Fire/Med)", "112", "24×7 तुरंत सहायता", "24×7 immediate response", isUrgent = true),
        Helpline("h2", "आपदा प्रबंधन नियंत्रण कक्ष", "Uttarakhand Disaster Helpline", "1070", "भूस्खलन, मौसम व सड़क अवरोध", "Landslides, weather & roadblocks", isUrgent = true),
        Helpline("h3", "राज्य एम्बुलेंस सेवा", "Mountain Ambulance Service", "108", "निःशुल्क आपात चिकित्सा", "Free emergency medical aid"),
        Helpline("h4", "उत्तराखंड पर्यटन सहायता केंद्र", "Tourist Helpline (Toll-Free)", "1364", "यात्रा जानकारी व सुझाव", "Yatra info & travel assistance"),
        Helpline("h5", "SDRF उत्तराखंड नियंत्रण कक्ष", "SDRF Rescue Control Room", "01352410197", "पर्वतीय बचाव व राहत दल", "Mountain rescue & relief team")
    )

    val seasonTipsEn: List<Pair<String, String>> = listOf(
        "Mar – Apr" to "Spring rhododendrons (Buransh) bloom across forests; crisp skies.",
        "May – Jun" to "Prime Char Dham Yatra window & pleasant hill escapes.",
        "Jul – Aug" to "Valley of Flowers peaks; expect monsoon showers & landslides.",
        "Sep – Nov" to "Crystal-clear Nanda Devi views & vibrant autumn trekking.",
        "Dec – Feb" to "Snowfall in Auli, Chopta, Dhanaulti & tranquil winter hills."
    )

    val seasonTipsHi: List<Pair<String, String>> = listOf(
        "मार्च – अप्रैल" to "बुरांश के लाल फूलों से खिलते पहाड़ और सुहावना मौसम।",
        "मई – जून" to "चार धाम यात्रा का मुख्य समय और ठंडे हिल स्टेशन।",
        "जुलाई – अगस्त" to "फूलों की घाटी का शिखर सौंदर्य; बारिश व भूस्खलन में सावधानी।",
        "सितंबर – नवंबर" to "नंदा देवी के स्पष्ट दर्शन और ट्रैकिंग का सर्वोत्तम समय।",
        "दिसंबर – फरवरी" to "औली, चोपता और धनोल्टी में बर्फबारी व शीतकालीन भ्रमण।"
    )
}
