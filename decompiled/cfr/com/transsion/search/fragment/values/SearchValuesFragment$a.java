/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values;

import com.transsion.baselib.helper.a;
import com.transsion.search.fragment.values.SearchValuesFragment;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class SearchValuesFragment$a {
    private SearchValuesFragment$a() {
    }

    public /* synthetic */ SearchValuesFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void c(SearchValuesFragment$a searchValuesFragment$a, String string2, String string3, String string4, String string5, int n8, int n9, String string6, String string7, int n10, Object object) {
        String string8;
        int n11 = n10;
        n11 = n10 & 0x80;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
        } else {
            string8 = string7;
        }
        searchValuesFragment$a.b(string2, string3, string4, string5, n8, n9, string6, string8);
    }

    public final String a() {
        return SearchValuesFragment.n0();
    }

    public final void b(String string2, String string3, String string4, String string5, int n8, int n9, String string6, String string7) {
        int n10;
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string8 = "";
        if (string3 == null) {
            string3 = string8;
        }
        String string9 = "subject_id";
        hashMap.put(string9, string3);
        if (string2 == null) {
            string2 = string8;
        }
        hashMap.put("group_id", string2);
        string2 = "sequence";
        string3 = String.valueOf(n8);
        hashMap.put(string2, string3);
        if (string5 == null) {
            string5 = string8;
        }
        string2 = "ops";
        hashMap.put(string2, string5);
        if (string4 == null) {
            string4 = string8;
        }
        hashMap.put("staff_id", string4);
        string2 = "type";
        string3 = String.valueOf(n9);
        hashMap.put(string2, string3);
        if (string6 != null && (n10 = string6.length()) > 0) {
            string2 = "trid";
            hashMap.put(string2, string6);
        }
        if (string7 != null && (n10 = string7.length()) > 0) {
            string2 = "season";
            string3 = string7.toString();
            hashMap.put(string2, string3);
        }
        a.a.f("searchresult", hashMap);
    }

    public final void d(String string2, String string3, String string4, String string5, int n8, int n9) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string6 = "";
        if (string3 == null) {
            string3 = string6;
        }
        String string7 = "subject_id";
        hashMap.put(string7, string3);
        if (string2 == null) {
            string2 = string6;
        }
        hashMap.put("group_id", string2);
        string2 = "sequence";
        string3 = String.valueOf(n8);
        hashMap.put(string2, string3);
        if (string5 == null) {
            string5 = string6;
        }
        string2 = "ops";
        hashMap.put(string2, string5);
        if (string4 == null) {
            string4 = string6;
        }
        hashMap.put("staff_id", string4);
        string3 = String.valueOf(n9);
        hashMap.put("type", string3);
        string2 = this.a();
        int n10 = string2.length();
        if (n10 > 0) {
            string2 = "trid";
            string3 = this.a();
            hashMap.put(string2, string3);
        }
        a.a.a("searchresult", hashMap);
    }
}

