package com.rom.headerreader;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import com.rom.headerreader.controller.NesParser;
import com.rom.headerreader.model.NesData;
import com.rom.headerreader.model.NesEnums.*;

public class NesParserTest extends TestCase{

    public static Test suite() {
        return new TestSuite( NesParserTest.class );
    }


    public void testINES() {

        NesData nd = null;
        try (NesParser np = new NesParser("./src/test/resources/nes/supermariobros.ines")) {

            nd = np.parse();

        } catch (Exception e) {
            assertTrue(false);
        }

        assertNotNull(nd);
        assertEquals(nd.getFormat(), NesHeader.INES);
        assertEquals(nd.getPRGROMSize(), 0b00000010 * 16 * 1024);
        assertEquals(nd.getCHRROMSize(), 0b00000001 * 8 * 1024);
        assertEquals(nd.getMapperNumber(), 0b00000000);
        assertEquals(nd.getNametableAlignment(), "Horizontal");
        assertFalse(nd.hasPersistentMemory());
        assertFalse(nd.hasTrainer());
        assertFalse(nd.hasAltNametableLayout());
        assertFalse(nd.isVsSystem());
        assertEquals(nd.getPGRRAMSize(), 0b00000000);
        assertEquals(nd.getTvSystem(), NesTvSystem.NTSC_NES);
        

    }

    public void testNES2() {

        NesData nd = null;

        try (NesParser np = new NesParser("./src/test/resources/nes/legendofzelda.nes2")) {

            nd = np.parse();

        } catch (Exception e) {
            assertTrue(false);
        }

        assertNotNull(nd);
        assertEquals(nd.getFormat(), NesHeader.NES2);
        assertEquals(nd.getPRGROMSize(),0b000000001000 * 16 * 1024);
        assertEquals(nd.getCHRROMSize(), 0b000000000000 * 8 * 1024);
        assertEquals(nd.getMapperNumber(), 0b000000000001);
        assertEquals(nd.getNametableAlignment(), "Vertical");
        assertTrue(nd.hasPersistentMemory());
        assertFalse(nd.hasTrainer());
        assertFalse(nd.hasAltNametableLayout());
        assertTrue(nd.isStandardNes());
        assertEquals(nd.getSubMapperNumber(), 0b0000);
        assertEquals(nd.getPGRRAMSize(), 0b0000);
        assertEquals(nd.getPRGNVRAMSize(), 64 << 0b0111);
        assertEquals(nd.getCHRRAMSize(), 64 << 0b0111);
        assertEquals(nd.getCHRNVRAMSize(), 0b0000);
        assertEquals(nd.getTvSystem(), NesTvSystem.NTSC_NES);
        assertEquals(nd.getPPUType(), NesVsPPUType.UNKNOWN);
        assertEquals(nd.getHardwareType(), NesVsHardwareType.UNKNOWN);
        assertEquals(nd.getExtendedConsoleType(), NesExtendedConsoleType.UNKNOWN);
        assertEquals(nd.getMiscROM(), 0);
        assertEquals(nd.getExpansionDevice(), NesExpansionDeviceType.STANDARD_CONTROLLERS);

        
        

    }
}
