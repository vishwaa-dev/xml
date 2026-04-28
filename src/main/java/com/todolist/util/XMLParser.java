package com.todolist.util;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import java.io.*;

public class XMLParser {

    private static final DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
    private static final XPathFactory xPathFactory = XPathFactory.newInstance();

    static {
        try {
            dbFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            dbFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            dbFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Parse XML from string
     */
    public static Document parseXMLString(String xmlString) throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        ByteArrayInputStream input = new ByteArrayInputStream(xmlString.getBytes());
        return dBuilder.parse(input);
    }

    /**
     * Parse XML from file
     */
    public static Document parseXMLFile(String filePath) throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
        return dBuilder.parse(new File(filePath));
    }

    /**
     * Query XML using XPath
     */
    public static NodeList queryXPath(Document doc, String xpathExpression) throws XPathExpressionException {
        XPath xPath = xPathFactory.newXPath();
        return (NodeList) xPath.compile(xpathExpression).evaluate(doc, XPathConstants.NODESET);
    }

    /**
     * Query single node using XPath
     */
    public static Node queryXPathNode(Document doc, String xpathExpression) throws XPathExpressionException {
        XPath xPath = xPathFactory.newXPath();
        return (Node) xPath.compile(xpathExpression).evaluate(doc, XPathConstants.NODE);
    }

    /**
     * Query string value using XPath
     */
    public static String queryXPathString(Document doc, String xpathExpression) throws XPathExpressionException {
        XPath xPath = xPathFactory.newXPath();
        return (String) xPath.compile(xpathExpression).evaluate(doc, XPathConstants.STRING);
    }

    /**
     * Query number value using XPath
     */
    public static Double queryXPathNumber(Document doc, String xpathExpression) throws XPathExpressionException {
        XPath xPath = xPathFactory.newXPath();
        return (Double) xPath.compile(xpathExpression).evaluate(doc, XPathConstants.NUMBER);
    }

    /**
     * Convert Document to XML String
     */
    public static String documentToString(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        return writer.getBuffer().toString();
    }

    /**
     * Validate XML against DTD
     */
    public static boolean validateXMLwithDTD(String xmlFilePath) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setValidating(true);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", true);
            
            DocumentBuilder builder = factory.newDocumentBuilder();
            builder.parse(new File(xmlFilePath));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
