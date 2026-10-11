package com.transsion.search.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.bean.SearchSubject;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class a implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccurateSubjectView f61070a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchSubject f61071b;

    public /* synthetic */ a(AccurateSubjectView accurateSubjectView, SearchSubject searchSubject) {
        this.f61070a = accurateSubjectView;
        this.f61071b = searchSubject;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        AccurateSubjectView.m(this.f61070a, this.f61071b, baseQuickAdapter, view, i11);
    }
}
