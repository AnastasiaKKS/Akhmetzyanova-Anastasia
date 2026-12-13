package phones;

public abstract class Phone {
    private String model;
    private int battery;

    public Phone(String model, int battery) {
        this.model = model;
        if (battery < 0) {
            this.battery = 0;
        } else if (battery > 100) {
            this.battery = 100;
        } else {
            this.battery = battery;
        }
    }

    public String getModel() {
        return model;
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount > 0) {
            battery += amount;
            if (battery > 100) {
                battery = 100;
            }
        }
    }

    protected boolean spendBattery(int amount) {
        if (amount > 0 && battery >= amount) {
            battery -= amount;
            return true;
        }
        return false;
    }

    public void printInfo() {
        System.out.println("Модель: " + model + ", заряд: " + battery + "%");
    }

    public abstract void printFeatures();
}