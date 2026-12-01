package Polymorphism;

class Sports{
    void play(){
        System.out.println("playing");
    }
}

class Football extends Sports{
    @Override
    void play() {
        System.out.println("playing football");
    }
}

class Basketball extends Sports{
    @Override
    void play() {
        System.out.println("playing basket ball");
    }
}

class Rugby extends Sports{
    @Override
    void play() {
        System.out.println("playing rugby");
    }
}

public class Q05_Sports {
    public static void main(String[] args){
        Sports s = new Sports();
        s.play();
        Football f = new Football();
        f.play();
        Basketball b = new Basketball();
        b.play();
        Rugby r = new Rugby();
        r.play();
    }
}
