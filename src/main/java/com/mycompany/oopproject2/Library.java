
package com.mycompany.oopproject2;




import java.util.ArrayList; // array list dy 3l4an 22ol 2n hya list btkbr lw7dha kol ma n3ml add l7aga 

//dh elli feh el add w search w borrow w return w delete 

class Library {
    
    
    private ArrayList<LibraryItem> items = new ArrayList<>();
    /*
    ArrayList .... btkbr lw7dha 
    <LibraryItem> y3ny 2nha bt2bl 2y 7aga mn el LibraryItem (y3ny book 2w magazine 3ady)
    */
    
    public void addItem(LibraryItem item) {
        
        items.add(item);// bt7ot 3nsor fe el-list
        // 3l4an n7ot 7agat fe ellist 
    }
    
    
    public ArrayList<LibraryItem> getItems() {
      return items;
    }//ba2ol 2deny list bkol elli 3ndk 
    //bydy ll-class eltanya 
    
    
    
    
    public LibraryItem findByTitle(String title) {
        
      for (LibraryItem item : items) { //for loop btlf 3la item item 
        
          if (item.getTitle().equalsIgnoreCase(title)) {
              /*item.getTitle()..... btgeb 3nwan elitem 
              
              .equalsIgnoreCase(title)......btkarno bel3nwan elli bndwr 3leh 
                    w el-gnorCase(Title).... bt5ly el code m4 sensitive ll7rof elkebera 
              
              */
            
            return item;// lw l2t el-item elli bndwr 3leh
            
            
          }
      }
    return null;//dy 3l4an lw elli bndwr 3leh m4 mwgod yrg3 lena null 
    
    }
    
    
    
    
    
    public boolean borrowItem(String title) {//nsgl 2n elketabdh borrowed w w nmn3 2h elketab yb2a borrowed mrten
        
    LibraryItem item = findByTitle(title);
    
    /*bn2ol ll-find dwry 3la elketab dh 
    btrg3 elketab nafso le mawgod 3l4an n2dr n3ml leh borrow 
    w lw m4 mwgod yrg3 null(yrg3 w 2edo fadya 
    */
    
    if (item == null || item.isBorrowed()) {//lw el-keteba m4 mwgod 2w borrowed by 7d...yrg3 lena false 
        return false;
    }
    
    
    item.setBorrowed(true);//lw wslna l7d hna yb2a el-ketab mawgod w mmkn 23ml leh borrow...w 28yro ltrue
    
    return true;  
}
    
    
    
    
    public double returnItem(String title, int daysLate) {
        
    LibraryItem item = findByTitle(title);
    
    if (item == null || !item.isBorrowed()) {//lw el-ketab m4 mawgod 2slan 3ndna fe elmaktaba 2w|| fe 7d wa5do 
        return -1;//means that there is a problem
    }
    
    item.setBorrowed(false);//y3ny kda elketab rg3 fa b2a mota7 tany 
    
    return item.calculateLateFee(daysLate);//hna b2a bn7sb leh el-2yam elli mt25rha mn el-Book 2w el-Magazine Class
    
}
    
    
    
    public boolean removeItem(String title) {
        LibraryItem item = findByTitle(title);
        if (item == null || item.isBorrowed()) {
           return false;
        }
        items.remove(item);
        return true;
    }
    
    
    
    
}
