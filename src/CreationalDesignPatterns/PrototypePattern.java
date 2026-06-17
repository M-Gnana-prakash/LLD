package CreationalDesignPatterns;

interface Cloneable<T> {
    T clone();
}

class LightBulb implements Cloneable<LightBulb>{
    int price;
    String colorOfLight;

    public LightBulb(int price, String colorOfLight) {
        this.price = price;
        this.colorOfLight = colorOfLight;
    }

    @Override
    public LightBulb clone() {
        return new LightBulb(this.price, this.colorOfLight);
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setColorOfLight(String colorOfLight) {
        this.colorOfLight = colorOfLight;
    }

    @Override
    public String toString() {
        return "LightBulb{" +
                "price=" + price +
                ", colorOfLight='" + colorOfLight + '\'' +
                '}';
    }
}

public class PrototypePattern {
    public static void main(String[] args) {
        LightBulb bulb1 = new LightBulb(12, "yellow");
        LightBulb bulb2 = bulb1.clone();
        bulb2.setPrice(15);

        System.out.println(bulb1);
        System.out.println(bulb2);
    }
}
