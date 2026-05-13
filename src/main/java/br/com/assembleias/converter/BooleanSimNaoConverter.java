package br.com.assembleias.converter;

import jakarta.persistence.AttributeConverter;

public class BooleanSimNaoConverter implements AttributeConverter<Boolean, String> {

    @Override
    public String convertToDatabaseColumn(Boolean value) {

        if (value == null) {
            return null;
        }

        return value ? "S" : "N";
    }

    @Override
    public Boolean convertToEntityAttribute(String value) {

        if (value == null) {
            return null;
        }

        return "S".equalsIgnoreCase(value);
    }
}
