# Курс QA: подготовка компьютера

Здесь всё, что нужно установить перед курсом по автотестам на Java, и стартовый проект,
который проверяет, что всё работает. Ссылки ведут на сервер компании и открываются
без VPN.

**Коротко:**

1. Установите программы из раздела 1.
2. Скачайте этот проект и запустите тесты (раздел 3).
3. Если тесты прошли, компьютер готов к курсу.

## 1. Установите программы


| Программа | Windows | macOS, Apple Silicon (M1 и новее) | macOS, Intel | Linux |
|---|---|---|---|---|
| JDK 17 (Java) | [скачать .msi](https://nexus-labs.globus-ltd.com/repository/qa-tools/jdk/latest/windows-x64.msi) | [скачать .pkg](https://nexus-labs.globus-ltd.com/repository/qa-tools/jdk/latest/macos-arm64.pkg) | [скачать .pkg](https://nexus-labs.globus-ltd.com/repository/qa-tools/jdk/latest/macos-x64.pkg) | [скачать .tar.gz](https://nexus-labs.globus-ltd.com/repository/qa-tools/jdk/latest/linux-x64.tar.gz) |
| Git | [скачать .exe](https://nexus-labs.globus-ltd.com/repository/qa-tools/git/latest/windows-x64.exe) | в терминале: `xcode-select --install` | в терминале: `xcode-select --install` | `sudo apt install git` |
| IntelliJ IDEA | [скачать .exe](https://nexus-labs.globus-ltd.com/repository/qa-tools/idea/latest/windows-x64.exe) | [скачать .dmg](https://nexus-labs.globus-ltd.com/repository/qa-tools/idea/latest/macos-arm64.dmg) | [скачать .dmg](https://nexus-labs.globus-ltd.com/repository/qa-tools/idea/latest/macos-x64.dmg) | [скачать .tar.gz](https://nexus-labs.globus-ltd.com/repository/qa-tools/idea/latest/linux-x64.tar.gz) |
| Postman | [скачать .exe](https://nexus-labs.globus-ltd.com/repository/qa-tools/postman/latest/windows-x64.exe) | [скачать .zip](https://nexus-labs.globus-ltd.com/repository/qa-tools/postman/latest/macos-arm64.zip) | [скачать .zip](https://nexus-labs.globus-ltd.com/repository/qa-tools/postman/latest/macos-x64.zip) | [скачать .tar.gz](https://nexus-labs.globus-ltd.com/repository/qa-tools/postman/latest/linux-x64.tar.gz) |

| Google Chrome | [google.com/chrome](https://www.google.com/chrome/) 


Подсказки по установке:

- **JDK 17.** После установки откройте **новое** окно терминала и выполните `java -version`:
  в ответе должно быть `17`. В Linux распакуйте архив и пропишите путь к папке `bin` в `PATH`.
- **IntelliJ IDEA.** Это бесплатная сборка с открытым исходным кодом (бывшая Community Edition).
- **Git.** В установщике для Windows можно оставить все настройки по умолчанию.
- **Postman.** На macOS распакуйте архив и перенесите Postman.app в папку «Программы».
- **Google Chrome** нужен для UI-тестов. Драйвер для него Selenium скачает сам.


## 2. Библиотеки

Это библиотеки и плагины. Maven скачает их сам при первом запуске проекта, тоже с сервера компании.

| Инструмент | Что это | Где подключено |
|---|---|---|
| Maven | сборка проекта и запуск тестов | встроен в IntelliJ IDEA; в проекте есть `mvnw`, он скачивает Maven сам |
| JUnit 5 | тесты и проверки | `pom.xml` |
| REST Assured | API-тесты | `pom.xml` |
| Selenium WebDriver | UI-тесты в браузере | `pom.xml`; драйвер для Chrome скачивается при первом UI-тесте |
| Allure Report | отчёты о тестах | `pom.xml`; отчёт строится командой `mvnw allure:serve` |

## 3. Первый запуск

1. Скачайте проект: `git clone https://git-labs.globus-ltd.com/qa-course/start.git`
   (или кнопка **Code → zip** вверху этой страницы).
2. В IntelliJ IDEA: **Open** → папка `start`. Если IDEA спросит, доверяете ли вы проекту, ответьте **Trust Project**.
3. Проверьте, что выбрана Java 17: **File → Project Structure → Project → SDK**.
4. Запустите тесты. В терминале в папке проекта:
   - Windows: `mvnw.cmd test`
   - macOS и Linux: `./mvnw test`

   Или в IDEA: правой кнопкой по папке `src/test/java` → **Run 'All Tests'**.

   Первый запуск идёт дольше: скачиваются Maven и библиотеки. Во время UI-теста на пару секунд откроется Chrome.
5. В конце должно быть `Tests run: 4, Failures: 0, Errors: 0` и `BUILD SUCCESS`.
6. Отчёт Allure: `mvnw.cmd allure:serve` (Windows) или `./mvnw allure:serve` (macOS, Linux).
   Отчёт откроется в браузере; остановить сервер: `Ctrl+C` в терминале.

## 4. Для своих проектов

Этот проект уже настроен на сервер компании (папка `.mvn`). Чтобы так же работали ваши новые проекты,
скачайте [settings.xml](https://nexus-labs.globus-ltd.com/repository/qa-tools/maven/settings.xml)
и положите его в `~/.m2/settings.xml` (в Windows: `C:\Users\<имя>\.m2\settings.xml`).

## 5. Если что-то не получилось

- **`java` не найдена или версия не 17.** Откройте новое окно терминала или перезагрузите компьютер.
  Если не помогло, переустановите JDK и включите в установщике пункты про `PATH` и `JAVA_HOME`, если они есть.
- **`./mvnw: Permission denied`** (macOS, Linux; бывает, если проект скачан архивом): выполните `chmod +x mvnw`.
- **macOS: «Не удаётся открыть приложение».** Нажмите на программу правой кнопкой → **Открыть** → **Открыть**.
- **UI-тест падает с ошибкой про Chrome.** Установите Google Chrome и запустите тесты ещё раз.
- **Ничего не помогает.** Напишите преподавателю и приложите текст ошибки из терминала.
