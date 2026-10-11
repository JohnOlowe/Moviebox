/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

public final class p4
implements Function1 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ List b;
    public final /* synthetic */ PostSubjectBean c;
    public final /* synthetic */ RoomPostExploreFragment d;
    public final /* synthetic */ long e;
    public final /* synthetic */ String f;

    public /* synthetic */ p4(Ref$IntRef ref$IntRef, List list2, PostSubjectBean postSubjectBean, RoomPostExploreFragment roomPostExploreFragment, long l8, String string2) {
        this.a = ref$IntRef;
        this.b = list2;
        this.c = postSubjectBean;
        this.d = roomPostExploreFragment;
        this.e = l8;
        this.f = string2;
    }

    public final Object invoke(Object object) {
        Ref$IntRef ref$IntRef = this.a;
        List list2 = this.b;
        PostSubjectBean postSubjectBean = this.c;
        RoomPostExploreFragment roomPostExploreFragment = this.d;
        long l8 = this.e;
        String string2 = this.f;
        boolean bl = (Boolean)object;
        return RoomPostExploreFragment.E0(ref$IntRef, list2, postSubjectBean, roomPostExploreFragment, l8, string2, bl);
    }
}

