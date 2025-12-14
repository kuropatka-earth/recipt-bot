package com.kuzya;

import okhttp3.*;
import org.json.JSONObject;

import java.io.IOException;

public class LlmClient {

    private final OkHttpClient client = new OkHttpClient();
    private final String llmUrl = System.getenv("LLM_URL");
    private final String prompt1 = "Here is text webpage that contains some recipe. Grab full recipe from it and write down in following format and in language of webpage. Text in round brackets is for explanation only; do not include it in the result.\n\n" +
            "```\n" +
            "👩‍🍳 *Banana Pancakes*\n\n" +
            "(Suitable hashtags from those suggested: #soup, #mainCourse, #salad, #dessert, #pasta)\n" +
            "🏷 *Category*: #mainCourse #pasta\n\n" +
            "☑️ *Ingredients for 3 portions*:\n" +
            "  • 3 medium bananas\n" +
            "  • 3 eggs\n" +
            "  • 1/4 cup of oat flour\n" +
            "  • 1 teaspoon of baking powder\n" +
            "  • Coconut oil for frying\n" +
            "  • Maple syrup, optional\n\n" +
            "📝 *Instructions*:\n\n" +
            "1. In a bowl, add in the bananas and mash them until it looks like baby food.\n" +
            "2. Then add in the eggs and beat until they combine with the bananas.\n" +
            "3. Add in the oat flour and baking powder. Whisk until you have a pancake batter consistency. Add more oat flour if necessary.\n" +
            "4. In a non stick skillet on medium low heat, add in a glob of coconut oil and let that melt.\n" +
            "5. Spoon in about 2 tablespoons worth of batter per each pancake. Drop in some blueberries and let it get golden brown before flipping.\n" +
            "6. Repeat until all the batter is finished. Serve warm with maple syrup.\n\n" +
            "(if the webpage contains this information)\n" +
            "🤓 *Energy value, Proteins, Fats, Carbohydrates per serving*:\n" +
            "  • 1213.77 ccal\n" +
            "  • Proteins: 37.24 g\n" +
            "  • Fats: 37.22 g\n" +
            "  • Carbohydrates: 176.39 g\n\n" +
            "```:\n" +
            "%s";
    private final String prompt2 = "Here is text webpage that contains some recipe. After the link will be the additional instructions. Grab full recipe from webpage, combine it with with additional instructions (instructions has more value than webpage) and write down in following format and in language of webpage. Text in round brackets is for explanation only; do not include it in the result.\n\n" +
            "```\n" +
            "👩‍🍳 *Banana Pancakes*\n\n" +
            "(Suitable hashtags from those suggested: #soup, #mainCourse, #salad, #dessert, #pasta)\n" +
            "🏷 *Category*: #mainCourse #pasta\n\n" +
            "☑️ *Ingredients for 3 portions*:\n" +
            "  • 3 medium bananas\n" +
            "  • 3 eggs\n" +
            "  • 1/4 cup of oat flour\n" +
            "  • 1 teaspoon of baking powder\n" +
            "  • Coconut oil for frying\n" +
            "  • Maple syrup, optional\n\n" +
            "📝 *Instructions*:\n\n" +
            "1. In a bowl, add in the bananas and mash them until it looks like baby food.\n" +
            "2. Then add in the eggs and beat until they combine with the bananas.\n" +
            "3. Add in the oat flour and baking powder. Whisk until you have a pancake batter consistency. Add more oat flour if necessary.\n" +
            "4. In a non stick skillet on medium low heat, add in a glob of coconut oil and let that melt.\n" +
            "5. Spoon in about 2 tablespoons worth of batter per each pancake. Drop in some blueberries and let it get golden brown before flipping.\n" +
            "6. Repeat until all the batter is finished. Serve warm with maple syrup.\n\n" +
            "(if the webpage contains this information)\n" +
            "🤓 *Energy value, Proteins, Fats, Carbohydrates per serving*:\n" +
            "  • 1213.77 ccal\n" +
            "  • Proteins: 37.24 g\n" +
            "  • Fats: 37.22 g\n" +
            "  • Carbohydrates: 176.39 g\n\n" +
            "```:\n" +
            "%s\n" +
            "%s";

    public String call(String link) throws IOException {
        String prompt = String.format(prompt1, link);
        return performCall(prompt);
    }

    public String call(String link, String text) throws IOException {
        String prompt = String.format(prompt2, link, text);
        return performCall(prompt);
    }

    private String performCall(String prompt) throws IOException {
        MediaType mediaType = MediaType.parse("application/json");
        String jsonInputString = new JSONObject().put("prompt", prompt).toString();
        RequestBody body = RequestBody.create(mediaType, jsonInputString);
        Request request = new Request.Builder()
                .url(llmUrl)
                .post(body)
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }
            return new JSONObject(response.body().string()).getString("response");

        }
    }
}
