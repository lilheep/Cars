import Interface.IEngine;

public class Main {
    public static void main(String[] args) {
        IEngine gasEngine = new GasEngine();
        IEngine dieselEngine = new DieselEngine();
        IEngine electricalEngine = new ElectricEngine();

        Car firstCar = new Car(gasEngine);
        Car secondCar = new Car(dieselEngine);
        Car thirdCar = new Car(electricalEngine);

        System.out.println(firstCar.startEngine());
        System.out.println(secondCar.startEngine());
        System.out.println(thirdCar.startEngine());

        System.out.println(firstCar.stopEngine());
        System.out.println(secondCar.stopEngine());
        System.out.println(thirdCar.stopEngine());
    }
}

