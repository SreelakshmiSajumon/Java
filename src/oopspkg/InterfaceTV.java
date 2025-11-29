package oopspkg;


interface TVRemote {
   public void channelUp();
   public void channelDown();
   public void volUp();
   public void volDown();
}

// Smart TV Remote Interface extending TVRemote
interface SmartTVRemote extends TVRemote {
    void google();
    void youTube();
}

// TV class implementing SmartTVRemote
class TV implements SmartTVRemote {

  

    @Override
    public void channelUp() {
     
        System.out.println("Channel Up");
    }

    @Override
    public void channelDown() {

        System.out.println("Channel Down");
    }

    @Override
    public void volUp() {
        System.out.println("Volume Up");
    }

    @Override
    public void volDown() {
        System.out.println("Volume Down");
    }

    @Override
    public void google() {
        System.out.println("Google");
    }

    @Override
    public void youTube() {
        System.out.println("YouTube");
    }
}

// Main class
public class InterfaceTV {

    public static void main(String[] args) {
        TV myTV = new TV();

        myTV.channelUp();
        myTV.channelDown();
        myTV.volUp();
        myTV.volDown();
        myTV.google();
        myTV.youTube();
    }
}
