package com.rom.headerreader;

import com.rom.headerreader.controller.GbaParser;
import com.rom.headerreader.model.GbaData;
import com.rom.headerreader.model.GbaEnums.GbaDestination;
import com.rom.headerreader.model.GbaEnums.GbaUniqueCode;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class GbaParserTest extends TestCase {

    public static Test suite() {
        return new TestSuite( GbaParserTest.class );
    }


    public void testGbaHeader1() {
        GbaData gd = null;
        try (GbaParser gp = new GbaParser("./src/test/resources/gba/pokemonfirered.gba")) {

            gd = gp.parse();

        } catch(Exception e) {
            assertFalse(true);
        }

        assertNotNull(gd);
        assertEquals(gd.getName(), "POKEMON FIRE");
        assertEquals(gd.getUniqueCode(), GbaUniqueCode.NEWER_TITLE);
        assertEquals(gd.getShortName(), "PR");
        assertEquals(gd.getDestination(), GbaDestination.USA_ENGLISH);
        assertEquals(gd.getMaker(), "01");
        assertEquals(gd.getMainUnitCode(), 0x00);
        assertFalse(gd.isDebug());
        assertEquals(gd.getVersion(), 0);
        assertEquals(gd.getChecksum(), 104);

    }


    public void testGbaHeader2() {
        GbaData gd = null;
        try (GbaParser gp = new GbaParser("./src/test/resources/gba/kirbyandtheamazingmirror.gba")) {

            gd = gp.parse();

        } catch(Exception e) {
            assertFalse(true);
        }
        assertNotNull(gd);
        assertEquals(gd.getName(), "AGB KIRBY AM");
        assertEquals(gd.getUniqueCode(), GbaUniqueCode.NEWER_TITLE);
        assertEquals(gd.getShortName(), "8K");
        assertEquals(gd.getDestination(), GbaDestination.USA_ENGLISH);
        assertEquals(gd.getMaker(), "01");
        assertEquals(gd.getMainUnitCode(), 0x00);
        assertFalse(gd.isDebug());
        assertEquals(gd.getVersion(), 0);
        assertEquals(gd.getChecksum(), 205);
    }


// Kirby and the Amazing Mirror
// Game Title = AGB KIRBY AM
// Unique Code = NEWER_TITLE
// Short Name = 8K
// Destination = USA_ENGLISH
// Maker Code = 01
// Main Unit Code = 0
// Debug Enabled = No
// Software Version = 0
// Checksum = 205
}
