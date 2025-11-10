package com.rom.headerreader.view;

import com.rom.headerreader.controller.*;
import com.rom.headerreader.model.*;
import com.rom.headerreader.model.GbEnums.GbOldLicenseeCode;
import com.rom.headerreader.model.NdsEnums.NdsArm;
import com.rom.headerreader.model.NdsEnums.NdsDebug;
import com.rom.headerreader.model.NdsEnums.NdsFile;
import com.rom.headerreader.model.NdsEnums.NdsSecureArea;
import com.rom.headerreader.model.NesEnums.NesConsoleType;
import com.rom.headerreader.model.NesEnums.NesExpansionDeviceType;
import com.rom.headerreader.model.NesEnums.NesExtendedConsoleType;
import com.rom.headerreader.model.NesEnums.NesHeader;
import com.rom.headerreader.model.NesEnums.NesTvSystem;
import com.rom.headerreader.model.NesEnums.NesVsHardwareType;
import com.rom.headerreader.model.NesEnums.NesVsPPUType;
import com.rom.headerreader.model.SnesEnums.SnesCoprocessorType;
import com.rom.headerreader.model.SnesEnums.SnesCpuVector;

public class RomDisplay {

    

    public static void display(String filePath) {

        System.out.println("Rom Data From " + filePath);

        // try nes
        try (NesParser np = new NesParser(filePath)) {

            NesData nd = np.parse();    
            RomDisplay.nes(nd);
            return;
            
        } catch(Exception e) {
            
        }

        // try snes
        try (SnesParser sp = new SnesParser(filePath)) {

            SnesData sd = sp.parse();    
            RomDisplay.snes(sd);
            return;
            
        } catch(Exception e) {
    
        }

        // try gb
        try (GbParser gp = new GbParser(filePath)) {

            GbData gd = gp.parse();    
            RomDisplay.gb(gd);
            return;
            
        } catch(Exception e) {

        }

        // try gba
        try (GbaParser gp = new GbaParser(filePath)) {

            GbaData gd = gp.parse();    
            RomDisplay.gba(gd);
            return;
            
        } catch(Exception e) {

        }

        // try nds
        try (NdsParser np = new NdsParser(filePath)) {

            NdsData nd = np.parse();    
            RomDisplay.nds(nd);
            return;
            
        } catch(Exception e) {
            
        }

    }

