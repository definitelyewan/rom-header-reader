package com.rom.headerreader.model;

public class NesData extends NesEnums{

    NesHeader format;

    private int PRGROMSize = 0;
    private int CHRROMSize = 0;
    private boolean nametableAlignment = false;
    private boolean persistentMemory = false;
    private boolean trainer = false;
    private boolean AltNametables = false;
    private int mapperNumber = 0;
    NesConsoleType consoleType = NesConsoleType.UNKNOWN;
    NesTvSystem tvSystem = NesTvSystem.UNKNOWN;
    private int PRGRAMSize = 0;

    // NES2 extension
    private int PRGNVRAMSize = 0;
    private int CHRRAMSize = 0;
    private int CHRNVRAMSize = 0;
    private NesVsPPUType vsPPU = NesVsPPUType.UNKNOWN;
    private NesVsHardwareType vsHardware = NesVsHardwareType.UNKNOWN;
    private NesExtendedConsoleType extendedConsole = NesExtendedConsoleType.UNKNOWN;
    private byte miscRom = 0x00;
    private NesExpansionDeviceType expansionDevice = NesExpansionDeviceType.UNKNOWN;
    private int subMapperNumber = 0;


    public NesData(int PRGROMSize, int CHRROMSize, boolean nametableAlignment, boolean persistentMemory, 
                    boolean trainer, boolean AltNametables, int mapperNumber, NesConsoleType consoleType, 
                    NesTvSystem tvSystem, int PRGRAMSize) {

        this.format = NesHeader.INES;
        this.PRGROMSize = PRGROMSize;
        this.CHRROMSize = CHRROMSize;
        this.nametableAlignment = nametableAlignment;
        this.persistentMemory = persistentMemory;
        this.trainer = trainer;
        this.AltNametables = AltNametables;
        this.mapperNumber = mapperNumber;
        this.consoleType = consoleType;
        this.tvSystem = tvSystem;
        this.PRGRAMSize = PRGRAMSize;

    }

    public NesData(int PRGROMSize, int CHRROMSize, boolean nametableAlignment, boolean persistentMemory, 
                    boolean trainer, boolean AltNametables, int mapperNumber, NesConsoleType consoleType, 
                    NesTvSystem tvSystem, int PRGRAMSize, int PRGNVRAMSize, int CHRRAMSize, int CHRNVRAMSize,
                    NesVsPPUType vsPPU, NesVsHardwareType vsHardware, NesExtendedConsoleType extendedConsole, 
                    byte miscRom, NesExpansionDeviceType expansionDevice, int subMapperNumber) {

        this.format = NesHeader.NES2;
        this.PRGROMSize = PRGROMSize;
        this.CHRROMSize = CHRROMSize;
        this.nametableAlignment = nametableAlignment;
        this.persistentMemory = persistentMemory;
        this.trainer = trainer;
        this.AltNametables = AltNametables;
        this.mapperNumber = mapperNumber;
        this.consoleType = consoleType;
        this.tvSystem = tvSystem;
        this.PRGRAMSize = PRGRAMSize;

        this.PRGNVRAMSize = PRGNVRAMSize;
        this.CHRRAMSize = CHRRAMSize;
        this.CHRNVRAMSize = CHRNVRAMSize;
        this.vsPPU = vsPPU;
        this.vsHardware = vsHardware;
        this.extendedConsole = extendedConsole;
        this.miscRom = miscRom;
        this.expansionDevice = expansionDevice;
    }

    public NesHeader getFormat() {
        return this.format;
    }

    public int getPRGROMSize() {
        return this.PRGROMSize;
    }

    public int getPGRRAMSize() {
        return this.PRGRAMSize;
    }

    public int getPRGNVRAMSize () {
        return this.PRGNVRAMSize;
    }

    public int getCHRROMSize() {
        return this.CHRROMSize;
    }

    public int getCHRRAMSize() {
        return this.CHRRAMSize;
    }

    public int getCHRNVRAMSize() {
        return this.CHRNVRAMSize;
    }

    public int getMapperNumber() {
        return this.mapperNumber;
    }

    public int getSubMapperNumber() {
        return this.subMapperNumber;
    }

    public String getNametableAlignment() {
        return ((this.nametableAlignment) ? "Horizontal" : "Vertical");
    }
    
    public boolean hasPersistentMemory() {
        return this.persistentMemory;
    }

    public boolean hasTrainer() {
        return this.trainer;
    }

    public boolean hasAltNametableLayout() {
        return this.AltNametables;
    }

    public NesConsoleType getConsoleType() {
        return this.consoleType;
    }

    public boolean isVsSystem() {
        return this.consoleType == NesConsoleType.VS_SYSTEM;
    }

    public boolean isStandardNes() {
        return this.consoleType == NesConsoleType.NES;
    }

    public boolean isPlayChoice10() {
        return this.consoleType == NesConsoleType.PLAYCHOICE;
    }

    public boolean isExtendedConsole() {
        return this.consoleType == NesConsoleType.EXTENDED;
    }

    public NesTvSystem getTvSystem() {
        return this.tvSystem;
    }

    public NesVsPPUType getPPUType() {
        return this.vsPPU;
    }

    public NesVsHardwareType getHardwareType() {
        return this.vsHardware;
    }

    public NesExtendedConsoleType getExtendedConsoleType() {
        return this.extendedConsole;
    }

    public byte getMiscROM() {
        return this.miscRom;
    }

    public NesExpansionDeviceType getExpansionDevice() {
        return this.expansionDevice;
    }


    @Override
    public String toString() {
        
        StringBuilder str = new StringBuilder();

        str.append("PRG-ROM Size = " + this.PRGROMSize + "\n");
        str.append("CHR-ROM Size = " + this.CHRROMSize + "\n");
        str.append("Name Table Alignment = " + (this.nametableAlignment ? "Horizontal" : "Vertical") + "\n");
        str.append("Persistent Memory = " + (this.persistentMemory ? "Present" : "Not Present") + "\n");
        str.append("Trainer = " + (this.trainer ? "Present between Header and PRG-ROM data" : "Not Present") + "\n");
        str.append("Alternative Nametables = " + (this.AltNametables ? "Yes" : "No") + "\n");
        str.append("Mapper Number = " + this.mapperNumber + "\n");

        if (format == NesHeader.NES2) {
            str.append("Sub Mapper Number = " + this.subMapperNumber + "\n");
        }

        str.append("Console Type = " + this.consoleType + "\n");
        str.append("Tv System = " + tvSystem + "\n");
        str.append("PRG-RAM Size/Shift = " + this.PRGRAMSize + "\n");

        if (format == NesHeader.NES2) {
            str.append("PRG-NVRAM/EEPROM = " + this.PRGNVRAMSize + "\n");
            str.append("CHR-RAM Size = " + this.CHRRAMSize + "\n");
            str.append("CHR-NVRAM size = " + this.CHRNVRAMSize + "\n");
            str.append("Vs. System PPU = " + this.vsPPU + "\n");
            str.append("Vs. Hardware Type = " + this.vsHardware + "\n");
            str.append("Extended Console Type = " + this.extendedConsole + "\n");
            str.append("Miscellaneous ROMs = " + this.miscRom + "\n");
            str.append("Expansion Device = " + this.expansionDevice + "\n");
 
        }

        return str.toString();
    }



}