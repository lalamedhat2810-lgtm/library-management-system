
package com.mycompany.oopproject2;




class Book extends LibraryItem {
    
    
    private String author;//encapsulation

    public Book(String title, String author) {
        super(title);
        this.author = author;
    }
    
    

    @Override  //y3ny ana bktb fo2 method mawgoda fe el-parent
    double calculateLateFee(int daysLate) {//polymorphism(Overriding)
        return daysLate * 2.0;   // 2 l.e llketab
     }
    
    @Override
    String getDetails() {
           return "Book: " + getTitle() + " by " + author;
}
}
