/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import com.transsion.ga.AthenaAnalytics$c;
import java.lang.ref.SoftReference;

public class aethna {
    public String a;
    public SoftReference b;

    public aethna(String softReference, AthenaAnalytics.c c9) {
        this.a = softReference;
        this.b = softReference = new SoftReference<AthenaAnalytics.c>(c9);
    }
}

