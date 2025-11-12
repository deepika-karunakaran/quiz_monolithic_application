package com.dee.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.dee.demo.model.Quiz;;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Integer>{

}


