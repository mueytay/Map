package org.skypro.skyshop.searchable;

public class SearchEngine {
    private final Searchable[] items;

    private int currentindex = 0;

    public SearchEngine(int size) {

        this.items = new Searchable[size];
    }



    public Searchable[] search(String searchTherm) {
        Searchable[] results = new Searchable[5];
        int resultindex = 0;
        for (Searchable item : items) {
            if (item != null && item.getSearchTerm().toLowerCase().contains(searchTherm.toLowerCase())) {
                results[resultindex] = item;
                resultindex++;

                if (resultindex >= 5) {
                    break;
                }
            }
        }
return results;
    }
    public void  add(Searchable searchable) {
        if (currentindex < items.length) {
            items[currentindex] = searchable;
            currentindex++;
        }
    }
    public  Searchable findMostlyMatch(String search) throws BestResultNotFound {
        Searchable mostlyitem =null;
        int maxOccurences = -1;

        for (Searchable item : items){
            if (item != null){
                String text = item.getSearchTerm();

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



































