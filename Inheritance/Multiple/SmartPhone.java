package Inheritance.Multiple;

class SmartPhone implements Camera, MusicPlayer{
    
    public void takePhoto() {
        System.out.println("Taking a Photo");
    }

    public void playMusic() {
        System.out.println("Playing a Music");
        
    }
}
