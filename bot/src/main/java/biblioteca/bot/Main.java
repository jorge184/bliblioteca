package biblioteca.bot;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class Main {
    public static void main(String[] args) {
        try {
            TelegramBotsApi apiTelegram = new TelegramBotsApi(DefaultBotSession.class);
            apiTelegram.registerBot(new BotBiblioteca());
            System.out.println("Bot encendido. Escríbele desde Telegram.");
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
