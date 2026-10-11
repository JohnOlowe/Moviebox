/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.transsion.moviedetail.staff.MovieStaffActivity;
import com.transsion.moviedetail.staff.bean.MovieStaffList;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ MovieStaffActivity a;

    public /* synthetic */ o(MovieStaffActivity movieStaffActivity) {
        this.a = movieStaffActivity;
    }

    public final Object invoke(Object object) {
        MovieStaffActivity movieStaffActivity = this.a;
        object = (MovieStaffList)object;
        return MovieStaffActivity.g0(movieStaffActivity, (MovieStaffList)object);
    }
}

