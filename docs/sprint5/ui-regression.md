# UI-регресія на demo — Спринт 5 (задача 3.4)

Виконавець: Бєлянцева А. · 14.12.2026, 00:31–00:32 · macOS, Google Chrome, OpenJDK 27.0.1, Maven 3.10.3 · HEAD `5d4cd11`
Команда: `mvn -B test -DexcludedGroups=none -Dtest=StayNowHomePageTest,StayNowAdminAuthTest` → **Tests run: 11, Failures: 2, Errors: 1** (звіти — `ui-run/TEST-…ui.*.xml`)

| Тест-метод | TC | v1 (26.11.2026) | v2 (14.12.2026) | Коментар |
|---|---|---|---|---|
| `StayNowHomePageTest#homePageShowsHotelNameBookNowAndMenu` | TC-001 | Passed | Passed | |
| `StayNowHomePageTest#menuAnchorsAndAdminOpenLoginPage` | TC-002 | Passed | Passed | |
| `StayNowHomePageTest#ourRoomsSectionShowsRoomCards` | TC-003 | Passed | Passed | |
| `StayNowHomePageTest#checkAvailabilityUpdatesRoomLinks` | TC-004 | Passed | **Failed (Error)** | Timeout 10 с. Ймовірна причина — тест, а не demo: поле дати очищується `Keys.CONTROL + "a"` (`StayNowHomePage.java:120`); на macOS у Chrome Ctrl+A не виділяє текст, дата дописується до старої. Ручний TC-004 13.12.2026 — Passed. Дія: Чаплюк Д. — `Keys.chord(Keys.COMMAND/CONTROL, "a")` або `clear()`, повторити прогін |
| `StayNowHomePageTest#contactFormWithValidDataShowsThanks` | TC-020 | Passed | Passed | |
| `StayNowHomePageTest#shortSubjectIsRejected` | TC-021 | Passed | Passed | |
| `StayNowHomePageTest#shortMessageIsRejected` | TC-022 | Passed | Passed | |
| `StayNowAdminAuthTest#adminLoginOpensDashboard` | TC-023 | Passed | **Failed** | Вхід, адреса `/admin/`, Rooms/Report/Messages/Branding — пройшли; впала одна перевірка «перелік номерів 101/102/103»: у знімку (перші 300 символів) лише меню й заголовок таблиці. Причина не встановлена (перелік не довантажився або змінилися дані demo). Дія: повторити прогін; звірити з ручним TC-023 (Вігура С., 4.2) |
| `StayNowAdminAuthTest#wrongPasswordShowsErrorAndKeepsLoginForm` | TC-024 | Passed | Passed | |
| `StayNowAdminAuthTest#logoutReturnsToLoginPage` | TC-025 | Failed (Issue #12) | **Failed** | «після Logout очікується сторінка входу /admin, фактично: https://automationintesting.online/» — дефект demo **Issue #12 відтворюється** |
| `StayNowAdminAuthTest#adminLoginPageHeaderShowsFrontPageAndLogout` | TC-069 | Passed | Passed | |

Підсумок: 8 Passed, 3 Failed (1 — дефект demo #12, 2 — потребують повторного прогону: збій тесту на macOS і нез'ясована перевірка дашборда).

Стан на 15.12.2026: виправлення тестів TC-004 і TC-023 (Чаплюк Д.) у `main` ще немає (останній коміт у `main` — журнал регресії, 15.12.2026). Перепрогін не виконувався; TC-004 і TC-023 лишаються Failed до перепрогону з виправленим тестовим кодом. Після нього — оновити цю таблицю, журнал (`regression-log.xlsx`, «Підсумок») і розд. 6 звіту.
