import java.util.*;

interface Command {
    void execute();
    void undo();
}

class Light {
    void on() { System.out.println("Свет включен"); }
    void off() { System.out.println("Свет выключен"); }
}

class AirConditioner {
    void start() { System.out.println("Кондиционер включен"); }
    void stop() { System.out.println("Кондиционер выключен"); }
}

class TV {
    void on() { System.out.println("Телевизор включен"); }
    void off() { System.out.println("Телевизор выключен"); }
}

class Music {
    void play() { System.out.println("Музыка играет"); }
    void stop() { System.out.println("Музыка выключена"); }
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

class ACOnCommand implements Command {
    private AirConditioner ac;
    public ACOnCommand(AirConditioner ac) { this.ac = ac; }
    public void execute() { ac.start(); }
    public void undo() { ac.stop(); }
}

class ACOffCommand implements Command {
    private AirConditioner ac;
    public ACOffCommand(AirConditioner ac) { this.ac = ac; }
    public void execute() { ac.stop(); }
    public void undo() { ac.start(); }
}

class TVOnCommand implements Command {
    private TV tv;
    public TVOnCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.on(); }
    public void undo() { tv.off(); }
}

class TVOffCommand implements Command {
    private TV tv;
    public TVOffCommand(TV tv) { this.tv = tv; }
    public void execute() { tv.off(); }
    public void undo() { tv.on(); }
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

class MacroCommand implements Command {
    private List<Command> commands;
    public MacroCommand(List<Command> commands) { this.commands = commands; }
    public void execute() { for (Command c : commands) c.execute(); }
    public void undo() { for (int i = commands.size() - 1; i >= 0; i--) commands.get(i).undo(); }
}

class RemoteControl {
    private Command[] onCommands;
    private Command[] offCommands;
    private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();

    public RemoteControl(int slots) {
        onCommands = new Command[slots];
        offCommands = new Command[slots];
    }

    public void setCommand(int slot, Command onCommand, Command offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void pressOn(int slot) {
        if (onCommands[slot] != null) {
            onCommands[slot].execute();
            undoStack.push(onCommands[slot]);
            redoStack.clear();
        } else System.out.println("Нет команды для этой кнопки");
    }

    public void pressOff(int slot) {
        if (offCommands[slot] != null) {
            offCommands[slot].execute();
            undoStack.push(offCommands[slot]);
            redoStack.clear();
        } else System.out.println("Нет команды для этой кнопки");
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            Command cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
        } else System.out.println("Нет команд для отмены");
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            cmd.execute();
            undoStack.push(cmd);
        } else System.out.println("Нет команд для повтора");
    }
}

public class Main {
    public static void main(String[] args) {
        Light light = new Light();
        TV tv = new TV();
        AirConditioner ac = new AirConditioner();
        Music music = new Music();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command tvOn = new TVOnCommand(tv);
        Command tvOff = new TVOffCommand(tv);
        Command acOn = new ACOnCommand(ac);
        Command acOff = new ACOffCommand(ac);
        Command musicPlay = new MusicPlayCommand(music);
        Command musicStop = new MusicStopCommand(music);

        List<Command> morning = Arrays.asList(lightOn, musicPlay, acOn, tvOn);
        Command macroMorning = new MacroCommand(morning);

        RemoteControl remote = new RemoteControl(5);
        remote.setCommand(0, lightOn, lightOff);
        remote.setCommand(1, tvOn, tvOff);
        remote.setCommand(2, acOn, acOff);
        remote.setCommand(3, musicPlay, musicStop);
        remote.setCommand(4, macroMorning, macroMorning);

        remote.pressOn(0);
        remote.pressOn(1);
        remote.undo();
        remote.redo();
        System.out.println("--- Макрокоманда: Доброе утро ---");
        remote.pressOn(4);
        remote.undo();
    }
}
