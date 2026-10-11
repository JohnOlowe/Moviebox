/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import java.util.List;

class hatnea$athena {
    public byte[] a;
    public int b;
    public List c;

    private hatnea$athena(byte[] byArray, int n8, List list2, int n9) {
        this.a = byArray;
        this.b = n8;
        this.c = list2;
    }

    public static hatnea$athena a(byte[] byArray, int n8, List list2, int n9) {
        hatnea$athena hatnea$athena = new hatnea$athena(byArray, n8, list2, n9);
        return hatnea$athena;
    }
}

