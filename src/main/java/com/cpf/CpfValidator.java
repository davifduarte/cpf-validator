package com.cpf;

/**
 * CpfValidator - Validação de CPF brasileiro
 *
 * Regras implementadas:
 * 1. Remover máscara (pontos e hífen)
 * 2. Verificar se tem exatamente 11 dígitos
 * 3. Rejeitar sequências repetidas (ex: 111.111.111-11)
 * 4. Calcular e validar os dois dígitos verificadores
 */
public class CpfValidator {

    // CPFs com todos os dígitos iguais são inválidos por definição
    private static final String[] INVALID_SEQUENCES = {
        "00000000000", "11111111111", "22222222222",
        "33333333333", "44444444444", "55555555555",
        "66666666666", "77777777777", "88888888888",
        "99999999999"
    };

    /**
     * Valida um CPF (aceita com ou sem máscara).
     *
     * @param cpf String no formato "000.000.000-00" ou "00000000000"
     * @return true se o CPF for válido, false caso contrário
     */
    public boolean isValid(String cpf) {
        if (cpf == null) {
            return false;
        }

        // Remove máscara
        String cleaned = removeMask(cpf);

        // Verifica tamanho
        if (!hasValidLength(cleaned)) {
            return false;
        }

        // Verifica se é apenas dígitos
        if (!isNumeric(cleaned)) {
            return false;
        }

        // Rejeita sequências inválidas
        if (isInvalidSequence(cleaned)) {
            return false;
        }

        // Valida dígitos verificadores
        return hasValidCheckDigits(cleaned);
    }

    /**
     * Remove pontos e hífen do CPF.
     */
    public String removeMask(String cpf) {
        if (cpf == null) return null;
        return cpf.replaceAll("[.\\-]", "");
    }

    /**
     * Verifica se o CPF tem exatamente 11 caracteres.
     */
    public boolean hasValidLength(String cpf) {
        if (cpf == null) return false;
        return cpf.length() == 11;
    }

    /**
     * Verifica se a string contém apenas dígitos numéricos.
     */
    public boolean isNumeric(String cpf) {
        if (cpf == null || cpf.isEmpty()) return false;
        return cpf.chars().allMatch(Character::isDigit);
    }

    /**
     * Verifica se o CPF é uma sequência de dígitos repetidos (inválido).
     */
    public boolean isInvalidSequence(String cpf) {
        if (cpf == null) return true;
        for (String seq : INVALID_SEQUENCES) {
            if (seq.equals(cpf)) return true;
        }
        return false;
    }

    /**
     * Calcula e valida os dois dígitos verificadores.
     *
     * Algoritmo:
     * - 1º dígito: soma ponderada dos 9 primeiros dígitos (pesos 10..2), mod 11
     * - 2º dígito: soma ponderada dos 10 primeiros dígitos (pesos 11..2), mod 11
     * - Se resto < 2 → dígito = 0, senão dígito = 11 - resto
     */
    public boolean hasValidCheckDigits(String cpf) {
        if (cpf == null || cpf.length() != 11) return false;

        int firstDigit  = calculateCheckDigit(cpf, 9);
        int secondDigit = calculateCheckDigit(cpf, 10);

        return (cpf.charAt(9)  - '0') == firstDigit
            && (cpf.charAt(10) - '0') == secondDigit;
    }

    /**
     * Calcula um dígito verificador para os primeiros {@code length} dígitos.
     *
     * @param cpf    string com 11 dígitos
     * @param length quantos dígitos usar na soma (9 ou 10)
     * @return dígito verificador calculado (0..9)
     */
    private int calculateCheckDigit(String cpf, int length) {
        int sum = 0;
        int weight = length + 1; // começa em 10 (para length=9) ou 11 (para length=10)

        for (int i = 0; i < length; i++) {
            sum += (cpf.charAt(i) - '0') * weight;
            weight--;
        }

        int remainder = sum % 11;
        return (remainder < 2) ? 0 : 11 - remainder;
    }

    /**
     * Formata um CPF numérico (11 dígitos) para o padrão com máscara.
     *
     * @param cpf string com 11 dígitos
     * @return CPF no formato "000.000.000-00" ou null se inválido
     */
    public String format(String cpf) {
        if (cpf == null) return null;
        String cleaned = removeMask(cpf);
        if (!hasValidLength(cleaned) || !isNumeric(cleaned)) return null;

        return cleaned.substring(0, 3) + "." +
               cleaned.substring(3, 6) + "." +
               cleaned.substring(6, 9) + "-" +
               cleaned.substring(9, 11);
    }
}