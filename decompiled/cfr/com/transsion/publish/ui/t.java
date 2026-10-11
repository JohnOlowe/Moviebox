/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.net.Uri;
import androidx.activity.result.a;
import com.transsion.publish.ui.FilmReviewFragment;

public final class t
implements a {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ t(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final void a(Object object) {
        FilmReviewFragment filmReviewFragment = this.a;
        object = (Uri)object;
        FilmReviewFragment.d0(filmReviewFragment, (Uri)object);
    }
}

