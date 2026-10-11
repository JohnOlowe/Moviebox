/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Context;
import com.transsnet.downloader.util.LocalVideoNotExistUtil$showErrorDialog$1;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ int g;

    public /* synthetic */ y(boolean bl, Context context, String string2, List list2, String string3, boolean bl2, int n8) {
        this.a = bl;
        this.b = context;
        this.c = string2;
        this.d = list2;
        this.e = string3;
        this.f = bl2;
        this.g = n8;
    }

    public final Object invoke(Object object) {
        boolean bl = this.a;
        Context context = this.b;
        String string2 = this.c;
        List list2 = this.d;
        String string3 = this.e;
        boolean bl2 = this.f;
        int n8 = this.g;
        int n9 = (Integer)object;
        return LocalVideoNotExistUtil$showErrorDialog$1.a(bl, context, string2, list2, string3, bl2, n8, n9);
    }
}

