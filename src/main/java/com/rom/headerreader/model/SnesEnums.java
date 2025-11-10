package com.rom.headerreader.model;

import java.util.HashSet;
import java.util.Set;

public class SnesEnums {
    
    public enum SnesRomHeaderOffset {
        LOROM(0x7FC0),
        HIROM(0xFFC0),
        EXHIROM(0x40FFC0),
        UNKNOWN(-1);

        private final int value;

        public int value() {
            return this.value;
        }

        SnesRomHeaderOffset(int value) {
            this.value = value;
        }

        /**
         * Indirect value assigning as $15 should be passed
         * @param value
         * @return
         */
        public static SnesRomHeaderOffset from(byte value) {
            
            /**
             * 001A0BCD = $15
             * 00110001
             * 76543210 <- bit positions
             * 
             * 
             * D = 1 = HIROM
             * D = 0 = LOROM
             * B = 1 = EXHIROM
             * B + D = ROM type
             */

            int unsignedValue = value & 0xFF;

            if (((unsignedValue >> 3) & 0x1) != 0) {
                return UNKNOWN;
            }

            if (((unsignedValue >> 5) & 0x7) != 1) {
                return UNKNOWN;
            }

            
            int D = unsignedValue & 0x1;
            int B = (unsignedValue >> 2) & 0x1;
            int index = (B << 1) | D;

            switch (index) {
                case 0: return LOROM;
                case 1: return HIROM;
                // there my be a exlorom but i cant find any info on how to identify it
                case 3: return EXHIROM;
                default: return UNKNOWN;
            }
        }

        public static SnesRomHeaderOffset from(int value) {
            switch (value) {
                case 0x7FC0: return LOROM;
                case 0xFFC0: return HIROM;
                case 0x40FFC0: return EXHIROM;
                default: return UNKNOWN;
            }
        }

    }

    public enum SnesRomSpeed {
        SLOWROM(0),
        FASTROM(1),
        UNKNOWN(-1);

        private final int value;

        public int value() {
            return this.value;
        }

        SnesRomSpeed(int value) {
            this.value = value;
        }
        
        public static SnesRomSpeed from(int value) {
            switch (value) {
                case 0: return SLOWROM;
                case 1: return FASTROM;
                default: return UNKNOWN;
            }
        }
    }

    public enum SnesMemoryConfig {
        
        ROM_ONLY(0),
        ROM_RAM(1),
        ROM_RAM_BATTERY(2),
        ROM_COPROCESSOR(3),
        ROM_COPROCESSOR_RAM(4),
        ROM_COPROCESSOR_RAM_BATTERY(5),
        ROM_COPROCESSOR_BATTERY(6),
        UNKNOWN(-1);


        private final int value;

        public int value() {
            return this.value;
        }

        SnesMemoryConfig(int value) {
            this.value = value;
        }

        public static SnesMemoryConfig from(int value) {
            switch (value) {
                case 0: return ROM_ONLY;
                case 1: return ROM_RAM;
                case 2: return ROM_RAM_BATTERY;
                case 3: return ROM_COPROCESSOR;
                case 4: return ROM_COPROCESSOR_RAM;
                case 5: return ROM_COPROCESSOR_RAM_BATTERY;
                case 6: return ROM_COPROCESSOR_BATTERY;
                default: return UNKNOWN;
            }
        }

        public static SnesMemoryConfig from(byte value) {
            
            if (value == 0) {
                return ROM_ONLY;
            } else if (value == 1) {
                return ROM_RAM;
            } else if (value == 2) {
                return ROM_RAM_BATTERY;
            }
            
            int lower = value & 0xf;

            switch (lower) {
                case 3: return ROM_COPROCESSOR;
                case 4: return ROM_COPROCESSOR_RAM;
                case 5: return ROM_COPROCESSOR_RAM_BATTERY;
                case 6: return ROM_COPROCESSOR_BATTERY;
                default: return UNKNOWN;
            }
        }

    }


    public enum SnesCoprocessorType {
        DSP_COPROCESSOR(0),
        SUPERFX(1),
        OBC1(2),
        SA1(3),
        SDD1(4),
        SRTC(5),
        OTHER(14),
        CUSTOM(15),
        UNKNOWN(-1);

        private final int value;

        public int value() {
            return this.value;
        }

        SnesCoprocessorType(int value) {
            this.value = value;
        }

        public static SnesCoprocessorType from(int value) {
            switch (value) {
                case 0: return DSP_COPROCESSOR;
                case 1: return SUPERFX;
                case 2: return OBC1;
                case 3: return SA1;
                case 4: return SDD1;
                case 5: return SRTC;
                case 14: return OTHER;
                case 15: return CUSTOM;
                default: return UNKNOWN;
            }
        }

        public static SnesCoprocessorType from(byte value) {
            int upper = (value & 0xf0) >> 4;
            return from(upper);
        }
    }

    public enum SnesCustomCoprocessorType {
        SPC7110(0),
        ST010_ST011(1),
        ST018(2),
        CX4(3),
        UNKNOWN(-1);

        private final int value;

        public int value() {
            return this.value;
        }

        SnesCustomCoprocessorType(int value) {
            this.value = value;
        }

        public static SnesCustomCoprocessorType from(int value) {
            switch (value) {
                case 0: return SPC7110;
                case 1: return ST010_ST011;
                case 2: return CX4;
                default: return UNKNOWN;
            }
        }

    }

    public enum SnesRegion {
	    JAPAN(new int[] {0,4}),
        NORTH_AMERICA(new int[] {1}),
        EUROPE(new int[] {2}),
        SWEDEN(new int[] {3}),
        DENMARK(new int[] {5}),
	    FRANCE(new int[] {6}),
	    NETHERLANDS(new int[] {7}),
	    SPAIN(new int[] {8}),
	    GERMANY(new int[] {9}),
	    ITALY(new int[] {10}),
        CHINA(new int[] {11}),
	    INDONESIA(new int[] {12}),
	    SOUTH_KOREA(new int[] {13}),
        INTERNATIONAL(new int[] {14}),
        CANADA(new int[] {15}),
	    BRAZIL(new int[] {16}),
        AUSTRALIA(new int[] {17}),
        UNKNOWN(new int[] {-1});

        private final Set<Integer> values;

        SnesRegion(int[] values) {
            this.values = new HashSet<>();
            for (int v : values) {
                this.values.add(v);
            }
        }

        private boolean contains(int value) {
            return values.contains(value);
        }

        public static SnesRegion from(int value) {
            for (SnesRegion e : values()) {
                if (e.contains(value)) {
                    return e;
                }
            }
            return UNKNOWN;
        }

    }

    public enum SnesCpuVector {
        NATIVE_COP,
        NATIVE_BAK,
        NATIVE_ABORT,
        NATIVE_NMI,
        NATIVE_IRQ,
        EMU_COP,
        EMU_ABORT,
        EMU_NMI,
        EMU_RESET,
        EMU_IRQ_BRK
    }
}
