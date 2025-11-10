package com.rom.headerreader.interfaces;

import com.rom.headerreader.errors.ParseHeaderException;

public interface RomParser {

    Object parse() throws ParseHeaderException;
    boolean validMagic();
}