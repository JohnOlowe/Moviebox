/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.widget.ImageView;
import com.transsion.subroom.activity.MainActivity;
import cx.b;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ l(MainActivity mainActivity, ImageView imageView) {
        this.a = mainActivity;
        this.b = imageView;
    }

    public final Object invoke(Object object) {
        MainActivity mainActivity = this.a;
        ImageView imageView = this.b;
        object = (b)object;
        return MainActivity.l0(mainActivity, imageView, (b)object);
    }
}

