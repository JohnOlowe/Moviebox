/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FSNManager$a {
    private FSNManager$a() {
    }

    public /* synthetic */ FSNManager$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final FSNManager a() {
        return FSNManager.c();
    }

    public final FSNManager b(d d9) {
        Intrinsics.h(d9, "config");
        FSNManager fSNManager = FSNManager.c();
        if (fSNManager == null) {
            synchronized (this) {
                fSNManager = new FSNManager(d9, null);
                FSNManager.d(fSNManager);
            }
        }
        return fSNManager;
    }
}

