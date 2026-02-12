package service;

import model.*;
import exception.*;
import java.util.*;
import java.io.*;


public class ApplicationManager {

    private List<ServiceApplication> applications;

    public ApplicationManager() {
        applications = new ArrayList<>();
    }


    public void addApplication(ServiceApplication app) {
        applications.add(app);
        System.out.println("Application added for " + app.getCitizen().getName());
    }


    public ServiceApplication findApplication(String appId) throws ApplicationNotFoundException {
        for (ServiceApplication app : applications) {
            if (app.getAppId().equals(appId)) return app;
        }
        throw new ApplicationNotFoundException("Application not found: " + appId);
    }


    public void approveApplication(String appId) {
        try {
            ServiceApplication app = findApplication(appId);
            if (app.getStatus().equals("PENDING")) {
                app.approve();
                System.out.println("Application approved: " + appId);
            } else {
                throw new InvalidStatusTransitionException("Cannot approve. Current status: " + app.getStatus());
            }
        } catch (ApplicationNotFoundException | InvalidStatusTransitionException e) {
            System.out.println(e.getMessage());
        }
    }


    public void rejectApplication(String appId) {
        try {
            ServiceApplication app = findApplication(appId);
            if (app.getStatus().equals("PENDING")) {
                app.reject();
                System.out.println("Application rejected: " + appId);
            } else {
                throw new InvalidStatusTransitionException("Cannot reject. Current status: " + app.getStatus());
            }
        } catch (ApplicationNotFoundException | InvalidStatusTransitionException e) {
            System.out.println(e.getMessage());
        }
    }


    public void displayAll() {
        for (ServiceApplication app : applications) System.out.println(app);
    }


    public double calculateRevenue() {
        double total = 0;
        for (ServiceApplication app : applications) {
            if (app.getStatus().equals("APPROVED")) {
                total += app.getService().getFee();
            }
        }
        return total;
    }


    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("applications.txt"))) {
            for (ServiceApplication app : applications) {
                writer.write(
                        app.getAppId() + "," +
                                app.getCitizen().getCitizenId() + "," +
                                app.getCitizen().getName() + "," +
                                app.getService().getName() + "," +
                                app.getService().getFee() + "," +
                                app.getStatus()
                );
                writer.newLine();
            }
            System.out.println("Applications saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }


    public void loadFromFile() {
        File file = new File("applications.txt");
        if (!file.exists()) {
            System.out.println("No previous file found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String citizenId = data[1];
                String citizenName = data[2];
                String serviceName = data[3];
                String status = data[5];

                Citizen citizen = new Citizen(citizenId, citizenName);
                GovernmentService service;

                if (serviceName.equals("Birth Certificate")) {
                    service = new BirthCertificateService();
                } else {
                    service = new DrivingTestService();
                }

                ServiceApplication app = new ServiceApplication(citizen, service);


                if (status.equals("APPROVED")) app.approve();
                else if (status.equals("REJECTED")) app.reject();

                applications.add(app);
            }
            System.out.println("Applications loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }


    public void generateRevenueReport() {
        double totalRevenue = 0;
        double birthRevenue = 0;
        double drivingRevenue = 0;
        int approved = 0, rejected = 0, pending = 0;

        for (ServiceApplication app : applications) {
            if (app.getStatus().equals("APPROVED")) {
                totalRevenue += app.getService().getFee();
                approved++;
                if (app.getService().getName().equals("Birth Certificate")) birthRevenue += app.getService().getFee();
                else drivingRevenue += app.getService().getFee();
            } else if (app.getStatus().equals("REJECTED")) rejected++;
            else pending++;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("revenue_report.txt"))) {
            writer.write("===== Revenue Report =====\n");
            writer.write("Total Revenue: " + totalRevenue + "\n");
            writer.write("Birth Certificate Revenue: " + birthRevenue + "\n");
            writer.write("Driving Test Revenue: " + drivingRevenue + "\n");
            writer.write("Approved Applications: " + approved + "\n");
            writer.write("Rejected Applications: " + rejected + "\n");
            writer.write("Pending Applications: " + pending + "\n");
            writer.write("==========================\n");
            System.out.println("Revenue report generated.");
        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
}

