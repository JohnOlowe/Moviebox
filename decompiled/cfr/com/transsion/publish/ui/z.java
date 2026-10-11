/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.ui.FilmReviewFragment;
import com.transsion.room.api.bean.LocationPlace;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ z(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final Object invoke(Object object) {
        FilmReviewFragment filmReviewFragment = this.a;
        object = (LocationPlace)object;
        return FilmReviewFragment.p0(filmReviewFragment, (LocationPlace)object);
    }
}

