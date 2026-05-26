package io.muzoo.ssc;

public class ConsoleOutput implements GameOutput {
    @Override
    public void println(String message){
        System.out.println(message);
    }
}
