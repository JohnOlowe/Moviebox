/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import androidx.lifecycle.b0;
import com.transsion.moviedetail.staff.bean.MovieStaffSubjectList;
import com.transsion.moviedetail.staff.y;
import com.transsion.postdetail.bean.Pager;
import io.reactivex.rxjava3.disposables.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class y$c
extends a {
    final /* synthetic */ y d;

    y$c(y y8) {
        this.d = y8;
    }

    public void a(String object, String string2) {
        boolean bl;
        y.h(this.d).q(null);
        object = y.c(this.d);
        if (object != null && !(bl = object.isDisposed()) && (object = y.c(this.d)) != null) {
            object.dispose();
        }
    }

    public void e(MovieStaffSubjectList object) {
        List<MovieStaffSubjectList> list2;
        Object object2;
        super.c(object);
        if (object != null && (object2 = ((MovieStaffSubjectList)object).getPager()) != null && (object2 = ((Pager)object2).getHasMore()) != null) {
            list2 = this.d;
            boolean bl = (Boolean)object2;
            y.l((y)((Object)list2), bl);
        }
        object2 = y.h(this.d);
        ((b0)object2).q(object);
        if (object != null) {
            object2 = this.d;
            list2 = (List)y.g((y)object2).f();
            if (list2 == null) {
                list2 = new List<MovieStaffSubjectList>();
            }
            list2.add((MovieStaffSubjectList)object);
            object = y.g((y)object2);
            ((b0)object).q(list2);
        }
        int n8 = y.j(this.d);
        object2 = this.d;
        y.m((y)object2, ++n8);
        object = y.c(this.d);
        if (object != null && (n8 = (int)(object.isDisposed() ? 1 : 0)) == 0 && (object = y.c(this.d)) != null) {
            object.dispose();
        }
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        y.k(this.d, c9);
    }
}

