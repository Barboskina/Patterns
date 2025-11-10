package main

import "fmt"

type Pizza struct {
	Name string
	Cost int
}

func ItalianPizza() Pizza {
	return Pizza{Name: "Итальянская пицца", Cost: 10}
}

func BulgarianPizza() Pizza {
	return Pizza{Name: "Болгарская пицца", Cost: 8}
}

func WithTomatoes(p Pizza) Pizza {
	return Pizza{
		Name: p.Name + ", с томатами",
		Cost: p.Cost + 3,
	}

}

func WithCheese(p Pizza) Pizza {
	return Pizza{
		Name: p.Name + ", с сыром",
		Cost: p.Cost + 5,
	}

}

func main() {
	pizza1 := WithTomatoes(ItalianPizza())
	fmt.Printf("Название: %s\n", pizza1.Name)
	fmt.Printf("Цена: %d\n", pizza1.Cost)
	fmt.Println()

	pizza2 := WithCheese(ItalianPizza())
	fmt.Printf("Название: %s\n", pizza2.Name)
	fmt.Printf("Цена: %d\n", pizza2.Cost)
	fmt.Println()

	pizza3 := WithCheese(WithTomatoes(BulgarianPizza()))
	fmt.Printf("Название: %s\n", pizza3.Name)
	fmt.Printf("Цена: %d\n", pizza3.Cost)
	fmt.Println()
}
