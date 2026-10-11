package com.transsion.rewardscenter.task.dada;

import com.tencent.mmkv.MMKV;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f60040a = new q();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f60041b = LazyKt.b(new p());

    /* renamed from: c  reason: collision with root package name */
    public static final int f60042c = 8;

    private q() {
    }

    private final MMKV b() {
        return (MMKV) f60041b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV d() {
        return MMKV.I("DadaCache");
    }

    public final DadaTaskState c(List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MMKV b11 = b();
            int i11 = b11.getInt("task_state_" + ((String) it.next()), -1);
            if (i11 != -1) {
                return DadaTaskState.getEntries().get(i11);
            }
        }
        return null;
    }

    public final void e(String str, DadaTaskState dadaTaskState) {
        Intrinsics.h(dadaTaskState, "taskState");
        if (str != null) {
            MMKV b11 = b();
            b11.putInt("task_state_" + str, dadaTaskState.ordinal());
        }
    }
}
