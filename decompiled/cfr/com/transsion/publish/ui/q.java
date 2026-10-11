/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import com.transsion.publish.ui.FilmReviewFragment;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ FilmReviewFragment b;

    public /* synthetic */ q(Context context, FilmReviewFragment filmReviewFragment) {
        this.a = context;
        this.b = filmReviewFragment;
    }

    public final Object invoke(Object object) {
        Context context = this.a;
        FilmReviewFragment filmReviewFragment = this.b;
        boolean bl = (Boolean)object;
        return FilmReviewFragment.g0(context, filmReviewFragment, bl);
    }
}

