package main

import "fmt"

// интерфейс для копирования
type Shape interface {
	clone() Shape
}

// конкретные прототипы
type Rectangle struct {
	x      int
	y      int
	color  string
	width  int
	height int
}

func (r *Rectangle) clone() Shape {
	return &Rectangle{
		x:      r.x,
		y:      r.y,
		color:  r.color,
		width:  r.width,
		height: r.height,
	}
}

type Circle struct {
	x      int
	y      int
	color  string
	radius int
}

func (c *Circle) clone() Shape {
	return &Circle{
		x:      c.x,
		y:      c.y,
		color:  c.color,
		radius: c.radius,
	}
}

func main() {
	var circle Shape = &Circle{
		x:      10,
		y:      10,
		color:  "red",
		radius: 10,
	}
	otherCircle := circle.clone()
	fmt.Println(otherCircle)

	rectangle := &Rectangle{
		x:      10,
		y:      10,
		color:  "blue",
		width:  10,
		height: 10,
	}
	otherRectangle := rectangle.clone()
	fmt.Println(otherRectangle)
}
