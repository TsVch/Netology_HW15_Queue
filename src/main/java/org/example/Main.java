package org.example;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslan", "Olesya", "Vika");

        // Создаём очередь и заполняем её из списка firstClients
        Queue<String> clients = new LinkedList<>(firstClients);

        // Ограничение на максимальное количество клиентов (чтобы не переполнить память)
        int maxClients = 100;
        int processed = 0;
        // Обрабатываем клиентов, пока очередь не пуста и не превышен лимит
        while (!clients.isEmpty() && processed < maxClients) {
            // Извлекаем клиента из начала очереди
            String client = clients.poll();
            processed++;

            // Обрабатываем клиента
            System.out.println(client + " сделал(а) новый маникюр");

            // С вероятностью 50% добавляем друга (только если не превышен лимит)
            if (Math.random() < 0.5 && processed < maxClients) {
                String friend = "a friend of " + client;
                clients.add(friend);
            }
        }

        System.out.println("\nВсего обработано клиентов: " + processed);
    }
}
