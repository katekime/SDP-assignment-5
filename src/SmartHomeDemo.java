import Decorators.EnergySavingDecorator;
import Decorators.RemoteAccessDecorator;
import Decorators.VoiceControlDecorator;
import DeviceInterface.Device;

import java.util.Scanner;

public class SmartHomeDemo {
    public static void main(String[] args) {
        System.out.println("Starting SmartHomeDemo");
        Light livingRoomLight = new Light();
        Device lightWithEnergy = new EnergySavingDecorator(livingRoomLight);
        VoiceControlDecorator decoratedLight = new VoiceControlDecorator(lightWithEnergy);

        MusicSystem kitchenMusic = new MusicSystem();
        RemoteAccessDecorator decoratedMusic = new RemoteAccessDecorator(kitchenMusic);

        SprinklerSystem lawnSprinkler = new SprinklerSystem();

        SecurityCamera drivewayCamera = new SecurityCamera();
        Device cameraWithEnergy = new EnergySavingDecorator(drivewayCamera);
        Device decoratedCamera = new RemoteAccessDecorator(cameraWithEnergy);

        decoratedLight.executeVoiceCommand("System, turn on the light.");

        decoratedMusic.remoteOperate();

        SmartHomeFacade homeFacade = new SmartHomeFacade(livingRoomLight, decoratedLight, kitchenMusic, lawnSprinkler, drivewayCamera, decoratedCamera);

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("Enter the mode of home: ");
            System.out.println("1: Activate Night Mode");
            System.out.println("2: Activate Party Mode");
            System.out.println("3: Activate 'I am Leave' mode)");
            System.out.println("0: Exit");
            System.out.print("Your choise: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        homeFacade.activateNightMode();
                        break;
                    case 2:
                        homeFacade.startPartyMode();
                        break;
                    case 3:
                        homeFacade.leaveHome();
                        break;
                    case 0:
                        System.out.println("BYE");
                        break;
                    default:
                        System.out.println("There is only 1,2,3 chooses");
                }
            } else {
                System.out.println("Invalid prompt");
                scanner.next();
            }
        }
        scanner.close();
    }
}