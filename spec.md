# Project specification

## Stack

- java
- telegram-bot-api
- okHttp for llm call 

## Spec

- Bot will exist in only one channel. I will add them to specific chat manually and grand access to edit, remove, add message. If bot will be added to other chat - nothing should happend. If someone chat with bot directly - display information message "Bot only for private usage. For more information visit github page ${GITHUB_PAGE}".
- When new message postet to chanell bot should parse it.
    - If the message contain only text or starts with "👩‍🍳": nothing happend.
    - If the message contain only link: take link, paste it into the prompt_1 and call POST request to the LLM_URL. Return the result in the channel, delete source message with link.
    - If the message contains both text and link: take link and text, paste them into the prompt_2 and call POST request to the LLM_URL. Return the result in the channel, delete source message with link.
- Pack entire app into the docker container, create a Dockerfile
- Create a README.md file with information about project and how to use them.

## prompt_1

`Here is text webpage that contains some receipe. Grab full receipe from it and write down in following format and in language of webpage. Text in round brackets is for explanation only; do not include it in the result.

\`\`\`
👩‍🍳 *Banana Pancakes*

(Suitable hashtags from those suggested: #soup, #mainCourse, #salad, #dessert, #pasta)
🏷 *Category*: #mainCourse #pasta

☑️ *Ingredients for 3 portions*:
  • 3 medium bananas
  • 3 eggs
  • 1/4 cup of oat flour
  • 1 teaspoon of baking powder
  • Coconut oil for frying
  • Maple syrup, optional

📝 *Instructions*:

1. In a bowl, add in the bananas and mash them until it looks like baby food.
2. Then add in the eggs and beat until they combine with the bananas.
3. Add in the oat flour and baking powder. Whisk until you have a pancake batter consistency. Add more oat flour if necessary.
4. In a non stick skillet on medium low heat, add in a glob of coconut oil and let that melt.
5. Spoon in about 2 tablespoons worth of batter per each pancake. Drop in some blueberries and let it get golden brown before flipping.
6. Repeat until all the batter is finished. Serve warm with maple syrup.

(if the webpage contains this information)
🤓 *Energy value, Proteins, Fats, Carbohydrates per serving*:
  • 1213.77 ccal
  • Proteins: 37.24 g
  • Fats: 37.22 g
  • Carbohydrates: 176.39 g

\`\`\`:\n${link}`;

## prompt_2

`Here is text webpage that contains some receipe. After the link will be the additional instructions. Grab full receipe from webpage, combine it with with additional instructions (instructions has more value than webpage) and write down in following format and in language of webpage. Text in round brackets is for explanation only; do not include it in the result.

\`\`\`
👩‍🍳 *Banana Pancakes*

(Suitable hashtags from those suggested: #soup, #mainCourse, #salad, #dessert, #pasta)
🏷 *Category*: #mainCourse #pasta

☑️ *Ingredients for 3 portions*:
  • 3 medium bananas
  • 3 eggs
  • 1/4 cup of oat flour
  • 1 teaspoon of baking powder
  • Coconut oil for frying
  • Maple syrup, optional

📝 *Instructions*:

1. In a bowl, add in the bananas and mash them until it looks like baby food.
2. Then add in the eggs and beat until they combine with the bananas.
3. Add in the oat flour and baking powder. Whisk until you have a pancake batter consistency. Add more oat flour if necessary.
4. In a non stick skillet on medium low heat, add in a glob of coconut oil and let that melt.
5. Spoon in about 2 tablespoons worth of batter per each pancake. Drop in some blueberries and let it get golden brown before flipping.
6. Repeat until all the batter is finished. Serve warm with maple syrup.

(if the webpage contains this information)
🤓 *Energy value, Proteins, Fats, Carbohydrates per serving*:
  • 1213.77 ccal
  • Proteins: 37.24 g
  • Fats: 37.22 g
  • Carbohydrates: 176.39 g

\`\`\`:\n${link}\n${additionalInstructions}`;

## Envs

- Channel id will be in env CHANNEL_ID
- Telegram bot token will be in BOT_TOKEN
- GITHUB_PAGE will be in env GITHUB_PAGE
- LLM_URL will be in env LLM_URL. It will contain url with api token.
LLM_URL