package org.jsp.MerchantProductApp.Dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.MerchantProductApp.Dto.Merchant;

public class MerchantDao{
	
	EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
	EntityManager  man =emf.createEntityManager();
	
	public Merchant saveMerchant(Merchant m) {
		EntityTransaction tran= man.getTransaction();
		tran.begin();
		man.persist(m);
		tran.commit();
		return m;
	}

	public Merchant updateMerchant(Merchant m) {
		EntityTransaction tran = man.getTransaction();
		tran.begin();
		
		Merchant mdb=man.find(Merchant.class, m.getId());
		if(mdb!=null) {
			mdb.setName(m.getName());
			mdb.setPhone(m.getPhone());
			mdb.setGst_num(m.getGst_num());
			mdb.setEmail(m.getEmail());
			mdb.setPassword(m.getPassword());
			tran.commit();
			return mdb;
		}
		else {
			return null;
		}
}

	public Merchant findMerchantById(int mid) {
		return man.find(Merchant.class, mid);
	
	}

	public Merchant VerifyMerchantByEmailAndPassword(String email, String password) {
		
		Query q = man.createQuery("select m from Merchant m where m.email=?1 and m.password=?2");
		q.setParameter(1,email);
		q.setParameter(2,password);
		try {
			Merchant mdb = (Merchant) q.getSingleResult();
			return mdb;
		}
		catch(NoResultException e) {
			return null;
		}
	}

	public Merchant VerifyMerchantByPhoneAndPassword(Long phone, String password) {
		Query q = man.createQuery("select m from Merchant m where m.phone=?1 and m.password=?2");
		q.setParameter(1,phone);
		q.setParameter(2,password);
		try {
			Merchant mdb = (Merchant) q.getSingleResult();
			return mdb;
		}
		catch(NoResultException e) {
			return null;
		}
	}
}
