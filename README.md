## Описание

Сервис для анализа тональности текста . Предоставляет REST API для определения эмоциональной окраски текста.

## API

### Анализ тональности

```
GET /api/sentiment?text=ваш_текст
```

Параметры:
- `text` - текст для анализа

Пример:
```
GET /api/sentiment?text=test!
```

## Локальный запуск

Отправьте запрос:
```bash
curl "http://localhost:8080/api/sentiment?text=hello+world"
```

## Примеры запросов

```http
GET http://localhost:8080/api/sentiment?text=I%20love%20this%20product!
```
