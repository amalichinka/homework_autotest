package utils;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

/**
 * Статический класс для загрузки настроек из settings.xml
 *
 * Использование: Settings.getBaseUrl(), Settings.getLogin() и т.д.
 */
public class Settings {

    // Путь к файлу настроек (относительно корня проекта)
    private static final String SETTINGS_FILE = "settings.xml";

    // Кэшированные значения
    private static String baseURL;
    private static String login;
    private static String password;
    private static String browser;
    private static int timeout;

    // Загруженный XML-документ
    private static Document document;

    // 🔥 Статический конструктор: выполняется один раз при первом обращении к классу
    static {
        loadSettings();
    }

    // 🔥 Приватный конструктор: запрещаем создание экземпляров
    private Settings() {}

    /**
     * Загружает и парсит settings.xml
     */
    private static void loadSettings() {
        try {
            File settingsFile = new File(SETTINGS_FILE);
            if (!settingsFile.exists()) {
                throw new RuntimeException("Файл настроек не найден: " + settingsFile.getAbsolutePath());
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            document = builder.parse(settingsFile);
            document.getDocumentElement().normalize();

            System.out.println("Настройки загружены из: " + settingsFile.getAbsolutePath());

        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки настроек: " + e.getMessage(), e);
        }
    }

    private static String getNodeValue(String tagName) {
        NodeList nodeList = document.getElementsByTagName(tagName);
        if (nodeList.getLength() > 0) {
            Node node = nodeList.item(0);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                return ((Element) node).getTextContent().trim();
            }
        }
        return null;
    }

    public static String getBaseUrl() {
        if (baseURL == null) {
            baseURL = getNodeValue("BaseUrl");
        }
        return baseURL;
    }

    public static String getLogin() {
        if (login == null) {
            login = getNodeValue("Login");
        }
        return login;
    }

    public static String getPassword() {
        if (password == null) {
            password = getNodeValue("Password");
        }
        return password;
    }

    public static String getBrowser() {
        if (browser == null) {
            browser = getNodeValue("Browser");
        }
        return browser != null ? browser : "chrome";
    }

    public static int getTimeout() {
        if (timeout == 0) {
            String val = getNodeValue("Timeout");
            timeout = (val != null) ? Integer.parseInt(val) : 10;
        }
        return timeout;
    }
}