package com.keyin.visual_binary_search_tree_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.keyin.visual_binary_search_tree_backend.model.TreeData;

public interface TreeDataRepository extends JpaRepository<TreeData, Integer> {
}
