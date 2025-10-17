import DeviceInterface.Device;

public class SecurityCamera implements Device {
    @Override
    public void operate() {
        System.out.println("SecurityCamera:Starting recording and motion detection");
    }

    public void stopRecording() {
        System.out.println("SecurityCamera:Stopping recording");
    }
}
