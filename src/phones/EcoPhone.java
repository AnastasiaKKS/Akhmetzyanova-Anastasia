package phones;

public class EcoPhone extends Phone implements CallCapable, PhotoCapable {

    public EcoPhone(String model, int battery) {
        super(model, battery);
    }

    @Override
    public void printFeatures() {
        System.out.println("Особенности: экономичный режим, пониженный расход батареи");
    }

    @Override
    public boolean makeCall() {
        return spendBattery(8);
    }

    @Override
    public boolean takePhoto() {
        return spendBattery(5);
    }
}