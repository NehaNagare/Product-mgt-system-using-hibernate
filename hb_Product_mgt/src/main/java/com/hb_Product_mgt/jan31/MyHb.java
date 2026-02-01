package com.hb_Product_mgt.jan31;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MyHb {
	public static Session getHbConf()  {
		Configuration hbConf=new Configuration();
		hbConf.configure("hibernate.cfg.xml");
		hbConf=hbConf.addAnnotatedClass(Product.class);
		
		SessionFactory sf=hbConf.buildSessionFactory();
		Session senn=sf.openSession();
		return senn;	
	}
	
}
