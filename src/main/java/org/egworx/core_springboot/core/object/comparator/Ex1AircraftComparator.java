package org.egworx.core_springboot.core.object.comparator;

import java.util.Comparator;

public class Ex1AircraftComparator implements Comparator<Ex1Aircraft> {
    private String field;
    
    public Ex1AircraftComparator(String field) {
        this.field = field;
    }
    
    /*private String getField() {
        return this.field;
    }
    
    private void setField(String field) {
        this.field = field;
    }*/
    
    @Override
    public int compare(Ex1Aircraft a1, Ex1Aircraft a2) {
        if (this.field.equals("SERIAL")) {
            return a2.getSerial() - a1.getSerial();
        } else if (this.field.equals("MAKER")) {
            return a2.getMaker().compareTo(a1.getMaker());
        } else if (this.field.equals("MODEL")) {
            return a2.getModel().compareTo(a1.getModel());
        }
        
        return a2.getSerial() - a1.getSerial();
    }
}
