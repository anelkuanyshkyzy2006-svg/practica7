import java.util.*;

interface Command {
    void execute();
    void undo();
}

class Light {
    void on() { System.out.println("Свет включен"); }
    void off() { System.out.println("Свет выключен"); }
}

class Door {
    void open() { System.out.println("Дверь открыта"); }
    void close() { System.out.println("Дверь закрыта"); }
}

class Music {
    void play() { System.out.println("Музыка включена"); }
    void stop() { System.out.println("Музыка выключена"); }
}

class AirConditioner {
    void start() { System.out.println("Кондиционер включен"); }
    void stop() { System.out.println("Кондиционер выключен"); }
}

class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class DoorOpenCommand implements Command {
    private Door door;
    public DoorOpenCommand(Door door) { this.door = door; }
    public void execute() { door.open(); }
    public void undo() { door.close(); }
}

class DoorCloseCommand implements Command {
    private Door door;
    public DoorCloseCommand(Door door) { this.door = door; }
    public void execute() { door.close(); }
    public void undo() { door.open(); }
}

class MusicPlayCommand implements Command {
    private Music music;
    public MusicPlayCommand(Music music) { this.music = music; }
    public void execute() { music.play(); }
    public void undo() { music.stop(); }
}

class MusicStopCommand implements Command {
    private Music music;
    public MusicStopCommand(Music music) { this.music = music; }
    public void execute() { music.stop(); }
    public void undo() { music.play(); }
}

class AirConditionerOnCommand implements Command {
    private AirConditioner ac;
    public AirConditionerOnCommand(AirConditioner ac) { this.ac = ac; }
    public void execute() { ac.start(); }
    public void undo() { ac.stop(); }
}

class AirConditionerOffCommand implements Command {
    private AirConditioner ac;
    public AirConditionerOffCommand(AirConditioner ac) { this.ac = ac; }
    public void execute() { ac.stop(); }
    public void undo() { ac.start(); }
}

class RemoteControl {
    private Command command;
    private Stack<Command> history = new Stack<>();
    public void setCommand(Command command) { this.command = command; }
    public void pressButton() {
        command.execute();
        history.push(command);
    }
    public void pressUndo() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            last.undo();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        Door door = new Door();
        Music music = new Music();
        AirConditioner ac = new AirConditioner();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command doorOpen = new DoorOpenCommand(door);
        Command doorClose = new DoorCloseCommand(door);
        Command musicPlay = new MusicPlayCommand(music);
        Command musicStop = new MusicStopCommand(music);
        Command acOn = new AirConditionerOnCommand(ac);
        Command acOff = new AirConditionerOffCommand(ac);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightOn);
        remote.pressButton();
        remote.pressUndo();

        remote.setCommand(doorOpen);
        remote.pressButton();
        remote.pressUndo();

        remote.setCommand(musicPlay);
        remote.pressButton();
        remote.pressUndo();

        remote.setCommand(acOn);
        remote.pressButton();
        remote.pressUndo();

        remote.setCommand(lightOff);
        remote.pressButton();

        remote.setCommand(doorClose);
        remote.pressButton();

        remote.setCommand(musicStop);
        remote.pressButton();

        remote.setCommand(acOff);
        remote.pressButton();
    }
}

