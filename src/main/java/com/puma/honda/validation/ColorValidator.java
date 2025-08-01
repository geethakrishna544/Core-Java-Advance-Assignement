package com.puma.honda.validation;
public class ColorValidator implements Validator {
    private static ColorValidator instance;
    private ColorValidator() {}
    public static ColorValidator getInstance() {
        if (instance == null) instance = new ColorValidator();
        return instance;
    }
    public boolean isValid(String input) {
        return input != null && !input.trim().isEmpty();
    }
}