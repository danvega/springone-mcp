package dev.danvega.springone;

public record Session(
        String day,
        String time,
        String duration,
        String title,
        String description,
        String type,
        String[] speakers,
        String sessionCode,
        String location
) {
}
