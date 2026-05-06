package utils;

import model.TaskData;
import model.XmlTaskData;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;

public class XmlDataLoader {

    public static Collection<Object[]> loadTasksFromXml(String filePath) {
        try {
            JAXBContext context = JAXBContext.newInstance(XmlTaskData.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            XmlTaskData xmlData = (XmlTaskData) unmarshaller.unmarshal(new File(filePath));

            Collection<Object[]> result = new ArrayList<>();
            for (XmlTaskData.TaskDataWrapper wrapper : xmlData.getTasks()) {
                result.add(new Object[]{new TaskData(wrapper.getTitle())});
            }
            return result;

        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки XML: " + filePath, e);
        }
    }
}