package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class p4 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f58666a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f58667b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PostSubjectBean f58668c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ RoomPostExploreFragment f58669d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f58670e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f58671f;

    public /* synthetic */ p4(Ref.IntRef intRef, List list, PostSubjectBean postSubjectBean, RoomPostExploreFragment roomPostExploreFragment, long j11, String str) {
        this.f58666a = intRef;
        this.f58667b = list;
        this.f58668c = postSubjectBean;
        this.f58669d = roomPostExploreFragment;
        this.f58670e = j11;
        this.f58671f = str;
    }

    public final Object invoke(Object obj) {
        return RoomPostExploreFragment.preloadImage$lambda$10$lambda$9$lambda$8(this.f58666a, this.f58667b, this.f58668c, this.f58669d, this.f58670e, this.f58671f, ((Boolean) obj).booleanValue());
    }
}
