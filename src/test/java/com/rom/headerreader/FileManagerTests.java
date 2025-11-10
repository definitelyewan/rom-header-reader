package com.rom.headerreader;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.rom.headerreader.utilities.FileManager;

public class FileManagerTests extends TestCase{

    public static Test suite() {

        return new TestSuite( FileManagerTests.class );
    }

    public void testReadFile() {

        try {
            
            int s = 16;
            FileManager fm = new FileManager("./src/test/resources/nes/supermariobros.ines");
            byte[] data = fm.readFile(s);

            File f = new File("./src/test/resources/nes/supermariobros.ines");
            byte[] buffer = new byte[s];
            FileInputStream fis = new FileInputStream(f);
            int bytesRead = fis.read(buffer, 0, s);
            fis.close();

            assertEquals(s, bytesRead);

            for (int i = 0; i < s; i++) {
                assertEquals(data[i], buffer[i]);
            }

        } catch (IOException e) {
            assertTrue(false);
        }
        
    }

    public void testWriteFile() {
        try {
            int s = 16;
            FileManager fm = new FileManager("./src/test/resources/nes/legendofzelda.nes2");
            
            fm.writeFile("./src/test/resources/tmp", s);

            File f = new File("./src/test/resources/tmp");

            assertTrue(f.exists());
            assertTrue(f.delete());
            
        } catch (IOException e) {
            assertTrue(false);
        }
    }

}
