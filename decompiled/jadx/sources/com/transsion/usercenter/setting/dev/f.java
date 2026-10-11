package com.transsion.usercenter.setting.dev;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69500a = LazyKt.b(new e());

    /* access modifiers changed from: private */
    public static final b0 c() {
        return new b0();
    }

    public final b0 d() {
        return (b0) this.f69500a.getValue();
    }

    public final void e(int i11, int i12, String str) {
        Intrinsics.h(str, "id");
        ArrayList arrayList = new ArrayList();
        int i13 = 1;
        if (1 <= i12) {
            while (true) {
                arrayList.add("page = " + i11 + " --- pageSize = " + i12 + " --- id = " + str);
                if (i13 == i12) {
                    break;
                }
                i13++;
            }
        }
        d().n(arrayList);
    }
}
