package com.Library_01.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Library_01.entity.Borrow;
import com.Library_01.respository.BorrowRespository;
@Service
public class BorrowService {

	@Autowired
	private BorrowRespository br;
	public String addBorrow(Borrow borrow) {
		// TODO Auto-generated method stub
		br.save(borrow);
		return "Added";
	}

	public List<Borrow> getAll() {
		// TODO Auto-generated method stub
		return br.findAll();
	}

	public Borrow readBorrow(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	public String updateBorrow(int id, Borrow borrow) {
		// TODO Auto-generated method stub
		br.save(borrow);
		return "updated";
	}

	public String deleteBorrow(int id) {
		// TODO Auto-generated method stub
		br.deleteById(id);
		return "updated";
	}

	public String deleteAllBorrows(int id) {
		// TODO Auto-generated method stub
		br.deleteAll();
		return "All records deleted";
	}

	public String deleteAllBorrow() {
		// TODO Auto-generated method stub
		br.deleteAll();
		return "Delete all records";
	}

	//public List<Borrow> getAll() {
		// TODO Auto-generated method stub
		//return null;
	//}

	//public List<Borrow> getAll() {
		// TODO Auto-generated method stub
		//return null;
	}


