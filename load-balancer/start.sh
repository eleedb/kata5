#!/usr/bin/env bash
set -e
docker compose up -d --wait
java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v1-1 localhost 8081 http://localhost:8500 fibonacci_service_v1 &
java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v1-2 localhost 8082 http://localhost:8500 fibonacci_service_v1 &
java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v2-1 localhost 8091 http://localhost:8500 fibonacci_service_v1 &
java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v2-2 localhost 8092 http://localhost:8500 fibonacci_service_v1 &
wait
