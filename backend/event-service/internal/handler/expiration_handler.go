package handler

import (
	"event_service/internal/service"
	"net/http"

	"github.com/gin-gonic/gin"
)

type ExpirationRequest struct {
	OrderId       int64 `json:"orderId"`
	TimeoutSecond int   `json:"timeoutSecond"`
}

func ScheduleExpiration(c *gin.Context) {
	var req ExpirationRequest

	if err := c.ShouldBindBodyWithJSON(&req); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{
			"error": err.Error(),
		})
		return
	}

	go service.StartExpirationTimer(
		req.OrderId,
		req.TimeoutSecond,
	)

	c.JSON(http.StatusOK, gin.H{
		"message": "expiration scheduled",
	})
}
