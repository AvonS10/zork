package io.muzoo.ssc;

import java.util.ArrayList;
import java.util.List;

public class RecordingOutput implements GameOutput{
    private final List<String> lines = new ArrayList<>();

    @Override
    public void println(String message){
        lines.add(message);
    }

    List<String> lines(){
        return lines;
    }
}
