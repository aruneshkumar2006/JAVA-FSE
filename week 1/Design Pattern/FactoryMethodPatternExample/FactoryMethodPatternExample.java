interface Document{
    void open();
}

class WordDocument implements Document{
    public void open(){
    System.out.println("Opening word document....");
    }
}

class PdfDocument implements Document{
    public void open(){
    System.out.println("Opening pdf document.....");
    }
}

class ExcelDocument implements Document{
    public void open(){
    System.out.println("opening excel document.....");
    }
}

class DocumentFactory{
    public Document createDocument(String type){
        if (type.equalsIgnoreCase("WordDocument")){
            return new WordDocument();
        }
        else if (type.equalsIgnoreCase("PdfDocument")){
            return new PdfDocument();
        }else if (type.equalsIgnoreCase("ExcelDocument")){
            return new ExcelDocument();
        }
        return new WordDocument();
    }
}

public class FactoryMethodPatternExample{
    public static void main(String[] args) {
        DocumentFactory document = new DocumentFactory();
        Document WordDocument = document.createDocument("WordDocument");
        WordDocument.open();
        Document PdfDocument = document.createDocument("PdfDocument");
        PdfDocument.open();
        Document ExcelDocument = document.createDocument("ExcelDocument");
        ExcelDocument.open();
    }
}

