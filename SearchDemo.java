/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.searchdemo;

/**
 *
 * @author LENOVO
 */
interface Searchable {
    boolean search(String keyword);
}

class Document implements Searchable {
    private String text;

    Document(String text) {
        this.text = text;
    }

    @Override
    public boolean search(String keyword) {
        return text.contains(keyword);
    }
}

class WebPage implements Searchable {
    private String htmlContent;

    WebPage(String htmlContent) {
        this.htmlContent = htmlContent;
    }

    @Override
    public boolean search(String keyword) {
        return htmlContent.contains(keyword);
    }
}

public class SearchDemo {
    public static void main(String[] args) {
        Document doc = new Document("This is a sample document.");
        WebPage page = new WebPage("This is a webpage content example.");

        System.out.println("Document contains keyword 'sample': " + doc.search("sample"));
        System.out.println("Webpage contains keyword 'webpage': " + page.search("webpage"));
    }
}

