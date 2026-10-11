/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.tencent.mmkv.MMKV;
import com.transsion.rewardscenter.task.dada.DadaTaskState;
import com.transsion.rewardscenter.task.dada.p;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class q {
    public static final q a;
    private static final Lazy b;
    public static final int c;

    static {
        Object object = new q();
        a = object;
        object = new p();
        b = LazyKt.b((Function0)object);
        c = 8;
    }

    private q() {
    }

    public static /* synthetic */ MMKV a() {
        return q.d();
    }

    private final MMKV b() {
        return (MMKV)b.getValue();
    }

    private static final MMKV d() {
        return MMKV.I("DadaCache");
    }

    public final DadaTaskState c(List object) {
        int n8;
        if (object == null) {
            return null;
        }
        object = object.iterator();
        while ((n8 = object.hasNext()) != 0) {
            int n9;
            String string2 = (String)object.next();
            MMKV mMKV = this.b();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "task_state_";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            n8 = mMKV.getInt(string2, n9 = -1);
            if (n8 == n9) continue;
            return (DadaTaskState)((Object)DadaTaskState.getEntries().get(n8));
        }
        return null;
    }

    public final void e(String string2, DadaTaskState dadaTaskState) {
        Object object = "taskState";
        Intrinsics.h((Object)dadaTaskState, (String)object);
        if (string2 == null) {
            return;
        }
        object = this.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("task_state_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        int n8 = dadaTaskState.ordinal();
        ((MMKV)object).putInt(string2, n8);
    }
}

