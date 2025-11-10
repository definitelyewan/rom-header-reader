package com.rom.headerreader.controller;

import java.io.IOException;
import java.util.Arrays;

import com.rom.headerreader.interfaces.RomParser;
import com.rom.headerreader.model.NesEnums;
import com.rom.headerreader.model.NesData;
import com.rom.headerreader.utilities.FileManager;
import com.rom.headerreader.errors.ParseHeaderException;

public class NesParser extends NesEnums implements RomParser, AutoCloseable {

    /**
     * Based on:
     * https://www.nesdev.org/wiki/INES
     * https://www.nesdev.org/wiki/NES_2.0 
     */
    
    private final byte[] inesMagic = {(byte) 0x4e, (byte) 0x45, (byte) 0x53, (byte) 0x1a};
    private final int headerSize = 16;
    private final int magicSize = inesMagic.length;

    private String filePath;
    private byte[] data;


    

    public NesParser(String filePath) throws IOException {

        FileManager fm = new FileManager(filePath);

        this.filePath = filePath;
        this.data = Arrays.copyOf(fm.readFile(headerSize), headerSize);

    }



    public NesData parse() throws ParseHeaderException {
        
        if (!this.validMagic()) {
            throw new ParseHeaderException("Missing correct magic in : " + filePath);
        }

        // attempt nes2 first as its a superset of ines
        try {
            return this.parseNES2();
        } catch (Exception e1) {
            try {
                return this.parseINES();
            } catch (Exception e2) {
                throw new ParseHeaderException("Cannot parse nes header : " + filePath);
            }
        }
    }

    public NesData parseNES2() throws ParseHeaderException {
        
        byte[] magic = Arrays.copyOfRange(data, 0, magicSize);
        
        if (!this.isNES2(magic, data[7])) {
            throw new ParseHeaderException("Invalid magic");
        }

        int prgromSize = this.parsePRGROMSize(NesHeader.NES2);
        int chrromSize = this.parseCHRROMSize(NesHeader.NES2);
        boolean nametableAlignment = this.parseNameTableAlignmentFlag();
        boolean persistentMemory = this.parsePersistentMemoryFlag();
        boolean trainer = this.parseTrainerFlag();
        boolean altNametables = this.parseAlternativeNametablesFlag();
        int mapperNumber = this.parseMapperNumber(NesHeader.NES2);
        int subMapperNumber = this.parseSubMapperNumber();
        NesConsoleType console = this.parseConsoleType(NesHeader.NES2);
        int prgramSize = this.parsePRGRAMSize(NesHeader.NES2);
        NesTvSystem tvSystem = this.parseTvSystem(NesHeader.NES2);
        int prgnvramSize = this.parsePRGNVRAMSize(NesHeader.NES2);
        int chrramSize = this.parseCHRRAMSize(NesHeader.NES2);
        int chrnvramSize = this.parseCHRNVRAMSize(NesHeader.NES2);
        NesVsPPUType vsPPU = NesVsPPUType.UNKNOWN;
        NesVsHardwareType vsHardware = NesVsHardwareType.UNKNOWN;
        NesExtendedConsoleType extendedConsole = NesExtendedConsoleType.UNKNOWN;

        if (console == NesConsoleType.VS_SYSTEM) {
            vsPPU = this.parsePPUType();
            vsHardware = this.parseVsHardwareType();

        } else if (console == NesConsoleType.EXTENDED) {
            extendedConsole = this.parseExtendedConsoleType();
        }

        byte miscRom = data[14];
        NesExpansionDeviceType expansionDevice = this.parseExpansionDevice();


        return new NesData(prgromSize, chrromSize, nametableAlignment, persistentMemory, 
                            trainer, altNametables, mapperNumber, console, tvSystem, prgramSize, 
                            prgnvramSize, chrramSize, chrnvramSize, vsPPU, vsHardware, extendedConsole, 
                            miscRom, expansionDevice, subMapperNumber);

    }

    /**
     * parses a nes header in ines format
     * @return NesData
     * @throws ParseHeaderException
     */
    public NesData parseINES() throws ParseHeaderException {

        byte[] magic = Arrays.copyOfRange(data, 0, magicSize);
        
        if (!this.isINES(magic)) {
            throw new ParseHeaderException("Invalid magic");
        }

        int prgromSize = this.parsePRGROMSize(NesHeader.INES);
        int chrromSize = this.parseCHRROMSize(NesHeader.INES);
        boolean nametableAlignment = this.parseNameTableAlignmentFlag();
        boolean persistentMemory = this.parsePersistentMemoryFlag();
        boolean trainer = this.parseTrainerFlag();
        boolean altNametables = this.parseAlternativeNametablesFlag();
        int mapperNumber = this.parseMapperNumber(NesHeader.INES);
        NesConsoleType console = this.parseConsoleType(NesHeader.INES);
        int prgramSize = this.parsePRGRAMSize(NesHeader.INES);
        NesTvSystem tvSystem = this.parseTvSystem(NesHeader.INES);

        NesData ns = new NesData(prgromSize, chrromSize, nametableAlignment, persistentMemory, 
                                trainer, altNametables, mapperNumber, console, tvSystem, prgramSize);

        return ns;
    }

