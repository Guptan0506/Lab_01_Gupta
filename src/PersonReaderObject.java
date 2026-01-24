import javax.swing.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PersonReaderObject {
    private final Path file;

    public PersonReaderObject(Path file) {
        this.file = file;
    }

}
