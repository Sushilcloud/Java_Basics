public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        /*
        Introduction to java I/O
        Java I/O Stream manage data flow between a program and a source or destination , simplifying
        data handling from files ,networks etc

        Types of stream
            Input streams:
            Output Streams

        Input Streams:  Base class for reading bytes from a source (FileInputStreams)
        Output Streams: Base class for writing bytes to a destination (FileOutputStreams)
        Reader:         Base class for reading characters, suitabl for text data(FileReader)
        Writer:         Base class for writing characters to a destination(FileWriter)

        *****Byte Stream and Character Stream****

        ***Byte Stream***:
        Handle Binary Data: Byte Stream Process raw binary data, ideal for non-text file like
        images or videos.

        Use Cases:  Suitable for reading/ writing binary files or network communication at the byte
        level
        Classes:    InputStream and OutputStream are the base classes(ByteArrayInputStream and ByteArray
        OutputStream)

        DataHandling :  works with all data types without dealing with character encoding best for binary
        data

        *** Character Streams***
        Handles Textual Data:   Character Stream manage text data,working with 16-bit Unicode characters
        for proper text handling.

        Use Cases:  Best for text related tasks like reading user input or writing text files

        Classes:    Reader and Writer are the base classes ( BufferedReader, BufferedWriter for efficient text I/O)

        Data Handling:  Automatically handles character encoding and decoding for correct text processing



         */



    }
}