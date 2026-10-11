/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.loginapi.bean;

import android.text.TextUtils;
import com.transsnet.loginapi.bean.SearchFilter;

public class DefaultSearch
extends SearchFilter {
    private static final long serialVersionUID = 1L;

    public char getAlpha(String string2) {
        char c9 = TextUtils.isEmpty(string2);
        char c10 = '#';
        if (c9 == '\u0000') {
            char c11 = string2.charAt(0);
            if (c11 >= (c9 = 'A') && c11 <= (c9 = 'Z')) {
                return c11;
            }
            c9 = 'a';
            if (c11 >= c9 && c11 <= (c9 = 'z')) {
                return (char)(c11 + -32);
            }
        }
        return c10;
    }

    public String getFullSpell(String string2) {
        char c9 = '#';
        char c10 = this.getAlpha(string2);
        if (c9 == c10) {
            return "|";
        }
        return string2.toUpperCase();
    }

    public String getInputString(String string2) {
        return string2.toUpperCase();
    }
}

