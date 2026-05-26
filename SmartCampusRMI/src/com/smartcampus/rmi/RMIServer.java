package com.smartcampus.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            // Create remote object
            GradeService gradeService = new GradeServiceImpl();

            // Start RMI registry on port 1099 (default RMI port)
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind with a lookup name
            registry.rebind("GradeService", gradeService);

            System.out.println("===========================================");
            System.out.println("  SmartCampus RMI Grade Server STARTED");
            System.out.println("  Listening on port: 1099");
            System.out.println("  Service name: GradeService");
            System.out.println("===========================================");

        } catch (Exception e) {
            System.err.println("RMI Server failed to start: " + e.getMessage());
            e.printStackTrace();
        }
    }
}