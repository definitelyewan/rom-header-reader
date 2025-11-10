package com.rom.headerreader.model;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

public class NdsEnums {

    public enum NdsUniqueCode {
        COMMON_GAMES(new char[] {'A', 'B', 'C'}),
        DSI_EXCLUSIVE(new char[] {'D'}),
        DSI_WARE(new char[] {'H', 'K'}),
        DSI_ENHANCED(new char[] {'I', 'V'}),
        NINTENDO_CHANNEL(new char[] {'N'}),
        MANY_GAMES(new char[] {'T', 'Y'}),
        EXTRA_HARDWARE(new char[] {'U'}),
        UNKNOWN(new char[] {(char) 0x00});

        private final Set<Character> values;

        NdsUniqueCode(char[] values) {
            this.values = new HashSet<>();
            for (char v : values) {
                this.values.add(v);
            }
        }
        
        private boolean contains(char value) {
            return values.contains(value);
        }

        public static NdsUniqueCode from(char value) {
            for (NdsUniqueCode e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }

            return UNKNOWN;
        }
    }

    public enum NdsDestination {
        ASIAN(new char[] {'A'}),
        ENGLISH_USA(new char[] {'E'}),
        ITALIAN(new char[] {'I'}),
        SWEDISH(new char[] {'M'}),
        DANISH(new char[] {'Q'}),
        AUSTRALIAN(new char[] {'U'}),
        NA(new char[] {'B', 'G'}),
        FRENCH(new char[] {'F'}),
        JAPANESE(new char[] {'J'}),
        NOR(new char[] {'N'}),
        RUSSIAN(new char[] {'R'}),
        EUR_AUS(new char[] {'V'}),
        CHINESE(new char[] {'C'}),
        KOREAN(new char[] {'K'}),
        INT(new char[] {'O'}),
        SPANISH(new char[] {'S'}),
        EUROPE(new char[] {'W', 'X', 'Y', 'Z', 'P'}),
        GERMAN(new char[] {'D'}),
        DUTCH(new char[] {'H'}),
        USA(new char[] {'L'}),
        USA_AUS(new char[] {'T'}),
        UNKNOWN(new char[] {(char) 0x00});

        private final Set<Character> values;

        NdsDestination(char[] values) {
            this.values = new HashSet<>();
            for (char v : values) {
                this.values.add(v);
            }
        }
        
        private boolean contains(char value) {
            return values.contains(value);
        }

        public static NdsDestination from(char value) {
            for (NdsDestination e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }

            return UNKNOWN;
        }
    }

    public enum NdsUnitCode {
        NDS(0x00),
        NDS_DSI(0x02),
        DSI(0x03),
        UNKNOWN(-1); 

        private final int value;

        NdsUnitCode(int value){
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static NdsUnitCode from(int value) {
            switch (value) {
                case 0: return NDS;
                case 2: return NDS_DSI;
                case 3: return DSI;
                default: return UNKNOWN;
            }
        }

    }

    public enum NdsRegion {
        NORMAL(0x00),
        CHINA(0x80),
        KOREA(0x40),
        UNKNOWN(-1);

        public final int value;

        NdsRegion(int value) {
            this.value = value;
        }

        public int value() {
            return this.value;
        }

        public static NdsRegion from(int value) {
            switch (value) {
                case 0x00: return NORMAL;
                case 0x80: return CHINA;
                case 0x40: return KOREA;
                default: return UNKNOWN;
            }
        }

    }
    
    public enum NdsArm{
        ARM9_ROM_OFFSET,
        ARM9_ENTRY_ADDRESS,
        ARM9_RAM_ADDRESS,
        ARM9_SIZE,
        ARM7_ROM_OFFSET,
        ARM7_ENTRY_ADDRESS,
        ARM7_RAM_ADDRESS,
        ARM7_SIZE,
        ARM9_AUTO_LOAD_LIST,
        ARM7_AUTO_LOAD_LIST

    }

    public enum NdsFile{
        FILE_NAME_TABLE_OFFSET,
        FILE_NAME_TABLE_SZIE,
        FILE_ALLOCATION_TABLE_OFFSET,
        FILE_ALLOCATION_TABLE_SIZE,
        FILE_ARM9_OVERLAY_OFFSET,
        FILE_ARM9_OVERLAY_SIZE,
        FILE_ARM7_OVERLAY_OFFSET,
        FILE_ARM7_OVERLAY_SIZE
    }

    public enum NdsDebug{
        ROM_OFFSET,
        SIZE,
        RAM_ADDRESS
    }

    public enum NdsSecureArea {
        CHECKSUM,
        DELAY,
        DISABLE
    }

}
