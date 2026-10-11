/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;

class PushUtils$1
extends LinkedHashMap {
    PushUtils$1(int n8, float f9, boolean bl) {
        super(n8, f9, bl);
    }

    protected boolean removeEldestEntry(Map.Entry entry) {
        int n8;
        int n9 = ((AbstractMap)this).size();
        n9 = n9 > (n8 = 100) ? 1 : 0;
        return n9 != 0;
    }
}

