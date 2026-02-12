# Saved Items API

Spring Boot REST API for saving links with optional AI-generated tags (MongoDB + Spring AI).

## Prerequisites

- Java 21+
- MongoDB (local or Atlas)
- (Optional) OpenAI API key for AI-generated tags

## Quick Start

### 1. Run MongoDB

```bash
# Using Docker
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

Or use MongoDB Atlas and set `MONGODB_URI`.

### 2. Run the application

```bash
cd saved-items-api
./mvnw spring-boot:run
```

### 3. Enable AI-generated tags (optional)

Set the `OPENAI_API_KEY` environment variable and remove the autoconfig exclude from `application.yml`:

```yaml
# Comment out or remove this line in application.yml:
# spring.autoconfigure.exclude: org.springframework.ai.openai.autoconfigure.OpenAiAutoConfiguration
```

Then set:
```bash
export OPENAI_API_KEY=your-openai-api-key
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/saved-items` | Save a new link |
| GET | `/api/saved-items` | List all saved items |
| GET | `/api/saved-items/{id}` | Get item by ID |
| DELETE | `/api/saved-items/{id}` | Delete an item |

### Save a link (POST /api/saved-items)

```json
{
  "url": "https://example.com/article",
  "platform": "YouTube"
}
```

## Configuration

| Variable | Default | Description |
|----------|---------|-------------|
| MONGODB_URI | mongodb://localhost:27017/saveditems | MongoDB connection string |
| OPENAI_API_KEY | - | OpenAI API key for AI tag generation |