    /**
     * parses the sub mapper number
     * @return int
     */
    public int parseSubMapperNumber() {
        return this.upperNybble(data[8]);
    }

    /**
     * parses the expansion device type of a nes2 file
     * @return NesExpansionDeviceType
     */
    public NesExpansionDeviceType parseExpansionDevice() {
        return NesExpansionDeviceType.from(data[15] & 0xff);
    }

    /**
     * parse an extended console type from a nes file
     * @return NesExtendedConsoleType
     */
    public NesExtendedConsoleType parseExtendedConsoleType() {
        
        NesConsoleType type = this.parseConsoleType(NesHeader.NES2);

        if (type != NesConsoleType.VS_SYSTEM) {
            return NesExtendedConsoleType.UNKNOWN;
        }

        return NesExtendedConsoleType.from(this.lowerNybble(data[13]));
    }

    /**
     * parses a new vs system hardware type
     * @return NesVsHardwareType
     */
    public NesVsHardwareType parseVsHardwareType() {
        
        NesConsoleType type = this.parseConsoleType(NesHeader.NES2);

        if (type != NesConsoleType.VS_SYSTEM) {
            return NesVsHardwareType.UNKNOWN;
        }

        return NesVsHardwareType.from(this.upperNybble(data[13]));
    }

    /**
     * parses a nes ppu type 
     * @return NesVsPPUType
     */
    public NesVsPPUType parsePPUType() {

        NesConsoleType type = this.parseConsoleType(NesHeader.NES2);

        if (type != NesConsoleType.VS_SYSTEM) {
            return NesVsPPUType.UNKNOWN;
        }

        return NesVsPPUType.from(this.lowerNybble(data[13]));
    }


    /**
     * parse CHR-NVRAM size in bytes and return -1 on failure
     * @param magic
     * @return int
     */
    public int parseCHRNVRAMSize(NesHeader magic) {
        int CHRNVRAMSize = -1;

        if (magic != NesHeader.NES2) {
            return CHRNVRAMSize;
        }
        int CHRNVRAMShift = this.upperNybble(data[11]);
        CHRNVRAMSize = (CHRNVRAMShift == 0) ? 0 : 64 << CHRNVRAMShift;
        return CHRNVRAMSize;

    }

    /**
     * parse CHR-RAM size in bytes and return -1 on failure
     * @param magic
     * @return int
     */
    public int parseCHRRAMSize(NesHeader magic) {
        int CHRRAMSize = -1;

        if (magic != NesHeader.NES2) {
            return CHRRAMSize;
        }
        int CHRRAMShift = lowerNybble(data[11]);
        CHRRAMSize = (CHRRAMShift == 0) ? 0 : 64 << CHRRAMShift;
        return CHRRAMSize;

    }

    /**
     * parses PRG-NVRAM size in bytes on failure -1 is returned
     * @param magic
     * @return int
     */
    public int parsePRGNVRAMSize(NesHeader magic) {
        int PRGNVRAMSize = -1;
        
        if (magic != NesHeader.NES2) {
            return PRGNVRAMSize;
        }
        int PRGNVRAMShift = this.upperNybble(data[10]);
        PRGNVRAMSize = (PRGNVRAMShift == 0) ? 0 : 64 << PRGNVRAMShift;
        return PRGNVRAMSize;
    }

    /**
     * parse the tv system type based on format magig
     * @param magic
     * @return
     */
    public NesTvSystem parseTvSystem(NesHeader magic) {
        
        NesTvSystem tv = NesTvSystem.UNKNOWN;

        switch (magic) {
            case INES:
                tv = (((data[9] & 0x01) == 0) ? NesTvSystem.NTSC_NES : NesTvSystem.PAL_NES);
                break;
            case NES2:

                tv = NesTvSystem.from(data[7] & 0x03);

                break;
            default:
                break;
        }

        return tv;
    }

    /**
     * parses PRG-RAM size based on magic format in bytes or -1 on failure
     * @param magic
     * @return int
     */
    public int parsePRGRAMSize(NesHeader magic) {
        
        int PRGRAMSize = -1;
        int unit = 1024;
        
        switch (magic) {
            case INES:
                PRGRAMSize = (data[8] & 0xff) * 8 * unit;
                break;

            case NES2:
                int PRGRAMShift = this.lowerNybble(data[10]);
                PRGRAMSize = (PRGRAMShift == 0) ? 0 : 64 << PRGRAMShift;
                break;
                
            default:
                break;
        }

        return PRGRAMSize;
    }

    /**
     * parses the console type of a nes file
     * @param magic
     * @return
     */
    public NesConsoleType parseConsoleType(NesHeader magic) {
        NesConsoleType type = NesConsoleType.UNKNOWN;
        switch (magic) {
            case INES:
                type = ((data[7] & 0x01) == 0) ? NesConsoleType.NES : NesConsoleType.VS_SYSTEM;
                break;
            case NES2:
                type = NesConsoleType.from(data[7] & 0x03);
                break;
            default:
                break;
        }

        return type;
    }
    /**
     * parses the mapper number of an nes rom file in format magic
     * @return int
     */
    public int parseMapperNumber(NesHeader magic) {
        
        int mapper = -1;

        switch (magic) {
            case INES:
                mapper = (this.upperNybble(data[7]) << 4) | this.upperNybble(data[6]);
                break;
            case NES2:
                int b03 = this.upperNybble(data[6]);
                int b74 = this.upperNybble(data[7]);
                int b118 = this.lowerNybble(data[8]);
                mapper = (b118 << 8) | (b74 << 4) | b03;
            default:
                break;
        }

        return mapper;
    }

