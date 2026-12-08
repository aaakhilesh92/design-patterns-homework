package com.akhilesh.patterns.observer;

public class ConsoleOrderObserver implements OrderObserver {

    @Override
    public void onStatusChanged(String previousStatus, String newStatus) {
        System.out.println("Order status notification: "
                + previousStatus + " -> " + newStatus);
    }
}
