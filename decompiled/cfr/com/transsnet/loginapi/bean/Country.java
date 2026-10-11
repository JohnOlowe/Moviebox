/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.loginapi.bean;

import com.transsnet.loginapi.bean.DefaultSearch;
import com.transsnet.loginapi.bean.SearchFilter;
import java.io.Serializable;

public class Country
implements Comparable,
Serializable {
    private String code;
    private String country;
    private String country_s;
    private transient SearchFilter filter;
    private String index;
    private String mcc;
    private String sortKey;

    public Country() {
        DefaultSearch defaultSearch = new DefaultSearch();
        this.filter = defaultSearch;
    }

    public int compareTo(Country object) {
        String string2 = this.sortKey;
        object = ((Country)object).sortKey;
        return string2.compareTo((String)object);
    }

    public String getCode() {
        return this.code;
    }

    public String getCodeAndAdd() {
        boolean bl;
        CharSequence charSequence = this.code;
        String string2 = "+";
        if (charSequence != null && (bl = ((String)charSequence).startsWith(string2))) {
            return this.code;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append(string2);
        string2 = this.code;
        ((StringBuilder)charSequence).append(string2);
        return ((StringBuilder)charSequence).toString();
    }

    public String getCountry() {
        return this.country;
    }

    public String getCountry_s() {
        return this.country_s;
    }

    public String getIndex() {
        return this.index;
    }

    public String getMcc() {
        return this.mcc;
    }

    public String getSortKey() {
        return this.sortKey;
    }

    public void setCode(String string2) {
        String string3;
        int n8;
        if (string2 != null && (n8 = string2.lastIndexOf(string3 = "+")) >= 0) {
            string2 = string2.substring(++n8);
        }
        this.code = string2;
    }

    public void setCountry(String string2) {
        String string3;
        this.sortKey = string3 = this.filter.getFullSpell(string2);
        this.country = string2;
    }

    public void setCountry_s(String string2) {
        this.country_s = string2;
    }

    public void setIndex(String string2) {
        this.index = string2;
    }

    public void setMcc(String string2) {
        this.mcc = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Country [country=");
        String string2 = this.country;
        stringBuilder.append(string2);
        stringBuilder.append(", code=");
        string2 = this.code;
        stringBuilder.append(string2);
        stringBuilder.append(", sortKey=");
        string2 = this.sortKey;
        stringBuilder.append(string2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