    /**
     * parses the alternative name tables location flag of a nes file
     * @return boolean
     */
    public boolean parseAlternativeNametablesFlag() {
        return (((data[6] >> 3) & 0x01) == 0) ? false : true;
    }

    /**
     * parses the trainer flag of a nes rom file
     * @return boolean
     */
    public boolean parseTrainerFlag() {
        return (((data[6] >> 2) & 0x01) == 0) ? false : true;
    }

    /**
     * parses the persistent memory flag of a nes rom file
     * @return boolean
     */
    public boolean parsePersistentMemoryFlag() {
        return (((data[6] >> 1) & 0x01) == 0) ? false : true;
    }

    /**
     * parses the name table alignment flag of a nes rom file
     * @return boolean
     */
    public boolean parseNameTableAlignmentFlag() {
        return ((data[6] & 0x01) == 0) ? false : true;
    }

    /**
     * parses CHR-ROM size in bytes.
     * if this method fails it will return -1.
     * @param magic
     * @return int
     */
    public int parseCHRROMSize(NesEnums.NesHeader magic) {

        int CHRROMSize = -1;
        int unit = 1024;

        switch (magic) {
            case INES:
                
                CHRROMSize = (data[5] & 0xff) * 8;

                break;
            case NES2:
                // as u8
                int lsb = data[5] & 0xff;

                // upper nybble 
                int msb = this.upperNybble(data[9]);

                if (msb != 0xf) {
                    // 12 bit number msb(4) + lsb(8)
                    CHRROMSize = ((msb << 8) | lsb) * 16;
                } else {
                    // exponent multiplier
                    int ex = (lsb >> 2) & 0x3f; // bits 7-2
                    int multiplier = (lsb & 0x03) * 2 + 1; // bits 1-0 * correction
                    CHRROMSize = (int) (Math.pow(2, ex) * multiplier); 
                }
            default:
                break;
        }

        return CHRROMSize * unit;
    }

    /**
     * parses PRG-ROM size in bytes. 
     * if this method fails it will return -1.
     * @param magic
     * @return int
     */
    public int parsePRGROMSize(NesEnums.NesHeader magic) {
        
        int PRGROMSize = -1;
        int unit = 1024;
        switch (magic) {
            case INES:
                PRGROMSize = (data[4] & 0xff) * 16;
                break;
            case NES2:
                // as u8
                int lsb = data[4] & 0xff;

                // lower nybble 
                int msb = this.lowerNybble(data[9]);

                if (msb != 0xf) {
                    // 12 bit number msb(4) + lsb(8)
                    PRGROMSize = ((msb << 8) | lsb) * 16;

                } else {
                    // exponent multiplier
                    int ex = (lsb >> 2) & 0x3f; // bits 7-2
                    int multiplier = (lsb & 0x03) * 2 + 1; // bits 1-0 * correction
                    PRGROMSize = (int) Math.pow(2, ex) * multiplier; 

                }

                break;
            default:
                break;
        }

        return PRGROMSize * unit;
    }

    /**
     * checks if a byte array contains INES magic
     * @param potentialMagic
     * @return boolean
     */
    public boolean isINES(byte[] potentialMagic) {

        if (!Arrays.equals(potentialMagic, inesMagic)) {
            return false;
        }

        return true;
    }

    /**
     * checks if a byte array contains INES magic and flag is set correctly
     * @param potentialMagic
     * @param flag
     * @return boolean
     */
    public boolean isNES2(byte[] potentialMagic, byte flag) {
        
        if (!Arrays.equals(potentialMagic, inesMagic)) {
            return false;
        }

        if ((flag & 0x0C) != 0x08) {
            return false;
        }
        return true;
    }

    /**
     * returns true on valid magic but false otherwise
     * @return 
     */
    public boolean validMagic() {

        boolean ret = false;

        if (this.data.length < magicSize) {
            return ret;
        }

        byte[] potentialMagic = Arrays.copyOfRange(this.data, 0, this.magicSize);
        
        if (this.isINES(potentialMagic)) {
            ret = true;
        }

        if (this.isNES2(potentialMagic, data[7])) {
            ret = true;
        }
        
        return ret;
    }

    /**
     * gets the upper nybble of a byte 
     * @param v
     * @return int
     */
    private int upperNybble(byte v) {
        return (v & 0xf0) >> 4;
    }

    /**
     * gets the lower nyblle of a byte
     * @param v
     * @return int
     */
    private int lowerNybble(byte v) {
        return v & 0xf;
    }

    @Override
    public void close() {
        // nothing to close but, here for AutoCloseable
    }
}