/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.os.CountDownTimer;
import android.view.View;
import com.transsion.publish.ui.FilmReviewFragment;
import hp.h;

public final class FilmReviewFragment$d
extends CountDownTimer {
    final /* synthetic */ FilmReviewFragment a;

    FilmReviewFragment$d(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
        super(5000L, 1000L);
    }

    public void onFinish() {
        Object object = (h)this.a.getMViewBinding();
        if (object != null && (object = ((h)object).b) != null) {
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void onTick(long l8) {
    }
}

