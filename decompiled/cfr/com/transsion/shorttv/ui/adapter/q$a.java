/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import com.blankj.utilcode.util.PermissionUtils$b;
import kotlin.jvm.functions.Function0;

public final class q$a
implements PermissionUtils$b {
    final /* synthetic */ Function0 a;
    final /* synthetic */ Function0 b;

    q$a(Function0 function0, Function0 function02) {
        this.a = function0;
        this.b = function02;
    }

    public void onDenied() {
        this.b.invoke();
    }

    public void onGranted() {
        this.a.invoke();
    }
}

