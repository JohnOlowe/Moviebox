/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import com.transsion.athena.data.anehat$athena;
import java.util.List;
import java.util.Objects;

public class anehat {
    public long a;
    public String b;
    public List c;
    public long d;
    public long e;
    public int f;
    public int g;
    public boolean h;

    public anehat(long l8, String string2, List list2, long l9, long l10, int n8, int n9, boolean bl) {
        this.a = l8;
        this.c = list2;
        this.b = string2;
        this.d = l9;
        this.e = l10;
        this.f = n8;
        this.g = n9;
        this.h = bl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof anehat;
        if (bl2) {
            long l8 = this.a;
            object = (anehat)object;
            long l9 = ((anehat)object).a;
            long l10 = l8 - l9;
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 != false) {
                bl = false;
            }
            return bl;
        }
        return false;
    }

    public int hashCode() {
        Long l8 = this.a;
        List list2 = this.c;
        Long l9 = this.d;
        Long l10 = this.e;
        Integer n8 = this.f;
        Integer n9 = this.g;
        Boolean bl = this.h;
        Object[] objectArray = new Object[]{l8, list2, l9, l10, n8, n9, bl};
        return Objects.hash(objectArray);
    }

    public String toString() {
        String string2;
        boolean bl;
        StringBuilder stringBuilder = new StringBuilder();
        Object object = this.c.iterator();
        while (bl = object.hasNext()) {
            string2 = ((anehat$athena)object.next()).toString();
            stringBuilder.append(string2);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("TidEventSet{tid=");
        long l8 = this.a;
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", event='");
        string2 = this.b;
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append('\'');
        ((StringBuilder)object).append(", eventList=");
        ((StringBuilder)object).append((Object)stringBuilder);
        ((StringBuilder)object).append(", eventCount=");
        int n8 = this.f;
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append('}');
        return ((StringBuilder)object).toString();
    }
}

