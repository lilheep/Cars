import Interface.IEngine;

public class DieselEngine implements IEngine {

    @Override
    public String start() {
        return "Diesel engine started.";
    }

    @Override
    public String stop() {
        return "Diesel engine stopped.";
    }
}
