package com.infotreco.repository;

import java.util.Date;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.swing.JOptionPane;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

public abstract class GenericDAO<Generic> implements DAO<Generic> {

	private Class classe;
	private List usuario;

	public GenericDAO(Class classe) {
		this.classe = classe;
	}

	SessionFactory getSession() {
		return new Configuration().configure().buildSessionFactory();
	}

	//////////////////// SALVAR INFORMAÇÕES NO BANCO////////////////////
	public boolean salvar(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.save(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	/////////// ALTERAR AS INFORMAÇÕES /////////////////
	public boolean alterar(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.update(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	//////////////////// EXCLUIR INFORMAÇÕES DO BANCO////////////////////
	public boolean remover(Generic generic) {
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			sessao.beginTransaction();

			sessao.delete(generic);
			sessao.getTransaction().commit();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return false;
		} finally {
			sessao.close();
		}
		return true;
	}

	//////////////////// LISTAR INFORMAÇÕES DO BANCO////////////////////
	public List<Generic> listar() {
		List<Generic> lista = null;
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			lista = sessao.createCriteria(classe).list();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
			return null;
		}
		return lista;
	}

	//////////////////// SELECIONAR OBJETO////////////////////
	public List<Generic> selecionar(String campo, Object valor) {
		List<Generic> lista = null;
		Session sessao = null;

		try {
			sessao = getSession().openSession();
			lista = sessao.createCriteria(classe).add(Restrictions.eq(campo, valor)).list();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
			return null;
		} finally {
			sessao.close();
		}
		return lista;
	}

	//////////////////// TRANSFORMAR DATA////////////////////
	public String transformarDataParaString(Date data) {
		SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
		String dataString = formatoData.format(data);
		
		//Date novaData = new Date();
		
		//Date todayWithZeroTime = formatoData.parse(formatoData.format(novaData));

		return dataString;
	}

	//////////////////// TRANSFORMAR HORA////////////////////
	public Date tranformarStringParaHora(String hora) {
		SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
		Date horaDate = new Date();
		
		try {
			horaDate = formatoHora.parse(hora);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return horaDate;
		
		
		//String horaString = formatoHora.format(hora);
		
		//return horaString;
		
		/*
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm");
        try
        {
            Date date = simpleDateFormat.parse(s);

            System.out.println("date : "+simpleDateFormat.format(date));
        }
        catch (ParseException ex)
        {
            System.out.println("Exception "+ex);
        }
		
		
		Date horaDate = null;
		
		try {
			horaDate = formatoHora.parse(hora);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return horaDate;*/
	}

}
