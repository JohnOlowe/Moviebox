/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import js.e;
import kotlin.jvm.functions.Function3;

public final class u0
implements Function3 {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ AppCompatTextView e;
    public final /* synthetic */ e f;

    public /* synthetic */ u0(ShortTvVideoItemView shortTvVideoItemView, FragmentActivity fragmentActivity, Subject subject, int n8, AppCompatTextView appCompatTextView, e e9) {
        this.a = shortTvVideoItemView;
        this.b = fragmentActivity;
        this.c = subject;
        this.d = n8;
        this.e = appCompatTextView;
        this.f = e9;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        FragmentActivity fragmentActivity = this.b;
        Subject subject = this.c;
        int n8 = this.d;
        AppCompatTextView appCompatTextView = this.e;
        e e9 = this.f;
        boolean bl = (Boolean)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return ShortTvVideoItemView.v(shortTvVideoItemView, fragmentActivity, subject, n8, appCompatTextView, e9, bl, (String)object4, (String)object5);
    }
}

