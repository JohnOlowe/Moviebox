/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import ct.b;
import kotlin.jvm.internal.Intrinsics;
import ms.c0;

public final class ShortTvDetailListFragment$d
extends Handler {
    private final int a;
    private final long b;
    final /* synthetic */ ShortTvDetailListFragment c;

    ShortTvDetailListFragment$d(ShortTvDetailListFragment shortTvDetailListFragment, Looper looper) {
        this.c = shortTvDetailListFragment;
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
        if (n8 == n9 && (object = (c0)this.c.getMViewBinding()) != null && (object = ((c0)object).b) != null) {
            ct.b.d((View)object);
        }
    }
}

