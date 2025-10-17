import Decorators.DeviceDecorator;
import DeviceInterface.Device;

public class SmartHomeFacade {
    private Light basicLight;
    private MusicSystem basicMusic;
    private SprinklerSystem basicSprinkler;
    private SecurityCamera basicCamera;
    private Device decoratedLight;
    private Device decoratedCamera;

    public SmartHomeFacade(Light light, Device decoratedLight, MusicSystem music, SprinklerSystem sprinkler, SecurityCamera camera, Device decoratedCamera) {
        this.basicLight = light;
        this.decoratedLight = decoratedLight;
        this.basicMusic = music;
        this.basicSprinkler = sprinkler;
        this.basicCamera = camera;
        this.decoratedCamera = decoratedCamera;
    }
    public void activateNightMode() {
        System.out.println("Night Mode Activated");
        basicLight.turnOff();
        basicSprinkler.activateDripMode();
        decoratedCamera.operate();
        basicMusic.turnOff();
    }

    public void startPartyMode() {
        System.out.println("Party Mode Started");
        decoratedLight.operate();
        basicLight.dim();
        basicMusic.playPartyMusic();
        basicSprinkler.turnOff();
        basicCamera.stopRecording();
    }

    public void leaveHome() {
        System.out.println("'I leave' mode is activated");
        basicLight.turnOff();
        basicMusic.turnOff();
        basicSprinkler.turnOff();
        decoratedCamera.operate();
    }
}
