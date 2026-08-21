package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {

    // private final LinkedList<Product> products;
    private final Map<String,List<Product>>products;

    private int specialProductCount;

    public ProductBasket() {
      //  this.products = new LinkedList<>();

       this.products= new HashMap<>();
    }

    public void addProduct(Product product) {

       // products.add(product);
        String name = product.getName();
        products.computeIfAbsent(name,k->new ArrayList<>()).add(product);
         }

        public int getTotalCost(){
            int total = 0;
         for (List<Product>productList:products.values()) {
             for (Product product : productList) {
                 total += product.getPrice();
             }
         }
            return total;
        }

        public void printBasket() {
             // if (products.size() == 0) {
            if (products.isEmpty()){
                System.out.println("Корзина пуста");
                return;
             }
              specialProductCount=0;
           // for (int i = 0; i < products.size(); i++) {
            //    System.out.println(products.get(i).getName() + ":" + products.get(i).getPrice());
            //    if (products.get(i).isSpecial()) {
            for (List<Product>productList:products.values()) {
                for (Product product : productList) {
                    System.out.println(product.getName() + ":" + product.getPrice());
                    if (product.isSpecial()) {
                        specialProductCount++;

                    }
                }
            }
            System.out.println("Итого" + getTotalCost());
            System.out.println("Специальных товаров: " + specialProductCount);
        }

        public boolean presentsProduct (String name){
           // for (int i = 0; i < products.size(); i++) {
             //   if (products.get(i) != null && products.get(i).getName().equals(name)) {
                  //  return true;

               // }
          //  }
          //  return false;
            return products.containsKey(name);
        }

     public void clean () {

            }

           public  List<Product> removeProductsByName(String name){
       // List<Product> removed = new ArrayList<>();
               List<Product> removed = products.remove(name);
               if (removed==null){
                   return new ArrayList<>();
               }
       // Iterator<Product> iterator = products.iterator();
          //     while (iterator.hasNext()) {
              //     Product product = iterator.next();
             //      if (product.getName().equals(name)){
               //        removed.add(product);
              //         iterator.remove();
                //   }
             //  }
               return removed;
           }
        }



