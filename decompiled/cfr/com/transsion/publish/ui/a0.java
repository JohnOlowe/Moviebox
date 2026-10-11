/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.widget.RatingBar;
import com.transsion.publish.ui.FilmReviewFragment;

public final class a0
implements RatingBar.OnRatingBarChangeListener {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ a0(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final void onRatingChanged(RatingBar ratingBar, float f9, boolean bl) {
        FilmReviewFragment.o0(this.a, ratingBar, f9, bl);
    }
}

