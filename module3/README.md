# Модуль 3 — Jetpack Compose и архитектура Android-приложений

[Отчёт по модулю 3](report/module3-report.docx) · [Модуль 2](../#модуль-2--jetpack-compose)

Откройте папку `module3` в Android Studio как отдельный Gradle-проект.
Для сборки нужны совместимая JDK (17–22), Android SDK 35 и устройство с Android 8.0 или новее.
Точку входа `MainActivity` запускает приложение «МИРЭА · Модуль 3».

| Задание | Где проверить |
| --- | --- |
| 1. Вертикальный список | Главный экран. Прокрутите карточки до записи «Тестирование». |
| 2. Тема | Главный экран в светлом и тёмном режиме. Палитра и типографика находятся в пакете `theme`. |
| 3. Жизненный цикл | Logcat с фильтром `tag:Module3Lifecycle`. Сверните приложение, вернитесь в него и поверните устройство. |
| 4. ViewModel | Нажмите «Увеличить» и поверните устройство. Значение останется прежним. |
| 5. Навигация | Нажмите «Открыть детали» и вернитесь кнопкой «Назад». |
| 6. Адаптация | Сравните одну колонку при ширине окна меньше 600 dp и две колонки при ширине от 600 dp. |
| 7. TodoList | Нажмите «Открыть список задач». Откройте карточку или переключите её чекбокс. |
| 8. Тесты | Запустите локальные тесты и Compose UI-тесты. |

```sh
./gradlew assembleDebug testDebugUnitTest ktlintCheck lintDebug
./gradlew connectedDebugAndroidTest
adb logcat -d -s Module3Lifecycle:D '*:S'
```

Для запуска UI-тестов используйте эмулятор Android 11 (API 30). На нём прошли все четыре сценария. На API 37 текущая версия Espresso завершает запуск тестов ошибкой доступа к `InputManager.getInstance`.

TodoList использует три пакета. `data` читает `assets/todos.json`, преобразует DTO и хранит изменения статусов в памяти. `domain` содержит модель, контракт репозитория и два сценария. `presentation` обновляет состояние через ViewModel и отображает его на экранах Compose. При новом запуске процесса приложение снова считывает исходный JSON.

Палитра Tonal Spot с исходным цветом `#5459AA` рассчитана библиотекой [Material Color Utilities](https://github.com/material-foundation/material-color-utilities). Шрифт Manrope взят из [Google Fonts](https://fonts.google.com/specimen/Manrope) и предоставляется по [SIL Open Font License](FONT-LICENSE.txt).
