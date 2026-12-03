package org.egworx.core_springboot.core.object.comparable;

public class Ex1Aircraft implements Comparable<Ex1Aircraft> {
    private Integer serial;
    private String maker;
    private String model;
    private Integer seats;
    private String engineModel;
    private Integer numberOfEngines;
    
    public Ex1Aircraft(Integer serial, String maker, String model, Integer seats, String engineModel, Integer numberOfEngines) {
        this.serial = serial;
        this.maker = maker;
        this.model = model;
        this.seats = seats;
        this.engineModel = engineModel;
        this.numberOfEngines = numberOfEngines;
    }
    
    public Integer getSerial() {
        return this.serial;
    }
    
    public void setSerial(Integer serial) {
        this.serial = serial;
    }
    
    public String getMaker() {
        return this.maker;
    }
    
    public void setMaker(String maker) {
        this.maker = maker;
    }
    
    public String getModel() {
        return this.model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public Integer getSeats() {
        return this.seats;
    }
    
    public void setSeats(Integer seats) {
        this.seats = seats;
    }
    
    public String getEngineModel() {
        return this.engineModel;
    }
    
    public void setEngineModel(String engineModel) {
        this.engineModel = engineModel;
    }
    
    public Integer getNumberOfEngines() {
        return this.numberOfEngines;
    }
    
    public void setNumberOfEngines(Integer numberOfEngines) {
        this.numberOfEngines = numberOfEngines;
    }
    
    @Override
    public int compareTo(Ex1Aircraft aircraft) {
        return (this.model.compareTo(aircraft.model));
    }
}
