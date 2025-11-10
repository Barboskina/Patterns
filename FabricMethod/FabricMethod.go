package main

import "fmt"

type Button interface {
	Render()
	OnClick()
}

// абстрактный креатор
type Dialog interface {
	Render()
	CreateButton() Button
}

// конкретная кнопка
type WindowsButton struct{}

func (wb *WindowsButton) Render() {
	fmt.Println("Render Windows button")
}

func (wb *WindowsButton) OnClick() {
	fmt.Println("On click Windows button")
}

// конкретная кнопка
type HtmlButton struct{}

func (hb *HtmlButton) Render() {
	fmt.Println("Render Html button")
}

func (hb *HtmlButton) OnClick() {
	fmt.Println("On click Html button")
}

// конкретный креатор
type WindowsDialog struct{}

func (d *WindowsDialog) CreateButton() Button {
	return &WindowsButton{}
}

func (d *WindowsDialog) Render() {
	button := d.CreateButton()
	button.Render()
	button.OnClick()
}

// конкретный креатор
type WebDialog struct{}

func (d *WebDialog) CreateButton() Button {
	return &HtmlButton{}
}

func (d *WebDialog) Render() {
	button := d.CreateButton()
	button.Render()
	button.OnClick()
}

func main() {
	var windowsDialog Dialog = &WindowsDialog{}
	windowsDialog.Render()

	var webDialog Dialog = &WebDialog{}
	webDialog.Render()
}
