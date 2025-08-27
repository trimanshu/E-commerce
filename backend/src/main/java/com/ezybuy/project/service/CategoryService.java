package com.ezybuy.project.service;


import java.util.List;

import com.ezybuy.project.entities.Category;


public interface CategoryService {


	
	Category findByName(String categoryName);

	Category addCategory(Category category);

	List<Category> findAllCategory();

}
