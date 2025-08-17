package com.telusko.manytomanyhibo;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Configuration configuration=new Configuration().configure()
        		.addAnnotatedClass(Product.class).addAnnotatedClass(Category.class);
        SessionFactory sf=configuration.buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Product product1=new Product();
        product1.setpId(1);
        product1.setProductName("iphone max");
        
        Product product2=new Product();
        product2.setpId(2);
        product2.setProductName("samsung phone");
        
        Product product3=new Product();
        product3.setpId(3);
        product3.setProductName("samsung Tv");
        
        Category category1=new Category();
        category1.setcId(1);
        category1.setTitle("electronics");
        
        Category category2=new Category();
        category2.setcId(2);
        category2.setTitle("mobile phone");
        
        List<Product> productList1=Arrays.asList(product1,product2,product3);
        category1.setProducts(productList1);
        List<Product> productList2=Arrays.asList(product1,product2);
        category2.setProducts(productList2);
        session.save(category1);
        session.save(category2);
        tx.commit();
    }
}
