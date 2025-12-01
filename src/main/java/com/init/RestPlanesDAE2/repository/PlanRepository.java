package com.init.RestPlanesDAE2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.init.RestPlanesDAE2.entity.Planes;


@Repository
public interface PlanRepository extends JpaRepository<Planes, Long>{
	List<Planes> findByNombrePlan(String nombre);
	List<Planes> findByCategoria(String categoria);
}
