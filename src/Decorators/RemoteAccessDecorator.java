package Decorators;

import DeviceInterface.Device;

public class RemoteAccessDecorator extends DeviceDecorator{
    public RemoteAccessDecorator(Device device) {
        super(device);
    }

    public void remoteOperate() {
        System.out.println("Initiating remote operation");
        super.operate();
    }

    @Override
    public void operate() {
        System.out.println("Establishing secure connection for remote control.");
        super.operate();
    }
}
