package br.com.assembleias.enums;

import java.io.Serializable;

public interface EnumValue {
   String name();

   Serializable getValue();

   String getDescription();
}