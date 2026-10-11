/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.widget;

import java.util.AbstractMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class BoundaryLinkedHashMap
extends LinkedHashMap {
    private static final int MAX_SIZE = 30;

    protected boolean removeEldestEntry(Map.Entry entry) {
        int n8;
        int n9 = ((AbstractMap)this).size();
        n9 = n9 > (n8 = 30) ? 1 : 0;
        return n9 != 0;
    }
}