    public static void nds(NdsData nd) {
        int alignment = 30;

        System.out.printf("%-" + alignment + "s %s\n", "Game Title:", nd.getGameTitle());
        System.out.printf("%-" + alignment + "s %s\n", "Unique Code:", nd.getUniqueCode());
        System.out.printf("%-" + alignment + "s %s\n", "Short Name:", nd.getShortTitle());
        System.out.printf("%-" + alignment + "s %s\n", "Destination:", nd.getDestination());       
        System.out.printf("%-" + alignment + "s %s\n", "Unit Code:", nd.getUnitCode());   
        System.out.printf("%-" + alignment + "s %x\n", "Maker Code:", nd.getMakerCode()); 
        System.out.printf("%-" + alignment + "s %d\n", "Encryption Seed:", nd.getEncryptionSeed()); 
        System.out.printf("%-" + alignment + "s %d\n", "Device Capacity:", nd.getDeviceCapacity()); 
        System.out.printf("%-" + alignment + "s %s\n", "Region:", nd.getRegion()); 
        System.out.printf("%-" + alignment + "s %d\n", "Software Version:", nd.getSoftwareVersion());
        System.out.printf("%-" + alignment + "s %s\n", "Auto Start:", nd.hasAutoStart() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %d\n", "ARM9 Rom Offset:", nd.getArmVector(NdsArm.ARM9_ROM_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "ARM9 Entry Address:", nd.getArmVector(NdsArm.ARM9_ENTRY_ADDRESS));
        System.out.printf("%-" + alignment + "s %d\n", "ARM9 Ram Address:", nd.getArmVector(NdsArm.ARM9_RAM_ADDRESS));
        System.out.printf("%-" + alignment + "s %d\n", "ARM9 Size:", nd.getArmVector(NdsArm.ARM9_SIZE));
        System.out.printf("%-" + alignment + "s %d\n", "ARM9 Auto Load List:", nd.getArmVector(NdsArm.ARM9_AUTO_LOAD_LIST));
        System.out.printf("%-" + alignment + "s %d\n", "ARM7 Rom Offset:", nd.getArmVector(NdsArm.ARM7_ROM_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "ARM7 Entry Address:", nd.getArmVector(NdsArm.ARM7_ENTRY_ADDRESS));
        System.out.printf("%-" + alignment + "s %d\n", "ARM7 Ram Address:", nd.getArmVector(NdsArm.ARM7_RAM_ADDRESS)); 
        System.out.printf("%-" + alignment + "s %d\n", "ARM7 Size:", nd.getArmVector(NdsArm.ARM7_SIZE)); 
        System.out.printf("%-" + alignment + "s %d\n", "ARM7 Auto Load List:", nd.getArmVector(NdsArm.ARM7_AUTO_LOAD_LIST));         
        System.out.printf("%-" + alignment + "s %d\n", "File Name Table Offset:", nd.getFileVector(NdsFile.FILE_NAME_TABLE_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "File Name Table Size:", nd.getFileVector(NdsFile.FILE_NAME_TABLE_SZIE));
        System.out.printf("%-" + alignment + "s %d\n", "File Allocation Table Offset:", nd.getFileVector(NdsFile.FILE_ALLOCATION_TABLE_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "File Allocation Table Size:", nd.getFileVector(NdsFile.FILE_ALLOCATION_TABLE_SIZE));
        System.out.printf("%-" + alignment + "s %d\n", "File Arm9 Overlay Offset:", nd.getFileVector(NdsFile.FILE_ARM9_OVERLAY_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "File Arom9 Overlay Size:", nd.getFileVector(NdsFile.FILE_ARM9_OVERLAY_SIZE));
        System.out.printf("%-" + alignment + "s %d\n", "File Arm7 Overlay Offset:", nd.getFileVector(NdsFile.FILE_ARM7_OVERLAY_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "File Arm7 Overlay Size:", nd.getFileVector(NdsFile.FILE_ARM7_OVERLAY_SIZE));
        System.out.printf("%-" + alignment + "s %d\n", "Key 1 Port Setting:", nd.getKey1PortSetting());
        System.out.printf("%-" + alignment + "s %d\n", "Normal Command Port Setting:", nd.getNormalCommandsPortSetting());
        System.out.printf("%-" + alignment + "s %ld\n", "Secure Area Checksum:", nd.getSecureArea(NdsSecureArea.CHECKSUM));
        System.out.printf("%-" + alignment + "s %ld\n", "Secure Area Delay:", nd.getSecureArea(NdsSecureArea.DELAY));
        System.out.printf("%-" + alignment + "s %ld\n", "Secure Area Disable:", nd.getSecureArea(NdsSecureArea.DISABLE));
        System.out.printf("%-" + alignment + "s %d\n", "Unused Rom Size:", nd.getUnusedRomSize());
        System.out.printf("%-" + alignment + "s %d\n", "Rom Header Size:", nd.getRomHeaderSize());
        System.out.printf("%-" + alignment + "s %d\n", "Nand Rom End:", nd.getNandEnd());
        System.out.printf("%-" + alignment + "s %d\n", "Nand Read/Write Start:", nd.getNandStart());
        System.out.printf("%-" + alignment + "s %d\n", "header Checksum:", nd.getHeaderChecksum());
        System.out.printf("%-" + alignment + "s %d\n", "NAME:", nd.getDebug(NdsDebug.ROM_OFFSET));
        System.out.printf("%-" + alignment + "s %d\n", "NAME:", nd.getDebug(NdsDebug.SIZE));
        System.out.printf("%-" + alignment + "s %d\n", "NAME:", nd.getDebug(NdsDebug.RAM_ADDRESS));


    }

    public static void gba(GbaData gba) {
        int alignment = 21;

        System.out.printf("%-" + alignment + "s %s\n", "Game Title:", gba.getName());
        System.out.printf("%-" + alignment + "s %s\n", "Unique Code:", gba.getUniqueCode());
        System.out.printf("%-" + alignment + "s %s\n", "Short Name:", gba.getShortName());
        System.out.printf("%-" + alignment + "s %s\n", "Maker Code:", gba.getMaker());
        System.out.printf("%-" + alignment + "s 0x%02X\n", "Main Unit Code:", gba.getMainUnitCode());
        System.out.printf("%-" + alignment + "s %s\n", "Debug Mode:", gba.isDebug() == true ? "Yes" : "No"); 
        System.out.printf("%-" + alignment + "s %d\n", "Software Version", gba.getVersion());
        System.out.printf("%-" + alignment + "s %d\n", "Checksum:", gba.getChecksum());          
        

    }

    /**
     * displays a gameboy rom
     * @param gb
     */
    public static void gb(GbData gb) {
        int alignment = 21;
        System.out.printf("%-" + alignment + "s %s\n", "Game Title:", gb.getName());
        System.out.printf("%-" + alignment + "s %s\n", "Manufacturer Code:", gb.getManufacturerCode());
        System.out.printf("%-" + alignment + "s %s\n", "Colour Extension:", gb.getColourExtension());

        if (gb.getOldLicenseeCode() == GbOldLicenseeCode.NEW_LICENSEE_CODE) {
            System.out.printf("%-" + alignment + "s %s\n", "Licensee Code:", gb.getNewLicenseeCode());
        } else {
            System.out.printf("%-" + alignment + "s %s\n", "Licensee Code:", gb.getOldLicenseeCode());
        }
        
        System.out.printf("%-" + alignment + "s %s\n", "Super Game Boy:", gb.hasSuperGameBoyExtension() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %s\n", "Cartridge Type:", gb.getCartridgeType());
        System.out.printf("%-" + alignment + "s %d bytes\n", "Rom Size:", gb.getRomSize());
        System.out.printf("%-" + alignment + "s %d bytes\n", "Ram Size:", gb.getRamSize());
        System.out.printf("%-" + alignment + "s %s\n", "Destination:", gb.getDestinationCode());
        System.out.printf("%-" + alignment + "s %d\n", "Rom Version:", gb.getRomVersion());     
        System.out.printf("%-" + alignment + "s %d\n", "Header Checksum:", gb.getHeaderChecksum());   
        System.out.printf("%-" + alignment + "s %d\n", "Rom Checksum:", gb.getRomChecksum());
        

    }

    /**
     * displays a snes rom
     * @param sd
     */
    public static void snes(SnesData sd) {
        int alignment = 21;

        System.out.printf("%-" + alignment + "s %s\n", "Format:", sd.getRomType());
        System.out.printf("%-" + alignment + "s %s\n", "Game Title:", sd.getName());
        System.out.printf("%-" + alignment + "s %s\n", "Extra Chips:", sd.hasAdditionalChips() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %s\n", "ROM Speed:", sd.getRomSpeed());
        System.out.printf("%-" + alignment + "s %s\n", "Memory Config:", sd.getMemoryConfig());
        System.out.printf("%-" + alignment + "s %s\n", "Coprocessor:", sd.getSnesCoprocessor());

        if (sd.getSnesCoprocessor() == SnesCoprocessorType.CUSTOM) {
            System.out.printf("%-" + alignment + "s %s\n", "Custom Coprocessor:", sd.getCustomCoprocessor());
        }

        System.out.printf("%-" + alignment + "s %d bytes\n", "ROM Size:", sd.getRomSize());
        System.out.printf("%-" + alignment + "s %d bytes\n", "SRAM Size:", sd.getSramSize());
        System.out.printf("%-" + alignment + "s %s\n", "Region:", sd.getRegion());
        System.out.printf("%-" + alignment + "s 0x%02x\n", "Developer ID:", sd.getDeveloperId());
        System.out.printf("%-" + alignment + "s %d\n", "ROM Version:", sd.getRomVersion());
        System.out.printf("%-" + alignment + "s %d\n", "Checksum:", sd.getChecksum());
        System.out.printf("%-" + alignment + "s %d\n", "CPU Native COP:", sd.getCpuVector(SnesCpuVector.NATIVE_COP));
        System.out.printf("%-" + alignment + "s %d\n", "CPU Native BAK:", sd.getCpuVector(SnesCpuVector.NATIVE_BAK));
        System.out.printf("%-" + alignment + "s %d\n", "CPU Native ABORT:", sd.getCpuVector(SnesCpuVector.NATIVE_ABORT));
        System.out.printf("%-" + alignment + "s %d\n", "CPU Native NMI:", sd.getCpuVector(SnesCpuVector.NATIVE_NMI));
        System.out.printf("%-" + alignment + "s %d\n", "CPU Native IRQ:", sd.getCpuVector(SnesCpuVector.NATIVE_IRQ));
        System.out.printf("%-" + alignment + "s %d\n", "CPU EMU COP:", sd.getCpuVector(SnesCpuVector.EMU_COP));
        System.out.printf("%-" + alignment + "s %d\n", "CPU EMU ABORT:", sd.getCpuVector(SnesCpuVector.EMU_ABORT));
        System.out.printf("%-" + alignment + "s %d\n", "CPU EMU NMI:", sd.getCpuVector(SnesCpuVector.EMU_NMI));
        System.out.printf("%-" + alignment + "s %d\n", "CPU EMU RESET:", sd.getCpuVector(SnesCpuVector.EMU_RESET));
        System.out.printf("%-" + alignment + "s %d\n", "CPU EMU IRQ/BAK:", sd.getCpuVector(SnesCpuVector.EMU_IRQ_BRK));

    }

    /**
     * displays a nes rom
     * @param nd
     */
    public static void nes(NesData nd) {
        int alignment = 21;
        System.out.printf("%-" + alignment + "s %s\n", "Format:", nd.getFormat());
        System.out.printf("%-" + alignment + "s %d bytes\n", "PRG ROM Size:", nd.getPRGROMSize());
        System.out.printf("%-" + alignment + "s %d bytes\n", "CHR ROM Size:", nd.getCHRROMSize());
        System.out.printf("%-" + alignment + "s %s\n", "Name Table Alignment:", nd.getNametableAlignment());
        System.out.printf("%-" + alignment + "s %s\n", "Persistent Memory:", nd.hasPersistentMemory() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %s\n", "Trainer:", nd.hasTrainer() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %s\n", "Alternate Name Table:", nd.hasAltNametableLayout() == true ? "Yes" : "No");
        System.out.printf("%-" + alignment + "s %s\n", "Mapper Number:", nd.getMapperNumber());
        System.out.printf("%-" + alignment + "s %s\n", "Mapper Sub Number:", nd.getSubMapperNumber());
        System.out.printf("%-" + alignment + "s %s\n", "TV Ststem:", nd.getTvSystem());
        System.out.printf("%-" + alignment + "s %d\n", "PRG RAM Size:", nd.getPGRRAMSize());

        if (nd.getFormat() != NesHeader.NES2) {
            return;
        }

        System.out.printf("%-" + alignment + "s %d bytes\n", "PRG NVRAM Size:", nd.getPRGNVRAMSize());
        System.out.printf("%-" + alignment + "s %d bytes\n", "CHR RAM Size:", nd.getCHRRAMSize());
        System.out.printf("%-" + alignment + "s %d bytes\n", "CHR NVRAM Size:", nd.getCHRNVRAMSize());

        if (nd.isVsSystem()) {
            System.out.printf("%-" + alignment + "s %s\n", "VS PPU Type:", nd.getPPUType());
            System.out.printf("%-" + alignment + "s %s\n", "VS Hardware Type:", nd.getHardwareType());
        }

        System.out.printf("%-" + alignment + "s %s\n", "Extended Console:", nd.getExtendedConsoleType());
        System.out.printf("%-" + alignment + "s %x\n", "Misc Rom:", nd.getMiscROM());


        if (nd.isExtendedConsole()) {
            System.out.printf("%-" + alignment + "s %s\n", "Extended Console:", nd.getExtendedConsoleType());
        }
    }

}
