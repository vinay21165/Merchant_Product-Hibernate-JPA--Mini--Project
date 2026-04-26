package org.jsp.MerchantProductApp.Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.MerchantProductApp.Dto.Merchant;
import org.jsp.MerchantProductApp.Dto.Product;




public class ProductDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager man = emf.createEntityManager();
	
	public Product addProduct(int id, Product p) {
		EntityTransaction tran = man.getTransaction();
		tran.begin();
		Merchant mdb=man.find(Merchant.class, id);
		if(mdb!=null) {
			p.setMerchant(mdb);
			mdb.getProducts().add(p);
			man.persist(p);
			tran.commit();
			return p;
		}
		else {
			return null;
		}
	}

	// Update Product
	public Product updateProduct(Product p) {
	    EntityTransaction tran = man.getTransaction();
	    tran.begin();

	    Product existing = man.find(Product.class, p.getId());

	    if (existing != null) {
	        existing.setName(p.getName());
	        existing.setBrand(p.getBrand());
	        existing.setCategory(p.getCategory());
	        existing.setCost(p.getCost());
	        tran.commit();
	        return existing;
	    }
	    return null;
	}

	public List<Product> findProductByMerchantId(int mid) {
		Query q = man.createQuery("select m.products from Merchant m where m.id=?1");
		q.setParameter(1, mid);
		List<Product> lp=q.getResultList();
		return lp;
	}

	public List<Product> findProductsByBrand(String br) {
		Query q = man.createQuery("select p from Product p where p.brand=?1");
		q.setParameter(1, br);
		List<Product> lpList=q.getResultList();
		return lpList;
		
	}

	public List<Product> findProductByCategory(String category) {
		Query q = man.createQuery("select p from Product p where p.category=?1");
		q.setParameter(1, category);
		List<Product> lpList=q.getResultList();
		return lpList;
	}

}

