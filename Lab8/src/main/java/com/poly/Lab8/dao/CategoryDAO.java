package com.poly.Lab8.dao;

import com.poly.Lab8.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryDAO extends JpaRepository<Category, String> {

}