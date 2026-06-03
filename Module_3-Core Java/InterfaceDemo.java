// Task 19: Define an interface Playable with a method play().

interface Playable {
    void play();
}

class Guitar implements Playable {

    public void play() {
        System.out.println("Playing Guitar 🎸");
    }
}

class Piano implements Playable {

    public void play() {
        System.out.println("Playing Piano 🎹");
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        Playable g = new Guitar();
        Playable p = new Piano();

        // calling methods
        g.play();
        p.play();
    }
}
