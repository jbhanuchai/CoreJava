package Abstraction.q09;

abstract class Instrument {
    abstract void play();
    abstract void tune();
}
class Glockenspiel extends Instrument {
    @Override
    public void play() {
        System.out.println("Glockenspiel is played with mallets");
    }
    @Override
    public void tune() {
        System.out.println("Glockenspiel bars are tuned to notes");
    }
}
class Violin extends Instrument {
    @Override
    public void play() {
        System.out.println("Violin is played with a bow");
    }
    @Override
    public void tune() {
        System.out.println("Violin strings are tuned with pegs");
    }
}

public class Q09_Instrument {
    public static void main(String[] args) {
        Instrument glockenspiel = new Glockenspiel();
        glockenspiel.play();
        glockenspiel.tune();
        Instrument violin = new Violin();
        violin.play();
        violin.tune();
    }
}
