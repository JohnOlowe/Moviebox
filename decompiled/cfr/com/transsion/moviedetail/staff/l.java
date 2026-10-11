/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.transsion.moviedetail.staff.MovieStaffActivity;
import com.transsion.moviedetailapi.bean.Staff;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ MovieStaffActivity a;

    public /* synthetic */ l(MovieStaffActivity movieStaffActivity) {
        this.a = movieStaffActivity;
    }

    public final Object invoke(Object object) {
        MovieStaffActivity movieStaffActivity = this.a;
        object = (Staff)object;
        return MovieStaffActivity.h0(movieStaffActivity, (Staff)object);
    }
}

