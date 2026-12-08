package com.akhilesh.patterns.observer;

public interface OrderObserver {
    void onStatusChanged(String previousStatus, String newStatus);
}
