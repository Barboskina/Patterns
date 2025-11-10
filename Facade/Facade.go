package main

import (
	"fmt"
)

func createCode() {
	fmt.Println("Написание кода")
}

func saveCode() {
	fmt.Println("Сохранение кода")
}

func compile() {
	fmt.Println("Компиляция приложения")
}

func execute() {
	fmt.Println("Выполнение приложения")
}

func finish() {
	fmt.Println("Завершение работы приложения")
}

// Facade
func start() {
	createCode()
	saveCode()
	compile()
	execute()
}

func stop() {
	finish()
}

func main() {
	start()
	stop()
}
