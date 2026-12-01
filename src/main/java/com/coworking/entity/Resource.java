package com.coworking.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "resources")
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, length = 100)
    @NotBlank
    private String name;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    @NotBlank
    private String description;

    @Column(name = "type", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private ResourceType type;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "hourly_rate", nullable = false, precision = 12, scale = 2)
    private BigDecimal hourlyRate;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private ResourceStatus status = ResourceStatus.ACTIVE;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    protected Resource(){}

    public UUID getId(){return id;}

    public String getName(){return name;}

    public String getDescription(){return description;}

    public ResourceType getType(){return type;}

    public int getCapacity(){return capacity;}

    public BigDecimal getHourlyRate(){return hourlyRate;}

    public ResourceStatus getStatus(){return status;}

    public OffsetDateTime getCreatedAt(){return createdAt;}

    public OffsetDateTime getUpdatedAt(){return updatedAt;}

    public void setName(String newName){
        name = newName;
    }
    public void setDescription(String newDescription){
        description = newDescription;
    }
    public void setHourlyRate(BigDecimal newHourlyRate){
        hourlyRate = newHourlyRate;
    }
    public void setStatus(ResourceStatus newStatus){
        status = newStatus;
    }



}
