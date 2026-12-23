package com.example.data

object ApPortalCatalog {

    val filterCategories: List<PortalCategory> = listOf(
        PortalCategory.ALL,
        PortalCategory.CIVIC,
        PortalCategory.MUNICIPAL,
        PortalCategory.PANCHAYAT,
        PortalCategory.MGNREGA,
        PortalCategory.TRANSPORT,
        PortalCategory.TEMPLES,
        PortalCategory.LAND,
        PortalCategory.HEALTH_SAFETY,
        PortalCategory.WELFARE,
        PortalCategory.POWER,
        PortalCategory.EDUCATION,
        PortalCategory.AGRICULTURE
    )

    val portals: List<GovernmentPortal> = listOf(
        // Civic & Core Services
        GovernmentPortal(
            id = "pgrs_ap",
            titleTe = "PGRS (ప్రజా ఫిర్యాదుల పోర్టల్)",
            titleEn = "PGRS Andhra Pradesh",
            descriptionTe = "ప్రజా ఫిర్యాదుల నమోదు, స్థితి ట్రాకింగ్ మరియు పరిష్కారం (pgrs.ap.gov.in).",
            descriptionEn = "Official Public Grievance Redressal System to lodge and track complaints.",
            url = "https://pgrs.ap.gov.in/",
            domain = "pgrs.ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("pgrs", "grievance", "complaint", "spandana", "1902", "ఫిర్యాదు", "ప్రజా", "స్పందన"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "ap_state",
            titleTe = "ఆంధ్రప్రదేశ్ ప్రభుత్వ పోర్టల్",
            titleEn = "AP State Portal",
            descriptionTe = "రాష్ట్ర ప్రభుత్వ శాఖలు, జిల్లాలు మరియు అధికారిక ప్రకటనల ప్రధాన గేట్‌వే.",
            descriptionEn = "Main gateway to Andhra Pradesh departments, districts, and official announcements.",
            url = "https://www.ap.gov.in",
            domain = "ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("state", "government", "cm", "departments", "ప్రభుత్వం", "రాష్ట్రం", "శాఖలు"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "meeseva",
            titleTe = "మీసేవ / ఏపీ సేవ",
            titleEn = "AP MeeSeva",
            descriptionTe = "కుల, ఆదాయ, నివాస ధృవీకరణ పత్రాలు మరియు ఆన్‌లైన్ పౌర సేవలు.",
            descriptionEn = "Apply and track caste, income, residence certificates, and citizen services.",
            url = "https://ap.meeseva.gov.in",
            domain = "ap.meeseva.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("certificate", "caste", "income", "birth", "meeseva", "apseva", "మీసేవ", "ధృవీకరణ", "కులం", "ఆదాయం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "sachivalayam",
            titleTe = "గ్రామ / వార్డు సచివాలయం",
            titleEn = "Grama Ward Sachivalayam",
            descriptionTe = "గ్రామ మరియు వార్డు సచివాలయ సేవలు, దరఖాస్తు స్థితి మరియు సిబ్బంది వివరాలు.",
            descriptionEn = "Village and ward secretariat services, application tracking, and local governance.",
            url = "https://gramawardsachivalayam.ap.gov.in",
            domain = "gramawardsachivalayam.ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("gsws", "village", "ward", "secretariat", "volunteer", "సచివాలయం", "గ్రామ", "వార్డు"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "meekosam_pgrs",
            titleTe = "మీ కోసం (స్పందన పోర్టల్)",
            titleEn = "Meekosam Grievance Portal",
            descriptionTe = "ప్రభుత్వ ఫిర్యాదులు మరియు కలెక్టరేట్ అర్జీల స్థితి పరిశీలన.",
            descriptionEn = "Alternative portal for Meekosam / Spandana petitions and grievance tracking.",
            url = "https://meekosam.ap.gov.in",
            domain = "meekosam.ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("complaint", "grievance", "spandana", "meekosam", "1902", "ఫిర్యాదు", "మీకోసం")
        ),
        GovernmentPortal(
            id = "cdma",
            titleTe = "CDMA మున్సిపల్ సేవలు",
            titleEn = "CDMA Municipal Services",
            descriptionTe = "ఆస్తి పన్ను, నీటి పన్ను చెల్లింపు, జనన మరణ ధృవీకరణ పత్రాలు మరియు మున్సిపల్ సేవలు.",
            descriptionEn = "Property tax, water tax payments, birth & death certificates across municipalities.",
            url = "https://cdma.ap.gov.in",
            domain = "cdma.ap.gov.in",
            category = PortalCategory.MUNICIPAL,
            keywords = listOf("municipal", "tax", "property tax", "water", "municipality", "birth", "death", "మున్సిపల్", "పన్ను", "మున్సిపాలిటీ", "జనన", "మరణ"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "ap_prrd",
            titleTe = "పంచాయతీ రాజ్ & గ్రామీణాభివృద్ధి",
            titleEn = "AP Panchayat Raj (PRRD)",
            descriptionTe = "గ్రామ పంచాయతీలు, గ్రామీణ రోడ్లు, తాగునీరు మరియు పంచాయతీ శాఖ వివరాలు.",
            descriptionEn = "Official AP Panchayat Raj & Rural Development department portal.",
            url = "https://prrd.ap.gov.in",
            domain = "prrd.ap.gov.in",
            category = PortalCategory.PANCHAYAT,
            keywords = listOf("panchayat", "gram", "rural", "village", "prrd", "పంచాయితీ", "పంచాయతీ", "గ్రామ"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "egramswaraj",
            titleTe = "eGramSwaraj (గ్రామ పంచాయతీ నిధులు)",
            titleEn = "eGramSwaraj Panchayat Portal",
            descriptionTe = "గ్రామ పంచాయతీ బడ్జెట్, అభివృద్ధి పనులు, నిధుల ఖర్చు మరియు ఆడిట్ రిపోర్ట్‌లు.",
            descriptionEn = "Check village panchayat budgets, works progress, and fund utilization nationwide.",
            url = "https://egramswaraj.gov.in",
            domain = "egramswaraj.gov.in",
            category = PortalCategory.PANCHAYAT,
            keywords = listOf("panchayat", "budget", "funds", "village", "egramswaraj", "పంచాయితీ", "నిధులు", "గ్రామం")
        ),
        GovernmentPortal(
            id = "nrega_ap",
            titleTe = "AP కరువు పని (MGNREGA / ఉపాధి హామీ)",
            titleEn = "AP MGNREGA (Drought Work)",
            descriptionTe = "జాబ్ కార్డు, రోజువారీ మస్టర్ రోల్, వేతన చెల్లింపులు మరియు కరువు పనుల వివరాలు.",
            descriptionEn = "AP rural employment job card, muster roll, work status & wage payments.",
            url = "https://nrega.ap.gov.in",
            domain = "nrega.ap.gov.in",
            category = PortalCategory.MGNREGA,
            keywords = listOf("nrega", "mgnrega", "drought", "job card", "work", "wages", "muster", "కరువు పని", "ఉపాధి హామీ", "జాబ్ కార్డ్"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "nrega_india",
            titleTe = "జాతీయ NREGA (భారత దేశం అంతా)",
            titleEn = "MGNREGA India (All States)",
            descriptionTe = "అన్ని రాష్ట్రాల ఉపాధి హామీ జాబ్ కార్డులు, మస్టర్ రోల్ మరియు పనుల వివరాలు.",
            descriptionEn = "National Ministry of Rural Development MGNREGA portal for all Indian states.",
            url = "https://nrega.nic.in",
            domain = "nrega.nic.in",
            category = PortalCategory.MGNREGA,
            keywords = listOf("nrega", "mgnrega", "drought", "job card", "india", "కరువు పని", "ఉపాధి హామీ")
        ),
        GovernmentPortal(
            id = "cfms",
            titleTe = "CFMS ఆర్థిక పోర్టల్",
            titleEn = "CFMS Andhra Pradesh",
            descriptionTe = "రాష్ట్ర ప్రభుత్వ బిల్లు స్థితి, చెల్లింపులు మరియు ఉద్యోగుల జీతభత్యాల వివరాలు.",
            descriptionEn = "State treasury, bill status tracking, vendor payments, and employee payroll portal.",
            url = "https://cfms.ap.gov.in",
            domain = "cfms.ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("bill", "salary", "treasury", "finance", "employee", "చెల్లింపులు", "జీతం", "ట్రెజరీ")
        ),
        GovernmentPortal(
            id = "ap_gad",
            titleTe = "ఏపీ సచివాలయ శాఖల డైరెక్టరీ",
            titleEn = "AP General Administration (GAD)",
            descriptionTe = "రాష్ట్ర సచివాలయం, ప్రభుత్వ ఉత్తర్వులు మరియు శాఖాధిపతుల వివరాలు.",
            descriptionEn = "Secretariat departments, official contacts, and General Administration updates.",
            url = "https://www.gad.ap.gov.in",
            domain = "gad.ap.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("gad", "officers", "secretariat", "directory", "contact", "అధికారులు", "సచివాలయం")
        ),
        GovernmentPortal(
            id = "uidai",
            titleTe = "ఆధార్ సేవలు (UIDAI)",
            titleEn = "Aadhaar (UIDAI)",
            descriptionTe = "ఆధార్ డౌన్‌లోడ్, అప్‌డేట్ స్థితి మరియు PVC కార్డు ఆర్డర్.",
            descriptionEn = "Download e-Aadhaar, check update status, and manage Aadhaar services.",
            url = "https://uidai.gov.in",
            domain = "uidai.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("aadhaar", "aadhar", "uidai", "card", "ఆధార్", "గుర్తింపు")
        ),
        GovernmentPortal(
            id = "digilocker",
            titleTe = "డిజీలాకర్ (DigiLocker)",
            titleEn = "DigiLocker",
            descriptionTe = "ఆధార్, డ్రైవింగ్ లైసెన్స్, మార్కు లిస్టులు సురక్షితంగా దాచుకోండి.",
            descriptionEn = "Official digital wallet for Aadhaar, driving licence, and certificates.",
            url = "https://digilocker.gov.in",
            domain = "digilocker.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("digilocker", "documents", "certificates", "డిజీలాకర్", "పత్రాలు")
        ),

        // Temples & Tirupati Booking
        GovernmentPortal(
            id = "ttd_booking",
            titleTe = "తిరుమల తిరుపతి దేవస్థానం (TTD)",
            titleEn = "TTD Tirupati Booking",
            descriptionTe = "శ్రీవారి ప్రత్యేక ప్రవేశ దర్శనం (₹300), సేవలు, గదులు మరియు విరాళాల బుకింగ్.",
            descriptionEn = "Official TTD portal for Tirumala darshan, sevas, accommodation, and e-Hundi.",
            url = "https://ttdevasthanams.ap.gov.in",
            domain = "ttdevasthanams.ap.gov.in",
            category = PortalCategory.TEMPLES,
            keywords = listOf("tirupati", "tirumala", "ttd", "balaji", "darshan", "temple", "seva", "rooms", "తిరుపతి", "తిరుమల", "దర్శనం", "ఆలయం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "ap_temples_tms",
            titleTe = "ఏపీ ఆలయాల ఆన్‌లైన్ సేవలు (TMS)",
            titleEn = "AP Endowments Temples (TMS)",
            descriptionTe = "రాష్ట్రంలోని అన్ని ప్రధాన దేవాలయాల దర్శనం, సేవలు మరియు వసతి బుకింగ్.",
            descriptionEn = "Unified darshan, pooja seva, and room booking for AP Endowments temples.",
            url = "https://tms.ap.gov.in",
            domain = "tms.ap.gov.in",
            category = PortalCategory.TEMPLES,
            keywords = listOf("temple", "endowments", "seva", "darshan", "booking", "tms", "ఆలయం", "దేవాదాయ", "సేవ", "దర్శనం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "ap_temples_info",
            titleTe = "ఆంధ్రప్రదేశ్ టెంపుల్స్ పోర్టల్",
            titleEn = "AP Temples Portal",
            descriptionTe = "దేవాదాయ శాఖ ఆలయాల సమాచారం, పండుగలు మరియు ఆన్‌లైన్ సేవలు.",
            descriptionEn = "Browse AP temples information, festivals, and online endowments services.",
            url = "https://aptemples.ap.gov.in",
            domain = "aptemples.ap.gov.in",
            category = PortalCategory.TEMPLES,
            keywords = listOf("temples", "aptemples", "endowments", "ఆలయాలు", "దేవాలయాలు")
        ),
        GovernmentPortal(
            id = "srisailam",
            titleTe = "శ్రీశైలం దేవస్థానం",
            titleEn = "Srisailam Devasthanam",
            descriptionTe = "శ్రీ భ్రమరాంబ మల్లికార్జున స్వామి దర్శనం, ఆర్జిత సేవలు మరియు వసతి.",
            descriptionEn = "Online darshan, arjitha sevas, and accommodation for Srisailam temple.",
            url = "https://www.srisailadevasthanam.org",
            domain = "srisailadevasthanam.org",
            category = PortalCategory.TEMPLES,
            keywords = listOf("srisailam", "mallikarjuna", "shiva", "temple", "శ్రీశైలం", "దర్శనం", "ఆలయం")
        ),
        GovernmentPortal(
            id = "kanakadurga",
            titleTe = "విజయవాడ కనకదుర్గమ్మ ఆలయం",
            titleEn = "Kanaka Durga Temple",
            descriptionTe = "శ్రీ దుర్గా మల్లేశ్వర స్వామి దర్శనం, సేవలు మరియు అన్నదాన వివరాలు.",
            descriptionEn = "Official Vijayawada Kanaka Durga temple darshan tickets and online sevas.",
            url = "https://kanakadurgamma.org",
            domain = "kanakadurgamma.org",
            category = PortalCategory.TEMPLES,
            keywords = listOf("vijayawada", "durga", "kanakadurga", "temple", "విజయవాడ", "దుర్గమ్మ", "ఆలయం")
        ),
        GovernmentPortal(
            id = "simhachalam",
            titleTe = "సింహాచలం దేవస్థానం",
            titleEn = "Simhachalam Devasthanam",
            descriptionTe = "శ్రీ వరాహ లక్ష్మీ నరసింహ స్వామి దర్శనం మరియు ఆలయ సేవల సమాచారం.",
            descriptionEn = "Information and services for Sri Varaha Lakshmi Narasimha Swamy temple.",
            url = "https://simhachalamdevasthanam.com",
            domain = "simhachalamdevasthanam.com",
            category = PortalCategory.TEMPLES,
            keywords = listOf("simhachalam", "vizag", "narasimha", "temple", "సింహాచలం", "ఆలయం")
        ),

        // Land & Property
        GovernmentPortal(
            id = "meebhoomi",
            titleTe = "మీభూమి (భూ రికార్డులు)",
            titleEn = "Meebhoomi Land Records",
            descriptionTe = "అడంగల్, 1-B (ROR), గ్రామ పటం, FMB మరియు ఆధార్ లింకింగ్ స్థితి.",
            descriptionEn = "View Adangal, 1-B (ROR), village maps, FMB, and Aadhaar seeding status.",
            url = "https://meebhoomi.ap.gov.in",
            domain = "meebhoomi.ap.gov.in",
            category = PortalCategory.LAND,
            keywords = listOf("land", "adangal", "1b", "ror", "survey", "pattadar", "fmb", "భూమి", "అడంగల్", "మీభూమి", "సర్వే"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "igrs_ap",
            titleTe = "IGRS భూ రిజిస్ట్రేషన్ & EC",
            titleEn = "IGRS AP Registration",
            descriptionTe = "ఎన్‌కంబరెన్స్ సర్టిఫికెట్ (EC), మార్కెట్ విలువ, స్టాంప్ డ్యూటీ & SRO స్లాట్ బుకింగ్.",
            descriptionEn = "Search Encumbrance Certificate (EC), market value, stamp duty & registration.",
            url = "https://registration.ap.gov.in/igrs",
            domain = "registration.ap.gov.in",
            category = PortalCategory.LAND,
            keywords = listOf("ec", "encumbrance", "market value", "stamp duty", "registration", "sro", "land", "రిజిస్ట్రేషన్", "మార్కెట్ విలువ", "స్టాంప్", "భూమి"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "bhuseva_ap",
            titleTe = "భూసేవ (భూదార్ & రికార్డులు)",
            titleEn = "Bhuseva AP (Land & Bhudaar)",
            descriptionTe = "సమీకృత భూ రికార్డులు, భూదార్ నంబర్ మరియు ఆస్తి వివరాలు.",
            descriptionEn = "Integrated AP land records, Bhudaar details, and revenue services.",
            url = "https://bhuseva.ap.gov.in",
            domain = "bhuseva.ap.gov.in",
            category = PortalCategory.LAND,
            keywords = listOf("bhuseva", "bhudaar", "land", "revenue", "భూసేవ", "భూదార్", "భూమి")
        ),
        GovernmentPortal(
            id = "ap_crda",
            titleTe = "APCRDA (మున్సిపల్ & రాజధాని ప్లానింగ్)",
            titleEn = "APCRDA (Capital Region)",
            descriptionTe = "అమరావతి మాస్టర్ ప్లాన్, లేఅవుట్లు మరియు ప్లాట్ వివరాలు.",
            descriptionEn = "Capital region planning, layouts, plots, and Amaravati updates.",
            url = "https://crda.ap.gov.in",
            domain = "crda.ap.gov.in",
            category = PortalCategory.MUNICIPAL,
            keywords = listOf("crda", "amaravati", "plot", "layout", "municipal", "అమరావతి", "రాజధాని", "మున్సిపల్")
        ),

        // Health, Hospitals, Blood Banks & Safety
        GovernmentPortal(
            id = "eraktkosh",
            titleTe = "e-RaktKosh (బ్లడ్ బ్యాంక్ వివరాలు)",
            titleEn = "e-RaktKosh Blood Banks",
            descriptionTe = "ఏపీలోని అన్ని బ్లడ్ బ్యాంకుల్లో రక్త నిల్వలు, గ్రూప్ వారీగా లభ్యత మరియు డోనర్ రిజిస్ట్రేషన్.",
            descriptionEn = "Live blood stock availability by district & group, plus AP blood bank directory.",
            url = "https://eraktkosh.mohfw.gov.in",
            domain = "eraktkosh.mohfw.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("blood", "blood bank", "donor", "eraktkosh", "emergency", "బ్లడ్", "రక్తం", "బ్లడ్ బ్యాంక్", "రక్తదానం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "ntr_vaidya_seva",
            titleTe = "డా. ఎన్టీఆర్ వైద్య సేవ & ఆసుపత్రులు",
            titleEn = "Dr. NTR Vaidya Seva Hospitals",
            descriptionTe = "ఉచిత ఆరోగ్య బీమా, నెట్‌వర్క్ ఆసుపత్రుల జాబితా మరియు హెల్త్ కార్డ్ డౌన్‌లోడ్.",
            descriptionEn = "Cashless healthcare, empanelled hospital list, and health card downloads.",
            url = "https://drntrvaidyaseva.ap.gov.in",
            domain = "drntrvaidyaseva.ap.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("health", "hospital", "aarogyasri", "vaidya seva", "insurance", "card", "ఆరోగ్యం", "ఆరోగ్యశ్రీ", "ఆసుపత్రి", "హాస్పిటల్", "వైద్య సేవ"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "esanjeevani",
            titleTe = "eSanjeevani (ఆన్‌లైన్ డాక్టర్ OPD)",
            titleEn = "eSanjeevani Telemedicine",
            descriptionTe = "ఇంటి నుండే ప్రభుత్వ డాక్టర్లతో ఉచిత ఆన్‌లైన్ వీడియో వైద్య సలహా.",
            descriptionEn = "Free online doctor consultations and telemedicine OPD from home.",
            url = "https://esanjeevani.mohfw.gov.in",
            domain = "esanjeevani.mohfw.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("doctor", "opd", "telemedicine", "hospital", "health", "డాక్టర్", "వైద్యం", "ఆసుపత్రి")
        ),
        GovernmentPortal(
            id = "ap_health_dept",
            titleTe = "ఏపీ వైద్య ఆరోగ్య శాఖ",
            titleEn = "AP Health & Medical Dept",
            descriptionTe = "రాష్ట్ర ఆరోగ్య పథకాలు, ప్రభుత్వ ఆసుపత్రి సేవలు మరియు వైద్య ప్రకటనలు.",
            descriptionEn = "Department of Health, Medical and Family Welfare, Govt of AP.",
            url = "https://health.ap.gov.in",
            domain = "health.ap.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("health", "medical", "hospital", "phc", "ఆరోగ్యం", "వైద్య", "ఆసుపత్రి")
        ),
        GovernmentPortal(
            id = "ap_dsh",
            titleTe = "ప్రభుత్వ ఆసుపత్రుల డైరెక్టరీ (DSH)",
            titleEn = "AP Govt Hospitals (DSH)",
            descriptionTe = "జిల్లా ఆసుపత్రులు, ఏరియా ఆసుపత్రులు మరియు CHC వైద్య సౌకర్యాల వివరాలు.",
            descriptionEn = "Directorate of Secondary Health directory of district & area hospitals.",
            url = "https://dsh.ap.gov.in",
            domain = "dsh.ap.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("hospital", "district hospital", "chc", "government hospital", "ఆసుపత్రి", "హాస్పిటల్")
        ),
        GovernmentPortal(
            id = "abdm_abha",
            titleTe = "ఆయుష్మాన్ భారత్ హెల్త్ ఐడీ (ABHA)",
            titleEn = "ABDM / ABHA Health ID",
            descriptionTe = "డిజిటల్ హెల్త్ ఐడీ మరియు ధృవీకరించబడిన ఆసుపత్రుల జాబితా.",
            descriptionEn = "Create your ABHA digital health ID and browse verified facilities.",
            url = "https://abdm.gov.in",
            domain = "abdm.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("abha", "abdm", "health id", "hospital", "ఆరోగ్యం", "హెల్త్ ఐడి")
        ),
        GovernmentPortal(
            id = "apsdma",
            titleTe = "APSDMA (విపత్తు నిర్వహణ & హెచ్చరికలు)",
            titleEn = "APSDMA Disaster Alerts",
            descriptionTe = "తుఫాను, వర్షాలు, వరదలు మరియు పిడుగుపాటు అత్యవసర హెచ్చరికలు.",
            descriptionEn = "Real-time cyclone, heavy rain, flood, and lightning disaster alerts for AP.",
            url = "https://apsdma.ap.gov.in",
            domain = "apsdma.ap.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("disaster", "cyclone", "weather", "rain", "flood", "emergency", "తుఫాను", "వర్షం", "విపత్తు", "అత్యవసరం")
        ),
        GovernmentPortal(
            id = "ap_police",
            titleTe = "ఏపీ పోలీస్ పౌర సేవలు",
            titleEn = "AP Police Portal",
            descriptionTe = "FIR వివరాలు, పోలీస్ వెరిఫికేషన్, ఫిర్యాదులు మరియు అత్యవసర సహాయం.",
            descriptionEn = "Citizen police services, FIR status, verification certificates, and safety info.",
            url = "https://appolice.gov.in",
            domain = "appolice.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("police", "fir", "complaint", "verification", "safety", "పోలీస్", "రక్షణ", "ఫిర్యాదు")
        ),
        GovernmentPortal(
            id = "ap_high_court",
            titleTe = "ఆంధ్రప్రదేశ్ హైకోర్టు",
            titleEn = "High Court of AP",
            descriptionTe = "కేసు స్థితి, ఆర్డర్లు, తీర్పులు మరియు రోజువారీ కాజ్ లిస్ట్ వివరాలు.",
            descriptionEn = "Check case status, court orders, judgments, and daily cause lists.",
            url = "https://aphc.gov.in",
            domain = "aphc.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("court", "case", "high court", "judgement", "law", "కోర్టు", "హైకోర్టు", "కేసు")
        ),

        // Transport (Roads & Buildings + Bus + Train + RTA + Parivahan)
        GovernmentPortal(
            id = "ap_roads_buildings",
            titleTe = "రోడ్లు & భవనాల శాఖ (R&B AP)",
            titleEn = "AP Roads & Buildings (R&B)",
            descriptionTe = "రాష్ట్ర రహదారులు, బ్రిడ్జీలు, రోడ్ల మరమ్మతులు మరియు భవనాల శాఖ వివరాలు.",
            descriptionEn = "Official AP Roads and Buildings department portal for state highways & works.",
            url = "https://aprb.ap.gov.in",
            domain = "aprb.ap.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("road", "roads", "buildings", "highway", "r&b", "రోడ్డు", "రోడ్లు", "భవనాలు", "రహదారి")
        ),
        GovernmentPortal(
            id = "parivahan_national",
            titleTe = "పరివాహన్ (జాతీయ రవాణా పోర్టల్)",
            titleEn = "Parivahan (All-India Transport)",
            descriptionTe = "దేశవ్యాప్తంగా వాహన RC, డ్రైవింగ్ లైసెన్స్, పర్మిట్ మరియు ఫిట్‌నెస్ సేవలు.",
            descriptionEn = "National MoRTH portal for RC, Driving Licence, permits & challans across India.",
            url = "https://parivahan.gov.in",
            domain = "parivahan.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("parivahan", "rc", "dl", "transport", "morth", "రోడ్డు రవాణా", "వాహనం", "డ్రైవింగ్")
        ),
        GovernmentPortal(
            id = "apsrtc_booking",
            titleTe = "APSRTC బస్సు టికెట్ బుకింగ్",
            titleEn = "APSRTC Online Booking",
            descriptionTe = "ఆర్టీసీ బస్సు టికెట్ల రిజర్వేషన్, రద్దు, బస్సు పాస్ మరియు షెడ్యూల్స్.",
            descriptionEn = "Book and cancel APSRTC bus tickets online, check timetables and services.",
            url = "https://www.apsrtconline.in",
            domain = "apsrtconline.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("bus", "ticket", "rtc", "apsrtc", "booking", "travel", "బస్సు", "టికెట్", "ప్రయాణం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "irctc_booking",
            titleTe = "IRCTC రైలు టికెట్ బుకింగ్",
            titleEn = "IRCTC Train Tickets",
            descriptionTe = "భారతీయ రైల్వే టికెట్ బుకింగ్, PNR స్థితి మరియు తత్కాల్ రిజర్వేషన్.",
            descriptionEn = "Book Indian Railways train tickets, check PNR, and manage reservations.",
            url = "https://www.irctc.co.in",
            domain = "irctc.co.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("train", "irctc", "irtc", "railway", "ticket", "pnr", "రైలు", "టికెట్", "ఐఆర్‌సిటిసి"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "apsrtc_track",
            titleTe = "APSRTC లైవ్ బస్ ట్రాకింగ్",
            titleEn = "APSRTC Live Track",
            descriptionTe = "ప్రయాణించే బస్సు ప్రస్తుత లొకేషన్‌ను మ్యాప్‌పై లైవ్‌లో చూడండి.",
            descriptionEn = "Track running APSRTC buses live on the map by service number or route.",
            url = "https://apsrtclivetrack.com",
            domain = "apsrtclivetrack.com",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("live", "bus", "track", "location", "route", "లైవ్", "బస్సు", "ట్రాకింగ్")
        ),
        GovernmentPortal(
            id = "ap_transport",
            titleTe = "ఏపీ రవాణా శాఖ (RTA)",
            titleEn = "AP Transport (RTA)",
            descriptionTe = "డ్రైవింగ్ లైసెన్స్, LLR, వాహన రిజిస్ట్రేషన్ మరియు రోడ్డు పన్ను సేవలు.",
            descriptionEn = "Driving licence, LLR, vehicle registration, permits, and road tax services.",
            url = "https://www.aptransport.org",
            domain = "aptransport.org",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("driving", "license", "llr", "rta", "vehicle", "tax", "rc", "డ్రైవింగ్", "లైసెన్స్", "వాహనం", "రవాణా")
        ),
        GovernmentPortal(
            id = "echallan",
            titleTe = "ఈ-చలాన్ (ట్రాఫిక్ ఫైన్ చెల్లింపు)",
            titleEn = "e-Challan (Traffic Fines)",
            descriptionTe = "వాహన ట్రాఫిక్ చలాన్ స్థితి తనిఖీ మరియు ఆన్‌లైన్ జరిమానా చెల్లింపు.",
            descriptionEn = "Check pending traffic e-Challans and pay fines securely online.",
            url = "https://echallan.parivahan.gov.in",
            domain = "echallan.parivahan.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("challan", "echallan", "fine", "traffic", "చలాన్", "ఫైన్", "ట్రాఫిక్")
        ),

        // Welfare & Ration
        GovernmentPortal(
            id = "ntr_bharosa",
            titleTe = "ఎన్టీఆర్ భరోసా పెన్షన్లు",
            titleEn = "NTR Bharosa Pensions",
            descriptionTe = "వృద్ధాప్య, వితంతు, దివ్యాంగుల సామాజిక భద్రత పెన్షన్ల స్థితి మరియు వివరాలు.",
            descriptionEn = "Social security pension status, beneficiary lists, and disbursement reports.",
            url = "https://sspensions.ap.gov.in",
            domain = "sspensions.ap.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("pension", "senior", "widow", "disability", "serp", "పెన్షన్", "భరోసా", "వృద్ధాప్య", "వితంతు"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "epds_ap",
            titleTe = "EPDS రేషన్ / రైస్ కార్డ్",
            titleEn = "EPDS Civil Supplies AP",
            descriptionTe = "రైస్ కార్డ్ (రేషన్ కార్డ్) వివరాలు, రేషన్ షాపు కేటాయింపు మరియు స్థితి.",
            descriptionEn = "Rice card details, fair price shop info, and public distribution system updates.",
            url = "https://epdsap.ap.gov.in",
            domain = "epdsap.ap.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("ration", "rice card", "pds", "civil supplies", "రేషన్", "రైస్ కార్డ్", "బియ్యం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "aepds_epos",
            titleTe = "AePDS / ePoS రేషన్ ట్రాకింగ్",
            titleEn = "AePDS / ePoS AP",
            descriptionTe = "నెలవారీ రేషన్ లావాదేవీలు, స్టాక్ వివరాలు మరియు పోర్టబిలిటీ రిపోర్ట్‌లు.",
            descriptionEn = "Track Aadhaar-enabled PDS transactions, stock status, and monthly allocations.",
            url = "https://epos.ap.gov.in",
            domain = "epos.ap.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("epos", "aepds", "stock", "ration", "లావాదేవీలు", "రేషన్")
        ),

        // Electricity
        GovernmentPortal(
            id = "apspdcl",
            titleTe = "APSPDCL కరెంట్ బిల్లులు",
            titleEn = "APSPDCL (Southern Power)",
            descriptionTe = "తిరుపతి, నెల్లూరు, కడప, కర్నూలు, అనంతపురం, చిత్తూరు, ప్రకాశం విద్యుత్ సేవలు.",
            descriptionEn = "Bill payment, new connections, and complaints for Southern AP districts.",
            url = "https://www.apspdcl.in",
            domain = "apspdcl.in",
            category = PortalCategory.POWER,
            keywords = listOf("electricity", "current", "bill", "power", "tirupati", "nellore", "kadapa", "kurnool", "విద్యుత్", "కరెంట్", "బిల్లు")
        ),
        GovernmentPortal(
            id = "apcpdcl",
            titleTe = "APCPDCL కరెంట్ బిల్లులు",
            titleEn = "APCPDCL (Central Power)",
            descriptionTe = "కృష్ణా, NTR, గుంటూరు, బాపట్ల, పల్నాడు జిల్లాల విద్యుత్ బిల్లు చెల్లింపులు.",
            descriptionEn = "Online electricity bills, outages, and services for Central AP districts.",
            url = "https://www.apcpdcl.in",
            domain = "apcpdcl.in",
            category = PortalCategory.POWER,
            keywords = listOf("electricity", "current", "bill", "power", "vijayawada", "guntur", "krishna", "విద్యుత్", "కరెంట్", "బిల్లు")
        ),
        GovernmentPortal(
            id = "apepdcl",
            titleTe = "APEPDCL కరెంట్ బిల్లులు",
            titleEn = "APEPDCL (Eastern Power)",
            descriptionTe = "విశాఖపట్నం, విజయనగరం, శ్రీకాకుళం, ఉభయ గోదావరి జిల్లాల విద్యుత్ సేవలు.",
            descriptionEn = "Pay power bills and track applications across Eastern AP districts.",
            url = "https://www.apeasternpower.com",
            domain = "apeasternpower.com",
            category = PortalCategory.POWER,
            keywords = listOf("electricity", "current", "bill", "power", "vizag", "visakhapatnam", "godavari", "విద్యుత్", "కరెంట్", "బిల్లు")
        ),

        // Education & Jobs
        GovernmentPortal(
            id = "jnanabhumi",
            titleTe = "జ్ఞానభూమి స్కాలర్‌షిప్‌లు",
            titleEn = "Jnanabhumi Scholarships",
            descriptionTe = "విద్యార్థుల ఫీజు రీయింబర్స్‌మెంట్, పోస్ట్-మెట్రిక్ స్కాలర్‌షిప్ దరఖాస్తులు.",
            descriptionEn = "Pre & post-matric scholarships, fee reimbursement, and student services.",
            url = "https://jnanabhumi.ap.gov.in",
            domain = "jnanabhumi.ap.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("scholarship", "student", "fee", "jnanabhumi", "education", "స్కాలర్‌షిప్", "విద్యార్థి", "జ్ఞానభూమి")
        ),
        GovernmentPortal(
            id = "bse_ap",
            titleTe = "BSE AP (10వ తరగతి / SSC)",
            titleEn = "BSE AP (SSC Results)",
            descriptionTe = "పదో తరగతి పరీక్షా ఫలితాలు, హాల్ టికెట్లు మరియు టైమ్‌టేబుల్ వివరాలు.",
            descriptionEn = "SSC Class 10 board exam results, hall tickets, timetables, and notifications.",
            url = "https://bse.ap.gov.in",
            domain = "bse.ap.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("ssc", "10th", "results", "hall ticket", "exam", "school", "ఫలితాలు", "10వ తరగతి", "పరీక్ష")
        ),
        GovernmentPortal(
            id = "bie_ap",
            titleTe = "BIE AP (ఇంటర్మీడియట్)",
            titleEn = "BIE AP (Intermediate)",
            descriptionTe = "ఇంటర్ 1వ, 2వ సంవత్సరం ఫలితాలు, సిలబస్ మరియు కళాశాల సమాచారం.",
            descriptionEn = "Intermediate 1st & 2nd year results, academic calendar, and syllabus updates.",
            url = "https://bie.ap.gov.in",
            domain = "bie.ap.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("inter", "intermediate", "12th", "results", "exam", "ఇంటర్", "ఫలితాలు", "పరీక్ష")
        ),
        GovernmentPortal(
            id = "appsc",
            titleTe = "APPSC ప్రభుత్వ ఉద్యోగాలు",
            titleEn = "APPSC (Public Service)",
            descriptionTe = "గ్రూప్స్, ప్రభుత్వ ఉద్యోగ నోటిఫికేషన్లు, హాల్ టికెట్లు మరియు ఫలితాలు.",
            descriptionEn = "APPSC job notifications, OTPR, hall tickets, syllabus, and recruitment results.",
            url = "https://psc.ap.gov.in",
            domain = "psc.ap.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("jobs", "appsc", "group", "notification", "recruitment", "ఉద్యోగాలు", "నోటిఫికేషన్", "గ్రూప్")
        ),

        // Agriculture
        GovernmentPortal(
            id = "ap_agrisnet",
            titleTe = "ఏపీ వ్యవసాయ శాఖ (Agrisnet)",
            titleEn = "AP Agrisnet (Agriculture)",
            descriptionTe = "రైతు సంక్షేమ పథకాలు, విత్తనాలు, పంట సమాచారం మరియు వ్యవసాయ సలహాలు.",
            descriptionEn = "Farmer welfare schemes, seeds, crop advisories, and agricultural department updates.",
            url = "https://apagrisnet.gov.in",
            domain = "apagrisnet.gov.in",
            category = PortalCategory.AGRICULTURE,
            keywords = listOf("farmer", "agriculture", "crop", "seeds", "rythu", "వ్యవసాయం", "రైతు", "పంట", "విత్తనాలు")
        ),

        // All-India Central Government Portals
        GovernmentPortal(
            id = "india_gov",
            titleTe = "భారత ప్రభుత్వ పోర్టల్ (india.gov.in)",
            titleEn = "National Portal of India",
            descriptionTe = "దేశంలోని అన్ని కేంద్ర మరియు రాష్ట్ర ప్రభుత్వ సేవలు, పథకాలు, చట్టాలు & డైరెక్టరీ.",
            descriptionEn = "Single-window gateway to all central & state government schemes and info.",
            url = "https://www.india.gov.in",
            domain = "india.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("india", "national", "central", "government", "bhart", "భారత", "కేంద్ర", "ప్రభుత్వం"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "igod_dir",
            titleTe = "IGOD (అన్ని శాఖల అధికారిక డైరెక్టరీ)",
            titleEn = "IGOD India Govt Directory",
            descriptionTe = "కేంద్ర, రాష్ట్ర, జిల్లా కార్యాలయాల అధికారిక వెబ్‌సైట్‌లు & సంప్రదింపుల డైరెక్టరీ.",
            descriptionEn = "Official NIC directory of every ministry, state, and district website in India.",
            url = "https://igod.gov.in",
            domain = "igod.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("igod", "directory", "all departments", "ministries", "డైరెక్టరీ", "శాఖలు")
        ),
        GovernmentPortal(
            id = "umang_india",
            titleTe = "UMANG (ఏకీకృత ప్రభుత్వ సేవలు)",
            titleEn = "UMANG Citizen Portal",
            descriptionTe = "EPFO, ఆధార్, PAN, రైల్వే, గ్యాస్ మరియు 1000+ ప్రభుత్వ సేవలు ఒకే చోట.",
            descriptionEn = "Access EPFO, Aadhaar, PAN, DigiLocker & 1000+ government services in one portal.",
            url = "https://web.umang.gov.in",
            domain = "web.umang.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("umang", "epfo", "gas", "bill", "services", "ఉమాంగ్", "సేవలు"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "passport_seva",
            titleTe = "పాస్‌పోర్ట్ సేవ (Passport Seva)",
            titleEn = "Passport Seva India",
            descriptionTe = "కొత్త పాస్‌పోర్ట్ దరఖాస్తు, పునరుద్ధరణ, అపాయింట్‌మెంట్ & స్థితి తనిఖీ.",
            descriptionEn = "Apply for new/renewal Indian passport, book appointments & track status.",
            url = "https://www.passportindia.gov.in",
            domain = "passportindia.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("passport", "visa", "appointment", "mea", "పాస్‌పోర్ట్", "విదేశీ"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "incometax_india",
            titleTe = "ఆదాయపు పన్ను & PAN (Income Tax)",
            titleEn = "Income Tax & e-Filing",
            descriptionTe = "ITR దాఖలు, e-PAN, ఆధార్-PAN లింక్ మరియు రీఫండ్ స్థితి తనిఖీ.",
            descriptionEn = "File ITR, instant e-PAN, link Aadhaar with PAN, and track refunds.",
            url = "https://www.incometax.gov.in",
            domain = "incometax.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("pan", "income tax", "itr", "tax", "aadhaar link", "పాన్", "పన్ను")
        ),
        GovernmentPortal(
            id = "epfo_india",
            titleTe = "EPFO (PF పాస్‌బుక్ & UAN)",
            titleEn = "EPFO (PF & Pension)",
            descriptionTe = "PF బ్యాలెన్స్, పాస్‌బుక్ డౌన్‌లోడ్, UAN యాక్టివేషన్ మరియు క్లెయిమ్ స్థితి.",
            descriptionEn = "Check PF passbook balance, UAN services, KYC updates & withdrawal claims.",
            url = "https://www.epfindia.gov.in",
            domain = "epfindia.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("pf", "epf", "epfo", "uan", "passbook", "pension", "పిఎఫ్", "పాస్‌బుక్")
        ),
        GovernmentPortal(
            id = "gst_india",
            titleTe = "GST పోర్టల్",
            titleEn = "GST India Portal",
            descriptionTe = "GST రిజిస్ట్రేషన్, రిటర్న్స్ దాఖలు, చెల్లింపులు & GSTIN శోధన.",
            descriptionEn = "Goods & Services Tax registration, filing returns, and GSTIN search.",
            url = "https://www.gst.gov.in",
            domain = "gst.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("gst", "tax", "business", "gstin", "జిఎస్టి", "వ్యాపారం")
        ),
        GovernmentPortal(
            id = "cpgrams_india",
            titleTe = "CPGRAMS (కేంద్ర ప్రజా ఫిర్యాదులు)",
            titleEn = "CPGRAMS Grievance Portal",
            descriptionTe = "ఏ కేంద్ర లేదా రాష్ట్ర ప్రభుత్వ శాఖపై అయినా అధికారికంగా ఫిర్యాదు నమోదు చేయండి.",
            descriptionEn = "Centralised Public Grievance Redressal portal for all ministries & states.",
            url = "https://pgportal.gov.in",
            domain = "pgportal.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("cpgrams", "pgportal", "complaint", "grievance", "ఫిర్యాదు", "కేంద్ర")
        ),
        GovernmentPortal(
            id = "rti_online",
            titleTe = "RTI ఆన్‌లైన్ (సమాచార హక్కు)",
            titleEn = "RTI Online Portal",
            descriptionTe = "సమాచార హక్కు చట్టం కింద ఆన్‌లైన్ దరఖాస్తు మరియు అప్పీల్ దాఖలు.",
            descriptionEn = "File Right to Information requests and appeals with central authorities.",
            url = "https://rtionline.gov.in",
            domain = "rtionline.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("rti", "information", "right to information", "సమాచార హక్కు")
        ),
        GovernmentPortal(
            id = "mygov_india",
            titleTe = "MyGov (ప్రభుత్వ భాగస్వామ్యం)",
            titleEn = "MyGov India",
            descriptionTe = "ప్రజా అభిప్రాయాలు, పోటీలు, క్విజ్‌లు మరియు ప్రభుత్వ చర్చలు.",
            descriptionEn = "Participate in national citizen consultations, quizzes & initiatives.",
            url = "https://www.mygov.in",
            domain = "mygov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("mygov", "quiz", "india", "citizen", "మైగవ్")
        ),
        GovernmentPortal(
            id = "voters_eci",
            titleTe = "ఓటర్ ఐడీ సేవలు (ECI)",
            titleEn = "Voters' Service Portal (ECI)",
            descriptionTe = "కొత్త ఓటర్ నమోదు, మార్పులు, e-EPIC కార్డు డౌన్‌లోడ్ & ఓటర్ లిస్ట్ శోధన.",
            descriptionEn = "Apply for Voter ID, download e-EPIC, update details & search electoral roll.",
            url = "https://voters.eci.gov.in",
            domain = "voters.eci.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("voter", "epic", "election", "eci", "vote", "ఓటర్", "ఎన్నికలు"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "indiapost_india",
            titleTe = "ఇండియా పోస్ట్ (స్పీడ్ పోస్ట్ & పొదుపు)",
            titleEn = "India Post Tracking & Services",
            descriptionTe = "స్పీడ్ పోస్ట్ / పార్శిల్ ట్రాకింగ్, పిన్ కోడ్ శోధన & పోస్టాఫీసు సేవలు.",
            descriptionEn = "Track Speed Post & parcels, search PIN codes & postal savings info.",
            url = "https://www.indiapost.gov.in",
            domain = "indiapost.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("post", "speed post", "parcel", "pincode", "tracking", "పోస్ట్", "పిన్‌కోడ్")
        ),
        GovernmentPortal(
            id = "ecourts_india",
            titleTe = "eCourts India (దేశవ్యాప్తంగా కేసుల స్థితి)",
            titleEn = "eCourts Case Status",
            descriptionTe = "భారతదేశంలోని అన్ని జిల్లా & హైకోర్టుల కేసుల స్థితి, ఆర్డర్లు & కాజ్ లిస్ట్.",
            descriptionEn = "Search district and high court case status, orders & cause lists across India.",
            url = "https://services.ecourts.gov.in",
            domain = "services.ecourts.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("court", "ecourt", "case", "cnr", "order", "కోర్టు", "కేసు")
        ),
        GovernmentPortal(
            id = "cybercrime_india",
            titleTe = "జాతీయ సైబర్ క్రైమ్ పోర్టల్ (1930)",
            titleEn = "Cyber Crime Reporting Portal",
            descriptionTe = "ఆన్‌లైన్ మోసాలు, UPI స్కామ్‌లు మరియు సైబర్ నేరాలపై తక్షణ ఫిర్యాదు.",
            descriptionEn = "Report online financial fraud, scams & cybercrime across India (Helpline 1930).",
            url = "https://cybercrime.gov.in",
            domain = "cybercrime.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("cyber", "scam", "fraud", "1930", "upi", "police", "సైబర్", "మోసం")
        ),
        GovernmentPortal(
            id = "consumer_helpline",
            titleTe = "వినియోగదారుల హెల్ప్‌లైన్ (NCH)",
            titleEn = "National Consumer Helpline",
            descriptionTe = "వస్తువులు/సేవల మోసాలు & రీఫండ్ సమస్యలపై అధికారిక ఫిర్యాదు (1915).",
            descriptionEn = "File consumer complaints against defective goods or unfair services (1915).",
            url = "https://consumerhelpline.gov.in",
            domain = "consumerhelpline.gov.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("consumer", "complaint", "refund", "1915", "వినియోగదారుల", "ఫిర్యాదు")
        ),
        GovernmentPortal(
            id = "pmkisan_india",
            titleTe = "PM-KISAN సమ్మాన్ నిధి",
            titleEn = "PM-KISAN Samman Nidhi",
            descriptionTe = "రైతుల ₹6,000 వార్షిక సహాయం, e-KYC మరియు వాయిదా చెల్లింపుల స్థితి.",
            descriptionEn = "Check PM-KISAN beneficiary status, e-KYC & installment payments.",
            url = "https://pmkisan.gov.in",
            domain = "pmkisan.gov.in",
            category = PortalCategory.AGRICULTURE,
            keywords = listOf("pmkisan", "kisan", "farmer", "kyc", "రైతు", "కిసాన్"),
            isPopular = true
        ),
        GovernmentPortal(
            id = "pmfby_india",
            titleTe = "PM ఫసల్ బీమా యోజన (పంట బీమా)",
            titleEn = "PMFBY Crop Insurance",
            descriptionTe = "పంట బీమా దరఖాస్తు, ప్రీమియం లెక్కింపు & నష్టపరిహార క్లెయిమ్ వివరాలు.",
            descriptionEn = "Official crop insurance portal for farmers to apply & track claims.",
            url = "https://pmfby.gov.in",
            domain = "pmfby.gov.in",
            category = PortalCategory.AGRICULTURE,
            keywords = listOf("crop insurance", "pmfby", "farmer", "పంట బీమా", "రైతు")
        ),
        GovernmentPortal(
            id = "enam_india",
            titleTe = "e-NAM (జాతీయ వ్యవసాయ మార్కెట్)",
            titleEn = "e-NAM Agri Market Prices",
            descriptionTe = "దేశవ్యాప్తంగా మండి పంట ధరలు & ఆన్‌లైన్ వ్యవసాయ మార్కెటింగ్.",
            descriptionEn = "Check live mandi commodity prices and trade across Indian agri markets.",
            url = "https://enam.gov.in",
            domain = "enam.gov.in",
            category = PortalCategory.AGRICULTURE,
            keywords = listOf("enam", "mandi", "price", "market", "farmer", "మండి", "ధరలు")
        ),
        GovernmentPortal(
            id = "ayushman_pmjay",
            titleTe = "ఆయుష్మాన్ భారత్ PM-JAY కార్డు",
            titleEn = "Ayushman Bharat PM-JAY",
            descriptionTe = "₹5 లక్షల ఆరోగ్య బీమా అర్హత తనిఖీ & ఆయుష్మాన్ కార్డు డౌన్‌లోడ్.",
            descriptionEn = "Check PM-JAY eligibility and download Ayushman Bharat health card.",
            url = "https://beneficiary.nha.gov.in",
            domain = "beneficiary.nha.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("ayushman", "pmjay", "hospital", "insurance", "card", "ఆయుష్మాన్", "ఆసుపత్రి")
        ),
        GovernmentPortal(
            id = "eshram_india",
            titleTe = "e-Shram (కార్మిక కార్డు)",
            titleEn = "e-Shram Worker Portal",
            descriptionTe = "అసంఘటిత రంగ కార్మికుల నమోదు, e-Shram కార్డు & సంక్షేమ ప్రయోజనాలు.",
            descriptionEn = "Register unorganised workers and download e-Shram UAN card.",
            url = "https://eshram.gov.in",
            domain = "eshram.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("eshram", "labour", "worker", "card", "కార్మిక", "శ్రామిక్")
        ),
        GovernmentPortal(
            id = "myscheme_india",
            titleTe = "myScheme (అర్హమైన పథకాలు వెతకండి)",
            titleEn = "myScheme Govt Schemes Finder",
            descriptionTe = "మీ వయస్సు, రాష్ట్రం & వృత్తి ప్రకారం కేంద్ర/రాష్ట్ర పథకాలను సులభంగా కనుగొనండి.",
            descriptionEn = "Discover central and state government welfare schemes you qualify for.",
            url = "https://www.myscheme.gov.in",
            domain = "myscheme.gov.in",
            category = PortalCategory.WELFARE,
            keywords = listOf("scheme", "welfare", "benefits", "myscheme", "పథకాలు", "సంక్షేమం")
        ),
        GovernmentPortal(
            id = "ncs_jobs",
            titleTe = "NCS (జాతీయ ఉద్యోగ సేవా పోర్టల్)",
            titleEn = "National Career Service Jobs",
            descriptionTe = "కేంద్ర, రాష్ట్ర ప్రభుత్వ మరియు ప్రైవేట్ ఉద్యోగాలు, కెరీర్ గైడెన్స్.",
            descriptionEn = "Search government & private jobs, skill training & career fairs across India.",
            url = "https://www.ncs.gov.in",
            domain = "ncs.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("jobs", "career", "ncs", "employment", "ఉద్యోగాలు")
        ),
        GovernmentPortal(
            id = "nsp_scholarships",
            titleTe = "NSP (జాతీయ స్కాలర్‌షిప్ పోర్టల్)",
            titleEn = "National Scholarship Portal",
            descriptionTe = "పాఠశాల, కళాశాల మరియు ఉన్నత విద్యా కేంద్ర స్కాలర్‌షిప్ దరఖాస్తులు.",
            descriptionEn = "Apply & track central and state student scholarships across India.",
            url = "https://scholarships.gov.in",
            domain = "scholarships.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("scholarship", "nsp", "student", "స్కాలర్‌షిప్", "విద్యార్థి")
        ),
        GovernmentPortal(
            id = "ssc_india",
            titleTe = "SSC (కేంద్ర ప్రభుత్వ ఉద్యోగాలు)",
            titleEn = "SSC Recruitment Portal",
            descriptionTe = "SSC CGL, CHSL, GD, MTS నోటిఫికేషన్లు, అడ్మిట్ కార్డ్ & ఫలితాలు.",
            descriptionEn = "Staff Selection Commission exams, admit cards, answer keys & results.",
            url = "https://ssc.gov.in",
            domain = "ssc.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("ssc", "cgl", "chsl", "gd", "jobs", "ఉద్యోగాలు")
        ),
        GovernmentPortal(
            id = "upsc_india",
            titleTe = "UPSC (IAS / IPS పరీక్షలు)",
            titleEn = "UPSC Official Portal",
            descriptionTe = "సివిల్ సర్వీసెస్, NDA, CDS పరీక్షా నోటిఫికేషన్లు మరియు ఫలితాలు.",
            descriptionEn = "UPSC notifications, online applications, e-Admit cards & exam results.",
            url = "https://upsc.gov.in",
            domain = "upsc.gov.in",
            category = PortalCategory.EDUCATION,
            keywords = listOf("upsc", "ias", "ips", "civil services", "jobs", "ఉద్యోగాలు")
        ),
        GovernmentPortal(
            id = "vahan_parivahan",
            titleTe = "వాహన్ (వాహన RC & ఫిట్‌నెస్)",
            titleEn = "Vahan Vehicle Services",
            descriptionTe = "అన్ని రాష్ట్రాల RC వివరాలు, పర్మిట్, NOC మరియు రోడ్డు పన్ను చెల్లింపు.",
            descriptionEn = "National vehicle RC details, fitness, NOC, ownership transfer & road tax.",
            url = "https://vahan.parivahan.gov.in",
            domain = "vahan.parivahan.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("vahan", "rc", "vehicle", "tax", "noc", "వాహనం")
        ),
        GovernmentPortal(
            id = "sarathi_parivahan",
            titleTe = "సారథి (డ్రైవింగ్ లైసెన్స్ సేవలు)",
            titleEn = "Sarathi Driving Licence",
            descriptionTe = "లెర్నర్స్ లైసెన్స్, డ్రైవింగ్ లైసెన్స్ దరఖాస్తు & రెన్యువల్ (అన్ని రాష్ట్రాలు).",
            descriptionEn = "Apply, renew or update Learner's & Driving Licence across all states.",
            url = "https://sarathi.parivahan.gov.in",
            domain = "sarathi.parivahan.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("sarathi", "driving license", "dl", "llr", "డ్రైవింగ్", "లైసెన్స్")
        ),
        GovernmentPortal(
            id = "nhai_india",
            titleTe = "NHAI (జాతీయ రహదారులు & టోల్)",
            titleEn = "NHAI Highways Portal",
            descriptionTe = "దేశవ్యాప్తంగా నేషనల్ హైవేలు, టోల్ మరియు రహదారి ప్రాజెక్ట్ వివరాలు.",
            descriptionEn = "National Highways Authority of India updates, highways & toll info.",
            url = "https://nhai.gov.in",
            domain = "nhai.gov.in",
            category = PortalCategory.TRANSPORT,
            keywords = listOf("nhai", "highway", "toll", "fastag", "రోడ్డు", "హైవే")
        ),
        GovernmentPortal(
            id = "digital_police_india",
            titleTe = "డిజిటల్ పోలీస్ పోర్టల్ (CCTNS)",
            titleEn = "Digital Police Portal (CCTNS)",
            descriptionTe = "దేశంలోని అన్ని రాష్ట్రాల పోలీస్ ఫిర్యాదులు, మిస్సింగ్ & వెరిఫికేషన్ సేవలు.",
            descriptionEn = "National police citizen portal for complaints & verifications across India.",
            url = "https://www.digitalpolice.gov.in",
            domain = "digitalpolice.gov.in",
            category = PortalCategory.HEALTH_SAFETY,
            keywords = listOf("police", "cctns", "fir", "complaint", "పోలీస్", "ఫిర్యాదు")
        ),
        GovernmentPortal(
            id = "rbi_india",
            titleTe = "RBI (బ్యాంకింగ్ సమాచారం & ఫిర్యాదులు)",
            titleEn = "Reserve Bank of India (RBI)",
            descriptionTe = "భారతీయ రిజర్వ్ బ్యాంక్ నిబంధనలు, బ్యాంకింగ్ అంబుడ్స్‌మన్ & IFSC వివరాలు.",
            descriptionEn = "Official RBI site for banking circulars, consumer complaints & IFSC search.",
            url = "https://www.rbi.org.in",
            domain = "rbi.org.in",
            category = PortalCategory.CIVIC,
            keywords = listOf("rbi", "bank", "ifsc", "ombudsman", "బ్యాంక్", "ఆర్బీఐ")
        )
    )

    val helplines: List<HelplineItem> = listOf(
        HelplineItem(
            id = "112",
            number = "112",
            titleTe = "జాతీయ అత్యవసర సహాయం",
            titleEn = "National Emergency",
            subtitleTe = "పోలీస్, అగ్నిమాపక మరియు అంబులెన్స్ (24×7)",
            subtitleEn = "Police, Fire & Ambulance (24×7 toll-free)",
            categoryTagTe = "అత్యవసరం",
            categoryTagEn = "Emergency",
            isEmergency = true
        ),
        HelplineItem(
            id = "108",
            number = "108",
            titleTe = "108 అంబులెన్స్ సేవలు",
            titleEn = "108 Ambulance",
            subtitleTe = "తక్షణ వైద్య అత్యవసర అంబులెన్స్ సహాయం",
            subtitleEn = "Immediate emergency medical transport",
            categoryTagTe = "ఆరోగ్యం",
            categoryTagEn = "Medical",
            isEmergency = true
        ),
        HelplineItem(
            id = "1902",
            number = "1902",
            titleTe = "PGRS / మీ కోసం హెల్ప్‌లైన్",
            titleEn = "PGRS / Meekosam Helpline",
            subtitleTe = "ప్రభుత్వ సేవలు మరియు ఫిర్యాదుల నమోదు",
            subtitleEn = "Public grievances & welfare scheme queries",
            categoryTagTe = "పౌర సేవ",
            categoryTagEn = "Grievance"
        ),
        HelplineItem(
            id = "104",
            number = "104",
            titleTe = "వైద్య సలహా & బ్లడ్ బ్యాంక్ సహాయం",
            titleEn = "Medical & Blood Advice",
            subtitleTe = "ఉచిత వైద్య సలహా, NTR వైద్య సేవ సమాచారం",
            subtitleEn = "Health advice & Dr. NTR Vaidya Seva support",
            categoryTagTe = "ఆరోగ్యం",
            categoryTagEn = "Health"
        ),
        HelplineItem(
            id = "181",
            number = "181",
            titleTe = "మహిళా హెల్ప్‌లైన్",
            titleEn = "Women Helpline",
            subtitleTe = "మహిళల రక్షణ మరియు తక్షణ సహాయం (24×7)",
            subtitleEn = "24×7 safety & support for women",
            categoryTagTe = "రక్షణ",
            categoryTagEn = "Safety"
        ),
        HelplineItem(
            id = "1930",
            number = "1930",
            titleTe = "సైబర్ క్రైమ్ హెల్ప్‌లైన్",
            titleEn = "Cyber Crime Helpline",
            subtitleTe = "ఆన్‌లైన్ మోసాలు & ఆర్థిక నేరాల ఫిర్యాదు",
            subtitleEn = "Report online fraud & cyber financial crimes",
            categoryTagTe = "రక్షణ",
            categoryTagEn = "Cyber"
        ),
        HelplineItem(
            id = "1912",
            number = "1912",
            titleTe = "విద్యుత్ ఫిర్యాదుల నంబర్",
            titleEn = "Electricity Helpline",
            subtitleTe = "కరెంట్ అంతరాయం మరియు బిల్లు సమస్యల కోసం",
            subtitleEn = "Power outages & DISCOM billing support",
            categoryTagTe = "విద్యుత్",
            categoryTagEn = "Power"
        ),
        HelplineItem(
            id = "1098",
            number = "1098",
            titleTe = "చైల్డ్‌లైన్ ఇండియా",
            titleEn = "Childline",
            subtitleTe = "పిల్లల రక్షణ మరియు అత్యవసర సహాయం",
            subtitleEn = "Emergency care and protection for children",
            categoryTagTe = "రక్షణ",
            categoryTagEn = "Child"
        )
    )

    // Officially published AP District Collector contact emails, office phones & NIC district portals
    val officerContacts: List<OfficerContact> = listOf(
        OfficerContact(
            id = "dist_asr",
            districtTe = "అల్లూరి సీతారామరాజు",
            districtEn = "Alluri Sitharama Raju",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-alluri@ap.gov.in",
            phoneNumbers = listOf("9966116212"),
            portalUrl = "https://allurisitharamaraju.ap.gov.in",
            portalDomain = "allurisitharamaraju.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_ankp",
            districtTe = "అనకాపల్లి",
            districtEn = "Anakapalli",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-ankp@ap.gov.in",
            phoneNumbers = listOf("7396696638"),
            portalUrl = "https://anakapalli.ap.gov.in",
            portalDomain = "anakapalli.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_antp",
            districtTe = "అనంతపురం",
            districtEn = "Ananthapuramu",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_antp@ap.gov.in",
            phoneNumbers = listOf("9492744442", "08554-275806"),
            portalUrl = "https://ananthapuramu.ap.gov.in",
            portalDomain = "ananthapuramu.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_annamayya",
            districtTe = "అన్నమయ్య",
            districtEn = "Annamayya",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-annamayya@ap.gov.in",
            phoneNumbers = listOf("8977942101"),
            portalUrl = "https://annamayya.ap.gov.in",
            portalDomain = "annamayya.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_bapatla",
            districtTe = "బాపట్ల",
            districtEn = "Bapatla",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-bapatla@ap.gov.in",
            phoneNumbers = listOf("8712655900"),
            portalUrl = "https://bapatla.ap.gov.in",
            portalDomain = "bapatla.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_cttr",
            districtTe = "చిత్తూరు",
            districtEn = "Chittoor",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_cttr@ap.gov.in",
            phoneNumbers = listOf("9491077001", "08572-241200"),
            portalUrl = "https://chittoor.ap.gov.in",
            portalDomain = "chittoor.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_ksm",
            districtTe = "డా. బి.ఆర్. అంబేద్కర్ కోనసీమ",
            districtEn = "Dr. B.R. Ambedkar Konaseema",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-ksm@ap.gov.in",
            phoneNumbers = listOf("8977935211"),
            portalUrl = "https://konaseema.ap.gov.in",
            portalDomain = "konaseema.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_egd",
            districtTe = "తూర్పు గోదావరి",
            districtEn = "East Godavari",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_egd@ap.gov.in",
            phoneNumbers = listOf("8977935601", "0884-2361200"),
            portalUrl = "https://eastgodavari.ap.gov.in",
            portalDomain = "eastgodavari.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_eluru",
            districtTe = "ఏలూరు",
            districtEn = "Eluru",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-eluru@ap.gov.in",
            phoneNumbers = listOf("9491041488"),
            portalUrl = "https://eluru.ap.gov.in",
            portalDomain = "eluru.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_gntr",
            districtTe = "గుంటూరు",
            districtEn = "Guntur",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_gntr@ap.gov.in",
            phoneNumbers = listOf("9849904002", "0863-2234200"),
            portalUrl = "https://guntur.ap.gov.in",
            portalDomain = "guntur.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_kkd",
            districtTe = "కాకినాడ",
            districtEn = "Kakinada",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-kkd@ap.gov.in",
            phoneNumbers = listOf("9154202227"),
            portalUrl = "https://kakinada.ap.gov.in",
            portalDomain = "kakinada.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_krsn",
            districtTe = "కృష్ణా",
            districtEn = "Krishna",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_krsn@ap.gov.in",
            phoneNumbers = listOf("9849903968", "08672-252668"),
            portalUrl = "https://krishna.ap.gov.in",
            portalDomain = "krishna.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_krnl",
            districtTe = "కర్నూలు",
            districtEn = "Kurnool",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_krnl@ap.gov.in",
            phoneNumbers = listOf("9440290999", "08518-231877"),
            portalUrl = "https://kurnool.ap.gov.in",
            portalDomain = "kurnool.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_nandyal",
            districtTe = "నంద్యాల",
            districtEn = "Nandyal",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-nandyal@ap.gov.in",
            phoneNumbers = listOf("7337318567"),
            portalUrl = "https://nandyal.ap.gov.in",
            portalDomain = "nandyal.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_ntr",
            districtTe = "ఎన్టీఆర్ (విజయవాడ)",
            districtEn = "NTR District (Vijayawada)",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-ntr@ap.gov.in",
            phoneNumbers = listOf("9849860001", "0866-2478090"),
            portalUrl = "https://ntr.ap.gov.in",
            portalDomain = "ntr.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_palnadu",
            districtTe = "పల్నాడు",
            districtEn = "Palnadu",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-palnadu@ap.gov.in",
            phoneNumbers = listOf("9154959301"),
            portalUrl = "https://palnadu.ap.gov.in",
            portalDomain = "palnadu.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_pmanyam",
            districtTe = "పార్వతీపురం మన్యం",
            districtEn = "Parvathipuram Manyam",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-pmanyam@ap.gov.in",
            phoneNumbers = listOf("8688081801", "08963-243041"),
            portalUrl = "https://parvathipurammanyam.ap.gov.in",
            portalDomain = "parvathipurammanyam.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_pkm",
            districtTe = "ప్రకాశం",
            districtEn = "Prakasam",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_pkm@ap.gov.in",
            phoneNumbers = listOf("8886616001", "08592-231222"),
            portalUrl = "https://prakasam.ap.gov.in",
            portalDomain = "prakasam.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_nlr",
            districtTe = "శ్రీ పొట్టి శ్రీరాములు నెల్లూరు",
            districtEn = "SPSR Nellore",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_nlr@ap.gov.in",
            phoneNumbers = listOf("9849904051"),
            portalUrl = "https://nellore.ap.gov.in",
            portalDomain = "nellore.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_sssai",
            districtTe = "శ్రీ సత్య సాయి",
            districtEn = "Sri Sathya Sai",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-sssai@ap.gov.in",
            phoneNumbers = emptyList(),
            portalUrl = "https://srisathyasai.ap.gov.in",
            portalDomain = "srisathyasai.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_sklm",
            districtTe = "శ్రీకాకుళం",
            districtEn = "Srikakulam",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_sklm@ap.gov.in",
            phoneNumbers = listOf("08942-222555"),
            portalUrl = "https://srikakulam.ap.gov.in",
            portalDomain = "srikakulam.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_tirupati",
            districtTe = "తిరుపతి",
            districtEn = "Tirupati",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector-tirupati@ap.gov.in",
            phoneNumbers = emptyList(),
            portalUrl = "https://tirupati.ap.gov.in",
            portalDomain = "tirupati.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_vskp",
            districtTe = "విశాఖపట్నం",
            districtEn = "Visakhapatnam",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_vspm@ap.gov.in",
            phoneNumbers = listOf("0891-2525384"),
            portalUrl = "https://visakhapatnam.ap.gov.in",
            portalDomain = "visakhapatnam.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_vzm",
            districtTe = "విజయనగరం",
            districtEn = "Vizianagaram",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_vzm@ap.gov.in",
            phoneNumbers = listOf("08922-276720"),
            portalUrl = "https://vizianagaram.ap.gov.in",
            portalDomain = "vizianagaram.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_wgd",
            districtTe = "పశ్చిమ గోదావరి",
            districtEn = "West Godavari",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_wgd@ap.gov.in",
            phoneNumbers = listOf("08816-299188"),
            portalUrl = "https://westgodavari.ap.gov.in",
            portalDomain = "westgodavari.ap.gov.in"
        ),
        OfficerContact(
            id = "dist_kdpa",
            districtTe = "వైఎస్ఆర్ కడప",
            districtEn = "YSR Kadapa",
            roleTe = "జిల్లా కలెక్టర్ కార్యాలయం",
            roleEn = "District Collectorate",
            email = "collector_kdp@ap.gov.in",
            phoneNumbers = listOf("08562-244301"),
            portalUrl = "https://kadapa.ap.gov.in",
            portalDomain = "kadapa.ap.gov.in"
        )
    )
}
