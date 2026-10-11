/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.list;

import android.view.View;
import com.transsion.edcation.bean.CourseBean;
import com.transsion.edcation.list.CourseListAdapter;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ CourseListAdapter a;
    public final /* synthetic */ CourseBean b;

    public /* synthetic */ b(CourseListAdapter courseListAdapter, CourseBean courseBean) {
        this.a = courseListAdapter;
        this.b = courseBean;
    }

    public final void onClick(View view) {
        CourseListAdapter courseListAdapter = this.a;
        CourseBean courseBean = this.b;
        CourseListAdapter.B1(courseListAdapter, courseBean, view);
    }
}

