package config

import "os"

// Config contains only runtime configuration. Secrets are injected at deploy time,
// never compiled into the Android app or committed to this repository.
type Config struct {
	HTTPAddress string
	AIEnabled   bool
}

func FromEnv() Config {
	address := os.Getenv("BONDLY_HTTP_ADDRESS")
	if address == "" {
		address = ":8080"
	}

	return Config{
		HTTPAddress: address,
		AIEnabled:   os.Getenv("BONDLY_AI_ENABLED") == "true",
	}
}
