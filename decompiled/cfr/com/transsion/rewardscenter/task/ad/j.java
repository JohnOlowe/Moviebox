/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.task.ad.m;
import com.transsion.rewardscenter.task.ad.v$a;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ m a;
    public final /* synthetic */ v$a b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BaseViewHolder d;

    public /* synthetic */ j(m m8, v$a v$a, boolean bl, BaseViewHolder baseViewHolder) {
        this.a = m8;
        this.b = v$a;
        this.c = bl;
        this.d = baseViewHolder;
    }

    public final Object invoke(Object object) {
        m m8 = this.a;
        v$a v$a = this.b;
        boolean bl = this.c;
        BaseViewHolder baseViewHolder = this.d;
        object = (View)object;
        return m.z(m8, v$a, bl, baseViewHolder, (View)object);
    }
}

