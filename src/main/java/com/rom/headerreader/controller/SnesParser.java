package com.rom.headerreader.controller;

import com.rom.headerreader.interfaces.RomParser;
import com.rom.headerreader.model.SnesData;
import com.rom.headerreader.model.SnesEnums;
import com.rom.headerreader.utilities.FileManager;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.rom.headerreader.errors.ParseHeaderException;

public class SnesParser extends SnesEnums implements RomParser, AutoCloseable{
    
    /**
     * Based on:
     * https://snes.nesdev.org/wiki/ROM_header
     * https://en.wikibooks.org/wiki/Super_NES_Programming/SNES_memory_map
     * https://emudev.de/q00-snes/cartridge-header/
     */

    private final int headerSize = 64;
    private final int extendedHeaderOffset = 16;
    private byte data[];
    private SnesRomHeaderOffset magic = SnesRomHeaderOffset.UNKNOWN;
    



    public SnesParser(String filePath) throws IOException, ParseHeaderException {
        FileManager fm = new FileManager(filePath);

        byte[] tmpBuffer = new byte[headerSize];

        SnesRomHeaderOffset validHeader = SnesRomHeaderOffset.UNKNOWN;

        // try and read all 3 header locations
        if (validHeader == SnesRomHeaderOffset.UNKNOWN) {
            try {

                tmpBuffer = fm.readFile(SnesRomHeaderOffset.LOROM.value() - extendedHeaderOffset, SnesRomHeaderOffset.LOROM.value() + headerSize);
                

                // data is in LoROM
                if (SnesRomHeaderOffset.from(tmpBuffer[37]) == SnesRomHeaderOffset.LOROM) {
                    validHeader = SnesRomHeaderOffset.LOROM;
                }


            } catch (IOException e) {
                throw new IOException("Cannot read rom at LoROM area");
            }
        }

        if (validHeader == SnesRomHeaderOffset.UNKNOWN) {
            try {
                tmpBuffer = fm.readFile(SnesRomHeaderOffset.HIROM.value() - extendedHeaderOffset, SnesRomHeaderOffset.HIROM.value() + headerSize);

                // data is in HiROM
                if (SnesRomHeaderOffset.from(tmpBuffer[37]) == SnesRomHeaderOffset.HIROM) {
                    validHeader = SnesRomHeaderOffset.HIROM;
                }


            } catch (IOException e) {
                throw new IOException("Cannot read rom at HiROM area");
            }
        }

        if (validHeader == SnesRomHeaderOffset.UNKNOWN) {
            try {
                tmpBuffer = fm.readFile(SnesRomHeaderOffset.EXHIROM.value() - extendedHeaderOffset, SnesRomHeaderOffset.EXHIROM.value() + headerSize);
                
                // data is in ExHiROM
                if (SnesRomHeaderOffset.from(tmpBuffer[37]) == SnesRomHeaderOffset.EXHIROM) {
                    validHeader = SnesRomHeaderOffset.EXHIROM;
                }


            } catch (IOException e) {
                throw new IOException("Cannot read rom at ExHiROM area");
            }
        }

        if (validHeader == SnesRomHeaderOffset.UNKNOWN) {
            throw new ParseHeaderException("Cannot detect Rom mapping");
        }

        this.magic = validHeader;
        this.data = tmpBuffer;    

    }

    public SnesData parse() throws ParseHeaderException{

        if (magic == SnesRomHeaderOffset.UNKNOWN) {
            throw new ParseHeaderException("Cannot parse unknown rom type");
        }

        String name = this.parseName();
        boolean addChip = this.parseAdditionalChipFlag();
        SnesRomSpeed romSpeed = this.parseRomSpeed();
        SnesMemoryConfig memConfig = this.parseMemoryConfig();
        SnesCoprocessorType coprocessorType = SnesCoprocessorType.UNKNOWN;
        SnesCustomCoprocessorType customType = SnesCustomCoprocessorType.UNKNOWN; 
        int romSize = this.parseRomSize();
        int sramSize = this.parseSramSize();
        SnesRegion region = this.parseRegion();
        byte developerId = this.parseDeveloperId();
        int romVersion = this.parseRomVersion();
        int checksum = this.parseChecksums();
        Map<SnesCpuVector, Integer> vectors = this.parseCpuVectors();
        
        if (memConfig.value() > SnesMemoryConfig.ROM_RAM_BATTERY.value()) {
            coprocessorType = this.parseCoprocessorType();
        } 

        if (coprocessorType.value() == SnesCoprocessorType.CUSTOM.value()) {
            customType = this.parseCustomCoprocessorType();
        }

        

        SnesData sd = new SnesData(magic, name, addChip, romSpeed, memConfig, coprocessorType, customType, romSize, 
                                    sramSize, region, developerId, romVersion, checksum, vectors);

        return sd;
    }


