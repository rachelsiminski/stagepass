package nl.pluralsight.stagepass.model;

import java.math.BigDecimal;

public class ConcertsSummary {
    private Long concertId;
    private String concertTitle;
    private Long totalSeats;
    private Long seatsBooked;
    private Long availableSeats;
    private BigDecimal totalRevenue;

    public ConcertsSummary(Long concertId, String concertTitle, Long totalSeats, Long seatsBooked, Long availableSeats, BigDecimal totalRevenue) {
        this.concertId = concertId;
        this.concertTitle = concertTitle;
        this.totalSeats = totalSeats;
        this.seatsBooked = seatsBooked;
        this.availableSeats = availableSeats;
        this.totalRevenue = totalRevenue;
    }

    public Long getConcertId() {
        return concertId;
    }

    public void setConcertId(Long concertId) {
        this.concertId = concertId;
    }

    public String getConcertTitle() {
        return concertTitle;
    }

    public void setConcertTitle(String concertTitle) {
        this.concertTitle = concertTitle;
    }

    public Long getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(Long totalSeats) {
        this.totalSeats = totalSeats;
    }

    public Long getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(Long seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public Long getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Long availableSeats) {
        this.availableSeats = availableSeats;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}
