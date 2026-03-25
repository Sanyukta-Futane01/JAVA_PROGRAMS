class CARRENTAL {
    int carId;
    String carType;
    float rent;

    void getCar(int carId, String carType) {
        this.carId = carId;
        this.carType = carType;
    }

    void getRent() {
        switch (carType.toLowerCase()) {
            case "small":
                rent = 1000;
                break;
            case "van":
                rent = 800;
                break;
            case "suv":
                rent = 2500;
                break;
            default:
                rent = 0;
        }
    }

    void showCar() {
        System.out.println("Car ID: " + carId);
        System.out.println("Car Type: " + carType);
        System.out.println("Rent: " + rent);
    }

    public static void main(String[] args) {
        CARRENTAL c = new CARRENTAL();

        c.getCar(1, "SUV");
        c.getRent();
        c.showCar();
    }
}