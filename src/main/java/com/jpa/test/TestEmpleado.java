package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudEmpleado;
import com.jpa.modelo.TblEmpleado;

public class TestEmpleado {

	public static void main(String[] args) {
		// realizamos la respectiva instancia 
				ClassCrudEmpleado crud = new ClassCrudEmpleado();
				TblEmpleado emp = new TblEmpleado();
		/*	
					//insertamos datos
				emp.setNombre("Grimaldo");
				emp.setApellido("Medina");
				emp.setDni("07397480");
				emp.setEmail("grimaldomedina@gmail.com");
				emp.setSexo("masculino");
				emp.setTelf("968033067");
				Date fecha = new Date();
				Date fechasql = new Date(fecha.getTime());
				emp.setFechanac(fechasql);
				crud.registrarEmpleado(emp);
				System.out.println("Datos registrados en la base de datos");
				


		        //*********testeando el eliminar *************
		              emp.setIdempleado(5);
		               //invocamos el metodo eliminar...
		              crud.eliminarEmpleado(emp);

*/



		List<TblEmpleado> listaempleado=crud.listadoEmpleado();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				 	//aplicamos un bucle....
				for(TblEmpleado lista:listaempleado){
					//imprimimos por pantalla
					System.out.println(
							"nombre "+lista.getNombre()+"|"+
							" apellido "+lista.getApellido()+"|"+
							" dni "+lista.getDni()+"|"+
							" email "+lista.getEmail()+"|"+
							" sexo "+lista.getSexo()+"|"+
							" telefono "+lista.getTelf()+"|"+
							" fechanac "+sdf.format(lista.getFechanac()));	
					
				}
				
			
				}}





