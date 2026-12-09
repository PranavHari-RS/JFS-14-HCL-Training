
package com.pgcrp.aiverificationlab;

import java.util.*;
import java.util.stream.Collectors;

public class Day23StreamVerification {

    record Complaint(
            String complaintId,
            String category,
            String priority,
            String status
    ) {}

    public static void main(String[] args) {

        List<Complaint> complaints = List.of(
                new Complaint("C101", "Roads", "HIGH", "REGISTERED"),
                new Complaint("C102", "Water", "MEDIUM", "RESOLVED"),
                new Complaint("C103", "Electricity", "HIGH", "IN_PROGRESS"),
                new Complaint("C104", "Sanitation", "LOW", "RESOLVED"),
                new Complaint("C105", "Roads", "MEDIUM", "IN_PROGRESS"),
                new Complaint("C106", "Water", "HIGH", "REGISTERED")
        );

        System.out.println("DAY 23 - JAVA STREAM VERIFICATION");

        // Filter high-priority complaints, sort them by ID, extract IDs, and collect them.
        List<String> highPriorityComplaintIds = complaints.stream()
                .filter(complaint -> "HIGH".equals(complaint.priority()))
                .sorted(Comparator.comparing(Complaint::complaintId))
                .map(Complaint::complaintId)
                .toList();

        System.out.println(highPriorityComplaintIds);

        List<String> expectedHighPriorityComplaintIds = List.of("C101", "C103", "C106");
        System.out.println("Matches expected result: "
                + highPriorityComplaintIds.equals(expectedHighPriorityComplaintIds));

        // Group complaints by status and count each status.
        Map<String, Long> complaintCountByStatus = complaints.stream()
                .collect(Collectors.groupingBy(
                        Complaint::status,
                        Collectors.counting()
                ));

        System.out.println(complaintCountByStatus);

        Map<String, Long> expectedComplaintCountByStatus = Map.of(
                "REGISTERED", 2L,
                "RESOLVED", 2L,
                "IN_PROGRESS", 2L
        );
        System.out.println("Matches expected result: "
                + complaintCountByStatus.equals(expectedComplaintCountByStatus));

        // Group complaints by category and count each category.
        Map<String, Long> complaintCountByCategory = complaints.stream()
                .collect(Collectors.groupingBy(
                        Complaint::category,
                        Collectors.counting()
                ));

        System.out.println(complaintCountByCategory);

        Map<String, Long> expectedComplaintCountByCategory = Map.of(
                "Electricity", 1L,
                "Roads", 2L,
                "Sanitation", 1L,
                "Water", 2L
        );
        System.out.println("Matches expected result: "
                + complaintCountByCategory.equals(expectedComplaintCountByCategory));
        
    }
}
