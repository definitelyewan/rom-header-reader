package com.rom.headerreader.controller;

import java.io.IOException;
import java.util.Arrays;

import com.rom.headerreader.errors.ParseHeaderException;
import com.rom.headerreader.interfaces.RomParser;
import com.rom.headerreader.model.GbaData;
import com.rom.headerreader.model.GbaEnums;
import com.rom.headerreader.utilities.FileManager;

public class GbaParser extends GbaEnums implements RomParser, AutoCloseable {
    
    // nintendo logo
    private final byte[] magic = {(byte) 0x24, (byte) 0xff, (byte) 0xae, (byte) 0x51, (byte) 0x69, (byte) 0x9a, (byte) 0xa2, (byte) 0x21, 
                                  (byte) 0x3d, (byte) 0x84, (byte) 0x82, (byte) 0x0a, (byte) 0x84, (byte) 0xe4, (byte) 0x09, (byte) 0xad, 
                                  (byte) 0x11, (byte) 0x24, (byte) 0x8b, (byte) 0x98, (byte) 0xc0, (byte) 0x81, (byte) 0x7f, (byte) 0x21, 
                                  (byte) 0xa3, (byte) 0x52, (byte) 0xbe, (byte) 0x19, (byte) 0x93, (byte) 0x09, (byte) 0xce, (byte) 0x20, 
                                  (byte) 0x10, (byte) 0x46, (byte) 0x4a, (byte) 0x4a, (byte) 0xf8, (byte) 0x27, (byte) 0x31, (byte) 0xec, 
                                  (byte) 0x58, (byte) 0xc7, (byte) 0xe8, (byte) 0x33, (byte) 0x82, (byte) 0xe3, (byte) 0xce, (byte) 0xbf, 
                                  (byte) 0x85, (byte) 0xf4, (byte) 0xdf, (byte) 0x94, (byte) 0xce, (byte) 0x4b, (byte) 0x09, (byte) 0xc1,
                                  (byte) 0x94, (byte) 0x56, (byte) 0x8a, (byte) 0xc0, (byte) 0x13, (byte) 0x72, (byte) 0xa7, (byte) 0xfc, 
                                  (byte) 0x9f, (byte) 0x84, (byte) 0x4d, (byte) 0x73, (byte) 0xa3, (byte) 0xca, (byte) 0x9a, (byte) 0x61, 
                                  (byte) 0x58, (byte) 0x97, (byte) 0xa3, (byte) 0x27, (byte) 0xfc, (byte) 0x03, (byte) 0x98, (byte) 0x76, 
                                  (byte) 0x23, (byte) 0x1d, (byte) 0xc7, (byte) 0x61, (byte) 0x03, (byte) 0x04, (byte) 0xae, (byte) 0x56, 
                                  (byte) 0xbf, (byte) 0x38, (byte) 0x84, (byte) 0x00, (byte) 0x40, (byte) 0xa7, (byte) 0x0e, (byte) 0xfd, 
                                  (byte) 0xff, (byte) 0x52, (byte) 0xfe, (byte) 0x03, (byte) 0x6f, (byte) 0x95, (byte) 0x30, (byte) 0xf1, 
                                  (byte) 0x97, (byte) 0xfb, (byte) 0xc0, (byte) 0x85, (byte) 0x60, (byte) 0xd6, (byte) 0x80, (byte) 0x25,
                                  (byte) 0xa9, (byte) 0x63, (byte) 0xbe, (byte) 0x03, (byte) 0x01, (byte) 0x4e, (byte) 0x38, (byte) 0xe2, 
                                  (byte) 0xf9, (byte) 0xa2, (byte) 0x34, (byte) 0xff, (byte) 0xbb, (byte) 0x3e, (byte) 0x03, (byte) 0x44, 
                                  (byte) 0x78, (byte) 0x00, (byte) 0x90, (byte) 0xcb, (byte) 0x88, (byte) 0x11, (byte) 0x3a, (byte) 0x94, 
                                  (byte) 0x65, (byte) 0xc0, (byte) 0x7c, (byte) 0x63, (byte) 0x87, (byte) 0xf0, (byte) 0x3c, (byte) 0xaf, 
                                  (byte) 0xd6, (byte) 0x25, (byte) 0xe4, (byte) 0x8b, (byte) 0x38, (byte) 0x0a, (byte) 0xac, (byte) 0x72, 
                                  (byte) 0x21, (byte) 0xd4, (byte) 0xf8, (byte) 0x07};
    private final int magicSize = magic.length;
    private final int headerSize = 228;
    private byte[] data = {};

