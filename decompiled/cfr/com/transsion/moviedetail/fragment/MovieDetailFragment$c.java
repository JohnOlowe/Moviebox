/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.app.Activity;
import androidx.activity.u;
import com.transsion.moviedetail.fragment.MovieDetailFragment;

public final class MovieDetailFragment$c
extends u {
    final /* synthetic */ MovieDetailFragment a;

    MovieDetailFragment$c(MovieDetailFragment movieDetailFragment) {
        this.a = movieDetailFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        boolean bl;
        boolean bl2;
        Object object = MovieDetailFragment.H0(this.a);
        if (object != null && (bl2 = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) == (bl = true)) {
            return;
        }
        object = MovieDetailFragment.K0(this.a);
        if (object != null) {
            object = MovieDetailFragment.K0(this.a);
            if (object != null) {
                object.onBackPressed();
            }
        } else {
            object = this.a.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        }
    }
}

