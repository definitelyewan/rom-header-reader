package com.rom.headerreader.model;

import java.util.Map;

public class SnesData extends SnesEnums{

    private SnesRomHeaderOffset type = SnesRomHeaderOffset.UNKNOWN;
    private String name = "";
    private boolean addinChips = false;
    private SnesRomSpeed speed = SnesRomSpeed.UNKNOWN;
    private SnesMemoryConfig memConfig = SnesMemoryConfig.UNKNOWN;
    private SnesCoprocessorType coprocessorType = SnesCoprocessorType.UNKNOWN;
    private SnesCustomCoprocessorType customType = SnesCustomCoprocessorType.UNKNOWN;
    private int romSize = 0;
    private int sramSize = 0;
    private SnesRegion region = SnesRegion.UNKNOWN;
    private byte developerId = 0x00;
    private int romVersion = 0;
    private int checksum = 0;
    private Map<SnesCpuVector, Integer> vectors;
    

    public SnesData(SnesRomHeaderOffset type, String name, boolean addinChips, SnesRomSpeed speed, SnesMemoryConfig memConfig, 
                    SnesCoprocessorType coprocessorType, SnesCustomCoprocessorType customType, int romSize, int sramSize, 
                    SnesRegion region, byte developerId, int romVersion, int checksum, Map<SnesCpuVector, Integer> vectors) {
        this.type = type;
        this.name = name;
        this.addinChips = addinChips;
        this.speed = speed;
        this.memConfig = memConfig;
        this.coprocessorType = coprocessorType;
        this.customType = customType;
        this.romSize = romSize;
        this.sramSize = sramSize;
        this.region = region;
        this.developerId = developerId;
        this.romVersion = romVersion;
        this.checksum = checksum;
        this.vectors = vectors;

    }

    public int getCpuVector(SnesCpuVector vector) {
        return this.vectors.get(vector);
    }

    public boolean isChecksumCorrupt() {
        return (this.checksum == -1) ? true : false;
    }

    public int getChecksum() {
        return this.checksum;
    }

    public int getRomVersion() {
        return this.romVersion;
    }

    public byte getDeveloperId() {
        return this.developerId;
    }

    public SnesRegion getRegion() {
        return this.region;
    }

    public int getSramSize() {
        return this.sramSize;
    }

    public int getRomSize() {
        return this.romSize;
    }

    public boolean hasCustomCoprocessor() {
        return (this.customType != SnesCustomCoprocessorType.UNKNOWN) ? true : false;
    }

    public SnesCustomCoprocessorType getCustomCoprocessor() {
        return this.customType;
    }

    public SnesCoprocessorType getSnesCoprocessor() {
        return this.coprocessorType;
    }

    public SnesMemoryConfig getMemoryConfig() {
        return this.memConfig;
    }

    public SnesRomSpeed getRomSpeed() {
        return this.speed;
    }

    public boolean hasAdditionalChips() {
        return this.addinChips;
    }

    public String getName() {
        return this.name;
    }

    public SnesRomHeaderOffset getRomType() {
        return this.type;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("ROM method = " + this.type + "\n");
        sb.append("Name = " + this.name + "\n");
        sb.append("Extra Chips = " + ((this.addinChips == false) ? "No" : "Yes") + "\n");
        sb.append("ROM Speed = " + this.speed + "\n");
        sb.append("Memory Config = " + this.memConfig + "\n");
        sb.append("Coprocessor Type = " + this.coprocessorType + "\n");
        sb.append("Custom Coprocessor = " + this.customType + "\n");
        sb.append("ROM Size = " + this.romSize + "b \n");
        sb.append("SRAM Size = " + this.sramSize + "b \n");
        sb.append("Region = " + this.region + "\n");
        sb.append("Developer ID = 0x" + String.format("%02X", this.developerId) + "\n");
        sb.append("ROM Version = " + this.romVersion + "\n");
        sb.append("Checksum = " + this.checksum + "\n");
        for (Map.Entry<SnesCpuVector, Integer> entry : this.vectors.entrySet()) {
            sb.append("CPU " + entry.getKey() + " Vector = " + String.format("%02X", entry.getValue()) + "\n");
        }

        return sb.toString();
    }
    
}
