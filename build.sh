mvn compile
mvn package
java -cp target/rom-header-reader-1.0-SNAPSHOT.jar com.rom.headerreader.App ./src/test/resources/nds/mariokart.nds ./src/test/resources/nds/starfy.nds