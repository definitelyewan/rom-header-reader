package com.rom.headerreader.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileManager {

    private File file;

    /**
     * Constructor for FileManager
     * @param filePath
     * @throws FileNotFoundException
     */
    public FileManager(String filePath) throws FileNotFoundException{
        
        this.file = new File(filePath);

        if (!file.exists()) {
            throw new FileNotFoundException("File does not exist : " + file.getPath());
        }

    }

    /**
     * Reads the managed file in its entirety
     * @return byte[]
     * @throws IOException
     */
    public byte[] readFile() throws IOException{
        return this.readFile(this.size());
    }

    /**
     * Reads size bytes of the managed file
     * @param size
     * @return byte[]
     * @throws IOException
     */
    public byte[] readFile(int size) throws IOException {
        
        byte[] buffer = new byte[size];

        if (size > this.size()) {
            throw new IOException("File is smaller than requested bytes");
        }

        try (FileInputStream fis = new FileInputStream(this.file)) {
            int bytesRead = fis.read(buffer, 0, size);

            if (bytesRead < size) {
                throw new IOException("File is smaller than requested bytes");
            }
        }

        return buffer;
    }

    /**
     * Reads from start index to end index of the managed file
     * @param start
     * @param end
     * @throws IOException
     */
    public byte[] readFile(int start, int end) throws IOException {

        if (end > this.size()) {
            throw new IOException("File is smaller than requested bytes");
        }

        int size = end - start;
        byte[] buffer = new byte[size];

        try (FileInputStream fis = new FileInputStream(this.file)) {
            
            fis.skip(start);
            
            int bytesRead = fis.read(buffer, 0, size);

            if (bytesRead < size) {
                throw new IOException("File is smaller than requested bytes");
            }
        }

        return buffer;
    }


    /**
     * Writes size bytes back to the managed file path
     * @param size
     * @throws IOException
     */
    public void writeFile(int size) throws IOException{
        this.writeFile(this.file.getPath(), size);
    }

    /**
     * Writes size bytes from the managed file to filePath
     * @param filePath
     * @param size
     * @throws IOException
     */
    public void writeFile(String filePath, int size) throws IOException{

        File newFile = new File(filePath);

        if (!newFile.exists()) {
            newFile.createNewFile();
        }
        if (!newFile.canWrite()) {
            throw new IOException("Cannot write file : " + filePath);
        }

        byte[] buffer = this.readFile(size);

        try (FileOutputStream fos = new FileOutputStream(newFile)) {
            fos.write(buffer, 0, size);
        }


    }

    /**
     * Returns the size of the managed file
     * @return
     * @throws IOException
     */
    public int size() throws IOException {

        if (!file.canRead()) {
            throw new IOException("File cannot be read : " + file.getPath());
        }

        return (int) file.length();
    }
}