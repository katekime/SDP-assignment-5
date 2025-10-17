import DeviceInterface.Device;

public class SprinklerSystem implements Device {
    @Override
    public void operate() {
        System.out.println("SprinklerSystem:Activating for general lawn watering");
    }

    public void activateDripMode() {
        System.out.println("SprinklerSystem:Switching to Eco Mode");
    }

    public void turnOff() {
        System.out.println("SprinklerSystem: System powered down");
    }
}
