package com.example.data

object IndiaDirectoryCatalog {

    const val IGOD_URL = "https://igod.gov.in"
    const val DIGITAL_POLICE_URL = "https://www.digitalpolice.gov.in"
    const val PARIVAHAN_URL = "https://parivahan.gov.in"
    const val NREGA_INDIA_URL = "https://nrega.nic.in"
    const val EGRAMSWARAJ_URL = "https://egramswaraj.gov.in"

    val statesAndUts: List<IndiaStateInfo> = listOf(
        // 28 States
        IndiaStateInfo(
            id = "st_ap",
            nameTe = "ఆంధ్రప్రదేశ్",
            nameEn = "Andhra Pradesh",
            isUnionTerritory = false,
            statePortalUrl = "https://www.ap.gov.in",
            statePortalDomain = "ap.gov.in",
            policeUrl = "https://appolice.gov.in",
            policeDomain = "appolice.gov.in",
            registrationUrl = "https://registration.ap.gov.in/igrs",
            registrationDomain = "registration.ap.gov.in",
            grievanceUrl = "https://pgrs.ap.gov.in/",
            grievanceDomain = "pgrs.ap.gov.in",
            helpline = "1902"
        ),
        IndiaStateInfo(
            id = "st_ts",
            nameTe = "తెలంగాణ",
            nameEn = "Telangana",
            isUnionTerritory = false,
            statePortalUrl = "https://www.telangana.gov.in",
            statePortalDomain = "telangana.gov.in",
            policeUrl = "https://www.tspolice.gov.in",
            policeDomain = "tspolice.gov.in",
            registrationUrl = "https://registration.telangana.gov.in",
            registrationDomain = "registration.telangana.gov.in",
            helpline = "040-23451133"
        ),
        IndiaStateInfo(
            id = "st_ar",
            nameTe = "అరుణాచల్ ప్రదేశ్",
            nameEn = "Arunachal Pradesh",
            isUnionTerritory = false,
            statePortalUrl = "https://www.arunachalpradesh.gov.in",
            statePortalDomain = "arunachalpradesh.gov.in",
            policeUrl = "https://arunpol.nic.in",
            policeDomain = "arunpol.nic.in"
        ),
        IndiaStateInfo(
            id = "st_as",
            nameTe = "అస్సాం",
            nameEn = "Assam",
            isUnionTerritory = false,
            statePortalUrl = "https://assam.gov.in",
            statePortalDomain = "assam.gov.in",
            policeUrl = "https://assampolice.assam.gov.in",
            policeDomain = "assampolice.assam.gov.in"
        ),
        IndiaStateInfo(
            id = "st_br",
            nameTe = "బీహార్",
            nameEn = "Bihar",
            isUnionTerritory = false,
            statePortalUrl = "https://state.bihar.gov.in",
            statePortalDomain = "state.bihar.gov.in",
            policeUrl = "https://police.bihar.gov.in",
            policeDomain = "police.bihar.gov.in",
            grievanceUrl = "https://lokshikayat.bihar.gov.in",
            grievanceDomain = "lokshikayat.bihar.gov.in",
            helpline = "1100"
        ),
        IndiaStateInfo(
            id = "st_cg",
            nameTe = "ఛత్తీస్‌గఢ్",
            nameEn = "Chhattisgarh",
            isUnionTerritory = false,
            statePortalUrl = "https://cgstate.gov.in",
            statePortalDomain = "cgstate.gov.in",
            policeUrl = "https://www.cgpolice.gov.in",
            policeDomain = "cgpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_ga",
            nameTe = "గోవా",
            nameEn = "Goa",
            isUnionTerritory = false,
            statePortalUrl = "https://goa.gov.in",
            statePortalDomain = "goa.gov.in",
            policeUrl = "https://citizen.goapolice.gov.in/",
            policeDomain = "citizen.goapolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_gj",
            nameTe = "గుజరాత్",
            nameEn = "Gujarat",
            isUnionTerritory = false,
            statePortalUrl = "https://gujarat.gov.in",
            statePortalDomain = "gujarat.gov.in",
            policeUrl = "https://police.gujarat.gov.in",
            policeDomain = "police.gujarat.gov.in"
        ),
        IndiaStateInfo(
            id = "st_hr",
            nameTe = "హర్యానా",
            nameEn = "Haryana",
            isUnionTerritory = false,
            statePortalUrl = "https://haryana.gov.in",
            statePortalDomain = "haryana.gov.in",
            policeUrl = "https://haryanapolice.gov.in",
            policeDomain = "haryanapolice.gov.in",
            grievanceUrl = "https://cmharyanacell.nic.in",
            grievanceDomain = "cmharyanacell.nic.in",
            helpline = "1800-180-2087"
        ),
        IndiaStateInfo(
            id = "st_hp",
            nameTe = "హిమాచల్ ప్రదేశ్",
            nameEn = "Himachal Pradesh",
            isUnionTerritory = false,
            statePortalUrl = "https://himachal.nic.in",
            statePortalDomain = "himachal.nic.in",
            policeUrl = "https://hppolice.gov.in",
            policeDomain = "hppolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_jh",
            nameTe = "జార్ఖండ్",
            nameEn = "Jharkhand",
            isUnionTerritory = false,
            statePortalUrl = "https://jharkhand.gov.in",
            statePortalDomain = "jharkhand.gov.in",
            policeUrl = "https://jhpolice.gov.in",
            policeDomain = "jhpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_ka",
            nameTe = "కర్ణాటక",
            nameEn = "Karnataka",
            isUnionTerritory = false,
            statePortalUrl = "https://www.karnataka.gov.in",
            statePortalDomain = "karnataka.gov.in",
            policeUrl = "https://www.ksp.gov.in",
            policeDomain = "ksp.gov.in",
            registrationUrl = "https://igr.karnataka.gov.in",
            registrationDomain = "igr.karnataka.gov.in"
        ),
        IndiaStateInfo(
            id = "st_kl",
            nameTe = "కేరళ",
            nameEn = "Kerala",
            isUnionTerritory = false,
            statePortalUrl = "https://kerala.gov.in",
            statePortalDomain = "kerala.gov.in",
            policeUrl = "https://keralapolice.gov.in",
            policeDomain = "keralapolice.gov.in",
            registrationUrl = "https://keralaregistration.gov.in",
            registrationDomain = "keralaregistration.gov.in",
            grievanceUrl = "https://cmo.kerala.gov.in/",
            grievanceDomain = "cmo.kerala.gov.in",
            helpline = "1076"
        ),
        IndiaStateInfo(
            id = "st_mp",
            nameTe = "మధ్యప్రదేశ్",
            nameEn = "Madhya Pradesh",
            isUnionTerritory = false,
            statePortalUrl = "https://mp.gov.in",
            statePortalDomain = "mp.gov.in",
            policeUrl = "https://www.mppolice.gov.in",
            policeDomain = "mppolice.gov.in",
            grievanceUrl = "https://cmhelpline.mp.gov.in",
            grievanceDomain = "cmhelpline.mp.gov.in",
            helpline = "181"
        ),
        IndiaStateInfo(
            id = "st_mh",
            nameTe = "మహారాష్ట్ర",
            nameEn = "Maharashtra",
            isUnionTerritory = false,
            statePortalUrl = "https://maharashtra.gov.in",
            statePortalDomain = "maharashtra.gov.in",
            policeUrl = "https://www.mahapolice.gov.in",
            policeDomain = "mahapolice.gov.in",
            registrationUrl = "https://igrmaharashtra.gov.in",
            registrationDomain = "igrmaharashtra.gov.in",
            grievanceUrl = "https://grievances.maharashtra.gov.in/",
            grievanceDomain = "grievances.maharashtra.gov.in",
            helpline = "1800-120-8040"
        ),
        IndiaStateInfo(
            id = "st_mn",
            nameTe = "మణిపూర్",
            nameEn = "Manipur",
            isUnionTerritory = false,
            statePortalUrl = "https://manipur.gov.in",
            statePortalDomain = "manipur.gov.in",
            policeUrl = "https://manipurpolice.gov.in",
            policeDomain = "manipurpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_ml",
            nameTe = "మేఘాలయ",
            nameEn = "Meghalaya",
            isUnionTerritory = false,
            statePortalUrl = "https://meghalaya.gov.in",
            statePortalDomain = "meghalaya.gov.in",
            policeUrl = "https://megpolice.gov.in",
            policeDomain = "megpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_mz",
            nameTe = "మిజోరం",
            nameEn = "Mizoram",
            isUnionTerritory = false,
            statePortalUrl = "https://mizoram.gov.in",
            statePortalDomain = "mizoram.gov.in",
            policeUrl = "https://police.mizoram.gov.in",
            policeDomain = "police.mizoram.gov.in"
        ),
        IndiaStateInfo(
            id = "st_nl",
            nameTe = "నాగాలాండ్",
            nameEn = "Nagaland",
            isUnionTerritory = false,
            statePortalUrl = "https://nagaland.gov.in",
            statePortalDomain = "nagaland.gov.in",
            policeUrl = "https://police.nagaland.gov.in",
            policeDomain = "police.nagaland.gov.in"
        ),
        IndiaStateInfo(
            id = "st_od",
            nameTe = "ఒడిశా",
            nameEn = "Odisha",
            isUnionTerritory = false,
            statePortalUrl = "https://odisha.gov.in",
            statePortalDomain = "odisha.gov.in",
            policeUrl = "https://odishapolice.gov.in",
            policeDomain = "odishapolice.gov.in",
            grievanceUrl = "https://janasunani.odisha.gov.in",
            grievanceDomain = "janasunani.odisha.gov.in",
            helpline = "1800-345-6770"
        ),
        IndiaStateInfo(
            id = "st_pb",
            nameTe = "పంజాబ్",
            nameEn = "Punjab",
            isUnionTerritory = false,
            statePortalUrl = "https://punjab.gov.in",
            statePortalDomain = "punjab.gov.in",
            policeUrl = "https://www.punjabpolice.gov.in",
            policeDomain = "punjabpolice.gov.in",
            grievanceUrl = "https://connect.punjab.gov.in",
            grievanceDomain = "connect.punjab.gov.in",
            helpline = "1100"
        ),
        IndiaStateInfo(
            id = "st_rj",
            nameTe = "రాజస్థాన్",
            nameEn = "Rajasthan",
            isUnionTerritory = false,
            statePortalUrl = "https://rajasthan.gov.in",
            statePortalDomain = "rajasthan.gov.in",
            policeUrl = "https://police.rajasthan.gov.in",
            policeDomain = "police.rajasthan.gov.in"
        ),
        IndiaStateInfo(
            id = "st_sk",
            nameTe = "సిక్కిం",
            nameEn = "Sikkim",
            isUnionTerritory = false,
            statePortalUrl = "https://www.sikkim.gov.in",
            statePortalDomain = "sikkim.gov.in",
            policeUrl = "https://police.sikkim.gov.in",
            policeDomain = "police.sikkim.gov.in"
        ),
        IndiaStateInfo(
            id = "st_tn",
            nameTe = "తమిళనాడు",
            nameEn = "Tamil Nadu",
            isUnionTerritory = false,
            statePortalUrl = "https://www.tn.gov.in",
            statePortalDomain = "tn.gov.in",
            policeUrl = "https://eservices.tnpolice.gov.in",
            policeDomain = "eservices.tnpolice.gov.in",
            registrationUrl = "https://tnreginet.gov.in",
            registrationDomain = "tnreginet.gov.in",
            grievanceUrl = "https://cmhelpline.tnega.org/",
            grievanceDomain = "cmhelpline.tnega.org",
            helpline = "1100"
        ),
        IndiaStateInfo(
            id = "st_tr",
            nameTe = "త్రిపుర",
            nameEn = "Tripura",
            isUnionTerritory = false,
            statePortalUrl = "https://tripura.gov.in",
            statePortalDomain = "tripura.gov.in",
            policeUrl = "https://tripurapolice.gov.in",
            policeDomain = "tripurapolice.gov.in"
        ),
        IndiaStateInfo(
            id = "st_up",
            nameTe = "ఉత్తరప్రదేశ్",
            nameEn = "Uttar Pradesh",
            isUnionTerritory = false,
            statePortalUrl = "https://up.gov.in",
            statePortalDomain = "up.gov.in",
            policeUrl = "https://uppolice.gov.in",
            policeDomain = "uppolice.gov.in",
            grievanceUrl = "https://jansunwai.up.nic.in",
            grievanceDomain = "jansunwai.up.nic.in",
            helpline = "1076"
        ),
        IndiaStateInfo(
            id = "st_uk",
            nameTe = "ఉత్తరాఖండ్",
            nameEn = "Uttarakhand",
            isUnionTerritory = false,
            statePortalUrl = "https://uk.gov.in",
            statePortalDomain = "uk.gov.in",
            policeUrl = "https://uttarakhandpolice.uk.gov.in",
            policeDomain = "uttarakhandpolice.uk.gov.in",
            helpline = "1905"
        ),
        IndiaStateInfo(
            id = "st_wb",
            nameTe = "పశ్చిమ బెంగాల్",
            nameEn = "West Bengal",
            isUnionTerritory = false,
            statePortalUrl = "https://wb.gov.in",
            statePortalDomain = "wb.gov.in",
            policeUrl = "https://wbpolice.gov.in",
            policeDomain = "wbpolice.gov.in",
            grievanceUrl = "https://cmo.wb.gov.in",
            grievanceDomain = "cmo.wb.gov.in",
            helpline = "9137091370"
        ),

        // 8 Union Territories
        IndiaStateInfo(
            id = "ut_dl",
            nameTe = "ఢిల్లీ (NCT)",
            nameEn = "Delhi (NCT)",
            isUnionTerritory = true,
            statePortalUrl = "https://delhi.gov.in",
            statePortalDomain = "delhi.gov.in",
            policeUrl = "https://delhipolice.gov.in",
            policeDomain = "delhipolice.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_jk",
            nameTe = "జమ్మూ & కాశ్మీర్",
            nameEn = "Jammu & Kashmir",
            isUnionTerritory = true,
            statePortalUrl = "https://jk.gov.in",
            statePortalDomain = "jk.gov.in",
            policeUrl = "https://jkpolice.gov.in",
            policeDomain = "jkpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_la",
            nameTe = "లడఖ్",
            nameEn = "Ladakh",
            isUnionTerritory = true,
            statePortalUrl = "https://ladakh.nic.in",
            statePortalDomain = "ladakh.nic.in",
            policeUrl = "https://police.ladakh.gov.in",
            policeDomain = "police.ladakh.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_ch",
            nameTe = "చండీగఢ్",
            nameEn = "Chandigarh",
            isUnionTerritory = true,
            statePortalUrl = "https://chandigarh.gov.in",
            statePortalDomain = "chandigarh.gov.in",
            policeUrl = "https://portal.chandigarhpolice.gov.in",
            policeDomain = "portal.chandigarhpolice.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_py",
            nameTe = "పుదుచ్చేరి",
            nameEn = "Puducherry",
            isUnionTerritory = true,
            statePortalUrl = "https://www.py.gov.in",
            statePortalDomain = "py.gov.in",
            policeUrl = "https://police.py.gov.in",
            policeDomain = "police.py.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_an",
            nameTe = "అండమాన్ & నికోబార్",
            nameEn = "Andaman & Nicobar",
            isUnionTerritory = true,
            statePortalUrl = "https://andamannicobar.gov.in",
            statePortalDomain = "andamannicobar.gov.in",
            policeUrl = "https://police.andaman.gov.in",
            policeDomain = "police.andaman.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_ld",
            nameTe = "లక్షద్వీప్",
            nameEn = "Lakshadweep",
            isUnionTerritory = true,
            statePortalUrl = "https://lakshadweep.gov.in",
            statePortalDomain = "lakshadweep.gov.in",
            policeUrl = "https://lakshadweeppolice.gov.in",
            policeDomain = "lakshadweeppolice.gov.in"
        ),
        IndiaStateInfo(
            id = "ut_dd",
            nameTe = "దాద్రా నగర్ హవేలి & డామన్ డయ్యూ",
            nameEn = "Dadra & Nagar Haveli and Daman & Diu",
            isUnionTerritory = true,
            statePortalUrl = "https://www.ddd.gov.in",
            statePortalDomain = "ddd.gov.in",
            policeUrl = "https://ddpolice.gov.in",
            policeDomain = "ddpolice.gov.in"
        )
    )
}
