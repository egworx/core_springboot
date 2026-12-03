package org.egworx.core_springboot.core.algorithms;

class Shape {
    private char screen[][];
    private String shape;
    private int i;
    private int j;
    private int radius;
    
    public static void main(String args[]) {
        char screen[][] = new char[50][24];
        
        Shape circle = new Shape(screen, "circle", 25, 12, 8);
        //circle.clear();
        circle.draw();
        circle.print();
        
        Shape rectangle = new Shape(screen, "rectangle", 25, 12, 8);
        //rectangle.clear();
        rectangle.draw();
        rectangle.print();
    }
    
    Shape(char screen[][], String shape, int i, int j, int radius) {
        this.screen = screen;
        this.shape = shape;
        this.i = i;
        this.j = j;
        this.radius = radius;
    }
    
    void draw() {
        if (this.shape.equals("circle")) {
            circle();
        } else if (this.shape.equals("rectangle")) {
            
        } else if (this.shape.equals("square")) {
            
        } else if (this.shape.equals("ellipse")) {
            
        }
    }

    //Draw a circle by placing stars in the array using the formula for a unit circle y = Math.sqrt (1 - x*xi
    void circle() {
        double x, y;
        int di, dj;

        // x will go from 0 through 1 in steps of 0.01
        for (x = 0.0; x <= 1.0; x += 0.01) {
            // y is the y coordinate of the point (x,y) on the unit circle
            y = Math.sqrt(1.0 - x*x);

            //Multiply by the radius (factor of 1.7 makes it look more circular on some monitors
            di = (int)(x * this.radius * 1.5);
            dj = (int)(y * this.radius);

            //Put a star in each quadrant for this point, offset from the center of the circle
            this.screen[this.i + di][this.j + dj] = '*';
            this.screen[this.i + di][this.j - dj] = '*';
            this.screen[this.i - di][this.j + dj] = '*';
            this.screen[this.i - di][this.j - dj] = '*';
        }
    }
    
    void clear() {
        int i, j;

        for (i = 0; i < this.screen.length; i++)
            for (j = 0; j < this.screen[i].length; j++) this.screen[i][j] = ' ';
    }

    void print() {
        int i, j;

        for (j = 0; j < this.screen[0].length; j++) {
            for (i = 0; i < this.screen.length; i++) System.out.print(this.screen[i][j]);
            
            System.out.println();
        }
    }
}