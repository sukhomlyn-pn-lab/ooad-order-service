# make help   -- list the commands
# Local targets need only Java 21+ (Maven comes with ./mvnw); docker-* targets need only Docker.
# The letters go to Mailpit: open http://localhost:8025 after `make mailpit` or `make docker-run`.
.DEFAULT_GOAL := help
.PHONY: help test test-smtp build run mailpit docker-test docker-run clean

SMTP_ENV = SMTP_HOST=localhost SMTP_PORT=1025 MAILPIT_URL=http://localhost:8025

help:  ## show this help
	@grep -E '^[a-z-]+:.*## ' $(MAKEFILE_LIST) | awk -F':.*## ' '{printf "  make %-12s %s\n", $$1, $$2}'

test:  ## run the unit tests locally (the SMTP test is skipped)
	./mvnw -B verify

mailpit:  ## start Mailpit (SMTP on 1025, inbox on http://localhost:8025)
	docker compose up -d mailpit

test-smtp: mailpit  ## run all tests locally, including the SMTP test against Mailpit
	$(SMTP_ENV) ./mvnw -B verify

build:  ## build the jar locally without running the tests
	./mvnw -B -q -DskipTests package

run: build mailpit  ## run the demo locally; the letters appear in Mailpit
	$(SMTP_ENV) java -jar target/order-service-1.0.0.jar

docker-test:  ## run all tests in Docker, with Mailpit (no Java needed)
	docker compose run --rm test

docker-run:  ## build the image (tests included) and run the demo with Mailpit in Docker
	docker compose up --build app

clean:  ## remove build output and stop containers
	./mvnw -B -q clean || true
	docker compose down -v --remove-orphans
