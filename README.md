## [REST API](http://localhost:8080/doc)

## Концепция:

- Spring Modulith
    - [Spring Modulith: достигли ли мы зрелости модульности](https://habr.com/ru/post/701984/)
    - [Introducing Spring Modulith](https://spring.io/blog/2022/10/21/introducing-spring-modulith)
    - [Spring Modulith - Reference documentation](https://docs.spring.io/spring-modulith/docs/current-SNAPSHOT/reference/html/)

```
  url: jdbc:postgresql://localhost:5432/jira
  username: jira
  password: JiraRush
```

- Есть 2 общие таблицы, на которых не fk
    - _Reference_ - справочник. Связь делаем по _code_ (по id нельзя, тк id привязано к окружению-конкретной базе)
    - _UserBelong_ - привязка юзеров с типом (owner, lead, ...) к объекту (таска, проект, спринт, ...). FK вручную будем
      проверять

## Аналоги

- https://java-source.net/open-source/issue-trackers

## Тестирование

- https://habr.com/ru/articles/259055/

## ✅ Выполненные задачи

### 1-6. Базовый задачи


### 7. Система тегов для задач
**Реализовано в:**
- `src/main/java/com/javarush/jira/bugtracking/task/TaskTagController`
- `src/main/java/com/javarush/jira/bugtracking/task/TaskTagService`

**Функциональность:**
- Добавление тегов к задачам
- Удаление тегов
- Фильтрация задач по тегам
- Управление тегами через REST API

### 8. Трекинг времени выполнения задач
**Реализовано в:**
- `src/main/java/com/javarush/jira/bugtracking/task/TaskTimeService`

**Тесты:**
- `src/test/java/com/javarush/jira/bugtracking/task/TaskTimeServiceTest`

**Функциональность:**
- Старт/стоп таймера выполнения задачи
- Расчет общего времени, затраченного на задачу

### 9-10. Дополнительный функционал
- Для запуска через докер необходимо в `application-prod.properties` прописать свою действующую почту.
- DockerFile:  docker build -t jirarush-app:latest . 
- DockerCompose: docker-compose up -d 

### 11. Многоязычная email-рассылка
**Реализовано в:**
- `MailService` - сервис отправки писем
- `MailListeners` - обработчики email-событий

**Особенности реализации:**
- Отправка писем на языке, выбранном пользователем на главной странице
- Английский язык используется по умолчанию
- Динамическое переключение языков без перезагрузки приложения

## ⚙️ Настройка почтового сервиса

Для работы email-рассылки необходимо настроить почтовый сервер в `application-prod.properties`:

```properties
# Обязательные настройки
spring.mail.host=smtp.yandex.ru
spring.mail.port=465
spring.mail.username=your_login@yandex.ru
spring.mail.password=your_app_password  # Пароль почты!

# Дополнительные настройки для Yandex
spring.mail.protocol=smtp
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.ssl.enable=true
spring.mail.properties.mail.smtp.ssl.trust=smtp.yandex.ru







