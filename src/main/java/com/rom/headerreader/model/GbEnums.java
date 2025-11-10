package com.rom.headerreader.model;

import java.util.HashSet;
import java.util.Set;

public class GbEnums {

    public enum GbColourExtension {
        CGB_ENHANCEMENT(0x80),
        CGB_ONLY(0xC0),
        NONE(-1);

        private final int value;

        GbColourExtension(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static GbColourExtension from(int value) {
            switch (value) {
                case 0x80: return CGB_ENHANCEMENT; 
                case 0xc0: return CGB_ONLY;
                default: return NONE;
            }
        }
    }

    public enum GbNewLicenseeCode {
        NONE(new String[] {"00"}),
        NINTENDO(new String[] {"01", "31"}),
        CAPCOM(new String[] {"08"}),
        ELECTRONIC_ARTS(new String[] {"13", "69"}),
        HUDSON_SOFT(new String[] {"18"}),
        B_AI(new String[] {"19"}),
        KSS(new String[] {"20"}),
        PLANNING_OFFICE_WADA(new String[] {"22"}),
        PCM_COMPLETE(new String[] {"24"}),
        SAN_X(new String[] {"25"}),
        KEMCO(new String[] {"28"}),
        SETA_CORPORATION(new String[] {"29"}),
        VIACOM(new String[] {"30"}),
        BANDAI(new String[] {"32"}),
        OCEAN_SOFTWARE_ACCLAIM_ENTERTAINMENT(new String[] {"33", "93"}),
        KONAMI(new String[] {"34", "54", "A4"}),
        HECTORSOFT(new String[] {"35", "38"}),
        TAITO(new String[] {"37"}),
        BANPRESTO(new String[] {"39"}),
        UBISOFT(new String[] {"41"}),
        ATLUS(new String[] {"42"}),
        MALIBU_INTERACTIVE(new String[] {"44"}),
        ANGEL(new String[] {"46"}),
        BULLET_PROOF_SOFTWARE(new String[] {"47"}),
        IREM(new String[] {"49"}),
        ABSOLUTE(new String[] {"50"}),
        ACCLAIM_ENTERTAINMENT(new String[] {"51"}),
        ACTIVISION(new String[] {"52"}),
        SAMMY_USA_CORPORATION(new String[] {"53"}),
        HI_TECH_EXPRESSIONS(new String[] {"55"}),
        LJN(new String[] {"56"}),
        MATCHBOX(new String[] {"57"}),
        MATTEL(new String[] {"58"}),
        MILTON_BRADLEY_COMPANY(new String[] {"59"}),
        TITUS_INTERACTIVE(new String[] {"60"}),
        VIRGIN_GAMES_LTD(new String[] {"61"}),
        LUCASFILM_GAMES(new String[] {"64"}),
        OCEAN_SOFTWARE(new String[] {"67"}),
        INFOGRAMS(new String[] {"70"}),
        INTERPLAY_ENTERTAINMENT(new String[] {"71"}),
        BRODERBUND(new String[] {"72"}),
        SCULPTURED_SOFTWARE(new String[] {"73"}),
        THE_SALES_CURVE_LIMITED(new String[] {"75"}),
        THQ(new String[] {"78"}),
        ACCOLADE(new String[] {"79"}),
        MISAWA_ENTERTAINMENT(new String[] {"80"}),
        LOZC_G(new String[] {"83"}),
        TOKUMA_SHOTEN(new String[] {"86"}),
        TSUKUDA_ORIGINAL(new String[] {"87"}),
        CHUNSOFT_CO(new String[] {"91"}),
        VIDEO_SYSTEM(new String[] {"92"}),
        VARIE(new String[] {"95"}),
        YONEZAWAS_PAL(new String[] {"96"}),
        KANEKO(new String[] {"97"}),
        PACK_IN_VIDEO(new String[] {"99"}),
        BOTTOM_UP(new String[] {"9H"}),
        MTO(new String[] {"BL"}),
        KODANSHA(new String[] {"DK"}),
        UNKNOWN(new String[] {""});


