package com.rom.headerreader.model;

import java.util.HashSet;
import java.util.Set;

public class NesEnums {
    public enum NesHeader {
        INES(0),
        NES2(1),
        UNKNOWN(-1);

        private final int value;
        
        NesHeader(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static NesHeader from(int value) {
            switch (value) {
                case 0: return INES;
                case 1: return NES2;
                default: return UNKNOWN;
            }
        }
    }

    public enum NesConsoleType {
        NES(0),
        VS_SYSTEM(1),
        PLAYCHOICE(2),
        EXTENDED(3),
        UNKNOWN(-1);

        private final int value;

        NesConsoleType(int value) {
            this.value = value;
        }

        public int value(int value) {
            return this.value;
        }

        public static NesConsoleType from(int value) {
            switch (value) {
                case 0: return NES;
                case 1: return VS_SYSTEM;
                case 2: return PLAYCHOICE;
                case 3: return EXTENDED;
                default: return UNKNOWN;
            }
        }
    }

    public enum NesTvSystem {
        NTSC_NES(0),
        PAL_NES(1),
        MULTI(2),
        DENDY(3),
        UNKNOWN(-1);

        private final int value;

        NesTvSystem(int value) {
            this.value = value;
        }

        public int value(int value) {
            return this.value;
        }

        public static NesTvSystem from(int value) {
            switch (value) {
                case 0: return NTSC_NES;
                case 1: return PAL_NES;
                case 2: return MULTI;
                case 3: return DENDY;
                default: return UNKNOWN;
            }
        }

 
    }

    public enum NesVsPPUType {
        RP2C03_RC2C03_VARIANT(new int[] {0}),
        RESERVED(new int[] {1, 6, 7, 12, 13, 14, 15}),
        RP2C04_0001(new int[] {2}),
        RP2C04_0002(new int[] {3}),
        RP2C04_0003(new int[] {4}),
        RP2C04_0004(new int[] {5}),
        RC2C05_01_SIGNATURE_UNKNOWN(new int[] {8}),
        RC2C05_02(new int[] {9}),
        RC2C05_03(new int[] {10}),
        RC2C05_04(new int[] {11}),
        UNKNOWN(new int [] {-1});

        private final Set<Integer> values;

        NesVsPPUType(int[] values) {
            this.values = new HashSet<>();
            for (int v : values) {
                this.values.add(v);
            }
        }

        private boolean contains(int value) {
            return values.contains(value);
        }

        public static NesVsPPUType from(int value) {
            for (NesVsPPUType e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }
            return UNKNOWN;
        }
    }

    public enum NesVsHardwareType {
        UNISYSTEM_NORMAL(0),
        UNISYSTEM_RBI_BASEBALL_PROTECTION(1),
        UNISYSTEM_TKO_BOXING_PROTECTION(2),
        UNISYSTEM_SUPER_XEVIOUS_PROTECTION(3),
        UNISYSTEM_VS_ICE_CLIMBER_JAPAN_PROTECTION(4),
        DUALSYSTEM_NORMAL(5),
        DUALSYSTEM_RAID_ON_BUNGELING_BAY_PROTECTION(6),
        UNKNOWN(-1);

        private final int value;

        NesVsHardwareType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static NesVsHardwareType from(int value) {
            switch (value) {
                case 0: return UNISYSTEM_NORMAL;
                case 1: return UNISYSTEM_RBI_BASEBALL_PROTECTION;
                case 2: return UNISYSTEM_TKO_BOXING_PROTECTION;
                case 3: return UNISYSTEM_SUPER_XEVIOUS_PROTECTION;
                case 4: return UNISYSTEM_VS_ICE_CLIMBER_JAPAN_PROTECTION;
                case 5: return DUALSYSTEM_NORMAL;
                case 6: return DUALSYSTEM_RAID_ON_BUNGELING_BAY_PROTECTION;
                default: return UNKNOWN;
            }
        }


    }

    public enum NesExtendedConsoleType {
        REGULAR(new int[] {0}),
        VS_SYSTEM(new int[] {1}),
        PLAYCHOICE10(new int[] {2}),
        DECIMAL_MODE_FAMICLONE(new int[] {3}),
        NES_EPSM_PLUG_THROUGH(new int[] {4}),
        VT01(new int[] {5}),
        VT02(new int[] {6}),
        VT03(new int[] {7}),
        VT09(new int[] {8}),
        VT32(new int[] {9}),
        VT369(new int[] {10}),
        UMC_UM6578(new int[] {11}),
        FAMICOM_NETWORK_SYSTEM(new int[] {12}),
        RESERVED(new int[] {13, 14, 15}),
        UNKNOWN(new int[] {-1});

        private final Set<Integer> values;

