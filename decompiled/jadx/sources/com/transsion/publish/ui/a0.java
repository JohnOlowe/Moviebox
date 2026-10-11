package com.transsion.publish.ui;

import android.widget.RatingBar;

/* compiled from: source */
public final /* synthetic */ class a0 implements RatingBar.OnRatingBarChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilmReviewFragment f59446a;

    public /* synthetic */ a0(FilmReviewFragment filmReviewFragment) {
        this.f59446a = filmReviewFragment;
    }

    public final void onRatingChanged(RatingBar ratingBar, float f11, boolean z10) {
        FilmReviewFragment.initView$lambda$3(this.f59446a, ratingBar, f11, z10);
    }
}
