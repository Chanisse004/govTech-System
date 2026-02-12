package model;


import service.GovernmentService;


public class ServiceApplication {

    private static int counter = 1; // unique ID generator
    private String appId;
    private Citizen citizen;
    private GovernmentService service;
    private String status; // PENDING, APPROVED, REJECTED

    public ServiceApplication(Citizen citizen, GovernmentService service) {
        this.citizen = citizen;
        this.service = service;
        this.status = "PENDING";
        this.appId = "APP-" + counter;
        counter++;
    }



    public String getAppId() {
        return appId;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public GovernmentService getService() {
        return service;
    }

    public String getStatus() {
        return status;
    }

    public void approve() {
        status = "APPROVED";
    }

    public void reject() {
        status = "REJECTED";
    }

    @Override
    public String toString() {
        return appId + " | " + citizen.getName() + " | " + service.getName() + " | " + status;
    }
}
