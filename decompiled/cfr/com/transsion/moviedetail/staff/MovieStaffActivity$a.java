/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import androidx.recyclerview.widget.GridLayoutManager$c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetail.staff.MovieStaffActivity;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class MovieStaffActivity$a
extends GridLayoutManager$c {
    final /* synthetic */ MovieStaffActivity e;
    final /* synthetic */ int f;
    final /* synthetic */ int g;
    final /* synthetic */ int h;
    final /* synthetic */ int i;

    MovieStaffActivity$a(MovieStaffActivity movieStaffActivity, int n8, int n9, int n10, int n11) {
        this.e = movieStaffActivity;
        this.f = n8;
        this.g = n9;
        this.h = n10;
        this.i = n11;
    }

    public int f(int n8) {
        if (n8 >= 0) {
            int n9;
            Object object = MovieStaffActivity.v0(this.e);
            if (object == null) {
                Intrinsics.z("mMovieStaffAdapter");
                n9 = 0;
                object = null;
            }
            if ((n9 = (object = ((BaseQuickAdapter)object).getItem(n8)) instanceof Subject) != 0) {
                n9 = this.f;
                if ((n8 %= n9) != 0 && n8 != (n9 += -1)) {
                    n8 = this.g;
                } else {
                    n8 = this.g;
                    n9 = this.h;
                    n8 += n9;
                }
            } else {
                n8 = this.i;
            }
        } else {
            n8 = this.i;
        }
        return n8;
    }
}