        private final Set<String> values;

        GbNewLicenseeCode(String[] value) {
            this.values = new HashSet<>();
            for (String v : value) {
                this.values.add(v);
            }
        }

        private boolean contains(String value) {
            return values.contains(value);
        }

        public static GbNewLicenseeCode from(String value) {
            for (GbNewLicenseeCode e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }
            return UNKNOWN;
        }
    }

    public enum GbCartridgeType {
        ROM_ONLY(0x00),
        MBC1(0x01),
        MBC1_RAM(0x02),
        MBC1_RAM_BATTERY(0x03),
        MBC2(0x05),
        MBC2_BATTERY(0x06),
        ROM_RAM(0x08),
        ROM_RAM_BATTERY(0x09),
        MMM01(0x0B),
        MMM01_RAM(0x0C),
        MMM01_RAM_BATTERY(0x0D),
        MBC3_TIMER_BATTERY(0x0F),
        MBC3_TIMER_RAM_BATTERY(0x10),
        MBC3(0x11),
        MBC3_RAM(0x12),
        MBC3_RAM_BATTERY(0x13),
        MBC5(0x19),
        MBC5_RAM(0x1A),
        MBC5_RAM_BATTERY(0x1B),
        MBC5_RUMBLE(0x1C),
        MBC5_RUMBLE_RAM(0x1D),
        MBC5_RUMBLE_RAM_BATTERY(0x1E),
        MBC6(0x20),
        MBC7_SENSOR_RUMBLE_RAM_BATTERY(0x22),
        POCKET_CAMERA(0xFC),
        BANDAI_TAMA5(0xFD),
        HUC3(0xFE),
        HUC1_RAM_BATTERY(0xFF),
        UNKNOWN(-1);

        private final int value;

        GbCartridgeType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static GbCartridgeType from(int value) {
            switch (value) {
                case 0x00: return ROM_ONLY;
                case 0x01: return MBC1;
                case 0x02: return MBC1_RAM;
                case 0x03: return MBC1_RAM_BATTERY;
                case 0x05: return MBC2;
                case 0x06: return MBC2_BATTERY;
                case 0x08: return ROM_RAM;
                case 0x09: return ROM_RAM_BATTERY;
                case 0x0B: return MMM01;
                case 0x0C: return MMM01_RAM;
                case 0x0D: return MMM01_RAM_BATTERY;
                case 0x0F: return MBC3_TIMER_BATTERY;
                case 0x10: return MBC3_TIMER_RAM_BATTERY;
                case 0x11: return MBC3;
                case 0x12: return MBC3_RAM;
                case 0x13: return MBC3_RAM_BATTERY;
                case 0x19: return MBC5;
                case 0x1A: return MBC5_RAM;
                case 0x1B: return MBC5_RAM_BATTERY;
                case 0x1C: return MBC5_RUMBLE;
                case 0x1D: return MBC5_RUMBLE_RAM;
                case 0x1E: return MBC5_RUMBLE_RAM_BATTERY;
                case 0x20: return MBC6;
                case 0x22: return MBC7_SENSOR_RUMBLE_RAM_BATTERY;
                case 0xFC: return POCKET_CAMERA;
                case 0xFD: return BANDAI_TAMA5;
                case 0xFE: return HUC3;
                case 0xFF: return HUC1_RAM_BATTERY;
                default: return UNKNOWN;
            }
        }
    }

    public enum GbDestinationCode {
        JAPAN(0),
        OVERSEAS(1),
        UNKNOWN(-1);

        private final int value;

        GbDestinationCode(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static GbDestinationCode from(int value) {
            switch (value) {
                case 0: return JAPAN;
                case 1: return OVERSEAS;
                default: return UNKNOWN;
            }
        }
    }

