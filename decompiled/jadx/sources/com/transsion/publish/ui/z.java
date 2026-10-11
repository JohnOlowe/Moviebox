package com.transsion.publish.ui;

import com.transsion.room.api.bean.LocationPlace;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class z implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilmReviewFragment f59509a;

    public /* synthetic */ z(FilmReviewFragment filmReviewFragment) {
        this.f59509a = filmReviewFragment;
    }

    public final Object invoke(Object obj) {
        return FilmReviewFragment.requestCurrentLocation$lambda$15(this.f59509a, (LocationPlace) obj);
    }
}
