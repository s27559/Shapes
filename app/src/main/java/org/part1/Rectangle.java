package org.part1;

public class Rectangle implements IShape {

        private double length = -1.0;
        private double width = -1.0;
        
        public Rectangle(double length, double width) {
                this.length = length;
                this.width = width;
        }

        @Override
        public double CalculateArea() {
                return length * width;
        }

        @Override
        public double CalculateVolume() {
                // For 2D shapes, volume is not applicable.
                // Height of 2D shape is 0, therefore volume is 0
                return 0;
        }
}
