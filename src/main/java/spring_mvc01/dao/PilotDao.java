package spring_mvc01.dao;

import java.security.PublicKey;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.springframework.stereotype.Component;

import spring_mvc01.dto.PilotDto;

@Component
public class PilotDao {
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
	EntityManager entityManager = entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction = entityManager.getTransaction();

	public String insert(PilotDto dto) {
		entityTransaction.begin();
		entityManager.persist(dto);
		entityTransaction.commit();
		return "data inserted";
	}

	public Object fetchById(String email) {
		PilotDto dto = entityManager.find(PilotDto.class, email);
		if (dto != null) {
			return dto;
		} else {
			return "no data found";
		}
	}

	public Object fetchAll() {
		Query q = entityManager.createQuery("select a from PilotDto a");
		List<PilotDto> list = q.getResultList();
		if (list.isEmpty()) {
			return "no data found";
		} else {
			return list;
		}
	}

	public String deleteByID(String email) {
		PilotDto dto = entityManager.find(PilotDto.class, email);
		if (dto != null) {
			entityTransaction.begin();
			entityManager.remove(dto);
			entityTransaction.commit();
			return "data deleted";
		} else {
			return "no data found";
		}
	}

	public String deleteAll() {
		Query q = entityManager.createQuery("select a from PilotDto a");
		List<PilotDto> list = q.getResultList();
		if (list.isEmpty()) {
			return "no data found";
		} else {
			for (PilotDto dto : list) {
				entityTransaction.begin();
				entityManager.remove(dto);
				entityTransaction.commit();
			}
			return "data deleted";
		}
	}
	
	public Object loginValidation(String email, String password) {
	    PilotDto dto = entityManager.find(PilotDto.class, email);
	    if (dto != null && dto.getPassword().equals(password)) {
	        return dto;
	    }
	    return "Invalid credentials";
	}

}
