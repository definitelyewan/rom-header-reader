package com.rom.headerreader;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import com.rom.headerreader.model.GbData;
import com.rom.headerreader.model.GbEnums.*;

import com.rom.headerreader.controller.GbParser;

public class GbParserTest extends TestCase{

    public static Test suite() {
        return new TestSuite( GbParserTest.class );
    }

    public void testGameBoyHeader() {

        GbData gd = null;
        try (GbParser gp = new GbParser("./src/test/resources/gb/tetris.gb")) {

            gd = gp.parse();

        } catch(Exception e) {
            assertFalse(true);
        }

        assertNotNull(gd);
        assertEquals(gd.getName(), "TETRIS");
        assertEquals(gd.getManufacturerCode(), "00000000");
        assertFalse(gd.hasColourExtension());
        assertEquals(gd.getNewLicenseeCode(), GbNewLicenseeCode.UNKNOWN);
        assertFalse(gd.hasSuperGameBoyExtension());
        assertEquals(gd.getCartridgeType(), GbCartridgeType.ROM_ONLY);
        assertEquals(gd.getRomSize(), 32000);
        assertEquals(gd.getRamSize(), 0);
        assertEquals(gd.getDestinationCode(), GbDestinationCode.JAPAN);
        assertEquals(gd.getOldLicenseeCode(), GbOldLicenseeCode.NINTENDO);
        assertEquals(gd.getRomVersion(), 1);
        assertEquals(gd.getHeaderChecksum(), 10);
        assertEquals(gd.getRomChecksum(), 48918);

    }


    public void testSuperGameBoyHeader() {
        GbData gd = null;
        try (GbParser gp = new GbParser("./src/test/resources/gb/pokemonred.sgb")) {

            gd = gp.parse();

        } catch(Exception e) {
            assertFalse(true);
        }

        assertNotNull(gd);
        assertEquals(gd.getName(), "POKEMON RED");
        assertEquals(gd.getManufacturerCode(), "00000000");
        assertFalse(gd.hasColourExtension());
        assertEquals(gd.getNewLicenseeCode(), GbNewLicenseeCode.NINTENDO);
        assertTrue(gd.hasSuperGameBoyExtension());
        assertEquals(gd.getCartridgeType(), GbCartridgeType.MBC3_RAM_BATTERY);
        assertEquals(gd.getRomSize(), 1024000);
        assertEquals(gd.getRamSize(), 32768);
        assertEquals(gd.getDestinationCode(), GbDestinationCode.OVERSEAS);
        assertEquals(gd.getOldLicenseeCode(), GbOldLicenseeCode.NEW_LICENSEE_CODE);
        assertEquals(gd.getRomVersion(), 0);
        assertEquals(gd.getHeaderChecksum(), 32);
        assertEquals(gd.getRomChecksum(), 59025);
    }
}
