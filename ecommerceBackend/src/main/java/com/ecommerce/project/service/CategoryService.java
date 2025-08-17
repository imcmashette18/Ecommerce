package com.ecommerce.project.service;


import java.util.List;

import com.ecommerce.project.entities.Category;


public interface CategoryService {


	
	Category findByName(String categoryName);

	Category addCategory(Category category);

	List<Category> findAllCategory();

}
