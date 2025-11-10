package com.rom.headerreader;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

import com.rom.headerreader.controller.NdsParser;
import com.rom.headerreader.model.NdsData;
import com.rom.headerreader.view.RomDisplay;



public class App
{    


    // public static void overwriteBytes(String filePath, byte value) throws IOException {
    //     try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw")) {
    //         long limit = 4;
    //         for (long i = 0; i < limit && i < raf.length(); i++) {
    //             raf.seek(i);
    //             raf.write(value);
    //         }
    //     }
    // }

    // public static void removeBytesAboveAddress(String filePath, int address) throws IOException {
    //     File file = new File(filePath);
    //     try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
    //         byte[] data = new byte[address];
    //         raf.readFully(data);
    //         try (FileOutputStream fos = new FileOutputStream(file, false)) {
    //             fos.write(data);
    //         }
    //     }
    // }

    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            RomDisplay.display(args[i]);
        }
    }
}
