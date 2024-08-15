package main

import (
	"fmt"
	"net/http"

	"github.com/gorilla/websocket"
	"github.com/labstack/echo/v4"
	"github.com/labstack/echo/v4/middleware"
)

var (
	upgrader = websocket.Upgrader{}
)

func step(c echo.Context) error {
	fmt.Printf(`Request 
Method: %s
RequestURI: %s
Path: %s
Schema: %s
`, c.Request().Method,
		c.Request().RequestURI,
		c.Request().URL.Path,
		c.Request().URL.Scheme)
	ws, err := upgrader.Upgrade(c.Response(), c.Request(), nil)
	if err != nil {
		return err
	}
	defer ws.Close()

	for {
		// Read
		_, msg, err := ws.ReadMessage()
		if err != nil {
			c.Logger().Error(err)
		}
		fmt.Printf("%s\n", msg)

		// Write
		err = ws.WriteMessage(websocket.TextMessage, msg)
		if err != nil {
			c.Logger().Error(err)
		}

		// fmt
	}
}

func task(c echo.Context) error {
	t := struct {
		Id   string `json:"id"`
		Name string `json:"name"`
	}{
		Id: "1", Name: "task-1",
	}

	return c.JSONPretty(http.StatusOK, t, "  ")
}

func main() {
	e := echo.New()
	e.Use(middleware.Logger())
	e.Use(middleware.Recover())
	e.GET("/step", step)
	e.GET("/task", task)
	e.GET("/hello", func(c echo.Context) error {
		return c.String(http.StatusOK, "Hello, World!\n")
	})
	e.Logger.Fatal(e.Start(":1234"))
}
