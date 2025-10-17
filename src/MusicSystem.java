import DeviceInterface.Device;

public class MusicSystem implements Device {
    @Override
    public void operate() {
        System.out.println("MusicSystem:Playing soothing background music");
    }

    public void playPartyMusic() {
        System.out.println("MusicSystem:Playing upbeat party playlist at high volume");
    }

    public void turnOff() {
        System.out.println("MusicSystem:Powered down");
    }
}
