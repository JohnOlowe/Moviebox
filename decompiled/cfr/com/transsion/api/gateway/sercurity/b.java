/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.sercurity;

import com.transsion.api.gateway.sercurity.c;
import java.util.Comparator;
import java.util.Map;

public class b
implements Comparator {
    public b(c c9) {
    }

    public int compare(Object object, Object object2) {
        object = (Map.Entry)object;
        object2 = (Map.Entry)object2;
        object = (String)object.getKey();
        object2 = (String)object2.getKey();
        return ((String)object).compareTo((String)object2);
    }
}

