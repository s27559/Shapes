package org.part1;

public class Cube implements IShape {
        // no readonly in java
        private double side = -1;

        public Cube(double side) {
                this.side = side;
        }

        @Override
        public double CalculateArea() {
                return 6 * Math.pow(side, 2);
        }

        @Override
        public double CalculateVolume() {
                return Math.pow(side, 3);
        }
}
