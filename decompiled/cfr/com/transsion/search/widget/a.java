/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.bean.SearchSubject;
import com.transsion.search.widget.AccurateSubjectView;
import p6.d;

public final class a
implements d {
    public final /* synthetic */ AccurateSubjectView a;
    public final /* synthetic */ SearchSubject b;

    public /* synthetic */ a(AccurateSubjectView accurateSubjectView, SearchSubject searchSubject) {
        this.a = accurateSubjectView;
        this.b = searchSubject;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AccurateSubjectView accurateSubjectView = this.a;
        SearchSubject searchSubject = this.b;
        AccurateSubjectView.h(accurateSubjectView, searchSubject, baseQuickAdapter, view, n8);
    }
}

