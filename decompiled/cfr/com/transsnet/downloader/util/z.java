/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.transsnet.downloader.util.LocalVideoNotExistUtil$showErrorDialog$1;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ z(String string2, String string3, boolean bl, int n8) {
        this.a = string2;
        this.b = string3;
        this.c = bl;
        this.d = n8;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        String string3 = this.b;
        boolean bl = this.c;
        int n8 = this.d;
        object = (String)object;
        return LocalVideoNotExistUtil$showErrorDialog$1.d(string2, string3, bl, n8, (String)object);
    }
}

