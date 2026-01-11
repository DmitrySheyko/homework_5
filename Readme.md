**Алгоритм запуска приложения**
1) Выгрузить приложение из репозитория.
2) В меню File -> Project Structure установить SDK версии 21 (например Coretto-21).
3) Собрать приложение с помощью Maven командой: mvn clean compile package -DskipTests
4) Открыть командную строку Windows или терминал Linux и создать внутреннюю сеть командой:   
   docker network create --driver bridge homework_5_network
5) В командной строке перейти в папку приложения и выполнить команду: docker-compose up -d.


**Завершение работы приложения**  
Выполнить команду docker-compose down -v


**Как проверить работу приложения**  

1) Проверка через KAFKA_UI по адресу http://localhost:8085/  
Необходимо перейти в раздел TOPICS и проверить, что создались топики: 
- dbz.public.users - топик с объектами User полученными из БД. В топике должно быть 4 сообщения.
- dbz.public.orders - топик с объектами Order полученными из БД. В топике должно быть 5 сообщений.

2) Проверка через логи приложения. 
Необходимо перейти в логи приложения application_homework_5.

В логах должны быть 4 сообщения консьюмера, получившего через Kafka-Connect четырех User, записанных в БД:
- UserConsumer. Получен user: UserDto(id=1, name=John Doe, email=john@example.com, createdAt=2026-01-11T17:53:38.928955)
- UserConsumer. Получен user: UserDto(id=2, name=Jane Smith, email=jane@example.com, createdAt=2026-01-11T17:53:39.019091)
- UserConsumer. Получен user: UserDto(id=3, name=Alice Johnson, email=alice@example.com, createdAt=2026-01-11T17:53:39.025513)
- UserConsumer. Получен user: UserDto(id=4, name=Bob Brown, email=bob@example.com, createdAt=2026-01-11T17:53:39.032542)

В логах должны быть 5 сообщений консьюмера, получившего из через Kafka-Connect пять Order, записанных в БД:
- OrderConsumer. Получен order: OrderDto(id=1, userId=1, productName=Product A, quantity=2, orderDate=2026-01-11T17:53:39.009663)
- OrderConsumer. Получен order: OrderDto(id=2, userId=1, productName=Product B, quantity=1, orderDate=2026-01-11T17:53:39.015266)
- OrderConsumer. Получен order: OrderDto(id=3, userId=2, productName=Product C, quantity=5, orderDate=2026-01-11T17:53:39.022254)
- OrderConsumer. Получен order: OrderDto(id=4, userId=3, productName=Product D, quantity=3, orderDate=2026-01-11T17:53:39.029251)
- OrderConsumer. Получен order: OrderDto(id=5, userId=4, productName=Product E, quantity=4, orderDate=2026-01-11T17:53:39.036462)

3) Проверить работу Prometheus можно через браузер по адресу http://localhost:9090/

4) Проверить работу Grafana можно через браузер по адресу http://localhost:3000/   Пароль: admin, login: admin.
- Перед импортом конфигурационного файла зайти в меню Configuration -> Data sources. 
- Нажать кнопку Add data source.
- В списке выбрать Prometheus. Ввести URL http://prometheus:9090
- Зайти в меню Create -> import.
- Нажать кнопку Upload JSON file и выбрать путь к файлу конфигурации homework_5\grafana\dashboards\connect.json
- Выбрать актуальный временной период отображения данных


**Описание приложения**  
Порядок работы приложения определен в методе mainMethod() класса mainService.
Метод помечен аннотацией Postconstruct, поэтому начинает работу сразу после запуска приложения.
Метод запускает следующие этапы работы:
1) проверка, готова ли Kafka к работе;
2) проверка, готова ли Kafka-connect к работе;
3) отправка запроса в Kafka-Connect для создания коннектора;
4) создание тестовых объектов User и Order и сохранение их в БД;
5) запуск консьюмеров, считывающих топики: dbz.public.users, dbz.public.orders;