# Конвертор файлів

Утиліта командної рядки для конвертації файлів між форматами JSON, XML та CSV.

## Можливості

- Конвертація між JSON, XML та CSV (усі 6 напрямків підтримуються)
- Підтримка плоскої структури даних
- Чіткі повідомлення про помилки
- Простий CLI-інтерфейс

## Вимоги

- Java 21 або новіша
- Maven 3.6+ (опційно - включено Maven Wrapper)

## Збірка

```bash
./mvnw clean package
```

На Windows:

```bash
mvnw.cmd clean package
```

Це створює виконання JAR у target/file-converter.jar.

## Використання

```bash
java -jar target/file-converter.jar --input <input-file> --output <output-file>
```

### Опції

| Опція      | Опис                         | Обов'язково |
| ---------- | ---------------------------- | ----------- |
| `--input`  | Шлях до вхідного файлу       | Так         |
| `--output` | Шлях до вихідного файлу      | Так         |
| `--help`   | Показати повідомлення правки | Ні          |

### Приклад файлів

Папка examples/містить приклади файлів для тестування:

- `examples/username.csv` - CSV формат
- `examples/username.json` - JSON формат
- `examples/username.xml` - XML формат

### Приклади використання

**CSV до JSON:**

```bash
java -jar target/file-converter.jar --input examples/username.csv --output output.json
```

**CSV до XML:**

```bash
java -jar target/file-converter.jar --input examples/username.csv --output output.xml
```

**JSON до CSV:**

```bash
java -jar target/file-converter.jar --input examples/username.json --output output.csv
```

**JSON до XML:**

```bash
java -jar target/file-converter.jar --input examples/username.json --output output.xml
```

**XML до JSON:**

```bash
java -jar target/file-converter.jar --input examples/username.xml --output output.json
```

**XML до CSV:**

```bash
java -jar target/file-converter.jar --input examples/username.xml --output output.csv
```

## Підтримувані формати даних

### JSON

Вхідний/вихідний формат — масив плоских об'єктів:

```json
[
  { "id": "1", "name": "John", "email": "john@example.com" },
  { "id": "2", "name": "Jane", "email": "jane@example.com" }
]
```

Підтримуються також окремі об'єкти:

```json
{ "id": "1", "name": "John", "email": "john@example.com" }
```

### XML

```xml
<?xml version="1.0" encoding="UTF-8"?>
<records>
  <record>
    <id>1</id>
    <name>John</name>
    <email>john@example.com</email>
  </record>
  <record>
    <id>2</id>
    <name>Jane</name>
    <email>jane@example.com</email>
  </record>
</records>
```

### CSV

```csv
id,name,email
1,John,john@example.com
2,Jane,jane@example.com
```

## Обмеження

- **Тільки плоскі структури**: вкладені об'єкти та масиви не підтримуються. Конвертер видає помилку, якщо виявлено вкладені структури.
- **Рядкові значення**: всі значення під час конвертації трактуються як рядки.

## Повідомленя про помилки

| Ситуація               | Повідомлення                                                       |
| ---------------------- | ------------------------------------------------------------------ |
| Файл не знайдено       | `Error: Input file 'path' not found`                               |
| Непідтримуваний формат | `Error: Unsupported file format '.xyz'`                            |
| Невірний JSON          | `Error: Invalid JSON syntax at line X`                             |
| Невірний XML           | `Error: Invalid XML syntax: message`                               |
| Вкладено структуру     | `Error: Nested structures are not supported. Please use flat JSON` |
| відсутній --input      | `Error: Missing required argument --input`                         |
| Відсутній --output     | `Error: Missing required argument --output`                        |

## Запуск тестів

```bash
./mvnw test
```
