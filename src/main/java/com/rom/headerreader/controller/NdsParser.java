package com.rom.headerreader.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.rom.headerreader.errors.ParseHeaderException;
import com.rom.headerreader.interfaces.RomParser;
import com.rom.headerreader.model.NdsData;
import com.rom.headerreader.model.NdsEnums;
import com.rom.headerreader.utilities.FileManager;

public class NdsParser extends NdsEnums implements RomParser, AutoCloseable {

    /**
     * built to
     * http://problemkaputt.de/gbatek-ds-cartridge-header.htm
     */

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
    private final int magicChecksum = 0xcf56;
    private byte[] data = {};


    public NdsParser(String filePath) throws FileNotFoundException, IOException, ParseHeaderException{


        FileManager fm = new FileManager(filePath);

        this.data = fm.readFile();

    }

    public NdsData parse() throws ParseHeaderException {
        
        if (!validMagic()) {
            throw new ParseHeaderException("does not have a valid nintendo logo");
        }

        String name = this.parseGameTitle();
        NdsUniqueCode uniqueCode = this.parseUniqueCode();
        String shortTitle = this.parseShortTitle();
        NdsDestination destination = this.parseDestination();
        NdsUnitCode unitCode = this.parseUnitCode();
        byte makerCode = this.parseMakerCode();
        int encryptionSeed = this.parseEncryptionSeed();
        int deviceCapacity = this.parseDeviceCapacity();
        NdsRegion region = this.parseRegion();
        int version = this.parseSoftwareVersion();
        boolean autoStart = this.parseAutoStart();
        Map<NdsArm, Integer> arm = this.parseArmVectors();
        Map<NdsFile, Integer> file = this.parseFileVectors();
        int[] ports = this.parsePortSettings();
        byte[] romIcon = this.parseRomIcon();
        Map<NdsSecureArea, Long> secureArea = this.parseSecureArea();
        int unusedSize = this.parseTotalUnusedRomSize();
        int headerSize = this.parseHeaderSize();
        int nandEnd = this.parseNandEnd();
        int nandStart = this.parseNandStart();
        int headerChecksum = this.parseHeaderChecksum();
        Map<NdsDebug, Integer> debug = this.parseDebug();

        NdsData nd = new NdsData(name, uniqueCode, shortTitle, destination, makerCode, unitCode, encryptionSeed, deviceCapacity, region,
                                version, autoStart, arm, file, ports, romIcon, secureArea, unusedSize, headerSize, nandEnd, nandStart,
                                headerChecksum, debug);

        return nd;

    }

    public Map<NdsDebug, Integer> parseDebug() {
        Map<NdsDebug, Integer> map = new HashMap<>();

        map.put(NdsDebug.ROM_OFFSET, this.u32le(0x160));
        map.put(NdsDebug.SIZE, this.u32le(0x164));
        map.put(NdsDebug.RAM_ADDRESS, this.u32le(0x164));
        return map;
    }

    /**
     * parse header checksum
     * @return int
     */
    public int parseHeaderChecksum() {
        return ((this.data[0x15f] & 0xff) << 8) | this.data[0x15e] & 0xff;
    }

    /**
     * parse nand start read write
     * @return int
     */
    public int parseNandStart() {
        return ((this.data[0x095] & 0xff) << 8) | this.data[0x094] & 0xff;
    }

    /**
     * parses the end of nand address
     * @return int
     */
    public int parseNandEnd() {
        return ((this.data[0x097] & 0xff) << 8) | this.data[0x096] & 0xff;
    }

    /**
     * parse rom header size
     * @return int
     */
    public int parseHeaderSize() {
        return this.u32le(0x084);
    }

    /**
     * parses the unused rom size
     * @return int
     */
    public int parseTotalUnusedRomSize() {
        return this.u32le(0x080);
    }

    /**
     * returns parsed secure area vectors
     * @return Map<NdsSecureArea, Long>
     */
    public Map<NdsSecureArea, Long> parseSecureArea() {

        Map<NdsSecureArea, Long> map = new HashMap<>();
        long checksum = ((this.data[0x06d] & 0xff) << 8) | this.data[0x06c] & 0xff;
        long disable = this.u64le(0x078);
        long delay = ((this.data[0x06f] & 0xff) << 8) | this.data[0x06e] & 0xff;

        map.put(NdsSecureArea.CHECKSUM, checksum);
        map.put(NdsSecureArea.DISABLE, disable);
        map.put(NdsSecureArea.DELAY, delay);

        return map;
    }

    /**
     * parses the rom code data
     * @return byte[]
     */
    public byte[] parseRomIcon() {
        int offset = this.u32le(0x068);
        byte[] iconData = new byte[544]; // 32 from pallet 512 from 32x32 icon

        System.arraycopy(data, offset + 0x20, iconData, 0, 544);

        return iconData;
    }

    /**
     * returns parsed port settings
     * @return int[]
     */
    public int[] parsePortSettings() {
        int[] ports = new int[2];

        ports[0] = this.u32le(0x060) & 0xff;
        ports[1] = this.u32le(0x064) & 0xff;
        return ports;
    }

