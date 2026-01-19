import Interface.IEngine;

public class ElectricEngine implements IEngine {

    @Override
    public String start() {
        return "Electrical engine started.";
    }

    @Override
    public String stop() {
        return "Electrical engine stopped.";
    }
}
