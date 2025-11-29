package org.example;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class DailyBot extends TelegramLongPollingBot {

    private static final String BOT_TOKEN = "8368905149:AAGwCsvQBz88Q2qibO2kharNJwmtyUj2-tw";
    private static final long TARGET_CHAT_ID =295265787
            ;

    private static final List<String> MESSAGES = List.of(
            "Ты — самое спокойное и родное место, куда мне всегда хочется возвращаться \uD83E\uDEF6\uD83C\uDFFC",
            "Спасибо тебе за то, что рядом с тобой мне легко быть собой\uD83D\uDC8B",
            "Когда ты пишешь или звонишь, мир сразу становится теплее\uD83D\uDE0D",
            "Мне так нравится, как ты умеешь поддержать даже тогда, когда я молчу\uD83E\uDD70",
            "Ты делаешь мою жизнь мягче, светлее и намного уютнее\uD83D\uDE18",
            "Каждый день я думаю о тебе с нежностью и бесконечным теплом❤\uFE0F",
            "Мне очень повезло встретить человека, который чувствует меня так тонко\uD83E\uDD79",
            "С тобой рядом даже самые обычные моменты становятся особенными\uD83D\uDC40",
            "Мне приятно знать, что я у тебя есть, и что ты есть у меня\uD83D\uDC95",
            "Ты удивительным образом приносишь спокойствие даже в самые беспокойные дни\uD83D\uDE0A",
            "Мне нравится, как ты говоришь, как смотришь, как смеёшься — всё в тебе родное❤\uFE0F\u200D\uD83D\uDD25",
            "С тобой я чувствую себя нужной, важной и по-настоящему любимой\uD83D\uDC83\uD83C\uDFFC",
            "Спасибо, что ты умеешь делить со мной и радости, и тишину\uD83D\uDC85\uD83C\uDFFC",
            "Ты — человек, рядом с которым хочется строить будущее и наслаждаться настоящим\uD83D\uDC69\uD83C\uDFFC\u200D❤\uFE0F\u200D\uD83D\uDC8B\u200D\uD83D\uDC68\uD83C\uDFFB",
            "Каждый раз, когда думаю о тебе, внутри становится настолько тепло, что хочется улыбаться\uD83E\uDD8A"

            );

    private final Random random = new Random();

    public DailyBot() {
        startScheduler(); // запускаем ежедневные сообщения
    }

    @Override
    public String getBotUsername() {
        return "ТВОЙ_USERNAME_БОТА";
    }

    @Override
    public String getBotToken() {
        return BOT_TOKEN;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()) {
            long chatId = update.getMessage().getChatId();
            System.out.println("chatId = " + chatId);
        }
    }

    // ---- ПЛАНИРОВЩИК ----
    private void startScheduler() {
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        Runnable task = () -> {
            try {
                String msg = MESSAGES.get(random.nextInt(MESSAGES.size()));

                SendMessage message = new SendMessage();
                message.setChatId(TARGET_CHAT_ID);
                message.setText(msg);

                execute(message);

                System.out.println("Отправлено сообщение: " + msg);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        // время отправки (например 10:00)
        int targetHour = 20;
        int targetMinute = 0;

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextRun = now.withHour(targetHour).withMinute(targetMinute).withSecond(0);

        if (now.isAfter(nextRun)) {
            nextRun = nextRun.plusDays(1);
        }

        long delay = Duration.between(now, nextRun).toMillis();
        long period = TimeUnit.DAYS.toMillis(1);

        scheduler.scheduleAtFixedRate(task, delay, period, TimeUnit.MILLISECONDS);
    }
}
