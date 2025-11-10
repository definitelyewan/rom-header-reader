package com.rom.headerreader.model;

public class GbaEnums {
    
    public enum GbaDestination {
        JAPAN('J'),
        EUROPE_ELSEWHERE('P'),
        FRENCH('F'),
        SPANISH('S'),
        USA_ENGLISH('E'),
        GERMAN('D'),
        ITALIAN('I'),
        UNKNOWN((char) 0x00);

        private final char value;

        GbaDestination(char value) {
            this.value = value;
        }

        public char value() {
            return this.value;
        }

        public static GbaDestination from(char value) {
            switch (value) {
                case 'J': return JAPAN;
                case 'P': return EUROPE_ELSEWHERE;
                case 'F': return FRENCH;
                case 'S': return SPANISH;
                case 'E': return USA_ENGLISH;
                case 'D': return GERMAN;
                case 'I': return ITALIAN; 
                default: return UNKNOWN;
            }
        } 
    }

    public enum GbaUniqueCode {
        OLDER_TITLE('A'),
        NEWER_TITLE('B'),
        NORMAL_GAME('C'),
        CLASSIC_NES_SERIES('F'),
        ACCELERATION_SENSOR('K'),
        E_READER('P'),
        RUMBLE_Z_AXIS_GYRO('R'),
        RTC_SOLAR_SENSOR('U'),
        RUMBLE('V'),
        UNKNOWN((char) 0x00);
    
        private final char value;

        GbaUniqueCode(char value) {
            this.value = value;
        }

        public char value() {
            return this.value;
        }
    
        public static GbaUniqueCode from(char value) {
            switch (value) {
                case 'A': return OLDER_TITLE;
                case 'B': return NEWER_TITLE;
                case 'C': return NORMAL_GAME;
                case 'F': return CLASSIC_NES_SERIES;
                case 'K': return ACCELERATION_SENSOR;
                case 'P': return E_READER;
                case 'R': return RUMBLE_Z_AXIS_GYRO;
                case 'U': return RTC_SOLAR_SENSOR;
                case 'V': return RUMBLE;
                default: return UNKNOWN;
            }
        } 

    }

}
