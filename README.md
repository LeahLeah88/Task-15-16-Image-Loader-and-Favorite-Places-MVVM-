# Android Kotlin — Task 15 & Task 16

Учебные Android-приложения, разработанные
на языке Kotlin.

## Task 15 — Image Loader

Приложение для загрузки изображений
с использованием трёх библиотек.

### Функциональность

- Загрузка изображений через Glide.
- Загрузка изображений через Picasso.
- Загрузка изображений через Coil.
- Три отдельных Fragment.
- Нижняя навигационная панель.
- Загрузка изображений по URL.
- Использование ViewBinding.
- Обработка ошибок загрузки.

## Task 16 — Favorite Places

Приложение для управления списком интересных
мест с использованием архитектуры MVVM.

### Функциональность

- RecyclerView с двумя типами элементов.
- Добавление элементов через FAB.
- Удаление элементов свайпом.
- Перемещение элементов Drag-and-Drop.
- Редактирование элементов.
- Добавление в избранное.
- Отмена удаления через Snackbar.
- Динамическое обновление списка.

### Архитектура MVVM

- Model — Place, PlacesRepository.
- View — MainActivity, PlacesFragment,
  PlacesAdapter.
- ViewModel — PlacesViewModel.

Для управления состоянием используется
LiveData, для обновления списка — DiffUtil.

## Используемые технологии

- Kotlin
- Android SDK
- Android Studio
- ViewBinding
- Fragment
- Material Design
- Glide
- Picasso
- Coil
- RecyclerView
- CardView
- MVVM
- ViewModel
- LiveData
- DiffUtil

## Структура репозитория

Task15/ — приложение Image Loader.
Task16/ — приложение Favorite Places MVVM.
README.md — описание проектов.

## Запуск

1. Клонировать репозиторий.
2. Открыть нужный проект в Android Studio.
3. Настроить JDK 17, SDK 35 и Gradle 8.9.
4. Выполнить Gradle Sync.
5. Запустить приложение на Android-устройстве
   или эмуляторе.

## Предварительный вид приложений

### Task 15

<img width="547" height="968" alt="image" src="https://github.com/user-attachments/assets/80fcfb01-7d5c-41e0-87cf-45c49db5ba96" />


### Task 16

<img width="553" height="969" alt="image" src="https://github.com/user-attachments/assets/a8da27c4-94cb-4ca3-89fa-f295ed6ad6d8" />


Изображения являются сгенерированными макетами
интерфейсов.

## Назначение

Проекты выполнены в рамках учебных заданий
№15 и №16 по Android-разработке на Kotlin.
