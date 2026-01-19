import Interface.IEngine;

public class GasEngine implements IEngine {

    @Override
    public String start() {
        return "Gasoline engine started.";
    }

    @Override
    public String stop() {
        return "Gasoline engine stopped.";
    }
}
