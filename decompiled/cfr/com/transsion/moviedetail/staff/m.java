/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import com.transsion.moviedetail.staff.MovieStaffActivity;
import com.transsion.moviedetail.staff.bean.MovieStaffSubjectList;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ MovieStaffActivity a;

    public /* synthetic */ m(MovieStaffActivity movieStaffActivity) {
        this.a = movieStaffActivity;
    }

    public final Object invoke(Object object) {
        MovieStaffActivity movieStaffActivity = this.a;
        object = (MovieStaffSubjectList)object;
        return MovieStaffActivity.f0(movieStaffActivity, (MovieStaffSubjectList)object);
    }
}

