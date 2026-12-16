package ua.kpi.tzyapz.staynow.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object головної сторінки demo-застосунку «СтейНау» (https://automationintesting.online,
 * demo зі спринта 3; продукт «Шейді Медоуз B&B» — restful-booker-platform v2.2).
 *
 * Патерн Page Object: локатори — {@code public static final By} (id, data-testid, css-атрибути),
 * а не {@link WebElement} — елемент шукається щоразу заново, що уникає
 * {@code StaleElementReferenceException}. Жодних абсолютних XPath.
 *
 * Технічні особливості demo (виявлені під час автоматизації, задокументовані для рев'ю):
 *  - сторінка використовує програмний скрол (window.scrollY завжди 0), тому звичайний
 *    WebDriver-клік по елементах нижче вію порта перехоплюється (ElementClickInterceptedException);
 *    для таких елементів застосовується {@link #clickBelowFold(By)}: scrollIntoView + JS-клік;
 *  - поля дат віджета — react-datepicker (type=text, формат dd/MM/yyyy): значення замінюють
 *    через select-all за ОС — ⌘A (macOS) або Ctrl+A (Windows/Linux), ключ визначається
 *    за os.name — + набір дати, інакше текст дописується у кінець.
 */
public class StayNowHomePage {

    public static final String BASE_URL = "https://automationintesting.online/";

    /* ---------- Локатори (тільки By; id / data-testid / стійкі css) ---------- */

    public static final By HERO_TITLE = By.cssSelector(".hero h1");
    public static final By HERO_BOOK_NOW = By.cssSelector(".hero a.btn");
    public static final By NAV_LINKS = By.cssSelector(".navbar-nav .nav-link");
    public static final By NAV_ADMIN = By.cssSelector(".navbar-nav a[href='/admin']");
    public static final By BOOKING_SECTION = By.cssSelector("#booking");
    public static final By DATE_INPUTS = By.cssSelector("#booking .react-datepicker__input-container input");
    public static final By CHECK_AVAILABILITY_BUTTON = By.cssSelector("#booking button.btn-primary");
    public static final By ROOM_CARDS = By.cssSelector(".room-card");
    public static final By ROOM_CARD_TITLES = By.cssSelector(".room-card .card-title");
    public static final By ROOM_CARD_PRICES = By.cssSelector(".room-card .card-footer .fw-bold");
    public static final By ROOM_BOOK_LINKS = By.cssSelector(".room-card a[href*='reservation']");
    public static final By CONTACT_NAME = By.id("name");
    public static final By CONTACT_EMAIL = By.id("email");
    public static final By CONTACT_PHONE = By.id("phone");
    public static final By CONTACT_SUBJECT = By.id("subject");
    public static final By CONTACT_MESSAGE = By.id("description");
    public static final By CONTACT_SUBMIT = By.cssSelector("#contact button.btn-primary");
    public static final By CONTACT_CARD_BODY = By.cssSelector("#contact .card-body");
    /** Перелік помилок валідації під контактною формою (demo рендерить після оновлення 27.11.2026). */
    public static final By CONTACT_ALERTS = By.cssSelector(".alert.alert-danger");

    private static final DateTimeFormatter DISPLAY_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public StayNowHomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /* ---------- Навігація ---------- */

    /** Відкриває demo і чекає рендерингу SPA (готовність DOM + поява карток номерів). */
    public StayNowHomePage open() {
        driver.get(BASE_URL);
        wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.presenceOfElementLocated(ROOM_CARDS));
        return this;
    }

    /** Звичайний WebDriver-клік (для елементів у вікні перегляду: навбар, форма входу адмінки). */
    public StayNowHomePage click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        return this;
    }

    /**
     * Клік по елементу нижче вікна перегляду: demo не прокручується програмно
     * (кастомний smooth-scroll), тому звичайний клік перехоплюється —
     * виконується scrollIntoView і клік через JavaScript.
     */
    public StayNowHomePage clickBelowFold(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        return this;
    }

    /** Вводить текст у поле з явним очікуванням видимості. */
    public StayNowHomePage type(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
        return this;
    }

    /* ---------- Віджет «Check Availability & Book Your Stay» (TC-004) ---------- */

    /**
     * Заповнює дати заїзду/виїзду (від {@code LocalDate.now()}), натискає
     * «Check Availability» і чекає, поки посилання «Book now» карток номерів
     * оновляться на обрані дати (параметри checkin/checkout — РРРР-ММ-ДД).
     */
    public StayNowHomePage checkAvailability(LocalDate checkIn, LocalDate checkOut) {
        String isoCheckIn = checkIn.format(DateTimeFormatter.ISO_DATE);
        String isoCheckOut = checkOut.format(DateTimeFormatter.ISO_DATE);

        // select-all залежить від ОС: на macOS — ⌘A, на Windows/Linux — Ctrl+A
        // (натискання обох одразу — не select-all ніде; зауваження КТ 14.12.2026)
        Keys selectAllKey = System.getProperty("os.name", "").toLowerCase()
                .startsWith("mac") ? Keys.COMMAND : Keys.CONTROL;

        List<WebElement> inputs = wait.until(
                ExpectedConditions.numberOfElementsToBe(DATE_INPUTS, 2));
        fillDateField(inputs.get(0), selectAllKey, checkIn.format(DISPLAY_DATE));

        // ре-пошук полів після можливого ре-рендера віджета (уникнення stale-посилань)
        List<WebElement> reInputs = wait.until(
                ExpectedConditions.numberOfElementsToBe(DATE_INPUTS, 2));
        fillDateField(reInputs.get(1), selectAllKey, checkOut.format(DISPLAY_DATE));

        clickBelowFold(CHECK_AVAILABILITY_BUTTON);

        // перший «Book now» (картка Single) має вести на обрані дати (РРРР-ММ-ДД у параметрах);
        // при таймауті AssertionError показує фактичний стан — діагностика TC-004
        try {
            wait.until(d -> {
                String href = d.findElement(ROOM_BOOK_LINKS).getAttribute("href");
                return href.contains("checkin=" + isoCheckIn) && href.contains("checkout=" + isoCheckOut);
            });
        } catch (TimeoutException e) {
            List<WebElement> dateFields = driver.findElements(DATE_INPUTS);
            String entered = dateFields.size() >= 2
                    ? "checkIn='" + dateFields.get(0).getAttribute("value") + "', checkOut='"
                      + dateFields.get(1).getAttribute("value") + "'"
                    : "(поля дат не знайдено)";
            String href = driver.findElements(ROOM_BOOK_LINKS).isEmpty()
                    ? "(посилань «Book now» не знайдено)"
                    : driver.findElement(ROOM_BOOK_LINKS).getAttribute("href");
            throw new AssertionError("TC-004: після «Check Availability» перше посилання «Book now» не містить "
                    + "checkin=" + isoCheckIn + " і checkout=" + isoCheckOut
                    + "; фактичне посилання: " + href
                    + "; введені дати: " + entered, e);
        }
        return this;
    }

    /** Очищає поле дати (select-all за ОС), вводить дату і фіксує її Enter:
     *  react-datepicker оновлює внутрішній стан дати лише після Enter або blur,
     *  тому без Enter «Check Availability» може шукати за старими датами. */
    private void fillDateField(WebElement field, Keys selectAllKey, String date) {
        field.sendKeys(Keys.chord(selectAllKey, "a"));
        field.sendKeys(date);
        field.sendKeys(Keys.ENTER);
    }

    /* ---------- Картки номерів (TC-003) ---------- */

    public List<String> roomNames() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ROOM_CARD_TITLES)).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    /** Ціни у форматі «£N per night» (зайві пробіли demo нормалізуються). */
    public List<String> roomPrices() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ROOM_CARD_PRICES)).stream()
                .map(e -> e.getText().replaceAll("\\s+", " ").trim())
                .collect(Collectors.toList());
    }

    public int roomCardCount() {
        return driver.findElements(ROOM_CARDS).size();
    }

    /** Посилання «Book now» усіх карток (href з параметрами checkin/checkout). */
    public List<String> roomBookHrefs() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ROOM_BOOK_LINKS)).stream()
                .map(e -> e.getAttribute("href"))
                .collect(Collectors.toList());
    }

    public boolean everyRoomCardHasBookLink() {
        List<WebElement> cards = driver.findElements(ROOM_CARDS);
        for (WebElement card : cards) {
            if (card.findElements(By.cssSelector("a[href*='reservation']")).isEmpty()) {
                return false;
            }
        }
        return !cards.isEmpty();
    }

    /* ---------- Меню і шапка (TC-001, TC-002) ---------- */

    public List<String> menuItems() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(NAV_LINKS)).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public List<String> menuHrefs() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(NAV_LINKS)).stream()
                .map(e -> e.getAttribute("href"))
                .collect(Collectors.toList());
    }

    public String heroTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HERO_TITLE)).getText().trim();
    }

    public String heroBookNowText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HERO_BOOK_NOW)).getText().trim();
    }

    /** Переходить у адмінпанель пунктом меню «Admin». */
    public StayNowAdminLoginPage openAdminViaMenu() {
        click(NAV_ADMIN);
        return new StayNowAdminLoginPage(driver, wait);
    }

    /* ---------- Контактна форма (TC-020, TC-021, TC-022) ---------- */

    public StayNowHomePage fillContactForm(String name, String email, String phone,
                                           String subject, String message) {
        type(CONTACT_NAME, name);
        type(CONTACT_EMAIL, email);
        type(CONTACT_PHONE, phone);
        type(CONTACT_SUBJECT, subject);
        type(CONTACT_MESSAGE, message);
        return this;
    }

    /** Надсилає контактну форму (кнопка нижче вікна перегляду — JS-клік). */
    public StayNowHomePage submitContactForm() {
        clickBelowFold(CONTACT_SUBMIT);
        return this;
    }

    /**
     * Явне очікування подяки протягом {@code seconds}; {@code false} = подяка не з'явилась
     * (повідомлення не надіслано). Використовується і як негативне очікування
     * (TimeoutException перехоплюється — без Thread.sleep).
     */
    public boolean waitThanksAppeared(int seconds) {
        try {
            new WebDriverWait(driver, java.time.Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.textToBePresentInElementLocated(CONTACT_CARD_BODY, "Thanks"));
            return true;
        } catch (TimeoutException expected) {
            return false;
        }
    }

    public String contactCardText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CONTACT_CARD_BODY)).getText();
    }

    public boolean contactFormStillShown() {
        return !driver.findElements(CONTACT_NAME).isEmpty()
                && !driver.findElements(CONTACT_SUBMIT).isEmpty();
    }

    public String contactSubjectValue() {
        return driver.findElement(CONTACT_SUBJECT).getAttribute("value");
    }

    /**
     * Явне очікування переліку помилок валідації ({@code .alert.alert-danger}) під контактною
     * формою; повертає тексти помилок. З 27.11.2026 demo рендерить перелік помилок після
     * оновлення стенду, тому ОР «над «Submit» перелік помилок» перевіряється повністю
     * (Issue #11 закрито 28.11.2026 — не відтворюється).
     */
    public List<String> contactValidationErrors(int seconds) {
        try {
            List<WebElement> alerts = new WebDriverWait(driver, java.time.Duration.ofSeconds(seconds))
                    .until(d -> {
                        List<WebElement> found = d.findElements(CONTACT_ALERTS);
                        return found.isEmpty() ? null : found;
                    });
            return alerts.stream()
                    .map(e -> e.getText().replaceAll("\\s+", " ").trim())
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
        } catch (TimeoutException e) {
            throw new AssertionError("перелік помилок (.alert.alert-danger) під формою "
                    + "не з'явився за " + seconds + " с", e);
        }
    }
}