    /**
     * returns file table data
     * @return Map<NdsFile, Integer> 
     */
    public Map<NdsFile, Integer> parseFileVectors() {

        Map<NdsFile, Integer> map = new HashMap<>();
        
        map.put(NdsFile.FILE_NAME_TABLE_OFFSET, this.u32le(0x040));
        map.put(NdsFile.FILE_NAME_TABLE_SZIE, this.u32le(0x044));
        map.put(NdsFile.FILE_ALLOCATION_TABLE_OFFSET, this.u32le(0x048));
        map.put(NdsFile.FILE_ALLOCATION_TABLE_SIZE, this.u32le(0x04c));
        map.put(NdsFile.FILE_ARM9_OVERLAY_OFFSET, this.u32le( 0x050));
        map.put(NdsFile.FILE_ARM9_OVERLAY_SIZE, this.u32le(0x054));
        map.put(NdsFile.FILE_ARM7_OVERLAY_OFFSET, this.u32le( 0x058));
        map.put(NdsFile.FILE_ARM7_OVERLAY_SIZE, this.u32le(0x05c));

        return map;
    }

    /**
     * returns arm data
     * @return Map<NdsArm, Integer> 
     */
    public Map<NdsArm, Integer> parseArmVectors() {

        Map<NdsArm, Integer> map = new HashMap<>();

        map.put(NdsArm.ARM9_ROM_OFFSET, this.u32le(0x020));
        map.put(NdsArm.ARM9_ENTRY_ADDRESS, this.u32le(0x024));
        map.put(NdsArm.ARM9_RAM_ADDRESS, this.u32le(0x028));
        map.put(NdsArm.ARM9_SIZE, this.u32le(0x02c));
        map.put(NdsArm.ARM7_ROM_OFFSET, this.u32le(0x030));
        map.put(NdsArm.ARM7_ENTRY_ADDRESS, this.u32le(0x034));
        map.put(NdsArm.ARM7_RAM_ADDRESS, this.u32le(0x038));
        map.put(NdsArm.ARM7_SIZE, this.u32le(0x03c));
        map.put(NdsArm.ARM9_AUTO_LOAD_LIST, this.u32le(0x070));
        map.put(NdsArm.ARM7_AUTO_LOAD_LIST, this.u32le(0x074));

        return map;
    }


    /**
     * parse autostart flag
     * @return boolean
     */
    public boolean parseAutoStart() {
        return ((this.data[0x1f] & 0xff) == 0x04) ? true : false;
    }

    /**
     * parses the software version of an nds rom
     * @return
     */
    public int parseSoftwareVersion() {
        return this.data[0x1e] & 0xff;
    }

    /**
     * parse the region of an nds rom
     * @return NdsRegion
     */
    public NdsRegion parseRegion() {
        return NdsRegion.from( this.data[0x1d] & 0xff);
    }

    /**
     * parses the device capacity of a rom
     * @return int
     */
    public int parseDeviceCapacity() {
        return this.data[0x1d] & 0xff;
    }

    /**
     * parses the rom encryption seed
     * @return int
     */
    public int parseEncryptionSeed() {
        return this.data[0x13] & 0xff;
    }

    /**
     * parses the maker code
     * @returnbyte
     */
    public byte parseMakerCode() {
        return this.data[0x10];
    }

    /**
     * parses the unit code of a nds rom
     * @return NdsUnitCode
     */
    public NdsUnitCode parseUnitCode() {
        return NdsUnitCode.from(this.data[0x12]);
    }

    /**
     * parse destionation of a rom
     * @return NdsDestination
     */
    public NdsDestination parseDestination() {
        return NdsDestination.from((char) this.data[0x0f]);
    }

    /**
     * parse the short title of a nds rom
     * @return String
     */
    public String parseShortTitle() {
        return new String(this.data, 0x0d, 2);
    }

    /**
     * parses the game title of a rom
     * @return String
     */
    public String parseGameTitle() {
        int size = 0;
        int max = 12;
        while (size < this.data.length && data[size] != 0x00 && size <= max) {
            size++;
        }

        return new String(this.data, 0, size);
    }

    /**
     * parses the unique code
     * @return NdsUniqueCode
     */
    public NdsUniqueCode parseUniqueCode() {
        return NdsUniqueCode.from((char) this.data[0x0c]);
    }

    /**
     * checks for vaild magic. The nintendo logo is constant so this will act as magic + its checksum
     * @return boolean
     */
    public boolean validMagic() {

        int offset = 0x0c0;
        byte[] potentialMagic = Arrays.copyOfRange(this.data, offset, magicSize + offset);
        int testChecksum = ((this.data[0x015d] & 0xff) << 8) | (this.data[0x015c] & 0xff);

        if (!Arrays.equals(potentialMagic, this.magic)) {
            return false;
        }
        
        if (this.magicChecksum != testChecksum) {
            return false;
        }
  
        return true;
    }

    private int u32le(int offset) {
        return (this.data[offset] & 0xFF) |
            ((this.data[offset + 1] & 0xFF) << 8) |
            ((this.data[offset + 2] & 0xFF) << 16) |
            ((this.data[offset + 3] & 0xFF) << 24);
    }

    private long u64le(int offset) {
        return ((long)(this.data[offset] & 0xFF)) |
                ((long)(this.data[offset + 1] & 0xFF) << 8) |
                ((long)(this.data[offset + 2] & 0xFF) << 16) |
                ((long)(this.data[offset + 3] & 0xFF) << 24) |
                ((long)(this.data[offset + 4] & 0xFF) << 32) |
                ((long)(this.data[offset + 5] & 0xFF) << 40) |
                ((long)(this.data[offset + 6] & 0xFF) << 48) |
                ((long)(this.data[offset + 7] & 0xFF) << 56);
    }

    @Override
    public void close() {
        // for autoclose workflow
    }
}
