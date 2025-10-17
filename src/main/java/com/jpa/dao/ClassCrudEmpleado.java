package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IEmpleado;
import com.jpa.modelo.TblEmpleado;

public class ClassCrudEmpleado implements IEmpleado {

	@Override
	public void registrarEmpleado(TblEmpleado tblempleado) {
		EntityManagerFactory conex= Persistence.createEntityManagerFactory("Proyecto_Enero");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		em.persist(tblempleado);
		em.getTransaction().commit();
		em.close();
	}

		
	

	@Override
	public void actualizarEmpleado(TblEmpleado tblempleado) {
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("Proyecto_Enero");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		em.merge(tblempleado);
		em.getTransaction().commit();
		em.close();

		
	}

	@Override
	public void eliminarEmpleado(TblEmpleado tblempleado) {
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("Proyecto_Enero");
		EntityManager em=conex.createEntityManager();
		
		em.getTransaction().begin();
		TblEmpleado elim=em.merge(tblempleado);
		em.remove(elim);
		System.out.println("dato eliminado de la BD");
		em.getTransaction().commit();
		em.close();

	}

	@Override
	public List<TblEmpleado> listadoEmpleado() {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("Proyecto_Enero");
		EntityManager em = conex.createEntityManager();

		em.getTransaction().begin();
		List<TblEmpleado> listado = em.createQuery("select e from TblEmpleado e",TblEmpleado.class).getResultList();
		em.getTransaction().commit();
		em.close();
		return listado;

	}

	@Override
	public TblEmpleado buscarEmpleado(TblEmpleado tblEmpleado) {
		EntityManagerFactory conex=Persistence.createEntityManagerFactory("Proyecto_Enero");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		TblEmpleado buscar=em.find(TblEmpleado.class,tblEmpleado.getIdempleado());
		em.getTransaction().commit();	
		em.close();				
		return buscar;
	}

	}
	
 

