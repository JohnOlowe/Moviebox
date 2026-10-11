/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.ui.FilmReviewFragment;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ o(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final Object invoke(Object object) {
        FilmReviewFragment filmReviewFragment = this.a;
        object = (BigImageBean)object;
        return FilmReviewFragment.v0(filmReviewFragment, (BigImageBean)object);
    }
}