        NesExtendedConsoleType(int[] values) {
            this.values = new HashSet<>();
            for (int v : values) {
                this.values.add(v);
            }
        }

        private boolean contains(int value) {
            return values.contains(value);
        }

        public static NesExtendedConsoleType from(int value) {
            for (NesExtendedConsoleType e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }
            return UNKNOWN;
        }
    }

    public enum NesExpansionDeviceType {
        UNSPECIFIED(0),
        STANDARD_CONTROLLERS(1),
        NES_FOUR_SCORE_SATELLITE(2),
        FAMICOM_FOUR_ADAPTER(3),
        VS_1P_4016(4),
        VS_1P_4017(5),
        RESERVED(6),
        VS_ZAPPER(7),
        ZAPPER(8),
        DUAL_ZAPPER(9),
        BANDAI_HYPER_SHOT_LIGHTGUN(10),
        POWER_PAD_SIDE_A(11),
        POWER_PAD_SIDE_B(12),
        FAMILY_TRAINER_SIDE_A(13),
        FAMILY_TRAINER_SIDE_B(14),
        ARKANOID_VAUS_NES(15),
        ARKANOID_VAUS_FAMICOM(16),
        VAUS_CONTROLLERS_DATA_RECORDER(17),
        KONOMI_HYPER_SHOT_CONTROLLER(18),
        COCONUTS_PACHINKO_CONTROLLER(19),
        BOXING_PUNCHING_BAG(20),
        JISSEN_MAHJONG_CONTROLLER(21),
        YONEZAWA_PARTY_TAP(22),
        OEKA_KIDS_TABLET(23),
        SUNSOFT_BARCODE_BATTLER(24),
        MIRACLE_PIANO_KEYBOARD(25),
        POKKUN_MOGURAA_TAP_TAP_MAT(26),
        TOP_RIDER(27),
        DOUBLE_FISTED(28),
        FAMICOM_3D_SYSTEM(29),
        DOREMIKKO_KEYBOARD(30),
        ROB_GYROMITE(31),
        FAMICOM_DATA_RECORDER(32),
        ASCII_TURBO_FILE(33),
        IGS_STORAGE_BATTLE_BOX(34),
        FAMILY_BASIC_KEYBOARD_DATA_RECORDER(35),
        DONGDA_PEC_KEYBOARD(36),
        BIT_79_KEYBOARD(37),
        SUBOR_KEYBOARD(38),
        SUBOR_KEYBOARD_MACRO_MOUSE(39),
        SUBOR_KEYBOARD_SUBOR_MOUSE(40),
        SNES_MOUSE(41),
        MULTICART(42),
        DUAL_SNES_CONTROLLERS(43),
        RACERMATE_BICYCLE(44),
        U_FORCE(45),
        ROB_STACK_UP(46),
        CITY_PATROLMAN_LIGHTGUN(47),
        SHARP_C1(48),
        STANDARD_CONTROLLERS_SWAPPED(49),
        EXCALIBUR_SUDOKU_PAD(50),
        ABL_PINBALL(51),
        GOLDEN_NUGGET_CASINO(52),
        KEDA_KEYBOARD(53),
        SUDOR_KEYBOARD_SUBOR_MOUSE_4017(54),
        PORT_TEST_CONTROLLER(55),
        BANDI_MULTI_GAME_PLAYER_GAMEPAD(56),
        VENOM_TV_DANCE_MAT(57),
        LG_TV_REMOTE(58),
        FAMICOM_NETWORK_CONTROLLER(59),
        KING_FISHING_CONTROLLER(60),
        CROAKY_KARAOKE_CONTROLLER(61),
        KINGWON_KEYBOARD(62),
        ZECHENG_KEYBOARD(63),
        SUBOR_KEYBOARD_PS2(64),
        PS2_KEYBOARD_UM6578(65),
        PS2_MOUSE_UM6578(66),
        YUXING_MOUSE(67),
        SUBOR_KEYBOARD_YUXING_MOUSE(68),
        GIGGGLE_TV_PUMP(69),
        BBK_KEYBOARD(70),
        MAGICAL_COOKING(71),
        SNES_MOUSE_4017(72),
        ZAPPER_4016(73),
        ARKANOID_VAUS_PROTOTYPE(74),
        TV_MAHJONG_GAME(75),
        MAHJONG_GEKITOU_DENSETSU(76),
        SUBOR_KEYBOARD_PLUS_X_INVERTED_PS2(77),
        IBM_PC_XT_KEYBOARD(78),
        SUBOR_KEYBOARD_MEGA_BOOK_MOUSE(79),
        UNKNOWN(-1);

        private final int value;
        
