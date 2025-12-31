# Bug Reproduction

- run the base app - server started on port `8080`, and management server started on port `8081`
- run tests `./gradlew test --info`
- test fail because port `8081` is taken, even though `RANDOM_PORT` should be used
