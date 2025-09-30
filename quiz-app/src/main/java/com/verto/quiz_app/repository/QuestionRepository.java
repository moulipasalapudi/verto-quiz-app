package com.verto.quiz_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.verto.quiz_app.entity.Question;
@Repository
public interface QuestionRepository  extends JpaRepository<Question,Long>{

    
}