        NesExpansionDeviceType(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static NesExpansionDeviceType from(int value) {
            switch (value) {
                case 0: return UNSPECIFIED;
                case 1: return STANDARD_CONTROLLERS;
                case 2: return NES_FOUR_SCORE_SATELLITE;
                case 3: return FAMICOM_FOUR_ADAPTER;
                case 4: return VS_1P_4016;
                case 5: return VS_1P_4017;
                case 6: return RESERVED;
                case 7: return VS_ZAPPER;
                case 8: return ZAPPER;
                case 9: return DUAL_ZAPPER;
                case 10: return BANDAI_HYPER_SHOT_LIGHTGUN;
                case 11: return POWER_PAD_SIDE_A;
                case 12: return POWER_PAD_SIDE_B;
                case 13: return FAMILY_TRAINER_SIDE_A;
                case 14: return FAMILY_TRAINER_SIDE_B;
                case 15: return ARKANOID_VAUS_NES;
                case 16: return ARKANOID_VAUS_FAMICOM;
                case 17: return VAUS_CONTROLLERS_DATA_RECORDER;
                case 18: return KONOMI_HYPER_SHOT_CONTROLLER;
                case 19: return COCONUTS_PACHINKO_CONTROLLER;
                case 20: return BOXING_PUNCHING_BAG;
                case 21: return JISSEN_MAHJONG_CONTROLLER;
                case 22: return YONEZAWA_PARTY_TAP;
                case 23: return OEKA_KIDS_TABLET;
                case 24: return SUNSOFT_BARCODE_BATTLER;
                case 25: return MIRACLE_PIANO_KEYBOARD;
                case 26: return POKKUN_MOGURAA_TAP_TAP_MAT;
                case 27: return TOP_RIDER;
                case 28: return DOUBLE_FISTED;
                case 29: return FAMICOM_3D_SYSTEM;
                case 30: return DOREMIKKO_KEYBOARD;
                case 31: return ROB_GYROMITE;
                case 32: return FAMICOM_DATA_RECORDER;
                case 33: return ASCII_TURBO_FILE;
                case 34: return IGS_STORAGE_BATTLE_BOX;
                case 35: return FAMILY_BASIC_KEYBOARD_DATA_RECORDER;
                case 36: return DONGDA_PEC_KEYBOARD;
                case 37: return BIT_79_KEYBOARD;
                case 38: return SUBOR_KEYBOARD;
                case 39: return SUBOR_KEYBOARD_MACRO_MOUSE;
                case 40: return SUBOR_KEYBOARD_SUBOR_MOUSE;
                case 41: return SNES_MOUSE;
                case 42: return MULTICART;
                case 43: return DUAL_SNES_CONTROLLERS;
                case 44: return RACERMATE_BICYCLE;
                case 45: return U_FORCE;
                case 46: return ROB_STACK_UP;
                case 47: return CITY_PATROLMAN_LIGHTGUN;
                case 48: return SHARP_C1;
                case 49: return STANDARD_CONTROLLERS_SWAPPED;
                case 50: return EXCALIBUR_SUDOKU_PAD;
                case 51: return ABL_PINBALL;
                case 52: return GOLDEN_NUGGET_CASINO;
                case 53: return KEDA_KEYBOARD;
                case 54: return SUDOR_KEYBOARD_SUBOR_MOUSE_4017;
                case 55: return PORT_TEST_CONTROLLER;
                case 56: return BANDI_MULTI_GAME_PLAYER_GAMEPAD;
                case 57: return VENOM_TV_DANCE_MAT;
                case 58: return LG_TV_REMOTE;
                case 59: return FAMICOM_NETWORK_CONTROLLER;
                case 60: return KING_FISHING_CONTROLLER;
                case 61: return CROAKY_KARAOKE_CONTROLLER;
                case 62: return KINGWON_KEYBOARD;
                case 63: return ZECHENG_KEYBOARD;
                case 64: return SUBOR_KEYBOARD_PS2;
                case 65: return PS2_KEYBOARD_UM6578;
                case 66: return PS2_MOUSE_UM6578;
                case 67: return YUXING_MOUSE;
                case 68: return SUBOR_KEYBOARD_YUXING_MOUSE;
                case 69: return GIGGGLE_TV_PUMP;
                case 70: return BBK_KEYBOARD;
                case 71: return MAGICAL_COOKING;
                case 72: return SNES_MOUSE_4017;
                case 73: return ZAPPER_4016;
                case 74: return ARKANOID_VAUS_PROTOTYPE;
                case 75: return TV_MAHJONG_GAME;
                case 76: return MAHJONG_GEKITOU_DENSETSU;
                case 77: return SUBOR_KEYBOARD_PLUS_X_INVERTED_PS2;
                case 78: return IBM_PC_XT_KEYBOARD;
                case 79: return SUBOR_KEYBOARD_MEGA_BOOK_MOUSE;

                default: return UNKNOWN;
            }
        }
    }

}
