package generators;

import model.XmlTaskData;
import org.apache.commons.lang3.RandomStringUtils;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class TestDataGenerator {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("=== Генератор тестовых данных для TickTick ===");
            System.out.println("Использование:");
            System.out.println("  java -cp target/classes generators.TestDataGenerator <count> <filename> [xml]");
            System.out.println("");
            System.out.println("Параметры:");
            System.out.println("  count    — количество записей (число)");
            System.out.println("  filename — имя выходного файла (например, tasks.xml)");
            System.out.println("  format   — формат (поддерживается только 'xml')");
            System.out.println("");
            System.out.println("Пример:");
            System.out.println("  java -cp target/classes generators.TestDataGenerator 5 tasks.xml xml");
            return;
        }

        // Парсим аргументы
        int count = Integer.parseInt(args[0]);
        String filename = args[1];
        String format = args.length > 2 ? args[2] : "xml";

        System.out.println("Генерация " + count + " записей в формате " + format + "...");

        if ("xml".equalsIgnoreCase(format)) {
            generateXml(count, filename);
        } else {
            System.out.println("Поддерживается только формат 'xml'");
        }
    }

    private static void generateXml(int count, String filename) {
        try {
            XmlTaskData xmlData = new XmlTaskData();
            List<XmlTaskData.TaskDataWrapper> tasks = new ArrayList<>();

            for (int i = 0; i < count; i++) {
                String title = "Test_" + RandomStringUtils.randomAlphanumeric(8);
                tasks.add(new XmlTaskData.TaskDataWrapper(title));
                System.out.println("  • Создано: " + title);
            }

            xmlData.setTasks(tasks);

            JAXBContext context = JAXBContext.newInstance(XmlTaskData.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

            marshaller.marshal(xmlData, new FileWriter(filename));

            File outFile = new File(filename);
            System.out.println("");
            System.out.println("Готово! Файл создан: " + outFile.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("Ошибка генерации: " + e.getMessage());
            e.printStackTrace();
        }
    }
}