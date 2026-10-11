/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.graphics.drawable.BitmapDrawable;
import cn.o;
import com.transsion.moviedetail.fragment.StillsFragment;
import kotlin.jvm.functions.Function1;

public final class n1
implements Function1 {
    public final /* synthetic */ o a;

    public /* synthetic */ n1(o o8) {
        this.a = o8;
    }

    public final Object invoke(Object object) {
        o o8 = this.a;
        object = (BitmapDrawable)object;
        return StillsFragment.a0(o8, (BitmapDrawable)object);
    }
}

