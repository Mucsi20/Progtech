package Model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

final class Level {

    private static final int GRID_SIZE = 64;


    public Level(String levelPath) throws IOException {
        buildLevel(levelPath);
    }

    boolean isCleared() {
        return false;
        //to be implemented!
    }
    private void buildLevel(String levelPath){
        //to be implemented!
    }
}
