package com.rom.headerreader;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import com.rom.headerreader.controller.SnesParser;
import com.rom.headerreader.model.SnesData;
import com.rom.headerreader.model.SnesEnums.*;

public class SnesParserTest extends TestCase{
    
    public static Test suite() {
        return new TestSuite( SnesParserTest.class );
    }

    public static void testSnesLoROM() {

        SnesData sd = null;
        try (SnesParser sp = new SnesParser("./src/test/resources/snes/starfox.LoROM")) {

            sd = sp.parse();

        } catch (Exception e) {
            assertTrue(false);
        }

        assertNotNull(sd);
        assertEquals(sd.getRomType(), SnesRomHeaderOffset.LOROM);
        assertEquals(sd.getName(), "STAR FOX             ");
        assertEquals(sd.hasAdditionalChips(), false);
        assertEquals(sd.getRomSpeed(), SnesRomSpeed.SLOWROM);
        assertEquals(sd.getMemoryConfig(), SnesMemoryConfig.ROM_COPROCESSOR);
        assertEquals(sd.getSnesCoprocessor(), SnesCoprocessorType.SUPERFX);
        assertFalse(sd.hasCustomCoprocessor());
        assertEquals(sd.getRomSize(), 1048576);
        assertEquals(sd.getSramSize(), 1024);
        assertEquals(sd.getRegion(), SnesRegion.NORTH_AMERICA);
        assertEquals(sd.getDeveloperId(), 0x01);
        assertEquals(sd.getRomVersion(), 2);
        assertEquals(sd.getChecksum(), 12537);
        assertFalse(sd.isChecksumCorrupt());
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_COP), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_BAK), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_ABORT), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_NMI), 0x801);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_IRQ), 0xc01);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_COP), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_ABORT), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_RESET), 0x9cff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_IRQ_BRK), 0x9eff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_NMI), 0x9eff);

    }

    public static void testSnesHiROM() {
        
        SnesData sd = null;
        
        try (SnesParser sp = new SnesParser("./src/test/resources/snes/chronotrigger.HiROM")) {

            sd = sp.parse();

        } catch (Exception e) {
            assertTrue(false);
        }

        assertNotNull(sd);
        assertEquals(sd.getRomType(), SnesRomHeaderOffset.HIROM);
        assertEquals(sd.getName(), "CHRONO TRIGGER       ");
        assertEquals(sd.hasAdditionalChips(), false);
        assertEquals(sd.getRomSpeed(), SnesRomSpeed.FASTROM);
        assertEquals(sd.getMemoryConfig(), SnesMemoryConfig.ROM_RAM_BATTERY);
        assertEquals(sd.getSnesCoprocessor(), SnesCoprocessorType.UNKNOWN);
        assertFalse(sd.hasCustomCoprocessor());
        assertEquals(sd.getRomSize(), 4194304);
        assertEquals(sd.getSramSize(), 8192);
        assertEquals(sd.getRegion(), SnesRegion.NORTH_AMERICA);
        assertEquals(sd.getDeveloperId(), 0x33);
        assertEquals(sd.getRomVersion(), 1);
        assertEquals(sd.getChecksum(), 35960);
        assertFalse(sd.isChecksumCorrupt());
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_COP), 0xffff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_BAK), 0x18ff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_ABORT), 0xffff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_NMI), 0x10ff);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_IRQ), 0x14ff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_COP), 0x18ff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_ABORT), 0xffff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_RESET), 0xff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_NMI), 0xffff);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_IRQ_BRK), 0xffff);

    }

    public static void testSnesExHiROM() {
        
        SnesData sd = null;
        
        try (SnesParser sp = new SnesParser("./src/test/resources/snes/talesofphantasia.ExHiROM")) {

            sd = sp.parse();

        } catch (Exception e) {
            assertTrue(false);
        }

        assertNotNull(sd);
        assertEquals(sd.getRomType(), SnesRomHeaderOffset.EXHIROM);
        assertEquals(sd.getName(), "TALES OF PHANTASIA   ");
        assertEquals(sd.hasAdditionalChips(), false);
        assertEquals(sd.getRomSpeed(), SnesRomSpeed.FASTROM);
        assertEquals(sd.getMemoryConfig(), SnesMemoryConfig.ROM_RAM_BATTERY);
        assertEquals(sd.getSnesCoprocessor(), SnesCoprocessorType.UNKNOWN);
        assertFalse(sd.hasCustomCoprocessor());
        assertEquals(sd.getRomSize(), 8388608);
        assertEquals(sd.getSramSize(), 8192);
        assertEquals(sd.getRegion(), SnesRegion.JAPAN);
        assertEquals(sd.getDeveloperId(), 0x33);
        assertEquals(sd.getRomVersion(), 1);
        assertEquals(sd.getChecksum(), 22396);
        assertFalse(sd.isChecksumCorrupt());
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_COP), 0x2f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_BAK), 0x2f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_ABORT), 0x2f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_NMI), 0x12f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.NATIVE_IRQ), 0x16f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_COP), 0x2f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_ABORT), 0x2f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_RESET), 0x1af0);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_NMI), 0x12f0);
        assertEquals(sd.getCpuVector(SnesCpuVector.EMU_IRQ_BRK), 0x16f0);


    }
}
