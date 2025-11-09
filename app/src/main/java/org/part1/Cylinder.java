package org.part1;

public class Cylinder implements IShape {

        private double radius = -1.0;
        private double height = -1.0;

        public Cylinder(double height, double radius) {
                this.height = height;
                this.radius = radius;
        }

        @Override
        public double CalculateArea() {
                return 2 * Math.PI * radius * (radius + height);
        }

        @Override
        public double CalculateVolume() {
                return Math.PI * Math.pow(radius, 2) * height;
        }
}
