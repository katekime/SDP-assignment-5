import DeviceInterface.Device;

public class Light implements Device {
    private boolean isOn = false;

    @Override
    public void operate() {
        if (!isOn) {
            System.out.println("Light: Turning on.Setting to standard brightness.");
            isOn = true;
        } else {
            System.out.println("Light:Already on");
        }
    }

    public void dim() {
        System.out.println("Light: Dimming effect activated");
    }

    public void turnOff() {
        System.out.println("Light: Turning off");
        isOn = false;
    }
}
