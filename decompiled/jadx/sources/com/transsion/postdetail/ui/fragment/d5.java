package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d5 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomPostStaggeredFragment f58561a;

    public /* synthetic */ d5(RoomPostStaggeredFragment roomPostStaggeredFragment) {
        this.f58561a = roomPostStaggeredFragment;
    }

    public final Object invoke(Object obj) {
        return RoomPostStaggeredFragment.initViewModel$lambda$1(this.f58561a, (PostSubjectBean) obj);
    }
}
