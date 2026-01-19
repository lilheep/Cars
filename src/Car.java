import Interface.IEngine;

public class Car {
    private IEngine engine;

    Car (IEngine engine) {
        this.engine = engine;
    }

    public String startEngine() {
        return engine.start();
    }

    public String stopEngine() {
        return engine.stop();
    }
}
