# Порівняння Surefire v1 і v2 по тест-методах — Спринт 5 (задача 3.3)

Виконавець: Бєлянцева А. · 14.12.2026 · `python3 tools/compare-surefire.py surefire-v1 surefire-v2` · параметризований метод = 1 метод (Failed, якщо впало хоч одне виконання) · v1: 129/17 F/1 E, v2: 129/9 F/0 E

| # | Клас | Метод | v1 | v2 | Перехід |
|---|---|---|---|---|---|
| 1 | AvailabilityTest | `bookBackToBackRegistersSecondStay` | Failed (1 E з 1) | Passed (1) | Failed → Passed: кандидат Verified |
| 2 | AvailabilityTest | `bookRegistersStay` | Passed (1) | Passed (1) | Passed → Passed |
| 3 | AvailabilityTest | `cancellationFeeAtBoundaries` | Failed (1 F з 7) | Failed (1 F з 7) | Failed → Failed: кандидат Reopened |
| 4 | AvailabilityTest | `checkInOnPreviousGuestCheckOutDayIsAllowed` | Failed (1 F з 1) | Passed (1) | Failed → Passed: кандидат Verified |
| 5 | AvailabilityTest | `checkOutOnNextGuestCheckInDayIsAllowed` | Failed (1 F з 1) | Passed (1) | Failed → Passed: кандидат Verified |
| 6 | AvailabilityTest | `freeCancellationRefundsEverything` | Passed (1) | Passed (1) | Passed → Passed |
| 7 | AvailabilityTest | `identicalIntervalIsNotAvailable` | Passed (1) | Passed (1) | Passed → Passed |
| 8 | AvailabilityTest | `intervalCoveringExistingStayIsNotAvailable` | Passed (1) | Passed (1) | Passed → Passed |
| 9 | AvailabilityTest | `intervalInsideExistingStayIsNotAvailable` | Passed (1) | Passed (1) | Passed → Passed |
| 10 | AvailabilityTest | `invalidIntervalThrows` | Passed (1) | Passed (1) | Passed → Passed |
| 11 | AvailabilityTest | `negativeTotalThrows` | Passed (1) | Passed (1) | Passed → Passed |
| 12 | AvailabilityTest | `otherRoomIsAvailable` | Passed (1) | Passed (1) | Passed → Passed |
| 13 | AvailabilityTest | `overlappingBookingIsRejected` | Passed (1) | Passed (1) | Passed → Passed |
| 14 | AvailabilityTest | `partialOverlapFromLeftIsNotAvailable` | Passed (1) | Passed (1) | Passed → Passed |
| 15 | AvailabilityTest | `refundAtBoundaries` | Failed (1 F з 7) | Failed (1 F з 7) | Failed → Failed: кандидат Reopened |
| 16 | BookingContactsTest | `invalidEmailIsRejected` | Passed (7) | Passed (7) | Passed → Passed |
| 17 | BookingContactsTest | `nullContactsAreRejected` | Passed (1) | Passed (1) | Passed → Passed |
| 18 | BookingContactsTest | `phoneFormatAtBoundaries` | Passed (6) | Passed (6) | Passed → Passed |
| 19 | BookingContactsTest | `validEmailIsAccepted` | Passed (3) | Passed (3) | Passed → Passed |
| 20 | BookingContactsTest | `validateAddsContactErrors` | Passed (1) | Passed (1) | Passed → Passed |
| 21 | BookingValidatorTest | `checkInBeforeTodayIsRejected` | Failed (2 F з 3) | Failed (2 F з 3) | Failed → Failed: кандидат Reopened |
| 22 | BookingValidatorTest | `checkInTodayOrLaterIsAccepted` | Passed (2) | Passed (2) | Passed → Passed |
| 23 | BookingValidatorTest | `checkOutNotAfterCheckInIsRejected` | Passed (3) | Passed (3) | Passed → Passed |
| 24 | BookingValidatorTest | `guestsAreAllowedFromOneToCapacity` | Passed (6) | Passed (6) | Passed → Passed |
| 25 | BookingValidatorTest | `nightsAreAllowedFromOneToThirty` | Failed (1 F з 6) | Passed (6) | Failed → Passed: кандидат Verified |
| 26 | BookingValidatorTest | `severalViolationsAreAllReported` | Passed (1) | Passed (1) | Passed → Passed |
| 27 | BookingValidatorTest | `validBookingHasNoErrors` | Passed (1) | Passed (1) | Passed → Passed |
| 28 | PriceCalculatorSeasonTest | `seasonAndWeekendCombine` | Failed (4 F з 6) | Failed (3 F з 6) | Failed → Failed: кандидат Reopened |
| 29 | PriceCalculatorSeasonTest | `seasonFactorAtBoundaries` | Passed (22) | Failed (2 F з 22) | Passed → Failed: РЕГРЕСІЯ, новий дефект |
| 30 | PriceCalculatorSeasonTest | `totalAcrossSeasonBoundaryAugustToSeptember` | Passed (1) | Passed (1) | Passed → Passed |
| 31 | PriceCalculatorSeasonTest | `totalAcrossSeasonBoundaryMayToJune` | Failed (1 F з 1) | Passed (1) | Failed → Passed: кандидат Verified |
| 32 | PriceCalculatorSeasonTest | `weekendNightsAreFridayAndSaturday` | Failed (2 F з 7) | Passed (7) | Failed → Passed: кандидат Verified |
| 33 | PriceCalculatorSeasonTest | `weekendSurchargeAppliedOnFridayAndSaturdayOnly` | Failed (2 F з 4) | Passed (4) | Failed → Passed: кандидат Verified |
| 34 | PriceCalculatorTotalTest | `nightPriceAppliesSeasonFactorWithTwoDecimals` | Passed (5) | Passed (5) | Passed → Passed |
| 35 | PriceCalculatorTotalTest | `nightPriceRejectsNonPositiveBase` | Passed (3) | Passed (3) | Passed → Passed |
| 36 | PriceCalculatorTotalTest | `nightPriceRejectsNullBase` | Passed (1) | Passed (1) | Passed → Passed |
| 37 | PriceCalculatorTotalTest | `nightPriceRoundsHalfUp` | Failed (1 F з 1) | Passed (1) | Failed → Passed: кандидат Verified |
| 38 | PriceCalculatorTotalTest | `nightPriceWeekendSurchargeHasScaleTwo` | Passed (1) | Passed (1) | Passed → Passed |
| 39 | PriceCalculatorTotalTest | `totalAlwaysHasScaleTwo` | Passed (1) | Passed (1) | Passed → Passed |
| 40 | PriceCalculatorTotalTest | `totalAppliesLongStayDiscountFromSevenNights` | Passed (2) | Passed (2) | Passed → Passed |
| 41 | PriceCalculatorTotalTest | `totalDiscountRoundsHalfUp` | Passed (2) | Passed (2) | Passed → Passed |
| 42 | PriceCalculatorTotalTest | `totalRejectsCheckOutNotAfterCheckIn` | Passed (1) | Passed (1) | Passed → Passed |
| 43 | PriceCalculatorTotalTest | `totalRejectsNonPositiveBase` | Passed (2) | Passed (2) | Passed → Passed |
| 44 | ExampleTest | `twoWeekdayNightsRegularSeason` (постачальник, у метрики не входить) | Passed (1) | Passed (1) | Passed → Passed |
| 45 | ExampleTest | `validBookingHasNoErrors` (постачальник, у метрики не входить) | Passed (1) | Passed (1) | Passed → Passed |

Методів команди: 43 (без ExampleTest).
  Passed → Passed: 30
  Failed → Passed: 8
  Failed → Failed: 4
  Passed → Failed: 1

CSV: docs/sprint5/surefire-compare.csv
