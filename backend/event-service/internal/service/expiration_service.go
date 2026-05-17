package service

import (
	"fmt"
	"net/http"
	"time"
)

func StartExpirationTimer(orderId int64, timeoutSeconds int) {
	fmt.Printf(
		"Starting expiration timer for order %d\n",
		orderId,
	)

	time.Sleep(time.Duration(timeoutSeconds) * time.Second)

	url := fmt.Sprintf(
		"http://localhost:8000/orders/%d/expire",
		orderId,
	)

	req, err := http.NewRequest(
		http.MethodPost,
		url,
		nil,
	)

	if err != nil {
		fmt.Println("Failed to create request: ", err)
		return
	}

	client := &http.Client{}

	resp, err := client.Do(req)

	if err != nil {
		fmt.Println("Failed to call spring boot server: ", err)
		return
	}

	defer resp.Body.Close()

	fmt.Printf(
		"Expiration callback completed for order %d with status %d\n",
		orderId,
		resp.StatusCode,
	)
}
