/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import js.e;
import kotlin.jvm.functions.Function1;

public final class k0
implements Function1 {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ Subject b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ AppCompatTextView e;

    public /* synthetic */ k0(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int n8, e e9, AppCompatTextView appCompatTextView) {
        this.a = shortTvVideoItemView;
        this.b = subject;
        this.c = n8;
        this.d = e9;
        this.e = appCompatTextView;
    }

    public final Object invoke(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        Subject subject = this.b;
        int n8 = this.c;
        e e9 = this.d;
        AppCompatTextView appCompatTextView = this.e;
        boolean bl = (Boolean)object;
        return ShortTvVideoItemView.n(shortTvVideoItemView, subject, n8, e9, appCompatTextView, bl);
    }
}

