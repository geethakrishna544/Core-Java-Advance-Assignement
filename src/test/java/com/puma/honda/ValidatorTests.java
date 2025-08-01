package com.puma.honda;

import com.puma.honda.validation.ColorValidator;
import com.puma.honda.validation.TypeValidator;
import org.junit.Assert;
import org.junit.Test;

public class ValidatorTests {
    @Test
    public void testColorValidator() {
        Assert.assertTrue(ColorValidator.getInstance().isValid("red"));
        Assert.assertFalse(ColorValidator.getInstance().isValid(""));
    }

    @Test
    public void testTypeValidator() {
        Assert.assertTrue(TypeValidator.getInstance().isValid("Shirt"));
        Assert.assertFalse(TypeValidator.getInstance().isValid("Bike"));
    }
}