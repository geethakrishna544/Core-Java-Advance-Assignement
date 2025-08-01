package com.puma.honda.validation;
public class ValidatorFactory {
    public static Validator getValidator(String type) {
        switch (type.toLowerCase()) {
            case "color": return ColorValidator.getInstance();
            case "type": return TypeValidator.getInstance();
            default: throw new IllegalArgumentException("Unknown validator type");
        }
    }
}