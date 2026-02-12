package service;


public class DrivingTestService extends GovernmentService {

    public DrivingTestService() {
        super("Driving Test", 10000); // fee in RWF
    }

    @Override
    public void performService() {
        System.out.println("Processing Driving Test...");
    }
}