    public enum GbOldLicenseeCode {
	    NONE(new int[] {0x00}),
	    NINTENDO(new int[] {0x01, 0x31}),
	    CAPCOM(new int[] {0x08, 0x38}),
	    HOT_B(new int[] {0x09}),
	    Jaleco(new int[] {0x0A}),
	    COCONUTS_JAPAN(new int[] {0x0B}),
	    ELIETE_SYSTEMS(new int[] {0x0C, 0x6E}),
	    ELECTRONIC_ARTS(new int[] {0x13, 0x69}),
	    HUDSON_SOFT(new int[] {0x18}),
	    ITC_ENTERTAINMENT(new int[] {0x19}),
	    YANOMAN(new int[] {0x1A}),
	    JAPAN_CLARY(new int[] {0x1D}),
	    VIRGIN_GAMES_LTD(new int[] {0x1F, 0x4A, 0x61}),
	    PCM_COMPLETE(new int[] {0x24}),
	    SAN_X(new int[] {0x25}),
	    KEMCO(new int[] {0x28, 0x7F, 0x97, 0xC2}),
	    SETA_CORPORATION(new int[] {0x29}),
	    INFOGRAMS(new int[] {0x30, 0x70}),
	    BANDAI(new int[] {0x32, 0xA2, 0xB2}),
	    NEW_LICENSEE_CODE(new int[] {0x33}),
	    KONAMI(new int[] {0x34, 0xA4}),
	    HECTOR_SOFT(new int[] {0x35}),
	    BANPRESTO(new int[] {0x39, 0x9D, 0xD9}),
	    ENTERTAINMENT_INTERACTIVE(new int[] {0x3C}),
	    GREMLIN(new int[] {0x3E}),
	    UBISOFT(new int[] {0x41}),
	    ATLUS(new int[] {0x42, 0xEB}),
	    MALIBU_INTERACTIVE(new int[] {0x44, 0x4D}),
	    ANGEL(new int[] {0x46, 0xCF}),
	    SPECTRUM_HOLOBYTE(new int[] {0x47}),
	    IREM(new int[] {0x49}),
	    US_GOLD(new int[] {0x4F}),
	    ABSOLUTE(new int[] {0x50}),
	    ACCLAIM_ENTERTAINMENT(new int[] {0x51, 0xB0}),
	    ACTIVISION(new int[] {0x52}),
	    SAMMY_CORPORATION(new int[] {0x53, 0xBF}),
	    GAMETEK(new int[] {0x54}),
	    PARK_PLACE(new int[] {0x55}),
	    LJN(new int[] {0x56, 0xFF, 0xDB}),
	    Matchbox(new int[] {0x57}),
	    MILTON_BRADLEY_COMPANY(new int[] {0x59}),
	    MINDSCAPE(new int[] {0x5A}),
	    ROMSTAR(new int[] {0x5B}),
	    NAXAT_SOFT(new int[] {0x5C, 0xD6}),
	    TRADEWEST(new int[] {0x5D}),
	    TITUS_INTERACTIVE(new int[] {0x60}),
	    OCEAN_SOFTWARE(new int[] {0x67}),
	    ELECTRO_BRAIN(new int[] {0x6F}),
	    INTERPLAY_ENTERTAINMENT(new int[] {0x71}),
	    BRODERBUND(new int[] {0x72, 0xAA}),
	    SCULPTURED_SOFTWARE(new int[] {0x73}),
	    THE_SALES_CURVE(new int[] {0x75}),
	    THQ(new int[] {0x78}),
	    ACCOLADE(new int[] {0x79}),
	    TRIFFIX_ENTERTAINMENT(new int[] {0x7A}),
	    MICROPROSE(new int[] {0x7C}),
	    MISAWA_ENTERTAINMENT(new int[] {0x80}),
	    LOZC_G(new int[] {0x83}),
	    TOKUMA_SHOTEN(new int[] {0x86, 0xC4}),
	    BULLET_PROOF_SOFTWARE(new int[] {0x8B}),
	    VIC_TOKAI_CORP(new int[] {0x8C}),
	    APE_INC(new int[] {0x8E}),
	    IMAX(new int[] {0x8F}),
	    CHUNSOFT_CO(new int[] {0x91}),
	    VIDEO_SYSTEM(new int[] {0x92}),
	    TSUBARAYA_PRODUCTIONS(new int[] {0x93}),
	    VARIE(new int[] {0x95, 0xE3}),
	    YONEZAWAS_PAL(new int[] {0x96}),
	    ARC(new int[] {0x99}),
	    NIHON_BUSSAN(new int[] {0x9A}),
	    TECMO(new int[] {0x9B}),
	    IMAGINEER(new int[] {0x9C}),
	    NOVA(new int[] {0x9F}),
	    HORI_ELECTRIC(new int[] {0xA1}),
	    KAWADA(new int[] {0xA6}),
	    TAKARA(new int[] {0xA7}),
	    TECHNOS_JAPAN(new int[] {0xA9}),
	    TOEI_ANIMATION(new int[] {0xAC}),
	    TOHO(new int[] {0xAD}),
	    NAMCO(new int[] {0xAF}),
	    ASCII_CORPORATION_NEXSOFT(new int[] {0xB1}),
	    SQAURE_ENIX(new int[] {0xB4}),
	    HAL_LABRATORY(new int[] {0xB6}),
	    SNK(new int[] {0xB7}),
	    PONY_CANYON(new int[] {0xB9, 0xCE}),
	    CULTURE_BRAIN(new int[] {0xBA}),
	    SUNSOFT(new int[] {0xBB}),
	    SONY_IMAGESOFT(new int[] {0xBD}),
	    TAITO(new int[] {0xC0, 0xD0}),
	    SQUARE(new int[] {0xC3}),
	    DATA_EAST(new int[] {0xC5}),
	    TONKIN_HOUSE(new int[] {0xC6}),
	    KOEI(new int[] {0xC8}),
	    UFL(new int[] {0xC9}),
	    ULTRA_GAMES(new int[] {0xCA}),
	    VAP_INC(new int[] {0xCB}),
	    USE_CORPORATION(new int[] {0xCC}),
	    MELDAC(new int[] {0xCD}),
	    SOFEL(new int[] {0xD1}),
	    QUEST(new int[] {0xD2}),
	    SIGMA_ENTERPRISES(new int[] {0xD3}),
	    ASK_KODANSHA_CO(new int[] {0xD4}),
	    COPYA_SYSTEM(new int[] {0xD7}),
	    TOMY(new int[] {0xDA}),
	    NIPPON_COMPUTER_SYSTEMS(new int[] {0xDD}),
	    HUMANT_ENT(new int[] {0xDE}),
	    ALTRON(new int[] {0xDF}),
	    JALECO(new int[] {0xE0}),
	    TOWA_CHIKI(new int[] {0xE1}),
	    YUTAKA(new int[] {0xE2}),
	    EPOCH(new int[] {0xE5}),
	    ATHENA(new int[] {0xE7}),
	    ASMIK_ACE_ENTERTAINMENT(new int[] {0xE8}),
	    NATSUME(new int[] {0xE9}),
	    KING_RECORDS(new int[] {0xEA}),
	    EPIC_SONY_RECORDS(new int[] {0xEC}),
	    IGS(new int[] {0xEE}),
	    A_WAVE(new int[] {0xF0}),
	    EXTREME_ENTERTAINMENT(new int[] {0xF3}),
        UNKNOWN(new int[] {-1});

        private final Set<Integer> values;

        GbOldLicenseeCode(int[] value) {
            this.values = new HashSet<>();
            for (int v : value) {
                this.values.add(v);
            }
        }

        private boolean contains(int value) {
            return values.contains(value);
        }

        public static GbOldLicenseeCode from(int value) {
            for (GbOldLicenseeCode e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }
            return UNKNOWN;
        }
        
    }

}


