package org.part1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Tests {

        private IShape sphere = new Sphere(5);
        private IShape cylinder = new Cylinder(3, 7);
        private IShape rectangle = new Rectangle(4, 8);
        private IShape cube = new Cube(4);

        @Test
        void TestSphereCalculateArea(){
                assertTrue(Math.abs(sphere.CalculateArea() - 314.159) < 0.001);
        }

        @Test
        void TestSphereCalculateVolume(){
                assertTrue(Math.abs(sphere.CalculateVolume() - 523.598) < 0.001);
        }

        @Test
        void TestCylinderCalculateArea(){
                assertTrue(Math.abs(cylinder.CalculateArea() - 439.822) < 0.001);
        }

        @Test
        void TestCylinderCalculateVolume(){
                assertTrue(Math.abs(cylinder.CalculateVolume() - 461.814) < 0.001);
        }

        @Test
        void TestRectangleCalculateArea(){
                assertTrue(Math.abs(rectangle.CalculateArea() - 32.0) < 0.001);
        }

        @Test
        void TestRectangleCalculateVolume(){
                assertEquals(0.0, rectangle.CalculateVolume());
        }

        @Test
        void TestCubeCalculateArea(){
                assertTrue(Math.abs(cube.CalculateArea() - 96.0) < 0.001);
        }

        @Test
        void TestCubeCalculateVolume(){
                assertTrue(Math.abs(cube.CalculateVolume() - 64.0) < 0.001);
        }


}
