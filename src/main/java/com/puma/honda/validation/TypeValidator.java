package com.puma.honda.validation;
public class TypeValidator implements Validator {
    private static TypeValidator instance;
    private TypeValidator() {}
    public static TypeValidator getInstance() {
        if (instance == null) instance = new TypeValidator();
        return instance;
    }
    public boolean isValid(String input) {
        return input.equalsIgnoreCase("Shirt") || input.equalsIgnoreCase("Shoe") ||
               input.equalsIgnoreCase("SUV") || input.equalsIgnoreCase("Sedan");
    }
}