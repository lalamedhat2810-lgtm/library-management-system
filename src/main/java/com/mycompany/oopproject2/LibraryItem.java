
package com.mycompany.oopproject2;


//libraryItem is the parent 
abstract class LibraryItem { //علشان دي فكرة عامة مش عايزين منها حاجة حقيقية لوحدها بس عايزين نجمع منها حاجات مشتركة 
    
    
    private String title;    
    
    private boolean borrowed;
    
    
    

    public LibraryItem(String title) {
        this.title = title;
    }

    public String getTitle() { 
        return title; 
    }
    
    
    public boolean isBorrowed() { 
        return borrowed; 
    }
    
    
    public void setBorrowed(boolean b) { 
        borrowed = b; 
    }
    


    abstract double calculateLateFee(int daysLate);// هنا مش هنكتب حاجة علشان كل نوع ليه غرامة لوحده

    abstract String getDetails();







}