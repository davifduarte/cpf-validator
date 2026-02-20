package com.cpf;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CpfValidatorLLMTest {

    private CpfValidator validator;

    @Before
    public void setUp() {
        validator = new CpfValidator();
    }

    // =============================
    // isValid - Casos gerais
    // =============================

    @Test
    public void shouldReturnFalseWhenCpfIsNull() {
        assertFalse(validator.isValid(null));
    }

    @Test
    public void shouldReturnFalseWhenCpfIsEmpty() {
        assertFalse(validator.isValid(""));
    }

    @Test
    public void shouldReturnFalseWhenCpfHasInvalidLength() {
        assertFalse(validator.isValid("123456789"));
        assertFalse(validator.isValid("123456789012"));
    }

    @Test
    public void shouldReturnFalseWhenCpfHasLetters() {
        assertFalse(validator.isValid("abc.def.ghi-jk"));
    }

    @Test
    public void shouldReturnFalseWhenCpfHasSpecialCharacters() {
        assertFalse(validator.isValid("123.456.789-0A"));
    }

    @Test
    public void shouldReturnFalseForInvalidSequences() {
        assertFalse(validator.isValid("00000000000"));
        assertFalse(validator.isValid("11111111111"));
        assertFalse(validator.isValid("99999999999"));
    }

    @Test
    public void shouldReturnFalseWhenCheckDigitsAreInvalid() {
        assertFalse(validator.isValid("12345678900"));
        assertFalse(validator.isValid("52998224724")); // último dígito errado
    }

    @Test
    public void shouldReturnTrueForValidCpfWithoutMask() {
        assertTrue(validator.isValid("52998224725"));
    }

    @Test
    public void shouldReturnTrueForValidCpfWithMask() {
        assertTrue(validator.isValid("529.982.247-25"));
    }

    // =============================
    // removeMask
    // =============================

    @Test
    public void removeMaskShouldReturnNullWhenInputIsNull() {
        assertNull(validator.removeMask(null));
    }

    @Test
    public void removeMaskShouldRemoveDotsAndHyphen() {
        assertEquals("52998224725",
                validator.removeMask("529.982.247-25"));
    }

    @Test
    public void removeMaskShouldNotChangeNumericCpf() {
        assertEquals("52998224725",
                validator.removeMask("52998224725"));
    }

    // =============================
    // hasValidLength
    // =============================

    @Test
    public void hasValidLengthShouldReturnFalseForNull() {
        assertFalse(validator.hasValidLength(null));
    }

    @Test
    public void hasValidLengthShouldReturnFalseForInvalidLength() {
        assertFalse(validator.hasValidLength("123"));
        assertFalse(validator.hasValidLength("123456789012"));
    }

    @Test
    public void hasValidLengthShouldReturnTrueForLength11() {
        assertTrue(validator.hasValidLength("12345678901"));
    }

    // =============================
    // isNumeric
    // =============================

    @Test
    public void isNumericShouldReturnFalseForNull() {
        assertFalse(validator.isNumeric(null));
    }

    @Test
    public void isNumericShouldReturnFalseForEmptyString() {
        assertFalse(validator.isNumeric(""));
    }

    @Test
    public void isNumericShouldReturnFalseForAlphaCharacters() {
        assertFalse(validator.isNumeric("12345A78901"));
    }

    @Test
    public void isNumericShouldReturnTrueForDigitsOnly() {
        assertTrue(validator.isNumeric("12345678901"));
    }

    // =============================
    // isInvalidSequence
    // =============================

    @Test
    public void isInvalidSequenceShouldReturnTrueForNull() {
        assertTrue(validator.isInvalidSequence(null));
    }

    @Test
    public void isInvalidSequenceShouldReturnTrueForRepeatedDigits() {
        assertTrue(validator.isInvalidSequence("00000000000"));
        assertTrue(validator.isInvalidSequence("77777777777"));
    }

    @Test
    public void isInvalidSequenceShouldReturnFalseForNonRepeated() {
        assertFalse(validator.isInvalidSequence("12345678901"));
    }

    // =============================
    // hasValidCheckDigits
    // =============================

    @Test
    public void hasValidCheckDigitsShouldReturnFalseForNull() {
        assertFalse(validator.hasValidCheckDigits(null));
    }

    @Test
    public void hasValidCheckDigitsShouldReturnFalseForInvalidLength() {
        assertFalse(validator.hasValidCheckDigits("123"));
    }

    @Test
    public void hasValidCheckDigitsShouldReturnTrueForValidCpf() {
        assertTrue(validator.hasValidCheckDigits("52998224725"));
    }

    @Test
    public void hasValidCheckDigitsShouldReturnFalseForInvalidCpf() {
        assertFalse(validator.hasValidCheckDigits("52998224724"));
    }

    // =============================
    // format
    // =============================

    @Test
    public void formatShouldReturnNullWhenInputIsNull() {
        assertNull(validator.format(null));
    }

    @Test
    public void formatShouldReturnNullWhenLengthInvalid() {
        assertNull(validator.format("123"));
    }

    @Test
    public void formatShouldReturnNullWhenNotNumeric() {
        assertNull(validator.format("1234567890A"));
    }

    @Test
    public void formatShouldFormatValidNumericCpf() {
        assertEquals("529.982.247-25",
                validator.format("52998224725"));
    }

    @Test
    public void formatShouldAcceptMaskedCpf() {
        assertEquals("529.982.247-25",
                validator.format("529.982.247-25"));
    }
}