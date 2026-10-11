/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.dev;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.usercenter.setting.dev.e;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class f
extends t0 {
    private final Lazy a;

    public f() {
        Object object = new e();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b0 b() {
        return f.c();
    }

    private static final b0 c() {
        b0 b02 = new b0();
        return b02;
    }

    public final b0 d() {
        return (b0)this.a.getValue();
    }

    public final void e(int n8, int n9, String string2) {
        Intrinsics.h(string2, "id");
        ArrayList<StringBuilder> arrayList = new ArrayList<StringBuilder>();
        int n10 = 1;
        if (n10 <= n9) {
            while (true) {
                CharSequence charSequence = new StringBuilder();
                charSequence.append("page = ");
                charSequence.append(n8);
                charSequence.append(" --- pageSize = ");
                charSequence.append(n9);
                String string3 = " --- id = ";
                charSequence.append(string3);
                charSequence.append(string2);
                charSequence = charSequence.toString();
                arrayList.add((StringBuilder)charSequence);
                if (n10 == n9) break;
                ++n10;
            }
        }
        this.d().n(arrayList);
    }
}

