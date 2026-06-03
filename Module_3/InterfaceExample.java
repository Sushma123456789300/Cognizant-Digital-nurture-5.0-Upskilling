interface Playable {

    // Abstract method (no body)
    void play();
}

// Guitar class implementing Playable
class Guitar implements Playable {

    @Override
    public void play() {
        System.out.println("Playing the Guitar 🎸");
    }
}

// Piano class implementing Playable
class Piano implements Playable {

    @Override
    public void play() {
        System.out.println("Playing the Piano 🎹");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {

        // Object of Guitar
        Playable guitar = new Guitar();
        guitar.play();

        // Object of Piano
        Playable piano = new Piano();
        piano.play();
    }
}