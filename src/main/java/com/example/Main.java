package com.example;

interface Shape {
	void draw();
}

class Rectangle implements Shape {
	@Override
	public void draw() {
		System.out.println("Drawing a rectangle");
	}
}

class Circle implements Shape {
	@Override
	public void draw() {
		System.out.println("Drawing a circle");
	}
}

class Triangle implements Shape {
	@Override
	public void draw() {
		System.out.println("Drawing a triangle");
	}
}

public class Main {
	public static void main(String[] args) {
		Shape[] shapes = { new Rectangle(), new Circle(), new Triangle() };
		for (Shape shape : shapes) {
			shape.draw();
		}
	}
}