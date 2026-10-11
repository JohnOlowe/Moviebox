package com.transsnet.loginapi.bean;

import android.text.TextUtils;

/* compiled from: source */
public class DefaultSearch extends SearchFilter {
    private static final long serialVersionUID = 1;

    public char getAlpha(String str) {
        if (!TextUtils.isEmpty(str)) {
            char charAt = str.charAt(0);
            if (charAt >= 'A' && charAt <= 'Z') {
                return charAt;
            }
            if (charAt >= 'a' && charAt <= 'z') {
                return (char) (charAt - ' ');
            }
        }
        return '#';
    }

    public String getFullSpell(String str) {
        if ('#' == getAlpha(str)) {
            return "|";
        }
        return str.toUpperCase();
    }

    public String getInputString(String str) {
        return str.toUpperCase();
    }
}
