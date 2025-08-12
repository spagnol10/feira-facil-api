package com.aktie.feira.domain.vo;

/**
 * @author WSpagnol
 */
public class QueryFieldInfoVO {

    private String fieldName;

    private Object fieldValue;

    public QueryFieldInfoVO(final String fieldName, final Object fieldValue) {
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getFieldValue() {
        return fieldValue;
    }

}