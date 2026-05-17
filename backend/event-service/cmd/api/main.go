package main

import (
	"event_service/internal/handler"

	"github.com/gin-gonic/gin"
)

func main() {
	router := gin.Default()
	router.POST("/schedule-expiration", handler.ScheduleExpiration)
	router.Run(":8081")
}
