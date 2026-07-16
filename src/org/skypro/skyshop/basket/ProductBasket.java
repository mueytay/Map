package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

public class ProductBasket {
    //  private Product[] products;
    private final LinkedList<Product> products;
   // private int count;
    private int specialProductCount;

    public ProductBasket() {
        this.products = new LinkedList<>();
        // this.products = new Product[5];
      //  this.count = 0;

    }

    public void addProduct(Product product) {
        //  if (count >= 5) {
        //     System.out.println("Не возможно добавить продукт");
        //      return false;
        //    }

        //  products[count] = product;
        //  count++;
        //  return true;
        products.add(product);
         }

        public int getTotalCost(){
            int total = 0;
           // for (int i = 0; i < products.size(); i++) {
              //  if (products.get(i) != null) {
                  //  total += products.get(i).getPrice();
              //  }
            for (Product product:products){
                total+=product.getPrice();
            }
            return total;
        }

        public void printBasket() {
              if (products.size() == 0) {
                System.out.println("Корзина пуста");
                return;
             }

            for (int i = 0; i < products.size(); i++) {
                System.out.println(products.get(i).getName() + ":" + products.get(i).getPrice());
                if (products.get(i).isSpecial()) {
                    specialProductCount++;
                }
            }
            System.out.println("Итого" + getTotalCost());
            System.out.println("Специальных товаров: " + specialProductCount);
        }

        public boolean presentsProduct (String name){
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i) != null && products.get(i).getName().equals(name)) {
                    return true;

                }
            }
            return false;
        }

     public void clean () {
           // for (int i = 0; i < products.length; i++) {
            //    products[i] = null;
          //  products.clear();
            }
          //  count = 0;
           public  List<Product> removeProductsByName(String name){
        List<Product> removed = new ArrayList<>();
        Iterator<Product> iterator = products.iterator();
               while (iterator.hasNext()) {
                   Product product = iterator.next();
                   if (product.getName().equals(name)){
                       removed.add(product);
                       iterator.remove();
                   }
               }
               return removed;
           }
        }



