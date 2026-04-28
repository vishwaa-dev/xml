package com.todolist.config;

import com.todolist.entity.TodoItem;
import com.todolist.entity.User;
import com.todolist.repository.TodoItemRepository;
import com.todolist.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.time.LocalDateTime;

@Component
public class SampleDataInitializer implements CommandLineRunner {

    private static final String DEFAULT_USERNAME = "viswa";
    private static final String DEFAULT_PASSWORD = "123";
    private static final String DEFAULT_EMAIL = "viswa@example.com";
    private static final String DEFAULT_FULL_NAME = "Viswa";

    private final UserRepository userRepository;
    private final TodoItemRepository todoItemRepository;
    private final PasswordEncoder passwordEncoder;

    public SampleDataInitializer(UserRepository userRepository,
                                 TodoItemRepository todoItemRepository,
                                 PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.todoItemRepository = todoItemRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        User defaultUser = userRepository.findByUsername(DEFAULT_USERNAME)
                .map(this::updateDefaultUser)
                .orElseGet(this::createDefaultUser);

        if (todoItemRepository.countByUser(defaultUser) == 0) {
            importSampleTodos(defaultUser);
        }
    }

    private User createDefaultUser() {
        User user = new User();
        applyDefaultUserValues(user);
        return userRepository.save(user);
    }

    private User updateDefaultUser(User user) {
        applyDefaultUserValues(user);
        return userRepository.save(user);
    }

    private void applyDefaultUserValues(User user) {
        user.setUsername(DEFAULT_USERNAME);
        user.setPassword(passwordEncoder.encode(DEFAULT_PASSWORD));
        user.setEmail(DEFAULT_EMAIL);
        user.setFullName(DEFAULT_FULL_NAME);
    }

    private void importSampleTodos(User user) throws Exception {
        ClassPathResource resource = new ClassPathResource("sample-data/todos-sample.xml");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);

        try (InputStream inputStream = resource.getInputStream()) {
            Document document = factory.newDocumentBuilder().parse(inputStream);
            NodeList todoNodes = document.getElementsByTagName("todo");

            for (int i = 0; i < todoNodes.getLength(); i++) {
                Element todoElement = (Element) todoNodes.item(i);
                TodoItem todoItem = new TodoItem();
                todoItem.setTitle(getChildText(todoElement, "title"));
                todoItem.setDescription(getChildText(todoElement, "description"));
                todoItem.setIsCompleted(Boolean.parseBoolean(getChildText(todoElement, "completed")));
                todoItem.setPriority(TodoItem.Priority.valueOf(getChildText(todoElement, "priority")));
                todoItem.setDueDate(parseDateTime(getChildText(todoElement, "dueDate")));
                todoItem.setCreatedAt(parseDateTime(getChildText(todoElement, "createdAt")));
                todoItem.setUser(user);
                todoItemRepository.save(todoItem);
            }
        }
    }

    private LocalDateTime parseDateTime(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(value.trim());
    }

    private String getChildText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() == 0) {
            return null;
        }
        return nodes.item(0).getTextContent();
    }
}
