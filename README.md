# Kuzya Recipe Bot

This is a Telegram bot that helps you format and save recipes from web pages.

## How to use

1. Add the bot to your Telegram channel.
2. Grant the bot permissions to read and delete messages.
3. When you post a message with a link to a recipe, the bot will parse it, format it, and post it back to the channel.

### Behavior

- If the message contains only a link, the bot will use the default recipe format.
- If the message contains a link and additional text, the bot will use the additional text as instructions to modify the recipe.
- If the message contains only text or starts with the 👩‍🍳 emoji, the bot will ignore it.
- After processing, the original message with the link will be deleted.

## Development

### Prerequisites

- Java 11
- Maven

### Build

```bash
mvn clean install
```

This will create a fat JAR in the `target` directory.

### Run

```bash
export BOT_TOKEN=<your_telegram_bot_token>
export CHANNEL_ID=<your_telegram_channel_id>
export GITHUB_PAGE=<your_github_page>
export LLM_URL=<your_llm_url>

java -jar target/recipe-bot-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Docker

### Build

```bash
docker build -t kuzya-recipe-bot .
```

### Run

```bash
docker run -e BOT_TOKEN=<your_telegram_bot_token> \
           -e CHANNEL_ID=<your_telegram_channel_id> \
           -e GITHUB_PAGE=<your_github_page> \
           -e LLM_URL=<your_llm_url> \
           kuzya-recipe-bot
```

## Environment Variables

- `BOT_TOKEN`: Your Telegram bot token.
- `CHANNEL_ID`: The ID of the Telegram channel the bot should operate in.
- `GITHUB_PAGE`: The URL to the GitHub page of the project, to be displayed in private messages.
- `LLM_URL`: The URL of the Large Language Model API to be used for recipe parsing.
