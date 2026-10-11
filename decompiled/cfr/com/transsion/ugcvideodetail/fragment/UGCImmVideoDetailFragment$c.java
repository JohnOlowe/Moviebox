/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import qv.f;

public final class UGCImmVideoDetailFragment$c
extends Handler {
    private final int a;
    private final long b;
    final /* synthetic */ UGCImmVideoDetailFragment c;

    UGCImmVideoDetailFragment$c(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, Looper looper) {
        this.c = uGCImmVideoDetailFragment;
        super(looper);
        this.a = 1;
        this.b = 300L;
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public void handleMessage(Message object) {
        String string2 = "msg";
        Intrinsics.h(object, string2);
        super.handleMessage((Message)object);
        int n8 = ((Message)object).what;
        int n9 = this.a;
        if (n8 == n9 && (object = (f)this.c.getMViewBinding()) != null && (object = ((f)object).e) != null) {
            jg.c.k((View)object);
        }
    }
}

