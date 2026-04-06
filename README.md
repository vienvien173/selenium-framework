# Selenium Framework - Lab 9 / Lab 11

Project automation test sử dụng:
- Java 17
- Maven
- Selenium WebDriver
- TestNG
- WebDriverManager
- Page Object Model (POM)

## Cấu trúc chính
- `src/main/java/framework/base`: base classes, driver factory
- `src/main/java/framework/pages`: page objects
- `src/main/java/framework/config`: đọc config môi trường
- `src/main/java/framework/utils`: tiện ích như chụp màn hình
- `src/test/java/tests`: test classes
- `src/test/resources`: file cấu hình và TestNG suite

## Môi trường hỗ trợ
- `dev`
- `staging`

## Cách chạy local

### Chạy smoke test
```bash
mvn clean test -Dbrowser=chrome -Denv=dev -DsuiteXmlFile=src/test/resources/testng-smoke.xml