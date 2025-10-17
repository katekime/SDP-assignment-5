package Decorators;

import DeviceInterface.Device;

public class EnergySavingDecorator extends DeviceDecorator {
    public EnergySavingDecorator(Device device) {
        super(device);
    }

    private void optimizePower() {
        System.out.println("Optimizing power consumption for the device");
    }

    @Override
    public void operate() {
        optimizePower();
        super.operate();
    }
}
