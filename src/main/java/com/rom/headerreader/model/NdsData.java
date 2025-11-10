package com.rom.headerreader.model;

import java.util.Map;

public class NdsData extends NdsEnums{

    String gameTtitle = "";
    NdsUniqueCode uniqueCode = NdsUniqueCode.UNKNOWN;
    String gameShortTitle = "";
    NdsDestination destination = NdsDestination.UNKNOWN;
    NdsUnitCode unitCode = NdsUnitCode.UNKNOWN;
    byte makerCode = 0x00;
    int encryptionSeed = 0x00;
    int deviceCapacity = 0;
    NdsRegion region = NdsRegion.UNKNOWN;
    int version = 0;
    boolean autostart = false;
    Map<NdsArm, Integer> armAddr;
    Map<NdsFile, Integer> fileAddr;
    int[] portSettings = {};
    byte[] romIcon = {};
    Map<NdsSecureArea, Long> secureArea;
    int totalUnusedRomSize = 0;
    int romHeaderSize = 0;
    int nandRom = 0;
    int nandrw = 0;
    int headerChecksum = 0;
    Map<NdsDebug, Integer> debug;
    

    public NdsData(String name, NdsUniqueCode uniqueCode, String gameShortTitle, NdsDestination destination, byte makerCode, NdsUnitCode unitCode,
                    int encryptionSeed, int deviceCapacity, NdsRegion region, int version, boolean autoStart, Map<NdsArm, Integer> arm, 
                    Map<NdsFile, Integer> fileAddrs, int[] portSettings, byte[] romIcon, Map<NdsSecureArea, Long> secureArea, int unused, 
                    int headerSize, int nandEnd, int nandStart, int headerChecksum, Map<NdsDebug, Integer> debug ) {
        this.gameTtitle = name;
        this.uniqueCode = uniqueCode;
        this.gameShortTitle = gameShortTitle;
        this.destination = destination;
        this.makerCode = makerCode;
        this.unitCode = unitCode;
        this.encryptionSeed = encryptionSeed;
        this.deviceCapacity = deviceCapacity;
        this.region = region;
        this.version = version;
        this.autostart = autoStart;
        this.armAddr = arm;
        this.fileAddr = fileAddrs;
        this.portSettings = portSettings;
        this.romIcon = romIcon;
        this.secureArea = secureArea;
        this.totalUnusedRomSize = unused;
        this.romHeaderSize = headerSize;
        this.nandRom = nandEnd;
        this.nandrw = nandStart;
        this.headerChecksum = headerChecksum;
        this.debug = debug;
    }

    public int getRomHeaderSize() {
        return this.romHeaderSize;
    }

    public int getUnusedRomSize() {
        return this.totalUnusedRomSize;
    }

    public long getSecureArea(NdsSecureArea vector) {
        return this.secureArea.get(vector);
    }

    public long getDebug(NdsDebug vector) {
        return this.debug.get(vector);
    }

    public int getHeaderChecksum() {
        return this.headerChecksum;
    }

    public int getNandStart() {
        return this.nandrw;
    }

    public int getNandEnd() {
        return this.nandRom;
    }

    public byte[] getRomIcon() {
        return this.romIcon;
    }

    public int getKey1PortSetting() {
        return this.portSettings[1];
    }

    public int getNormalCommandsPortSetting() {
        return this.portSettings[0];
    }

    public int getFileVector(NdsFile vector) {
        return this.fileAddr.get(vector);
    }

    public int getArmVector(NdsArm vector) {
        return this.armAddr.get(vector);
    }

    public boolean hasAutoStart() {
        return autostart;
    }

    public int getSoftwareVersion() {
        return this.version;
    }

    public NdsRegion getRegion() {
        return this.region;
    }

    public int getDeviceCapacity() {
        return this.deviceCapacity;
    }

    public int getEncryptionSeed() {
        return this.encryptionSeed;
    }

    public NdsUnitCode getUnitCode() {
        return this.unitCode;
    }

    public byte getMakerCode() {
        return this.makerCode;
    }

    public NdsDestination getDestination() {
        return this.destination;
    }

    public String getShortTitle() {
        return this.gameShortTitle;
    }

    public NdsUniqueCode getUniqueCode() {
        return this.uniqueCode;
    }

    public String getGameTitle() {
        return this.gameTtitle;
    }



    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();

        str.append("Game Title = " + this.gameTtitle + "\n");
        str.append("Unique Code = " + this.uniqueCode + "\n");
        str.append("Short Title = " + this.gameShortTitle + "\n");
        str.append("Destination = " + this.destination + "\n");
        str.append("Unit Code = " + this.unitCode + "\n");
        str.append("Maker Code = " + this.makerCode + "\n");
        str.append("Encryption Seed = " + this.encryptionSeed + "\n");
        str.append("Device Capacity = " + this.deviceCapacity + "\n");
        str.append("Region = " + this.region + "\n");
        str.append("Software Version = " + this.version + "\n");
        str.append("Auto Start = " + ((this.autostart == true) ? "Yes" : "No") + "\n");

        if (this.armAddr != null) {
            for (Map.Entry<NdsArm, Integer> entry : this.armAddr.entrySet()) {
                str.append(entry.getKey() + " = " + String.format("%02X", entry.getValue()) + "\n");
            }
        }

        if (this.fileAddr != null) {
            for (Map.Entry<NdsFile, Integer> entry : this.fileAddr.entrySet()) {
                str.append(entry.getKey() + " = " + String.format("%02X", entry.getValue()) + "\n");
            }
        }

        for (int i = 0; i < portSettings.length; i++) {
            str.append("Port Setting " + i + " = " + portSettings[i] + "\n");
        }

        str.append("Rom Icon = " + this.romIcon + "\n");

        if (this.secureArea != null) {
            for (Map.Entry<NdsSecureArea, Long> entry : this.secureArea.entrySet()) {
                str.append("Secure Area " + entry.getKey() + " = " + entry.getValue() + "\n");
            }
        }

        str.append("Unused Rom Size = " + this.totalUnusedRomSize + "\n");
        str.append("Rom Header Size = " + this.romHeaderSize + "\n");
        str.append("NANAD Rom = " + this.nandRom + "\n");
        str.append("NAND Read/Write = " + this.nandRom + "\n");
        str.append("Header Checksum = " + this.headerChecksum + "\n");

        if (this.debug != null) {
            for (Map.Entry<NdsDebug, Integer> entry : this.debug.entrySet()) {
                str.append(entry.getKey() + " = " + String.format("%02X", entry.getValue()) + "\n");
            }
        }

        
        return str.toString();
    }

}
