package org.part1;

public class Sphere implements IShape {

        private double radius = -1.0;

        public Sphere(double radius) {
                this.radius = radius;
        }

        @Override
        public double CalculateArea() {
                return 4 * Math.PI * Math.pow(radius, 2);
        }

        @Override
        public double CalculateVolume() {
                return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        }
}
