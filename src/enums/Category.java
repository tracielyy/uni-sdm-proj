
package enums;

/* Product Category */
public enum Category {
    IE("Internet Explorer"),
    Chrome("Google Chrome"),
    Mozilla("Mozilla Firefox");
    
    private String cateName;
    
    Category(String cateName){
        this.cateName = cateName;
    }
    public String getName(){
        return cateName;
    }
    

}
