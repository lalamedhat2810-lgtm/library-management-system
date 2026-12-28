
package com.mycompany.oopproject2;




class Magazine extends LibraryItem {
    
    
    public Magazine(String title) {
        super(title);
    }
    

    @Override
            
    double calculateLateFee(int daysLate) {
        return daysLate * 1.0;   // 1 l.e llmagazine
    }
    
    @Override
    String getDetails() {
           return "Magazine: " + getTitle();
}
    
    
}
