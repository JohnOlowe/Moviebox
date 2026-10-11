package com.transsion.edcation.list;

import android.view.View;
import com.transsion.edcation.bean.CourseBean;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CourseListAdapter f53282a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CourseBean f53283b;

    public /* synthetic */ b(CourseListAdapter courseListAdapter, CourseBean courseBean) {
        this.f53282a = courseListAdapter;
        this.f53283b = courseBean;
    }

    public final void onClick(View view) {
        CourseListAdapter.F1(this.f53282a, this.f53283b, view);
    }
}
