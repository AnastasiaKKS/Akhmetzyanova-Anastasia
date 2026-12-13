package phones;

public class BasicPhone extends Phone implements CallCapable, PhotoCapable {

    public BasicPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public void printFeatures() {
        System.out.println("Особенности: базовый телефон, стандартный расход батареи");
    }

    @Override
    public boolean makeCall() {
        return spendBattery(15);
    }

    @Override
    public boolean takePhoto() {
        return spendBattery(10);
    }
}