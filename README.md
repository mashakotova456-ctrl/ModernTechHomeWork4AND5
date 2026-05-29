# Современные технологии программирования

**Студент:** Коломейцева Мария  
**Группа:** ПИ24-1В  
**Вариант:** 5  

## Структура проекта

```
lab4/
├── part1/               # Вложенные классы
│   ├── Computer.java    — Builder (static nested)
│   ├── Library.java     — Inner class (Book)
│   └── Memory.java      — Local & anonymous classes
├── part2/               # Вложенные интерфейсы
│   └── EventSystem.java — EventHandler & EventFilter
├── part3/               # Обобщения
│   ├── Stack.java       — Generic stack
│   ├── NumberUtils.java — Wildcards (? extends Number)
│   └── WildcardDemo.java
├── part4/               # Исключения, try-with-resources
│   ├── BankAccount.java
│   ├── BankException.java
│   ├── BankTest.java
│   ├── DatabaseLayer.java, DataService.java, ServiceException.java
│   ├── ExceptionBasics.java
│   ├── FileLogger.java
│   └── InsufficientFundsException.java, InvalidAmountException.java
├── part5/               # Коллекции
│   ├── SimpleCache.java — LRU-кэш (LinkedHashMap)
│   └── Result.java      — Generic Result<T>
└── part6/
    └── answers.md       — Ответы на контрольные вопросы

lab5/
├── part1/               # Коллекции и Stream API
│   ├── TaskManager.java
│   ├── TextAnalyzer.java
│   ├── PhoneBook.java
│   └── StudentAnalytics.java
├── part2/               # I/O, сериализация
│   ├── FileOperations.java
│   └── SerializationDemo.java
├── part3/               # Многопоточность
│   ├── ThreadBasics.java
│   ├── SynchronizationDemo.java
│   ├── ProducerConsumerDemo.java
│   └── InterruptionDemo.java
├── part4/               # Callable & ExecutorService
│   └── FileSearchTask.java
└── part5/
    └── answers.md       — Ответы на контрольные вопросы
```