    public Map<SnesCpuVector, Integer> parseCpuVectors() {
        Map<SnesCpuVector, Integer> map = new HashMap<>();
        map.put(SnesCpuVector.NATIVE_COP, ((data[52] & 0xff) << 8) | (data[53] & 0xff));
        map.put(SnesCpuVector.NATIVE_BAK, ((data[54] & 0xff) << 8) | (data[55] & 0xff));
        map.put(SnesCpuVector.NATIVE_ABORT, ((data[56] & 0xff) << 8) | (data[57] & 0xff));
        map.put(SnesCpuVector.NATIVE_NMI, ((data[58] & 0xff) << 8) | (data[59] & 0xff));
        map.put(SnesCpuVector.NATIVE_IRQ, ((data[62] & 0xff) << 8) | (data[63] & 0xff));
        map.put(SnesCpuVector.EMU_COP, ((data[68] & 0xff) << 8) | (data[69] & 0xff)); 
        map.put(SnesCpuVector.EMU_ABORT, ((data[72] & 0xff) << 8) | (data[73] & 0xff)); 
        map.put(SnesCpuVector.EMU_NMI, ((data[74] & 0xff) << 8) | (data[75] & 0xff));
        map.put(SnesCpuVector.EMU_RESET, ((data[76] & 0xff) << 8) | (data[77] & 0xff));
        map.put(SnesCpuVector.EMU_IRQ_BRK, ((data[78] & 0xff) << 8) | (data[79] & 0xff));

        return map;
    }

    /**
     * parse two checksums from a snes header on error, most likely invalid checksum, -1 will be returned
     * @return int[]
     */
    public int parseChecksums() {
        int twos = ((data[44] & 0xff) << 8) | (data[45] & 0xff);
        int ones = ((data[46] & 0xff) << 8) | (data[47] & 0xff);

        if ((twos ^ 0xFFFF) != ones) {
            return -1;
        }

        return ones;
    }

    /**
     * parse the rom header version
     * @return int
     */
    public int parseRomVersion() {
        return ((this.data[43] & 0xff) == 0) ? 1 : this.data[43] & 0xff;
    }

    /**
     * parse the developer id of a snes rom
     * @return byte
     */
    public byte parseDeveloperId() {
        return (byte) (this.data[42] & 0xff);
    }

    /**
     * parse the region of a snes from
     * @return
     */
    public SnesRegion parseRegion() {
        return SnesRegion.from(this.data[41] & 0xff);
    }

    /**
     * parses the sram size
     * @return int
     */
    public int parseSramSize() {
        return 0x400 << (this.data[40] & 0xff);
    }

    /**
     * parses rom size
     * @return int
     */
    public int parseRomSize() {
        return 0x400 << (this.data[39] & 0xff);
    }

    /**
     * parses the custom coprocessor type
     * @return SnesCustomCoprocessorType
     */
    public SnesCustomCoprocessorType parseCustomCoprocessorType() {
        return SnesCustomCoprocessorType.from((int) this.data[15]);
    }

    /**
     * parses the coprocessor type
     * @return SnesCoprocessorType
     */
    public SnesCoprocessorType parseCoprocessorType() {
        return SnesCoprocessorType.from(this.data[38]);
    }

    /**
     * parses the snes memory configuration
     * @return SnesMemoryConfig
     */
    public SnesMemoryConfig parseMemoryConfig() {
        return SnesMemoryConfig.from(this.data[38]);
    }

    /**
     * parses the flag responsible for checking if there are extra chips like SDD
     * @return boolean
     */
    public boolean parseAdditionalChipFlag() {

        if (((this.data[37] >> 1) & 0x1) != 1) {
            return false;
        }

        return true;
    }

    /**
     * parses the flag for rom speed
     * @return SnesRomSpeed
     */
    public SnesRomSpeed parseRomSpeed() {
        if (((this.data[37] >> 4) & 0x1) == 1) {
            return SnesRomSpeed.FASTROM;
        }

        return SnesRomSpeed.SLOWROM;
    }

    /**
     * parses the rom name
     * @return String
     */
    public String parseName() {
        return new String(data, 16, 21);
    }

    /**
     * retruns true if a valid magic offset is found otherwise false
     * @return boolean
     */
    public boolean validMagic() {
        return (magic == SnesRomHeaderOffset.UNKNOWN) ? false : true;
    }

    @Override
    public void close() {
        // nothing to close but, here for AutoCloseable
    }


}
