# Протокол 4.4 — модульні кейси на v2 через jshell

Дата: 13.12.2026 · Виконавець: Бєлянцева А. (ІТ) · Модуль: code/modules/staynow/v2 (staynow-module 2.0.0, архів ТЗЯПЗ_Спринт5_code.zip; MD5 класів звірено з копією в ~/Downloads/code/modules/staynow/v2)
Команда: `jshell --class-path target/classes module-cases-v2.jsh` (JDK 21, класи v2 скомпільовано javac без змін)

```
Модуль v2, 2026-12-13T18:26:04, JDK 21.0.13.1
TC-045 | очікувано: [] (30 ночей допустимо)                       | фактично: []
TC-046 | очікувано: [INVALID_NIGHTS] ≈ NIGHTS_OUT_OF_RANGE        | фактично: [NIGHTS_OUT_OF_RANGE]
TC-047 | очікувано: [INVALID_GUESTS] ≈ GUESTS_OUT_OF_RANGE        | фактично: [GUESTS_OUT_OF_RANGE]
TC-048 | очікувано: [INVALID_GUESTS] ≈ GUESTS_OUT_OF_RANGE        | фактично: [GUESTS_OUT_OF_RANGE]
TC-049 | очікувано: містить INVALID_DATE_ORDER ≈ CHECK_OUT_NOT_AFTER_CHECK_IN | фактично: [CHECK_OUT_NOT_AFTER_CHECK_IN]
TC-050 | очікувано: [INVALID_CHECKIN_PAST] ≈ CHECK_IN_IN_PAST     | фактично: []
TC-051 | очікувано: false                                         | фактично: false
TC-052 | очікувано: true                                          | фактично: true
TC-053 | очікувано: false                                         | фактично: false
TC-054 | очікувано: true (пт 07.05.2027)                          | фактично: true
TC-055 | очікувано: false (чт 06.05.2027)                         | фактично: false
TC-056 | очікувано: 1.30                                          | фактично: 1.30
TC-057 | очікувано: 1.00                                          | фактично: 1.00
TC-058 | очікувано: 0.80                                          | фактично: 0.80
TC-059 | очікувано: 6300.00                                       | фактично: 6300.00
TC-060 | очікувано: 6570.00                                       | фактично: 6570.00
TC-061 | очікувано: 11.85                                         | фактично: 11.85
TC-062 | очікувано: java.lang.IllegalArgumentException            | фактично: java.lang.IllegalArgumentException: Базовий тариф має бути додатним
TC-063 | очікувано: 0.00                                          | фактично: 500.00
TC-064 | очікувано: 500.00                                        | фактично: 500.00
TC-065 | очікувано: 1000.00                                       | фактично: 1000.00
TC-066 | очікувано: крок 4 без винятку; крок 5 true               | фактично: true
TC-067 | очікувано: крок 4 без винятку; крок 5 false              | фактично: false
TC-070 | очікувано: false                                         | фактично: false
TC-071 | очікувано: true (сб 08.05.2027)                          | фактично: true
TC-072 | очікувано: false (нд 09.05.2027)                         | фактично: false
```

Підсумок: 26 кейсів, Passed 24, Failed 2 (TC-050 — BUG-M02 #8, TC-063 — BUG-M06 #3). TC-046…TC-049: коди помилок у кейсах названо за припущенням (аркуш «Припущення», п. 3), у модулі — NIGHTS_OUT_OF_RANGE / GUESTS_OUT_OF_RANGE / CHECK_OUT_NOT_AFTER_CHECK_IN; зараховано Passed за змістом — рішення КТ Гетьман Є. 13.12.2026.
