package main

import (
	"fmt"
	"math/rand"
)

type StockInfo struct {
	USD  int
	Euro int
}

func main() {
	observers := make(map[string]func(StockInfo))

	notify := func(info StockInfo) {
		for _, observer := range observers {
			observer(info)
		}
	}

	// Функция для имитации торгов
	market := func() {
		info := StockInfo{
			USD:  rand.Intn(20) + 20,
			Euro: rand.Intn(20) + 30,
		}
		notify(info)
	}

	observers["ЮнитБанк"] = func(info StockInfo) {
		if info.Euro > 40 {
			fmt.Printf("Банк ЮнитБанк продает евро; Курс евро: %d\n", info.Euro)
		} else {
			fmt.Printf("Банк ЮнитБанк покупает евро; Курс евро: %d\n", info.Euro)
		}
	}

	observers["Иван Иваныч"] = func(info StockInfo) {
		if info.USD > 30 {
			fmt.Printf("Брокер Иван Иваныч продает доллары; Курс доллара: %d\n", info.USD)
		} else {
			fmt.Printf("Брокер Иван Иваныч покупает доллары; Курс доллара: %d\n", info.USD)
		}
	}

	market()
}
