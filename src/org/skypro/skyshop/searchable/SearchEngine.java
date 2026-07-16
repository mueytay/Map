package org.skypro.skyshop.searchable;

import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
   /// private final Searchable[] items;
private  final LinkedList<Searchable> items;
    private int currentindex = 0;

    public SearchEngine(int size) {

       // this.items = new Searchable[size];
        this.items = new LinkedList<>();
    }



    public List<Searchable> search(String searchTherm) {
       //Searchable[] results = new Searchable[5];
        LinkedList<Searchable> results = new LinkedList<>();
       // int resultindex = 0;
        for (Searchable item : items) {
            if (item != null && item.getSearchTerm().toLowerCase().contains(searchTherm.toLowerCase())) {
               // results.set(resultindex, item);
               // resultindex++;
               // System.out.println(item.getStringRepresentation());
results.add(item);
              //  if (resultindex >= 5) {
               //     break;
              //  }
            }

        }

        return results;
    }
    public void  add(Searchable searchable) {
       // if (currentindex < items.size()) {
           // items.set(currentindex, searchable);
          //  currentindex++;
       // }
        items.add(searchable);
    }
    public  Searchable findMostlyMatch(String search) throws BestResultNotFound {
        Searchable mostlyitem =null;
        int maxOccurences = 0;

        for (Searchable item : items){
            if (item != null){
               // String text = item.getSearchTerm();

                int count = countOccurences(item.getSearchTerm(),search);

                if (count>maxOccurences){
                    maxOccurences =count;
                    mostlyitem = item;
                }
            }
        }

        if (mostlyitem == null){
            throw new BestResultNotFound(search);

        }
        return mostlyitem;
    }
    public int countOccurences(String text,String substring){
        int count =0;
        int index = 0;
         String lowerText = text.toLowerCase();
         String lowerSub = substring.toLowerCase();
         int subindex = lowerText.indexOf(lowerSub,index);
         while (subindex != -1){
             count++;
             index =subindex+lowerSub.length();
             subindex = lowerText.indexOf(lowerSub,index);
         }
         return count;

    }
}



































