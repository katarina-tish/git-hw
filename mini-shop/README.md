# Мини-магазин: UI-автотесты

Небольшой учебный проект с авторизацией, каталогом и корзиной. Цель — практика Selenium, JUnit 5 и Page Object Model.

Магазин запускается локально. Авторизация имитируется в браузере (student / demo123), корзина хранится в sessionStorage. Это учебный стенд, не настоящий интернет-магазин.

## Структура

- `src/main/java/shop/ShopServer.java` — локальный HTTP-сервер.
- `src/main/resources` — три страницы, JavaScript и CSS.
- `src/test/java/pages` — LoginPage, CatalogPage, CartPage.
- `src/test/java/tests/ShopTest.java` — пять сценариев.

## Проверки

1. Успешная авторизация.
2. Ошибка при неверном пароле.
3. Наличие двух товаров в каталоге.
4. Добавление кружки в корзину, имя товара и итоговая стоимость.
5. Удаление товара, пустая корзина и нулевая стоимость.

## Запуск

JDK 17, Google Chrome. Открыть папку mini-shop как Maven-проект в IntelliJ IDEA.

В PowerShell из папки mini-shop:

```powershell
.\mvnw.cmd clean test
```

Selenium Manager подбирает драйвер Chrome (при первом запуске может понадобиться интернет).
Для ручного просмотра запустить main в ShopServer и открыть адрес из консоли.
