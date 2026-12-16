# Модуль 3 — Практические задания 1–2

Проект Android Studio (Kotlin + Jetpack Compose + Material 3) по методичке
«Модуль 3 — Практические задания 1-2».

В проекте выполнены оба задания:

## Задание 1 — прокручиваемый список (LazyColumn)

- `app/src/main/java/com/example/module3task1/Card.kt` — `data class Card(@DrawableRes val imageResource: Int, val title: String, val content: String)`.
- `app/src/main/java/com/example/module3task1/MainActivity.kt` — коллекция `cardList` из 8 объектов `Card` и функция `ListSample()`:
  `LazyColumn { items(items = cardList) { ... } }`, каждый элемент — `Card` с `Image` и двумя `Text` (заголовок и описание) в `Row`.
- `app/src/main/res/drawable/card_image_1.png … card_image_8.png` — изображения для карточек.

## Задание 2 — настройка темы приложения

- `ui/theme/Color.kt` — пользовательская цветовая палитра (Light и Dark), сгенерированная в Material Theme Builder (seed `#7C4DFF`).
- `app/src/main/res/font/montserrat_*.ttf` — шрифты Montserrat с Google Fonts.
- `ui/theme/Type.kt` — `Montserrat` (`FontFamily`) и `CustomTypography` (`Typography`) на этом шрифте.
- `ui/theme/Shape.kt` — пользовательские формы `small`, `medium`, `large` (и `extraSmall`, `extraLarge`).
- `ui/theme/Theme.kt` — `Module3Task1Theme` применяет `colorScheme`, `typography = CustomTypography` и `shapes = Shapes`.

## Запуск

Android Studio → **Open** → папка `Module3_Task1` → Run ▶.

Отдельный проект `Module3_Task2` содержит демонстрационный экран темы из задания 2.
