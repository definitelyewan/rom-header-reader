package com.rom.headerreader.model;

public class GbData extends GbEnums{
    
    private String name = "";
    private String manufacturerCode = "";
    private GbColourExtension colourExtension = GbColourExtension.NONE;
    private GbNewLicenseeCode newLicenseeCode = GbNewLicenseeCode.UNKNOWN;
    private boolean sgbFlag = false;
    private GbCartridgeType cartridgeType = GbCartridgeType.UNKNOWN;
    private int romSize = 0;
    private int ramSize = 0;
    private GbDestinationCode code = GbDestinationCode.UNKNOWN;
    private GbOldLicenseeCode oldLicenseeCode = GbOldLicenseeCode.UNKNOWN;
    private int romVersion = 0;
    private int headerChecksum = 0;
    private int romChecksum = 0;


    public GbData(String name, String manufacturerCode, GbColourExtension colourExtension, GbNewLicenseeCode newLicenseeCode, 
                    boolean sgbFlag, GbCartridgeType cartridgeType, int romSize, int ramSize, GbDestinationCode code,
                    GbOldLicenseeCode oldLicenseeCode, int romVersion, int headerChecksum, int romChecksum) {
        this.name = name;
        this.manufacturerCode = manufacturerCode;
        this.colourExtension = colourExtension;
        this.newLicenseeCode = newLicenseeCode;
        this.sgbFlag = sgbFlag;
        this.cartridgeType = cartridgeType;
        this.romSize = romSize;
        this.ramSize = ramSize;
        this.code = code;
        this.oldLicenseeCode = oldLicenseeCode;
        this.romVersion = romVersion;
        this.headerChecksum = headerChecksum;
        this.romChecksum = romChecksum;

    }

    public int getRomChecksum() {
        return this.romChecksum;
    }

    public int getHeaderChecksum() {
        return this.headerChecksum;
    }

    public int getRomVersion() {
        return this.romVersion;
    }

    public GbOldLicenseeCode getOldLicenseeCode() {
        return this.oldLicenseeCode;
    }

    public GbDestinationCode getDestinationCode() {
        return this.code;
    }

    public int getRamSize() {
        return this.ramSize;
    }

    public int getRomSize() {
        return this.romSize;
    }

    public GbCartridgeType getCartridgeType() {
        return this.cartridgeType;
    }

    public boolean hasSuperGameBoyExtension() {
        return this.sgbFlag;
    }

    public GbNewLicenseeCode getNewLicenseeCode() {
        return this.newLicenseeCode;
    }

    public boolean hasColourExtension() {
        return (colourExtension != GbColourExtension.NONE) ? true : false;
    }

    public GbColourExtension getColourExtension() {
        return this.colourExtension;
    }

    public String getManufacturerCode() {
        return this.manufacturerCode;
    }

    public String getName() {
        return this.name;
    }


    @Override
    public String toString() {
        
        StringBuilder str = new StringBuilder();

        str.append("Name = " + this.name + "\n");
        str.append("Manufacturer Code = " + this.manufacturerCode + "\n");
        str.append("Colour Extension = " + this.colourExtension + "\n");
        str.append("New Licensee Code = " + this.newLicenseeCode + "\n");
        str.append("Super Game Boy = " + ((this.sgbFlag == true) ? "Yes" : "No") + "\n");
        str.append("Cartridge Type = " + this.cartridgeType + "\n");
        str.append("Rom Size = " + this.romSize + "\n");
        str.append("Ram Size = " + this.ramSize + "\n");
        str.append("Destination Code = " + this.code + "\n");
        str.append("Old Licensee Code = " + this.oldLicenseeCode + "\n");
        str.append("Rom Version = " + this.romVersion + "\n");
        str.append("Header Checksum = " + this.headerChecksum + "\n");
        str.append("Rom Checksum = " + this.romChecksum + "\n");
        

        return str.toString();
    }
}
