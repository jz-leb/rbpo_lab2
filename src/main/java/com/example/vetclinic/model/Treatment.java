package com.example.vetclinic.model;

import java.util.List;

public class Treatment {
    private Long id;
    private Long appointmentId;
    private List<String> procedures;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public List<String> getProcedures() { return procedures; }
    public void setProcedures(List<String> procedures) { this.procedures = procedures; }
}
