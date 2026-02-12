package service;


public abstract class GovernmentService {

    private String name;
    private double fee;

    public GovernmentService(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    public String getName() {
        return name;
    }

    public double getFee() {
        return fee;
    }


    public abstract void performService();
}
