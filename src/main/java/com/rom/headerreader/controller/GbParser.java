package com.rom.headerreader.controller;

import java.io.IOException;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;

import com.rom.headerreader.errors.ParseHeaderException;
import com.rom.headerreader.interfaces.RomParser;
import com.rom.headerreader.utilities.FileManager;
import com.rom.headerreader.model.GbData;
import com.rom.headerreader.model.GbEnums;

public class GbParser extends GbEnums implements RomParser, AutoCloseable {

    /**
     * bulit to:
     * https://gbdev.io/pandocs/The_Cartridge_Header.html
     * https://gbdev.gg8.se/wiki/articles/Gameboy_ROM_Header_Info
     * 
     */


    // nintendo logo
    private final byte[] magic = {(byte) 0xce, (byte) 0xed, (byte) 0x66, (byte) 0x66, (byte) 0xcc, (byte) 0x0d, (byte) 0x00, 
                                  (byte) 0x0b, (byte) 0x03, (byte) 0x73, (byte) 0x00, (byte) 0x83, (byte) 0x00, (byte) 0x0c, 
                                  (byte) 0x00, (byte) 0x0d, (byte) 0x00, (byte) 0x08, (byte) 0x11, (byte) 0x1f, (byte) 0x88, 
                                  (byte) 0x89, (byte) 0x00, (byte) 0x0e, (byte) 0xdc, (byte) 0xcc, (byte) 0x6e, (byte) 0xe6, 
                                  (byte) 0xdd, (byte) 0xdd, (byte) 0xd9, (byte) 0x99, (byte) 0xbb, (byte) 0xbb, (byte) 0x67, 
                                  (byte) 0x63, (byte) 0x6e, (byte) 0x0e, (byte) 0xec, (byte) 0xcc, (byte) 0xdd, (byte) 0xdc, 
                                  (byte) 0x99, (byte) 0x9f, (byte) 0xbb, (byte) 0xb9, (byte) 0x33, (byte) 0x3e};
    private final int magicSize = magic.length;
    private final int headerSize = 28;
    
    private byte[] data;

    public GbParser(String filePath) throws IOException {

        FileManager fm = new FileManager(filePath);
        int fullSize = this.magicSize + this.headerSize;
        int nintendoLogoStart = 0x0104;
        this.data = Arrays.copyOf(fm.readFile(nintendoLogoStart, nintendoLogoStart + fullSize), fullSize);

    }

    public GbData parse() throws ParseHeaderException {
        
        if (!this.validMagic()) {
            throw new ParseHeaderException("Missing nintendo logo");
        }

        String name = this.parseName();
        String manufacturerCode = this.parseManufacturerCode();
        GbColourExtension cgbExtension = this.parseGameBoyColourExtension();
        GbNewLicenseeCode licenseeCode = this.parseNewLicenseeCode();
        boolean sgbFlag = this.parseSuperGameboyFlag();
        GbCartridgeType cartridgeType = this.parseCartridgeType();
        int romSize = this.parseRomSize();
        int ramSize = this.parseRamSize();
        GbDestinationCode code = this.parseDestinationCode();
        GbOldLicenseeCode oldLicenseeCode = this.parseOldLicenseeCode();
        int romVersion = this.parseRomVersion();
        int headerChecksum = this.parseHeaderChecksum();
        int romChecksum = this.parseRomChecksum();

        GbData gd = new GbData(name, manufacturerCode, cgbExtension, licenseeCode, sgbFlag, cartridgeType, 
                                romSize, ramSize, code, oldLicenseeCode, romVersion, headerChecksum, romChecksum);

        return gd;
    }
    
    /**
     * parses the rom checksum
     * @return int
     */
    public int parseRomChecksum() {
        byte high = this.data[this.pos(0x014e)];
        byte low = this.data[this.pos(0x014f)];

        // stored as big endian
        return ((low & 0xff) << 8) | (high & 0xff);
    }

    /**
     * parses the header checksum
     * @return int
     */
    public int parseHeaderChecksum() {
        return this.data[this.pos(0x014d)] & 0xff;
    }

    /**
     * returns the rom version of a gb rom
     * @return int
     */
    public int parseRomVersion() {
        return this.data[this.pos(0x014c)] & 0xff;
    }

    /**
     * parses the old licensee code of a gb rom
     * @return GbOldLicenseeCode
     */
    public GbOldLicenseeCode parseOldLicenseeCode() {
        return GbOldLicenseeCode.from(this.data[this.pos(0x014b) & 0xff]);
    }

    /**
     * parses the destination code of a game boy rom
     * @return GbDestinationCode
     */
    public GbDestinationCode parseDestinationCode() {
        return GbDestinationCode.from(this.data[this.pos(0x014a)] & 0xff);
    }

    /**
     * parses the ram size in bytes of a gb rom
     * @return int
     */
    public int parseRamSize() {
        int rawSize = this.data[this.pos(0x0149)] & 0xff;
        int unit = 1024;
        int kbSize = 0;
        
        switch (rawSize) {
            case 0x02: 
                kbSize = 8;
                break;
            case 0x03: 
                kbSize = 32;
                break;
            case 0x04: 
                kbSize = 128;
                break;
            case 0x05: 
                kbSize = 64;
                break;
            default: 
                kbSize = 0;
                break;
        }

        return kbSize * unit;
    }



    /**
     * parses the rom size in bytes of a gb rom
     * @return int
     */
    public int parseRomSize() {
        int rawSize = this.data[this.pos(0x0148)] & 0xff;
        int kb32 = 32000;
        return kb32 * (1 << rawSize);

    }

    /**
     * parses the cartridge type aka mapper
     * @return GbCartridgeType
     */
    public GbCartridgeType parseCartridgeType() {
        return GbCartridgeType.from(this.data[this.pos(0x0147)]);
    }

    /**
     * parses the super game boy flag
     * @return boolean
     */
    public boolean parseSuperGameboyFlag() {
        return (this.data[this.pos(0x0146)] == 0x03) ? true : false;
    }

    /**
     * parses the new licensee code of a gb rom
     * @return GbNewLicenseeCode
     */
    public GbNewLicenseeCode parseNewLicenseeCode() {
        int start = this.pos(0x0144);
        String code = new String(this.data, start, 2, StandardCharsets.US_ASCII).trim();

        return GbNewLicenseeCode.from(code);
    }

    /**
     * parses the cgb extension
     * @return GbColourExtension
     */
    public GbColourExtension parseGameBoyColourExtension() {
        return GbColourExtension.from(this.pos(0x0143));
    }

    /**
     * parses the manufacturer code 
     * @return String
     */
    public String parseManufacturerCode() {
        int start = this.pos(0x013f);
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            sb.append(String.format("%02X", this.data[start + i] & 0xff));
        }
        return sb.toString();
    }

    /**
     * returns the rom name
     * @return String
     */
    public String parseName() {
        int size = 0;
        int start = this.pos(0x0134);
        while (start + size < this.data.length && data[start + size] != 0x00) {
            size++;
        }

        return new String(this.data, start, size);
    }

    /**
     * checks for valid magic identifier
     * @returns boolean
     */
    public boolean validMagic() {
        byte[] maybeMagic = Arrays.copyOf(this.data, this.magicSize);

        if (!Arrays.equals(magic, maybeMagic)) {
            return false;
        }

        return true;
    }


    /**
     * maps a rom address to the data array
     * @param convi
     * @return int
     */
    private int pos(int convi) {
        int headerStart = 0x0134;
        return (convi - headerStart) + this.magicSize;
    }

    @Override
    public void close() {
        // nothing to close but, here for AutoCloseable
    }
}


