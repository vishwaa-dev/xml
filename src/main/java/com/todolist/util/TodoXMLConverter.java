package com.todolist.util;

import com.todolist.entity.TodoItem;
import com.todolist.entity.User;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.List;

public class TodoXMLConverter {

    /**
     * Convert TodoItem to XML Element
     */
    public static Element todoToXMLElement(Document doc, TodoItem todo) {
        Element todoElement = doc.createElement("todo");
        
        Element idElement = doc.createElement("id");
        idElement.setTextContent(String.valueOf(todo.getId()));
        todoElement.appendChild(idElement);
        
        Element titleElement = doc.createElement("title");
        titleElement.setTextContent(todo.getTitle());
        todoElement.appendChild(titleElement);
        
        Element descriptionElement = doc.createElement("description");
        descriptionElement.setTextContent(todo.getDescription() != null ? todo.getDescription() : "");
        todoElement.appendChild(descriptionElement);
        
        Element completedElement = doc.createElement("completed");
        completedElement.setTextContent(String.valueOf(todo.getIsCompleted()));
        todoElement.appendChild(completedElement);
        
        Element priorityElement = doc.createElement("priority");
        priorityElement.setTextContent(todo.getPriority().toString());
        todoElement.appendChild(priorityElement);
        
        Element dueDateElement = doc.createElement("dueDate");
        dueDateElement.setTextContent(todo.getDueDate() != null ? todo.getDueDate().toString() : "");
        todoElement.appendChild(dueDateElement);
        
        Element createdAtElement = doc.createElement("createdAt");
        createdAtElement.setTextContent(todo.getCreatedAt().toString());
        todoElement.appendChild(createdAtElement);
        
        return todoElement;
    }

    /**
     * Convert list of TodoItems to XML Document
     */
    public static Document todosToXMLDocument(List<TodoItem> todos) throws Exception {
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();
        
        Element rootElement = doc.createElement("todos");
        doc.appendChild(rootElement);
        
        for (TodoItem todo : todos) {
            Element todoElement = todoToXMLElement(doc, todo);
            rootElement.appendChild(todoElement);
        }
        
        return doc;
    }

    /**
     * Convert TodoItem list to XML String
     */
    public static String todosToXMLString(List<TodoItem> todos) throws Exception {
        Document doc = todosToXMLDocument(todos);
        return XMLParser.documentToString(doc);
    }

    /**
     * Convert single TodoItem to XML String
     */
    public static String todoToXMLString(TodoItem todo) throws Exception {
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        Document doc = dBuilder.newDocument();
        
        Element rootElement = doc.createElement("todo");
        doc.appendChild(rootElement);
        
        Element todoElement = todoToXMLElement(doc, todo);
        Element[] children = new Element[todoElement.getChildNodes().getLength()];
        for (int i = 0; i < todoElement.getChildNodes().getLength(); i++) {
            children[i] = (Element) todoElement.getChildNodes().item(i);
        }
        
        for (Element child : children) {
            rootElement.appendChild(doc.importNode(child.cloneNode(true), true));
        }
        
        return XMLParser.documentToString(doc);
    }
}
