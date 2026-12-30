package com.wtn.agriculture.product.service;
public class DuplicateCategoryException extends RuntimeException { public DuplicateCategoryException(){super("A product category with this name already exists.");} }
