/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.text.TextUtils;
import com.transsion.transfer.androidasync.http.w;

public class u
implements w,
Cloneable {
    private final String a;
    private final String b;

    public u(String object, String string2) {
        if (object != null) {
            this.a = object;
            this.b = string2;
            return;
        }
        object = new IllegalArgumentException("Name may not be null");
        throw object;
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object object) {
        boolean bl = false;
        if (object == null) {
            return false;
        }
        boolean bl2 = true;
        if (this == object) {
            return bl2;
        }
        boolean bl3 = object instanceof w;
        if (bl3) {
            boolean bl4;
            object = (u)object;
            String string2 = this.a;
            String string3 = ((u)object).a;
            bl3 = string2.equals(string3);
            if (bl3 && (bl4 = TextUtils.equals(string2 = this.b, (CharSequence)(object = ((u)object).b)))) {
                bl = bl2;
            }
        }
        return bl;
    }

    public String getName() {
        return this.a;
    }

    public String getValue() {
        return this.b;
    }

    public int hashCode() {
        int n8 = this.a.hashCode();
        int n9 = this.b.hashCode();
        return n8 ^ n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.a;
        stringBuilder.append(string2);
        stringBuilder.append("=");
        string2 = this.b;
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }
}

