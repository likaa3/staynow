# Протокол прогонів Surefire — Спринт 5 (задачі 1.3, 3.1–3.4)

Виконавець: Бєлянцева А. (ІТ) · Дата: 14.12.2026, 00:31–00:32 (UTC+2) · Середовище: macOS, OpenJDK 27.0.1, Apache Maven 3.10.3, Google Chrome
Репозиторій: `likaa3/staynow`, HEAD `5d4cd11` · Скрипт: `tools/run-sprint5.sh` · Повні логи й звіти: `surefire-v1/`, `surefire-v2/`, `ui-run/`, `surefire-compare.md`

## 1.3 Базова лінія v1 (`mvn -B clean test` на `main`)

`Tests run: 129, Failures: 17, Errors: 1, Skipped: 0` — **збігається** з `docs/sprint4/surefire-summary.md` (129 / 17 F / 1 E). Розбіжності з базовою лінією немає.

| Клас | Tests run | F | E |
|---|---|---|---|
| AvailabilityTest | 27 | 4 | 1 |
| BookingContactsTest | 18 | 0 | 0 |
| BookingValidatorTest | 22 | 3 | 0 |
| ExampleTest (постачальник) | 2 | 0 | 0 |
| PriceCalculatorSeasonTest | 41 | 9 | 0 |
| PriceCalculatorTotalTest | 19 | 1 | 0 |

## 3.1 Збірка v2

`code/modules/staynow/v2` з архіву `ТЗЯПЗ_Спринт5_code.zip` (staynow-module 2.0.0) + `src/test/java` команди без змін. `mvn -q test-compile` — **OK**, тести скомпілювалися без жодних змін.

## 3.2 Прогін v2 (`mvn -B clean test` у `code/modules/staynow/v2`)

`Tests run: 129, Failures: 9, Errors: 0, Skipped: 0`

| Клас | Tests run | F | E | Червоні виконання |
|---|---|---|---|---|
| AvailabilityTest | 27 | 2 | 0 | `cancellationFeeAtBoundaries` [3] (7 днів: expected 0.00, was 500.00); `refundAtBoundaries` [2] (expected 1000.00, was 500.00) |
| BookingContactsTest | 18 | 0 | 0 | — |
| BookingValidatorTest | 22 | 2 | 0 | `checkInBeforeTodayIsRejected` [1], [2] («Очікувалась помилка CHECK_IN_IN_PAST, отримано: []») |
| ExampleTest | 2 | 0 | 0 | — |
| PriceCalculatorSeasonTest | 41 | 5 | 0 | `seasonFactorAtBoundaries` [20] 2026-11-01, [21] 2026-11-30 (expected 0.80, was 1.00); `seasonAndWeekendCombine` [4]–[6] 13–15.11.2026 (expected 92.00/92.00/80.00, was 115.00/115.00/100.00) |
| PriceCalculatorTotalTest | 19 | 0 | 0 | — |

9 падінь = BUG-M02 (2) + BUG-M06 (2) + регресія v2 BUG-M07 (5).

## 3.3 Порівняння по 43 методах команди (`surefire-compare.md`)

| Перехід | Методів | Що означає |
|---|---|---|
| Passed → Passed | 30 | — |
| Failed → Passed | 8 | кандидати Verified: BUG-M01 (1), BUG-M03 (3), BUG-M04 (1), BUG-M05 (3) |
| Failed → Failed | 4 | BUG-M02 (1), BUG-M06 (2) — Reopened; `seasonAndWeekendCombine` — рядки BUG-M03 тепер проходять, падають рядки листопада (BUG-M07) |
| Passed → Failed | 1 | **регресія**: `seasonFactorAtBoundaries` → BUG-M07 |

## 3.4 UI-прогін на demo (`mvn -B test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest`)

`Tests run: 11, Failures: 2, Errors: 1, Skipped: 0` — деталі в `ui-regression.md`.
