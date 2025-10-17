package Decorators;

import DeviceInterface.Device;

public class VoiceControlDecorator extends DeviceDecorator{
    public VoiceControlDecorator(Device device) {
        super(device);
    }

    public void executeVoiceCommand(String command) {
        System.out.println("Executing command: '" + command + "'");
        if (command.contains("turn on") || command.contains("activate")) {
            super.operate();
        } else {
            System.out.println("Command not recognized or feature unsupported");
        }
    }

    @Override
    public void operate() {
        System.out.println("Voice control is activated");
        super.operate();
    }
}
