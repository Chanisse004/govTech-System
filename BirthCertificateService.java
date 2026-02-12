package service;


public class BirthCertificateService extends GovernmentService {

    public BirthCertificateService() {
        super("Birth Certificate", 5000); // fee in RWF
    }

    @Override
    public void performService() {
        System.out.println("Processing Birth Certificate...");
    }
}
