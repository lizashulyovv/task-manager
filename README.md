taskmanager

Обработка заказов.

Что реализовано?
- Producer создаёт заказы (обычные и срочные) и добавляет их в `BlockingQueue`
- Два Consumer-потока забирают заказы из очереди и обрабатывают их
- Обработанные заказы сохраняются в `ConcurrentHashMap`
- Аннотации `@OrderType` и `@Validate`
- Валидация полей через рефлексию
- Управление потоками через `ExecutorService`

Как запустить?
Открыть проект в GIGA IDE и запустить класс `Main.java`

Через консоль:
mvn clean compile
java -cp target/classes com.my.taskmanager.Main
