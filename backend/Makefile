# Makefile for TimeTracker application

.PHONY: help docker-up docker-down docker-logs db-shell run-dev run-prod clean

help:
	@echo "Available commands:"
	@echo "  docker-up    - Start PostgreSQL container"
	@echo "  docker-down  - Stop PostgreSQL container"
	@echo "  docker-logs  - View container logs"
	@echo "  db-shell     - Open PostgreSQL shell"
	@echo "  run-dev      - Run application with dev profile"
	@echo "  run-prod     - Run application with prod profile"
	@echo "  clean        - Clean and rebuild"

docker-up:
	docker-compose up -d
	@echo "PostgreSQL started on port 5432"
	@echo "pgAdmin available at http://localhost:5050"

docker-down:
	docker-compose down

docker-logs:
	docker-compose logs -f

db-shell:
	docker exec -it timetracker-postgres psql -U timetracker -d timetrackerdb

run-dev:
	./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

run-prod:
	./mvnw spring-boot:run -Dspring-boot.run.profiles=prod

clean:
	./mvnw clean
	docker-compose down -v