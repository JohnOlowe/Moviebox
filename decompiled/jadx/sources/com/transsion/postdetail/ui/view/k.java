package com.transsion.postdetail.ui.view;

import android.view.View;
import com.tn.lib.view.expand.ExpandView;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class k implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExpandView f58969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f58970b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f58971c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f58972d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58973e;

    public /* synthetic */ k(ExpandView expandView, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, PostSubjectItem postSubjectItem, ImmVideoItemView immVideoItemView) {
        this.f58969a = expandView;
        this.f58970b = booleanRef;
        this.f58971c = objectRef;
        this.f58972d = postSubjectItem;
        this.f58973e = immVideoItemView;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ImmVideoItemView.q0(this.f58969a, this.f58970b, this.f58971c, this.f58972d, this.f58973e, (View) obj, (String) obj2);
    }
}
