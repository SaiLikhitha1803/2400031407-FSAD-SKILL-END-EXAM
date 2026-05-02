package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shipment_id")
    private int id;

    @Column(name = "shipment_name", nullable = false)
    private String name;

    @Column(name = "shipment_date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    @Column(name = "origin")
    private String origin;

    @Column(name = "destination")
    private String destination;

    @Column(name = "weight_kg")
    private double weightKg;

    // Default constructor (required by Hibernate)
    public Shipment() {}

    public Shipment(String name, LocalDate date, String status,
                    String origin, String destination, double weightKg) {
        this.name        = name;
        this.date        = date;
        this.status      = status;
        this.origin      = origin;
        this.destination = destination;
        this.weightKg    = weightKg;
    }

    // Getters and Setters
    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getName()                   { return name; }
    public void setName(String name)          { this.name = name; }

    public LocalDate getDate()                { return date; }
    public void setDate(LocalDate date)       { this.date = date; }

    public String getStatus()                 { return status; }
    public void setStatus(String status)      { this.status = status; }

    public String getOrigin()                 { return origin; }
    public void setOrigin(String origin)      { this.origin = origin; }

    public String getDestination()            { return destination; }
    public void setDestination(String dest)   { this.destination = dest; }

    public double getWeightKg()               { return weightKg; }
    public void setWeightKg(double weightKg)  { this.weightKg = weightKg; }

    @Override
    public String toString() {
        return "Shipment [id=" + id + ", name=" + name + ", date=" + date +
               ", status=" + status + ", origin=" + origin +
               ", destination=" + destination + ", weightKg=" + weightKg + "]";
    }
}
