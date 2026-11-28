package com.example.data.repository

import com.example.data.local.EnquiryEntity
import com.example.model.AgroProduct
import com.example.model.AvailabilityStatus
import com.example.model.CropType
import com.example.model.EnquiryStatus
import com.example.model.LocalizedText
import com.example.model.ProductCategory

object SampleCatalog {

    val products: List<AgroProduct> = listOf(
        // ==================== SEEDS (4) ====================
        AgroProduct(
            id = "seed_cotton_bg2",
            name = LocalizedText(
                en = "Vidarbha Gold BG-II Cotton Seed (Sample)",
                hi = "विदर्भ गोल्ड बीजी-II कपास बीज (नमूना)",
                mr = "विदर्भ गोल्ड बीजी-२ कापूस बियाणे (नमुना)"
            ),
            category = ProductCategory.SEEDS,
            crops = listOf(CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample hybrid cotton seed packet suited for medium-to-heavy black cotton soil in Akola region.",
                hi = "अकोला क्षेत्र की मध्यम से भारी काली मिट्टी के लिए उपयुक्त नमूना संकर कपास बीज पैकेट।",
                mr = "अकोला परिसरातील मध्यम ते भारी काळ्या जमिनीसाठी उपयुक्त नमुना संकरित कापूस बियाणे पॅकेट."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog entry for Kharif sowing planning. Verify certified packet tag, germination details, and local Krishi Vigyan Kendra spacing guidance before sowing.",
                hi = "खरीफ बुवाई योजना के लिए नमूना सूची प्रविष्टि। बुवाई से पहले प्रमाणित टैग और स्थानीय कृषि विशेषज्ञ की दूरी सलाह अवश्य जांचें।",
                mr = "खरीप पेरणी नियोजनासाठी नमुना नोंद. पेरणीपूर्वी प्रमाणित टॅग आणि स्थानिक कृषी तज्ज्ञांचा सल्ला तपासा."
            ),
            samplePriceInr = 864,
            unitLabel = LocalizedText("475 g Packet", "475 ग्राम पैकेट", "४७५ ग्रॅम पॅकेट"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "seed_soybean_js335",
            name = LocalizedText(
                en = "JS-335 Soybean Foundation Seed (Sample)",
                hi = "जेएस-335 सोयाबीन आधार बीज (नमूना)",
                mr = "जेएस-३३५ सोयाबीन पायाभूत बियाणे (नमुना)"
            ),
            category = ProductCategory.SEEDS,
            crops = listOf(CropType.SOYBEAN),
            shortDescription = LocalizedText(
                en = "Popular rainfed soybean variety sample known for uniform pod filling in Vidarbha Kharif farms.",
                hi = "विदर्भ की वर्षा आधारित खेती में एकसमान फली भराव के लिए प्रसिद्ध नमूना सोयाबीन किस्म।",
                mr = "विदर्भातील जिरायती खरीप शेतीसाठी एकसमान शेंगा भरणाऱ्या लोकप्रिय सोयाबीन वाणाचा नमुना."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog entry. Check moisture readiness and consult Ranware Agro Agency or local agronomist for seed-rate planning.",
                hi = "नमूना सूची प्रविष्टि। बुवाई से पहले नमी की स्थिति और बीज दर की जानकारी कृषि विशेषज्ञ से लें।",
                mr = "नमुना नोंद. पेरणीपूर्वी जमिनीतील ओलावा तपासा व बियाणे प्रमाणासाठी कृषी सल्लागारांशी संपर्क साधा."
            ),
            samplePriceInr = 2450,
            unitLabel = LocalizedText("30 kg Bag", "30 किग्रा बैग", "३० किलो बॅग"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "seed_wheat_gw322",
            name = LocalizedText(
                en = "GW-322 Sharbati Wheat Seed (Sample)",
                hi = "जीडब्ल्यू-322 शरबती गेहूँ बीज (नमूना)",
                mr = "जीडब्ल्यू-३२२ शरबती गहू बियाणे (नमुना)"
            ),
            category = ProductCategory.SEEDS,
            crops = listOf(CropType.WHEAT),
            shortDescription = LocalizedText(
                en = "Rabi season sample wheat variety suited for timely irrigated sowing with bold amber grains.",
                hi = "रबी मौसम की सिंचित समय पर बुवाई के लिए सुनहरे दानों वाली नमूना गेहूँ किस्म।",
                mr = "रब्बी हंगामातील वेळेवर बागायती पेरणीसाठी चमकदार दाण्यांच्या गव्हाचा नमुना वाण."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample Rabi seed listing. Confirm irrigation schedule and regional suitability with an agricultural officer.",
                hi = "रबी बीज नमूना प्रविष्टि। सिंचाई और क्षेत्रीय उपयुक्तता के लिए कृषि अधिकारी से परामर्श करें।",
                mr = "रब्बी बियाणे नमुना नोंद. सिंचन वेळापत्रक व क्षेत्रीय योग्यतेसाठी कृषी अधिकाऱ्यांचा सल्ला घ्या."
            ),
            samplePriceInr = 1680,
            unitLabel = LocalizedText("40 kg Bag", "40 किग्रा बैग", "४० किलो बॅग"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "seed_tur_bsmr736",
            name = LocalizedText(
                en = "BSMR-736 Pigeon Pea (Tur) Seed (Sample)",
                hi = "बीएसएमआर-736 अरहर (तूर) बीज (नमूना)",
                mr = "बीएसएमआर-७३६ तूर बियाणे (नमुना)"
            ),
            category = ProductCategory.SEEDS,
            crops = listOf(CropType.PIGEON_PEA),
            shortDescription = LocalizedText(
                en = "Red-seeded sample tur variety suited for sole cropping or cotton/soybean intercropping.",
                hi = "कपास या सोयाबीन के साथ अंतरफसल या एकल बुवाई के लिए उपयुक्त लाल दाने वाला नमूना तूर बीज।",
                mr = "कापूस किंवा सोयाबीनमध्ये आंतरपीक किंवा सलग पेरणीसाठी योग्य लाल दाण्यांच्या तुरीचा नमुना."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog entry. Review intercrop row ratios and drainage conditions with an agricultural advisor.",
                hi = "नमूना सूची प्रविष्टि। अंतरफसल पंक्ति अनुपात और जल निकासी के लिए कृषि सलाहकार से बात करें।",
                mr = "नमुना नोंद. आंतरपीक ओळ प्रमाण व निचऱ्याच्या व्यवस्थेबाबत कृषी तज्ज्ञांचे मार्गदर्शन घ्या."
            ),
            samplePriceInr = 1420,
            unitLabel = LocalizedText("5 kg Pack", "5 किग्रा पैक", "५ किलो पॅक"),
            availability = AvailabilityStatus.LIMITED_STOCK
        ),

        // ==================== FERTILIZERS (4) ====================
        AgroProduct(
            id = "fert_dap_1846",
            name = LocalizedText(
                en = "DAP 18-46-0 Granular Fertilizer (Sample)",
                hi = "डी.ए.पी. 18-46-0 दानेदार उर्वरक (नमूना)",
                mr = "डी.ए.पी. १८-४६-० दाणेदार खत (नमुना)"
            ),
            category = ProductCategory.FERTILIZERS,
            crops = listOf(CropType.COTTON, CropType.SOYBEAN, CropType.WHEAT, CropType.PIGEON_PEA),
            shortDescription = LocalizedText(
                en = "Sample basal nitrogen and phosphorus fertilizer bag used during sowing preparation.",
                hi = "बुवाई के समय आधार पोषण के लिए प्रयुक्त नाइट्रोजन व फॉस्फोरस युक्त नमूना उर्वरक।",
                mr = "पेरणीच्या वेळी नत्र व स्फुरद पुरवण्यासाठी वापरल्या जाणाऱ्या खताचा नमुना."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample nutrient entry. Always base soil nutrient application on a soil health card and agronomist advice.",
                hi = "नमूना पोषण प्रविष्टि। मिट्टी परीक्षण कार्ड और कृषि विशेषज्ञ की सलाह के अनुसार ही खाद का उपयोग करें।",
                mr = "नमुना खत नोंद. माती परीक्षण अहवाल आणि कृषी तज्ज्ञांच्या शिफारसीनुसारच खत व्यवस्थापन करा."
            ),
            samplePriceInr = 1350,
            unitLabel = LocalizedText("50 kg Bag", "50 किग्रा बैग", "५० किलो बॅग"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "fert_npk_191919",
            name = LocalizedText(
                en = "NPK 19:19:19 Water-Soluble Grade (Sample)",
                hi = "एन.पी.के. 19:19:19 घुलनशील खाद (नमूना)",
                mr = "एन.पी.के. १९:१९:१९ विद्राव्य खत (नमुना)"
            ),
            category = ProductCategory.FERTILIZERS,
            crops = listOf(CropType.COTTON, CropType.SOYBEAN, CropType.WHEAT, CropType.PIGEON_PEA),
            shortDescription = LocalizedText(
                en = "Balanced water-soluble sample nutrient pack supporting early vegetative crop vigor.",
                hi = "प्रारंभिक वानस्पतिक बढ़वार के लिए संतुलित जल-घुलनशील नमूना पोषक पैक।",
                mr = "पिकाच्या सुरुवातीच्या वाढीसाठी संतुलित पाण्यात विरघळणारे नमुना खत."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog item. Consult the package label and a qualified agronomist for stage-specific suitability.",
                hi = "नमूना सूची उत्पाद। फसल अवस्था के अनुसार उपयुक्तता के लिए उत्पाद लेबल व विशेषज्ञ से परामर्श लें।",
                mr = "नमुना नोंद. पिकाच्या अवस्थेनुसार वापरासाठी अधिकृत लेबल व कृषी तज्ज्ञांचा सल्ला घ्या."
            ),
            samplePriceInr = 145,
            unitLabel = LocalizedText("1 kg Pack", "1 किग्रा पैक", "१ किलो पॅक"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "fert_zinc_boron",
            name = LocalizedText(
                en = "Zinc + Boron Soil Micronutrient Mix (Sample)",
                hi = "जिंक + बोरॉन सूक्ष्म पोषक मिश्रण (नमूना)",
                mr = "झिंक + बोरॉन सूक्ष्म अन्नद्रव्य मिश्रण (नमुना)"
            ),
            category = ProductCategory.FERTILIZERS,
            crops = listOf(CropType.COTTON, CropType.SOYBEAN, CropType.PIGEON_PEA),
            shortDescription = LocalizedText(
                en = "Sample micronutrient blend designed to address soil zinc and boron deficiencies.",
                hi = "मिट्टी में जिंक और बोरॉन की कमी को दूर करने हेतु नमूना सूक्ष्म पोषक मिश्रण।",
                mr = "जमिनीतील झिंक व बोरॉनची कमतरता भरून काढण्यासाठी नमुना सूक्ष्म अन्नद्रव्य मिश्रण."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample micronutrient listing. Confirm deficiency via soil testing before selecting micronutrient inputs.",
                hi = "नमूना प्रविष्टि। सूक्ष्म पोषक तत्वों के चयन से पहले मिट्टी जांच द्वारा पुष्टि अवश्य करें।",
                mr = "नमुना नोंद. सूक्ष्म अन्नद्रव्ये वापरण्यापूर्वी माती परीक्षणाद्वारे गरज तपासून पहा."
            ),
            samplePriceInr = 420,
            unitLabel = LocalizedText("5 kg Pack", "5 किग्रा पैक", "५ किलो पॅक"),
            availability = AvailabilityStatus.LIMITED_STOCK
        ),
        AgroProduct(
            id = "fert_urea_neem",
            name = LocalizedText(
                en = "Neem Coated Urea 46% N (Sample)",
                hi = "नीम लेपित यूरिया 46% N (नमूना)",
                mr = "निंबोळी लेपित युरिया ४६% N (नमुना)"
            ),
            category = ProductCategory.FERTILIZERS,
            crops = listOf(CropType.COTTON, CropType.WHEAT),
            shortDescription = LocalizedText(
                en = "Sample slow-release nitrogen fertilizer bag commonly requested for cotton and wheat top-dressing.",
                hi = "कपास और गेहूँ में टॉप-ड्रेसिंग के लिए प्रयुक्त नीम लेपित नाइट्रोजन खाद का नमूना।",
                mr = "कापूस आणि गहू पिकांसाठी वापरल्या जाणाऱ्या निंबोळी लेपित युरियाचा नमुना."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog reference. Follow government soil-health recommendations and agency guidance.",
                hi = "नमूना सूची संदर्भ। मृदा स्वास्थ्य सिफारिशों और कृषि एजेंसी मार्गदर्शन का पालन करें।",
                mr = "नमुना संदर्भ. मृदा आरोग्य कार्ड शिफारसी आणि कृषी सल्ल्यानुसार वापर करा."
            ),
            samplePriceInr = 266,
            unitLabel = LocalizedText("45 kg Bag", "45 किग्रा बैग", "४५ किलो बॅग"),
            availability = AvailabilityStatus.IN_STOCK
        ),

        // ==================== PESTICIDES / CROP PROTECTION (4) ====================
        AgroProduct(
            id = "pest_fungicide_care",
            name = LocalizedText(
                en = "Broad-Spectrum Crop Fungicide (Sample)",
                hi = "व्यापक फसल फफूंदनाशी उत्पाद (नमूना)",
                mr = "व्यापक बुरशीनाशक पीक संरक्षण (नमुना)"
            ),
            category = ProductCategory.PESTICIDES,
            crops = listOf(CropType.SOYBEAN, CropType.PIGEON_PEA, CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample crop-protection fungicide listing for leaf-spot and blight enquiry support.",
                hi = "पत्ती धब्बा व झुलसा रोग की पूछताछ हेतु नमूना फफूंदनाशी फसल सुरक्षा उत्पाद।",
                mr = "पानांवरील ठिपके व करपा रोगाच्या चौकशीसाठी नमुना बुरशीनाशक नोंद."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample information only. Do not use without field diagnosis. Consult a qualified agricultural expert and strictly follow the official product label.",
                hi = "केवल सामान्य नमूना जानकारी। बिना विशेषज्ञ जांच के उपयोग न करें। योग्य कृषि विशेषज्ञ से सलाह लें और आधिकारिक उत्पाद लेबल का पालन करें।",
                mr = "केवळ सामान्य नमुना माहिती. तज्ज्ञांच्या तपासणीशिवाय वापरू नका. प्रमाणित कृषी तज्ज्ञांचा सल्ला घ्या व अधिकृत लेबलचे पालन करा."
            ),
            samplePriceInr = 680,
            unitLabel = LocalizedText("500 g Pack", "500 ग्राम पैक", "५०० ग्रॅम पॅक"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "pest_herbicide_select",
            name = LocalizedText(
                en = "Selective Weed Management Formulation (Sample)",
                hi = "चयनात्मक खरपतवार प्रबंधन उत्पाद (नमूना)",
                mr = "निवडक तण नियंत्रण उत्पादन (नमुना)"
            ),
            category = ProductCategory.PESTICIDES,
            crops = listOf(CropType.SOYBEAN, CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample weed-control category entry for early Kharif field management enquiries.",
                hi = "प्रारंभिक खरीफ खेत खरपतवार नियंत्रण पूछताछ के लिए नमूना उत्पाद प्रविष्टि।",
                mr = "खरीप हंगामातील तण व्यवस्थापनाच्या चौकशीसाठी नमुना उत्पादन नोंद."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample information only. Weed control depends on crop stage and soil moisture. Consult an agricultural officer and follow official label instructions.",
                hi = "केवल सामान्य नमूना जानकारी। खरपतवार नियंत्रण फसल अवस्था और नमी पर निर्भर करता है। कृषि अधिकारी से सलाह लें व आधिकारिक लेबल पढ़ें।",
                mr = "केवळ सामान्य नमुना माहिती. तण नियंत्रण पिकाची अवस्था व ओलाव्यावर अवलंबून असते. कृषी अधिकाऱ्यांचा सल्ला घ्या व लेबल वाचा."
            ),
            samplePriceInr = 890,
            unitLabel = LocalizedText("1 Litre Pack", "1 लीटर पैक", "१ लिटर पॅक"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "pest_seed_protect",
            name = LocalizedText(
                en = "Bio Seed-Coating Protectant (Sample)",
                hi = "जैव बीज उपचार रक्षक (नमूना)",
                mr = "जैविक बीजप्रक्रिया संरक्षक (नमुना)"
            ),
            category = ProductCategory.PESTICIDES,
            crops = listOf(CropType.SOYBEAN, CropType.PIGEON_PEA, CropType.WHEAT),
            shortDescription = LocalizedText(
                en = "Sample biological seed-treatment formulation to support healthy seedling emergence.",
                hi = "स्वस्थ अंकुरण को बढ़ावा देने हेतु नमूना जैविक बीज उपचार उत्पाद।",
                mr = "निरोगी उगवणीसाठी उपयुक्त नमुना जैविक बीजप्रक्रिया उत्पादन."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample listing. Consult a qualified agricultural expert and follow official product label directions before seed treatment.",
                hi = "सामान्य नमूना प्रविष्टि। बीज उपचार से पहले योग्य कृषि विशेषज्ञ से परामर्श करें और उत्पाद लेबल के निर्देशों का पालन करें।",
                mr = "सामान्य नमुना नोंद. बीजप्रक्रियेपूर्वी कृषी तज्ज्ञांचा सल्ला घ्या आणि उत्पादनावरील अधिकृत लेबलच्या सूचना पाळा."
            ),
            samplePriceInr = 310,
            unitLabel = LocalizedText("250 ml Bottle", "250 मिली बोतल", "२५० मिली बाटली"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "pest_wheat_shield",
            name = LocalizedText(
                en = "Rust & Foliar Care Formulation (Sample)",
                hi = "गेरुआ व पर्ण सुरक्षा उत्पाद (नमूना)",
                mr = "तांबेरा व पर्णरोग संरक्षण (नमुना)"
            ),
            category = ProductCategory.PESTICIDES,
            crops = listOf(CropType.WHEAT, CropType.SOYBEAN),
            shortDescription = LocalizedText(
                en = "Sample protective crop-care item listed for wheat and pulse foliar enquiries.",
                hi = "गेहूँ व दलहन की पर्ण सुरक्षा पूछताछ के लिए नमूना फसल सुरक्षा उत्पाद।",
                mr = "गहू व कडधान्य पिकांच्या पानांवरील रोग चौकशीसाठी नमुना उत्पादन."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample reference only. Seek field inspection from a qualified agronomist and follow official label safety precautions.",
                hi = "केवल नमूना संदर्भ। योग्य कृषि विशेषज्ञ से खेत की जांच कराएं और आधिकारिक लेबल सुरक्षा निर्देशों का पालन करें।",
                mr = "केवळ नमुना संदर्भ. तज्ज्ञांकडून पिकाची पाहणी करून घ्या व अधिकृत लेबलवरील सुरक्षा सूचना पाळा."
            ),
            samplePriceInr = 540,
            unitLabel = LocalizedText("500 ml Bottle", "500 मिली बोतल", "५०० मिली बाटली"),
            availability = AvailabilityStatus.ON_ORDER
        ),

        // ==================== INSECTICIDES (4) ====================
        AgroProduct(
            id = "ins_sucking_care",
            name = LocalizedText(
                en = "Sucking Pest Care Formulation (Sample)",
                hi = "रस चूसक कीट नियंत्रण उत्पाद (नमूना)",
                mr = "रसशोषक कीड नियंत्रण उत्पादन (नमुना)"
            ),
            category = ProductCategory.INSECTICIDES,
            crops = listOf(CropType.COTTON, CropType.PIGEON_PEA),
            shortDescription = LocalizedText(
                en = "Sample insecticide catalog entry for cotton whitefly, jassid, and thrips enquiries.",
                hi = "कपास में सफेद मक्खी, हरा तेला व थ्रिप्स पूछताछ के लिए नमूना कीटनाशक प्रविष्टि।",
                mr = "कापसातील पांढरी माशी, तुडतुडे व फुलकिडे चौकशीसाठी नमुना कीटकनाशक नोंद."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample information only. Do not apply without verifying pest thresholds. Consult a qualified agricultural expert and follow the official product label.",
                hi = "केवल सामान्य नमूना जानकारी। कीट स्तर की पुष्टि किए बिना उपयोग न करें। योग्य कृषि विशेषज्ञ से सलाह लें व आधिकारिक लेबल का पालन करें।",
                mr = "केवळ सामान्य नमुना माहिती. आर्थिक नुकसान पातळी तपासल्याशिवाय वापरू नका. कृषी तज्ज्ञांचा सल्ला घ्या व अधिकृत लेबल पाळा."
            ),
            samplePriceInr = 620,
            unitLabel = LocalizedText("250 ml Bottle", "250 मिली बोतल", "२५० मिली बाटली"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "ins_pod_borer",
            name = LocalizedText(
                en = "Pod Borer Management Formulation (Sample)",
                hi = "फली छेदक कीट प्रबंधन उत्पाद (नमूना)",
                mr = "शेंगा पोखरणारी अळी व्यवस्थापन (नमुना)"
            ),
            category = ProductCategory.INSECTICIDES,
            crops = listOf(CropType.PIGEON_PEA, CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample crop-protection reference listed for pigeon pea and cotton bollworm enquiries.",
                hi = "तूर फली छेदक व कपास सुंडी पूछताछ हेतु नमूना कीटनाशक सूची प्रविष्टि।",
                mr = "तूर शेंगा अळी व कापूस बोंडअळी चौकशीसाठी नमुना कीटकनाशक संदर्भ."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample information only. Integrated Pest Management (IPM) and expert field advice are essential. Always follow official product label instructions.",
                hi = "केवल सामान्य नमूना जानकारी। समेकित कीट प्रबंधन (IPM) और विशेषज्ञ सलाह आवश्यक है। हमेशा आधिकारिक उत्पाद लेबल के निर्देश मानें।",
                mr = "केवळ सामान्य नमुना माहिती. एकात्मिक कीड व्यवस्थापन (IPM) व तज्ज्ञांचा सल्ला महत्त्वाचा आहे. नेहमी अधिकृत लेबल पाळा."
            ),
            samplePriceInr = 950,
            unitLabel = LocalizedText("250 ml Bottle", "250 मिली बोतल", "२५० मिली बाटली"),
            availability = AvailabilityStatus.IN_STOCK
        ),
        AgroProduct(
            id = "ins_stem_granules",
            name = LocalizedText(
                en = "Soil & Stem Pest Granules (Sample)",
                hi = "मृदा व तना कीट दानेदार उत्पाद (नमूना)",
                mr = "माती व खोड कीड दाणेदार उत्पादन (नमुना)"
            ),
            category = ProductCategory.INSECTICIDES,
            crops = listOf(CropType.SOYBEAN, CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample granular formulation listed for soybean stem fly and early root-pest enquiries.",
                hi = "सोयाबीन तना मक्खी और प्रारंभिक जड़ कीट पूछताछ के लिए नमूना दानेदार उत्पाद।",
                mr = "सोयाबीन खोडमाशी व सुरुवातीच्या मुळांवरील किडींच्या चौकशीसाठी नमुना दाणेदार नोंद."
            ),
            generalUsageInfo = LocalizedText(
                en = "General sample info. No dosage is prescribed here; consult an agronomist and follow official safety and label instructions.",
                hi = "सामान्य नमूना जानकारी। यहाँ कोई मात्रा नहीं बताई गई है; कृषि विशेषज्ञ से परामर्श लें और आधिकारिक लेबल का पालन करें।",
                mr = "सामान्य नमुना माहिती. येथे कोणतेही प्रमाण दिलेले नाही; कृषी तज्ज्ञांचा सल्ला घ्या व अधिकृत लेबलवरील सूचना पाळा."
            ),
            samplePriceInr = 490,
            unitLabel = LocalizedText("4 kg Pack", "4 किग्रा पैक", "४ किलो पॅक"),
            availability = AvailabilityStatus.LIMITED_STOCK
        ),
        AgroProduct(
            id = "ins_aphid_shield",
            name = LocalizedText(
                en = "Aphid & Jassid Shield (Sample)",
                hi = "माहू व तेला सुरक्षा उत्पाद (नमूना)",
                mr = "मावा व तुडतुडे संरक्षक (नमुना)"
            ),
            category = ProductCategory.INSECTICIDES,
            crops = listOf(CropType.WHEAT, CropType.COTTON),
            shortDescription = LocalizedText(
                en = "Sample insecticide option for winter wheat aphid and late cotton pest enquiries.",
                hi = "गेहूँ में माहू और कपास कीट पूछताछ के लिए नमूना कीटनाशक विकल्प।",
                mr = "गव्हावरील मावा व कापसावरील किडींच्या चौकशीसाठी नमुना कीटकनाशक पर्याय."
            ),
            generalUsageInfo = LocalizedText(
                en = "Sample catalog reference. Always wear protective gear and follow the official product label after consulting a qualified agricultural expert.",
                hi = "नमूना सूची संदर्भ। योग्य कृषि विशेषज्ञ से सलाह लेने के बाद सुरक्षा उपकरण पहनें और आधिकारिक उत्पाद लेबल का पालन करें।",
                mr = "नमुना संदर्भ. कृषी तज्ज्ञांच्या सल्ल्यानंतर संरक्षक साधने वापरून अधिकृत लेबलचे पालन करा."
            ),
            samplePriceInr = 510,
            unitLabel = LocalizedText("250 ml Bottle", "250 मिली बोतल", "२५० मिली बाटली"),
            availability = AvailabilityStatus.IN_STOCK
        )
    )

    fun getById(id: String): AgroProduct? = products.firstOrNull { it.id == id }

    fun createSampleSeedEnquiries(): List<EnquiryEntity> {
        val now = System.currentTimeMillis()
        val oneDayMs = 24 * 60 * 60 * 1000L
        return listOf(
            EnquiryEntity(
                farmerName = "Suresh Patil (Sample)",
                farmerMobile = "9800000001",
                selectedCrop = CropType.COTTON.name,
                productIdsCsv = "seed_cotton_bg2,fert_dap_1846",
                productNamesSummary = "Vidarbha Gold BG-II Cotton Seed (x2), DAP 18-46-0 Granular Fertilizer (x2)",
                itemCount = 4,
                estimatedSampleTotalInr = 4428,
                notes = "Gaigaon East • Sample Kharif Enquiry",
                status = EnquiryStatus.COMPLETED.name,
                createdAtMillis = now - (3 * oneDayMs),
                isSampleSeed = true
            ),
            EnquiryEntity(
                farmerName = "Manoj Deshmukh (Sample)",
                farmerMobile = "9800000002",
                selectedCrop = CropType.SOYBEAN.name,
                productIdsCsv = "seed_soybean_js335,pest_seed_protect",
                productNamesSummary = "JS-335 Soybean Foundation Seed (x1), Bio Seed-Coating Protectant (x2)",
                itemCount = 3,
                estimatedSampleTotalInr = 3070,
                notes = "Akola Road • Sample Pre-Sowing Enquiry",
                status = EnquiryStatus.CONTACTED.name,
                createdAtMillis = now - (2 * oneDayMs),
                isSampleSeed = true
            ),
            EnquiryEntity(
                farmerName = "Anita Kale (Sample)",
                farmerMobile = "9800000003",
                selectedCrop = CropType.PIGEON_PEA.name,
                productIdsCsv = "seed_tur_bsmr736,ins_pod_borer",
                productNamesSummary = "BSMR-736 Pigeon Pea (Tur) Seed (x2), Pod Borer Management Formulation (x1)",
                itemCount = 3,
                estimatedSampleTotalInr = 3790,
                notes = "Gaigaon Farm • Sample Intercrop Enquiry",
                status = EnquiryStatus.PENDING.name,
                createdAtMillis = now - oneDayMs,
                isSampleSeed = true
            )
        )
    }
}