    public GbaParser(String filePath) throws IOException{

        FileManager fm = new FileManager(filePath);
        int offset = 4;

        this.data = fm.readFile(offset, headerSize + offset);
    }

    public GbaData parse() throws ParseHeaderException{
        
        if (!this.validMagic()) {
            throw new ParseHeaderException("Cannot detect valid magic");
        }

        String name = this.parseName();
        GbaUniqueCode uniqueCode = this.parseUniqueCode();
        String shortName = this.parseShortName();
        GbaDestination destination = this.parseDestination();
        String maker = this.parseMakerCode();
        byte mainUnitCode = this.parseMainUnitCode();
        boolean debug = this.parseDebuggerFlag();
        int version = this.parseSoftwareVersion();
        int checksum = this.parseChecksum();


        GbaData gd = new GbaData(name, uniqueCode, shortName, destination, maker, mainUnitCode, debug, version, checksum);

        return gd;
    }

    /**
     * parses the checksum of a header however on falure -1 is returned
     * @return int
     */
    public int parseChecksum() {

        int chk = 0;
        int complement = this.data[this.pos(0x00bd)] & 0xff;
        for (int addr = 0x0A0; addr <= 0x0BC; addr++) {
            chk -= (this.data[this.pos(addr)] & 0xFF);
        }
        chk = (chk - 0x19) & 0xFF;

        
        if (chk != complement) {
            return -1;
        }

       return chk;
    }

    /**
     * parses the software version of the rom
     * @return int
     */
    public int parseSoftwareVersion() {
       return this.data[this.pos(0x00bc)] & 0xff;
    }

    /**
     * checks for debugging via a flag in the rom
     * @return boolean
     */
    public boolean parseDebuggerFlag() {
        
        if (this.data[this.pos(0x00b4)] != 0x80) {
            return false;
        }
        
        return true;
    }

    /**
     * parse the main unit code of a gba rom
     * @return byte
     */
    public byte parseMainUnitCode() {
        return this.data[this.pos(0x00b3)];
    }

    /**
     * parse the maker code
     * @return String
     */
    public String parseMakerCode() {
        return new String(this.data, this.pos(0x00b0), 2);
    }

    /**
     * returns the destination code of a gba rom
     * @return GbaDestination
     */
    public GbaDestination parseDestination() {
        return GbaDestination.from((char) this.data[this.pos(0x0af)]);
    }

    /**
     * return gba rom short name
     * @return String
     */
    public String parseShortName() {
        int offset = this.pos(0x0ad);
        return new String(this.data, offset, 2);
    }

    /**
     * returns the single letter game code
     * @return char
     */
    public GbaUniqueCode parseUniqueCode() {
        return GbaUniqueCode.from((char) this.data[this.pos(0x0ac)]);
    }

    /**
     * parses the rom name
     * @return
     */
    public String parseName() {
        int size = 12;

        return new String(this.data, this.pos(0x0a0), size);
    }

    /**
     * checks for valid header magic
     * @return boolean
     */
    public boolean validMagic() {
        byte[] potentialMagic = Arrays.copyOf(data, magicSize);

        if (!Arrays.equals(magic, potentialMagic)) {
            return false;
        }

        return true;
    }

    /**
     * converts a rom hex address into an array index
     * @param convi
     * @return
     */
    private int pos(int convi) {
        int headerStart = 0x00a0;
        return (convi - headerStart) + this.magicSize;
    }

    @Override
    public void close() {
        // does nothing
    }
}
