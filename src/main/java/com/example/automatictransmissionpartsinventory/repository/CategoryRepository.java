package com.example.automatictransmissionpartsinventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.automatictransmissionpartsinventory.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}