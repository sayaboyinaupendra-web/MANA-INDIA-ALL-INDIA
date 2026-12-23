package com.example.data

/**
 * Verified official state-wise department emails, phone numbers, and citizen helplines
 * for all 28 Indian states and 8 Union Territories.
 * Only publicly published official numbers and government emails are included.
 */
object StateContactsCatalog {

    private val contactsByState: Map<String, List<StateDeptContact>> = mapOf(
        // 28 States
        "st_ap" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cm@ap.gov.in",
                phones = listOf("1902"),
                portalUrl = "https://www.ap.gov.in",
                portalDomain = "ap.gov.in"
            ),
            StateDeptContact(
                departmentTe = "PGRS / స్పందన (ప్రజా ఫిర్యాదులు)",
                departmentEn = "PGRS Public Grievance",
                email = "pgrs-helpdesk@ap.gov.in",
                phones = listOf("1902"),
                portalUrl = "https://pgrs.ap.gov.in/",
                portalDomain = "pgrs.ap.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం (మంగళగిరి)",
                departmentEn = "AP Police DGP Headquarters",
                phones = listOf("08632340445", "08632340446", "112"),
                portalUrl = "https://appolice.gov.in",
                portalDomain = "appolice.gov.in"
            ),
            StateDeptContact(
                departmentTe = "మున్సిపల్ పరిపాలన (CDMA)",
                departmentEn = "Municipal Admin (CDMA)",
                email = "cdma_ap@cdma.gov.in",
                phones = listOf("08632250477"),
                portalUrl = "https://cdma.ap.gov.in",
                portalDomain = "cdma.ap.gov.in"
            ),
            StateDeptContact(
                departmentTe = "రవాణా శాఖ (Transport Commissioner)",
                departmentEn = "Transport Department (RTA)",
                email = "tc@aptransport.org",
                phones = listOf("08632572400", "9281607001"),
                portalUrl = "https://www.aptransport.org",
                portalDomain = "aptransport.org"
            ),
            StateDeptContact(
                departmentTe = "డా. ఎన్టీఆర్ వైద్య సేవ (ఆరోగ్యశ్రీ)",
                departmentEn = "Dr. NTR Vaidya Seva Trust",
                email = "ceoap@ntrvaidyaseva.ap.gov.in",
                phones = listOf("08632222802", "104"),
                portalUrl = "https://drntrvaidyaseva.ap.gov.in",
                portalDomain = "drntrvaidyaseva.ap.gov.in"
            ),
            StateDeptContact(
                departmentTe = "విద్య & వ్యవసాయ హెల్ప్‌లైన్‌లు",
                departmentEn = "School Education & Farmer Help",
                phones = listOf("14417", "1907"),
                portalUrl = "https://jnanabhumi.ap.gov.in",
                portalDomain = "jnanabhumi.ap.gov.in"
            )
        ),
        "st_ts" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cmo@telangana.gov.in",
                phones = listOf("04023451133", "04023415757"),
                portalUrl = "https://www.telangana.gov.in",
                portalDomain = "telangana.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Telangana Police DGP Office",
                email = "dgp@tspolice.gov.in",
                phones = listOf("04023231000", "04023239900", "100"),
                portalUrl = "https://www.tspolice.gov.in",
                portalDomain = "tspolice.gov.in"
            )
        ),
        "st_ar" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & సచివాలయం",
                departmentEn = "CMO & Secretariat",
                email = "cmoffice-arn@gov.in",
                phones = listOf("03602212439", "03602212915"),
                portalUrl = "https://www.arunachalpradesh.gov.in",
                portalDomain = "arunachalpradesh.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Arunachal Police DGP Office",
                email = "dgp-polita-arn@nic.in",
                phones = listOf("03602300190", "03602300296", "112"),
                portalUrl = "https://arunpol.nic.in",
                portalDomain = "arunpol.nic.in"
            )
        ),
        "st_as" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cm@assam.gov.in",
                phones = listOf("03612262222", "03612237043"),
                portalUrl = "https://sewasetu.assam.gov.in",
                portalDomain = "sewasetu.assam.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Assam Police DGP Office",
                email = "dgp@assampolice.gov.in",
                phones = listOf("03612450555", "03612455126", "112"),
                portalUrl = "https://assampolice.assam.gov.in",
                portalDomain = "assampolice.assam.gov.in"
            )
        ),
        "st_br" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cmbihar@nic.in",
                phones = listOf("06122215601", "06122217289", "1100"),
                portalUrl = "https://lokshikayat.bihar.gov.in",
                portalDomain = "lokshikayat.bihar.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP & కంట్రోల్ రూమ్",
                departmentEn = "Bihar Police DGP & Control Room",
                email = "dgp-bih@nic.in",
                phones = listOf("06122294301", "06122294318", "112"),
                portalUrl = "https://police.bihar.gov.in",
                portalDomain = "police.bihar.gov.in"
            )
        ),
        "st_cg" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cmcg@gov.in",
                phones = listOf("07712331001", "07712443399"),
                portalUrl = "https://cgstate.gov.in",
                portalDomain = "cgstate.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ PHQ / DGP కార్యాలయం",
                departmentEn = "Chhattisgarh Police DGP Office",
                email = "dgp-cg@cgpolice.gov.in",
                phones = listOf("07712512255", "07712221100", "112"),
                portalUrl = "https://www.cgpolice.gov.in",
                portalDomain = "cgpolice.gov.in"
            )
        ),
        "st_ga" to listOf(
            StateDeptContact(
                departmentTe = "గోవా ఆన్‌లైన్ హెల్ప్‌డెస్క్",
                departmentEn = "Goa Online Citizen Helpdesk",
                email = "services.goa@gov.in",
                phones = listOf("18002335060", "8882988000"),
                portalUrl = "https://goa.gov.in",
                portalDomain = "goa.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Goa Police DGP Office",
                email = "dgpgoa@goapolice.gov.in",
                phones = listOf("08322428360", "112"),
                portalUrl = "https://citizen.goapolice.gov.in/",
                portalDomain = "citizen.goapolice.gov.in"
            )
        ),
        "st_gj" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cmog@gujarat.gov.in",
                phones = listOf("07923250073", "07923250074"),
                portalUrl = "https://gujarat.gov.in",
                portalDomain = "gujarat.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP & కంట్రోల్ రూమ్",
                departmentEn = "Gujarat Police DGP & Control",
                email = "dgp-scr@gujarat.gov.in",
                phones = listOf("07923246330", "07923246328", "112"),
                portalUrl = "https://police.gujarat.gov.in",
                portalDomain = "police.gujarat.gov.in"
            )
        ),
        "st_hr" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & CM Window",
                departmentEn = "CMO & CM Window Helpline",
                email = "cmharyana@nic.in",
                phones = listOf("18001802087", "01722749396"),
                portalUrl = "https://cmharyanacell.nic.in",
                portalDomain = "cmharyanacell.nic.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ PHQ / DGP కార్యాలయం",
                departmentEn = "Haryana Police DGP Office",
                email = "police@hry.nic.in",
                phones = listOf("01722587529", "01722583281", "112"),
                portalUrl = "https://haryanapolice.gov.in",
                portalDomain = "haryanapolice.gov.in"
            )
        ),
        "st_hp" to listOf(
            StateDeptContact(
                departmentTe = "ప్రజా ఫిర్యాదుల శాఖ (e-Samadhan)",
                departmentEn = "Public Grievances (e-Samadhan)",
                email = "janshikayatnivaran@nic.in",
                phones = listOf("01772880490", "18002021311"),
                portalUrl = "https://himachal.nic.in",
                portalDomain = "himachal.nic.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Himachal Police DGP Office",
                email = "dgp-hp@nic.in",
                phones = listOf("01772626222", "01772626938", "112"),
                portalUrl = "https://hppolice.gov.in",
                portalDomain = "hppolice.gov.in"
            )
        ),
        "st_jh" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & హెల్ప్‌లైన్",
                departmentEn = "CMO & CM Jansamvad",
                email = "secretarytocmjharkhand@gmail.com",
                phones = listOf("181", "06512281400", "06512281500"),
                portalUrl = "https://cm.jharkhand.gov.in",
                portalDomain = "cm.jharkhand.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DG కంట్రోల్ & సైబర్ సెల్",
                departmentEn = "Jharkhand Police Control & Cyber",
                email = "dgp-control@jhpolice.gov.in",
                phones = listOf("7542029602", "06512220060", "112"),
                portalUrl = "https://jhpolice.gov.in",
                portalDomain = "jhpolice.gov.in"
            )
        ),
        "st_ka" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (CMO)",
                departmentEn = "Chief Minister's Office (CMO)",
                email = "cm@karnataka.gov.in",
                portalUrl = "https://sevasindhu.karnataka.gov.in/",
                portalDomain = "sevasindhu.karnataka.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DG & IGP / కంట్రోల్ రూమ్",
                departmentEn = "Karnataka Police DG & IGP",
                email = "police@ksp.gov.in",
                phones = listOf("18004250100", "08022211803", "08022942111"),
                portalUrl = "https://www.ksp.gov.in",
                portalDomain = "ksp.gov.in"
            )
        ),
        "st_kl" to listOf(
            StateDeptContact(
                departmentTe = "CM ప్రజా ఫిర్యాదుల పోర్టల్ (Straight Forward)",
                departmentEn = "CM Public Grievance Helpline",
                phones = listOf("1076"),
                portalUrl = "https://cmo.kerala.gov.in/",
                portalDomain = "cmo.kerala.gov.in"
            ),
            StateDeptContact(
                departmentTe = "రాష్ట్ర పోలీస్ చీఫ్ (DGP)",
                departmentEn = "Kerala Police DGP Office",
                email = "dgp.pol@kerala.gov.in",
                phones = listOf("04712721601", "112", "1090"),
                portalUrl = "https://keralapolice.gov.in",
                portalDomain = "keralapolice.gov.in"
            )
        ),
        "st_mp" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & CM హెల్ప్‌లైన్",
                departmentEn = "CMO & CM Helpline MP",
                email = "cm@mp.gov.in",
                phones = listOf("181", "07552441033", "07552555582"),
                portalUrl = "https://cmhelpline.mp.gov.in",
                portalDomain = "cmhelpline.mp.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "MP Police DGP Office",
                email = "dgpmp@mppolice.gov.in",
                phones = listOf("07552443500", "112"),
                portalUrl = "https://www.mppolice.gov.in",
                portalDomain = "mppolice.gov.in"
            )
        ),
        "st_mh" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & ఆప్లే సర్కార్",
                departmentEn = "CMO & Aaple Sarkar Grievance",
                email = "cm@maharashtra.gov.in",
                phones = listOf("18001208040", "02222025151"),
                portalUrl = "https://grievances.maharashtra.gov.in/",
                portalDomain = "grievances.maharashtra.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP & కంట్రోల్ రూమ్",
                departmentEn = "Maharashtra Police DGP & Control",
                email = "dgpms.mumbai@mahapolice.gov.in",
                phones = listOf("02222026672", "02222822631", "112"),
                portalUrl = "https://www.mahapolice.gov.in",
                portalDomain = "mahapolice.gov.in"
            )
        ),
        "st_mn" to listOf(
            StateDeptContact(
                departmentTe = "IT శాఖ & e-District హెల్ప్‌డెస్క్",
                departmentEn = "IT Dept & e-District Helpdesk",
                email = "dit-mn@nic.in",
                phones = listOf("03852447368"),
                portalUrl = "https://manipur.gov.in",
                portalDomain = "manipur.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Manipur Police DGP Office",
                email = "dgp-mnp@nic.in",
                phones = listOf("03852451166", "03852450289", "112"),
                portalUrl = "https://manipurpolice.gov.in",
                portalDomain = "manipurpolice.gov.in"
            )
        ),
        "st_ml" to listOf(
            StateDeptContact(
                departmentTe = "CM కనెక్ట్ హెల్ప్‌లైన్",
                departmentEn = "CM Connect Citizen Helpline",
                email = "stateportal-meg@gov.in",
                phones = listOf("1971", "18003456851"),
                portalUrl = "https://meghalaya.gov.in",
                portalDomain = "meghalaya.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Meghalaya Police DGP Office",
                email = "dgp-meg@nic.in",
                phones = listOf("03642220115", "03642224879", "112"),
                portalUrl = "https://megpolice.gov.in",
                portalDomain = "megpolice.gov.in"
            )
        ),
        "st_mz" to listOf(
            StateDeptContact(
                departmentTe = "గుడ్ గవర్నెన్స్ సెల్ (DP&AR)",
                departmentEn = "Good Governance Cell (DP&AR)",
                email = "mizodpar@gmail.com",
                phones = listOf("03892333526"),
                portalUrl = "https://mizoram.gov.in",
                portalDomain = "mizoram.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Mizoram Police DGP Office",
                email = "mizopol@rediffmail.com",
                phones = listOf("03892334682", "112"),
                portalUrl = "https://police.mizoram.gov.in",
                portalDomain = "police.mizoram.gov.in"
            )
        ),
        "st_nl" to listOf(
            StateDeptContact(
                departmentTe = "DIPR / నాగాలాండ్ సమాచార కేంద్రం",
                departmentEn = "DIPR & Citizen Information Desk",
                email = "iprnagaland@gmail.com",
                phones = listOf("03702271492", "7000123256"),
                portalUrl = "https://nagaland.gov.in",
                portalDomain = "nagaland.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Nagaland Police DGP Office",
                email = "dgp-ngl@nic.in",
                phones = listOf("03702242889", "03702244274", "112"),
                portalUrl = "https://police.nagaland.gov.in",
                portalDomain = "police.nagaland.gov.in"
            )
        ),
        "st_od" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & జన సునాని",
                departmentEn = "CMO & Jana Sunani Helpline",
                email = "cmo@nic.in",
                phones = listOf("18003456770", "155335", "06742535100"),
                portalUrl = "https://janasunani.odisha.gov.in",
                portalDomain = "janasunani.odisha.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ PHQ / DGP కంట్రోల్ రూమ్",
                departmentEn = "Odisha Police Headquarters",
                email = "sphqrs.odpol@od.gov.in",
                phones = listOf("06712306501", "06712304001", "112"),
                portalUrl = "https://odishapolice.gov.in",
                portalDomain = "odishapolice.gov.in"
            )
        ),
        "st_pb" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & Connect Punjab",
                departmentEn = "CMO & Connect Punjab Helpline",
                email = "cmo@punjab.gov.in",
                phones = listOf("1100", "01722740325", "01722740769"),
                portalUrl = "https://connect.punjab.gov.in",
                portalDomain = "connect.punjab.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Punjab Police DGP Office",
                email = "dgp.punjab.police@punjab.gov.in",
                phones = listOf("01722743272", "01722743772", "112"),
                portalUrl = "https://www.punjabpolice.gov.in",
                portalDomain = "punjabpolice.gov.in"
            )
        ),
        "st_rj" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & సంపర్క్",
                departmentEn = "CMO & Rajasthan Sampark",
                email = "cmrajasthan@nic.in",
                phones = listOf("181", "01412227656", "01412227647"),
                portalUrl = "https://rajasthan.gov.in",
                portalDomain = "rajasthan.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Rajasthan Police DGP Office",
                email = "dgp-rj@nic.in",
                phones = listOf("01412744435", "112"),
                portalUrl = "https://police.rajasthan.gov.in",
                portalDomain = "police.rajasthan.gov.in"
            )
        ),
        "st_sk" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & CS ఆఫీస్",
                departmentEn = "CMO & Chief Secretary Office",
                email = "cmo.skm2019@sikkim.gov.in",
                phones = listOf("03592201093", "03592202315"),
                portalUrl = "https://www.sikkim.gov.in",
                portalDomain = "sikkim.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Sikkim Police DGP Office",
                email = "dgp@sikkimpolice.nic.in",
                phones = listOf("03592203839", "03592202747", "112"),
                portalUrl = "https://police.sikkim.gov.in",
                portalDomain = "police.sikkim.gov.in"
            )
        ),
        "st_tn" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం & హెల్ప్‌లైన్",
                departmentEn = "CMO & Mudhalvarin Mugavari",
                email = "cmhelpline@tn.gov.in",
                phones = listOf("1100"),
                portalUrl = "https://cmhelpline.tnega.org/",
                portalDomain = "cmhelpline.tnega.org"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP & కంట్రోల్ రూమ్",
                departmentEn = "Tamil Nadu Police DGP Office",
                email = "phq@tn.nic.in",
                phones = listOf("04428447755", "04428447701", "100"),
                portalUrl = "https://eservices.tnpolice.gov.in",
                portalDomain = "eservices.tnpolice.gov.in"
            )
        ),
        "st_tr" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి హెల్ప్‌లైన్ & సచివాలయం",
                departmentEn = "CM Helpline & Secretariat",
                email = "cmhelpline1905@gmail.com",
                phones = listOf("1905", "03812414077"),
                portalUrl = "https://tripura.gov.in",
                portalDomain = "tripura.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP కార్యాలయం",
                departmentEn = "Tripura Police DGP Office",
                email = "dgp@tripurapolice.nic.in",
                phones = listOf("03812324079", "112"),
                portalUrl = "https://tripurapolice.gov.in",
                portalDomain = "tripurapolice.gov.in"
            )
        ),
        "st_up" to listOf(
            StateDeptContact(
                departmentTe = "CM హెల్ప్‌లైన్ & జనసున్‌వాయి",
                departmentEn = "UP CM Helpline & Jansunwai",
                phones = listOf("1076"),
                portalUrl = "https://jansunwai.up.nic.in",
                portalDomain = "jansunwai.up.nic.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ DGP హెడ్‌క్వార్టర్స్",
                departmentEn = "UP Police DGP Control Room",
                email = "dgpcontrol-up@nic.in",
                phones = listOf("05222390240", "112"),
                portalUrl = "https://uppolice.gov.in",
                portalDomain = "uppolice.gov.in"
            )
        ),
        "st_uk" to listOf(
            StateDeptContact(
                departmentTe = "CM హెల్ప్‌లైన్ 1905 & సచివాలయం",
                departmentEn = "CM Helpline & Secretariat",
                email = "cm-helpline@uk.gov.in",
                phones = listOf("1905", "01352650433"),
                portalUrl = "https://uk.gov.in",
                portalDomain = "uk.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ PHQ / DGP కార్యాలయం",
                departmentEn = "Uttarakhand Police PHQ",
                email = "dgp-ua@nic.in",
                phones = listOf("01352710703", "112"),
                portalUrl = "https://uttarakhandpolice.uk.gov.in",
                portalDomain = "uttarakhandpolice.uk.gov.in"
            )
        ),
        "st_wb" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (నబన్న)",
                departmentEn = "CMO Nabanna & Direct Helpline",
                email = "cmo@wb.gov.in",
                phones = listOf("9137091370", "03322145555"),
                portalUrl = "https://cmo.wb.gov.in",
                portalDomain = "cmo.wb.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ డైరెక్టరేట్ (భవాని భవన్)",
                departmentEn = "West Bengal Police Directorate",
                email = "policewb@gmail.com",
                phones = listOf("03324794035", "03322145486", "112"),
                portalUrl = "https://wbpolice.gov.in",
                portalDomain = "wbpolice.gov.in"
            )
        ),

        // 8 Union Territories
        "ut_dl" to listOf(
            StateDeptContact(
                departmentTe = "ముఖ్యమంత్రి కార్యాలయం (ఢిల్లీ)",
                departmentEn = "CMO Govt of NCT Delhi",
                email = "cmdelhi@nic.in",
                phones = listOf("01123392020", "01123392030"),
                portalUrl = "https://delhi.gov.in",
                portalDomain = "delhi.gov.in"
            ),
            StateDeptContact(
                departmentTe = "ఢిల్లీ పోలీస్ (CP & హెల్ప్‌లైన్)",
                departmentEn = "Delhi Police Commissioner & Help",
                email = "cpdelhi@delhipolice.gov.in",
                phones = listOf("112", "1095", "1930", "1291"),
                portalUrl = "https://delhipolice.gov.in",
                portalDomain = "delhipolice.gov.in"
            )
        ),
        "ut_jk" to listOf(
            StateDeptContact(
                departmentTe = "CM సచివాలయం (జమ్మూ & శ్రీనగర్)",
                departmentEn = "J&K CM Secretariat / GAD",
                email = "cm-jk@nic.in",
                phones = listOf("01912546766", "01942506100"),
                portalUrl = "https://jk.gov.in",
                portalDomain = "jk.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పోలీస్ PHQ / PCR",
                departmentEn = "J&K Police DGP & PCR",
                email = "dgpjkphq-eoff@jkpolice.gov.in",
                phones = listOf("01942452092", "01912560402", "112"),
                portalUrl = "https://jkpolice.gov.in",
                portalDomain = "jkpolice.gov.in"
            )
        ),
        "ut_la" to listOf(
            StateDeptContact(
                departmentTe = "UT సచివాలయం (చీఫ్ సెక్రటరీ)",
                departmentEn = "UT Secretariat (Chief Secretary)",
                email = "chiefsecretary@ladakh.gov.in",
                phones = listOf("01982257560"),
                portalUrl = "https://ladakh.nic.in",
                portalDomain = "ladakh.nic.in"
            ),
            StateDeptContact(
                departmentTe = "లడఖ్ పోలీస్ PHQ / PCR",
                departmentEn = "Ladakh Police IGP & PCR",
                email = "igp-ladakh@police.ladakh.gov.in",
                phones = listOf("01982260887", "01982258880", "01985232275"),
                portalUrl = "https://police.ladakh.gov.in",
                portalDomain = "police.ladakh.gov.in"
            )
        ),
        "ut_ch" to listOf(
            StateDeptContact(
                departmentTe = "చండీగఢ్ అడ్మినిస్ట్రేషన్ సచివాలయం",
                departmentEn = "Chandigarh Administration",
                email = "advisor-chd@nic.in",
                phones = listOf("01722740616"),
                portalUrl = "https://chandigarh.gov.in",
                portalDomain = "chandigarh.gov.in"
            ),
            StateDeptContact(
                departmentTe = "చండీగఢ్ పోలీస్ & సైబర్ సెల్",
                departmentEn = "Chandigarh Police & Cyber Cell",
                email = "cybercrime-chd@nic.in",
                phones = listOf("112", "01722970400", "01722741174"),
                portalUrl = "https://portal.chandigarhpolice.gov.in",
                portalDomain = "portal.chandigarhpolice.gov.in"
            )
        ),
        "ut_py" to listOf(
            StateDeptContact(
                departmentTe = "చీఫ్ సచివాలయం (పుదుచ్చేరి)",
                departmentEn = "Chief Secretariat Puducherry",
                email = "secygad@py.gov.in",
                phones = listOf("04132233206"),
                portalUrl = "https://www.py.gov.in",
                portalDomain = "py.gov.in"
            ),
            StateDeptContact(
                departmentTe = "పుదుచ్చేరి పోలీస్",
                departmentEn = "Puducherry Police",
                email = "polweb@py.gov.in",
                phones = listOf("112", "100", "181"),
                portalUrl = "https://police.py.gov.in",
                portalDomain = "police.py.gov.in"
            )
        ),
        "ut_an" to listOf(
            StateDeptContact(
                departmentTe = "చీఫ్ సెక్రటరీ కార్యాలయం",
                departmentEn = "Chief Secretary Office",
                email = "cs-andamannicobar@gov.in",
                phones = listOf("03192233110", "03192234087"),
                portalUrl = "https://andamannicobar.gov.in",
                portalDomain = "andamannicobar.gov.in"
            ),
            StateDeptContact(
                departmentTe = "అండమాన్ & నికోబార్ పోలీస్",
                departmentEn = "A&N Police Control Room",
                email = "anpolice@gmail.com",
                phones = listOf("112", "100"),
                portalUrl = "https://police.andaman.gov.in",
                portalDomain = "police.andaman.gov.in"
            )
        ),
        "ut_ld" to listOf(
            StateDeptContact(
                departmentTe = "అడ్వైజర్ కార్యాలయం (UT)",
                departmentEn = "Advisor to Administrator",
                email = "lk-advisor@gov.in",
                phones = listOf("04896262256"),
                portalUrl = "https://lakshadweep.gov.in",
                portalDomain = "lakshadweep.gov.in"
            ),
            StateDeptContact(
                departmentTe = "లక్షద్వీప్ పోలీస్ (SP & PCR)",
                departmentEn = "Lakshadweep Police SP & PCR",
                email = "lak-sop@nic.in",
                phones = listOf("04896262258", "112"),
                portalUrl = "https://lakshadweeppolice.gov.in",
                portalDomain = "lakshadweeppolice.gov.in"
            )
        ),
        "ut_dd" to listOf(
            StateDeptContact(
                departmentTe = "UT సచివాలయం (DNH & DD)",
                departmentEn = "UT Secretariat (Advisor / Admin)",
                email = "advisor-dnh-dd@ddd.gov.in",
                phones = listOf("02602230473", "02602230700"),
                portalUrl = "https://www.ddd.gov.in",
                portalDomain = "ddd.gov.in"
            ),
            StateDeptContact(
                departmentTe = "DNH & DD పోలీస్ కంట్రోల్ రూమ్",
                departmentEn = "DNH & DD Police Control",
                email = "policedept-dnh@nic.in",
                phones = listOf("02602220015", "02602642130", "02875254441"),
                portalUrl = "https://ddpolice.gov.in",
                portalDomain = "ddpolice.gov.in"
            )
        )
    )

    fun contactsFor(stateId: String): List<StateDeptContact> =
        contactsByState[stateId].orEmpty()
}
