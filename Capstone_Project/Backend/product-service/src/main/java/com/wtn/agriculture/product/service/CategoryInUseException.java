package com.wtn.agriculture.product.service;
public class CategoryInUseException extends RuntimeException { public CategoryInUseException(){super("Category is in use by one or more products.");} }
