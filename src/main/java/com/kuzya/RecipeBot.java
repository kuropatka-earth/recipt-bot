package com.kuzya;

import com.vdurmont.emoji.EmojiParser;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.MessageEntity;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.util.List;
import java.util.Optional;


public class RecipeBot extends TelegramLongPollingBot {

    private final String channelId = System.getenv("CHANNEL_ID");
    private final String githubPage = System.getenv("GITHUB_PAGE");
    private final LlmClient llmClient = new LlmClient();

    @Override
    public String getBotUsername() {
        return "kuzya-recipe-bot";
    }

    @Override
    public String getBotToken() {
        return System.getenv("BOT_TOKEN");
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()) {
            Message message = update.getMessage();
            if (message.isChannelMessage() && message.getChatId().toString().equals(channelId)) {
                handleChannelMessage(message);
            } else if (message.isUserMessage()) {
                handlePrivateMessage(message);
            }
        }
    }

    private void handleChannelMessage(Message message) {
        if (message.hasText() && message.getText().startsWith(EmojiParser.parseToUnicode("👩‍🍳"))) {
            return;
        }

        List<MessageEntity> entities = Optional.ofNullable(message.getEntities()).orElse(List.of());
        Optional<String> url = entities.stream()
                .filter(entity -> entity.getType().equals("url"))
                .map(MessageEntity::getText)
                .findFirst();

        url.ifPresent(link -> {
            try {
                String text = Optional.ofNullable(message.getText()).orElse("");
                String response;
                if (text.strip().equals(link)) {
                    response = llmClient.call(link);
                } else {
                    response = llmClient.call(link, text);
                }
                sendMessage(message.getChatId(), response);
                deleteMessage(message.getChatId(), message.getMessageId());
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private void handlePrivateMessage(Message message) {
        String text = "Bot only for private usage. For more information visit github page " + githubPage;
        sendMessage(message.getChatId(), text);
    }

    private void sendMessage(long chatId, String text) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(String.valueOf(chatId));
        sendMessage.setText(text);
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void deleteMessage(long chatId, int messageId) {
        DeleteMessage deleteMessage = new DeleteMessage();
        deleteMessage.setChatId(String.valueOf(chatId));
        deleteMessage.setMessageId(messageId);
        try {
            execute(deleteMessage);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
