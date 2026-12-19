# Лабораторные по Android — Kotlin, AndroidX

Девять лабораторных работ по Android-разработке в одном Gradle-проекте.
Каждый модуль — отдельное приложение.

## Что внутри

| Модуль | Тема | Ключевые классы |
|---|---|---|
| `lab01` | Фрагмент, два текстовых поля, две кнопки, Toast, ViewBinding | `FirstFragment` |
| `lab02_1` | Колбэк от фрагмента к активити | `MainFragment`, `SomeFragmentClickListener` |
| `lab02_2` | Навигация фрагментами через GreenRobot EventBus | `Fragment1..3`, `OpenFragment2Event` |
| `lab02_3` | Паттерн BaseActivity/BaseFragment | `BaseActivity`, `BaseFragment` |
| `lab02_4` | Обмен данными между фрагментами через шину Otto | `FragmentA`, `FragmentB`, `MyApp` |
| `lab02_5` | Вложенные фрагменты через `childFragmentManager` | `ParentFragment`, `ChildFragment` |
| `lab03` | Простейший UI: четыре кнопки и Toast | `MainActivity` |
| `lab04` | Явные и неявные интенты, `startActivityForResult` | `MainActivity`, `Activity2` |
| `lab3_layouts` | Одна разметка тремя способами + landscape-вариант | `MainActivity` |

## Требования

- JDK 17
- Android SDK 33
- Gradle 7.5 (wrapper в комплекте)

## Как собрать всё

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=$HOME/Library/Android/sdk
./gradlew assembleDebug
```

APK появятся в `<модуль>/build/outputs/apk/debug/`.

## Как запустить один модуль

В Android Studio выберите его конфигурацию, либо:

```bash
./gradlew :lab04:installDebug
```

## Тесты

```bash
./gradlew testDebugUnitTest
```

## Примечания

- В `lab04` намеренно используются устаревшие `startActivityForResult` и
  `onActivityResult` — этого требовало задание.
