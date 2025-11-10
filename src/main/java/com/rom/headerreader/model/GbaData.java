package com.rom.headerreader.model;

public class GbaData extends GbaEnums{
    
    private String name = "";
    private GbaUniqueCode uniqueCode = GbaUniqueCode.UNKNOWN;
    private String shortName = "";
    private GbaDestination destination = GbaDestination.UNKNOWN;
    private String maker = "";
    private byte mainUnitCode = 0x00;
    private boolean debug = false;
    private int version = 0;
    private int checksum = 0;

    public GbaData(String name, GbaUniqueCode uniqueCode, String shortName, GbaDestination destination, String maker, byte mainUnitCode, 
                    boolean debug, int version, int checksum) {
        this.name = name;
        this.uniqueCode = uniqueCode;
        this.shortName = shortName;
        this.destination = destination;
        this.maker = maker;
        this.mainUnitCode = mainUnitCode;
        this.debug = debug;
        this.version = version;
        this.checksum = checksum;

    }

    public int getChecksum() {
        return this.checksum;
    }

    public int getVersion() {
        return this.version;
    }

    public boolean isDebug() {
        return this.debug;
    }

    public byte getMainUnitCode() {
        return this.mainUnitCode;
    }

    public String getMaker() {
        return this.maker;
    }

    public GbaDestination getDestination() {
        return this.destination;
    }

    public String getShortName() {
        return this.shortName;
    }

    public String getName() {
        return this.name;
    }

    public GbaUniqueCode getUniqueCode() {
        return this.uniqueCode;
    }


    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("Game Title = " + this.name + "\n");
        str.append("Unique Code = " + this.uniqueCode + "\n");
        str.append("Short Name = " + this.shortName + "\n");
        str.append("Destination = " + this.destination + "\n");
        str.append("Maker Code = " + this.maker + "\n");
        str.append("Main Unit Code = " + this.mainUnitCode + "\n");
        str.append("Debug Enabled = " + ((this.debug == true) ? "Yes" : "No") +  "\n");
        str.append("Software Version = " + this.version + "\n");
        str.append("Checksum = " + this.checksum + "\n");

        return str.toString();
    }
}
