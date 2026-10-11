/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import ak.s;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;

final class RoomPostViewModel$getPostNearby$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ RoomPostViewModel b;
    final /* synthetic */ double c;
    final /* synthetic */ double d;

    RoomPostViewModel$getPostNearby$1$a(boolean bl, RoomPostViewModel roomPostViewModel, double d9, double d10) {
        this.a = bl;
        this.b = roomPostViewModel;
        this.c = d9;
        this.d = d10;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation object) {
        Object object2;
        RoomPostViewModel$getPostNearby$1$a roomPostViewModel$getPostNearby$1$a = this;
        PostSubjectBean postSubjectBean2 = postSubjectBean;
        if (postSubjectBean != null) {
            boolean bl = this.a;
            postSubjectBean.setRefresh(bl);
        }
        if (postSubjectBean2 != null && (object2 = postSubjectBean.getItems()) != null) {
            boolean bl;
            object2 = (Iterable)object2;
            double d9 = roomPostViewModel$getPostNearby$1$a.c;
            double d10 = roomPostViewModel$getPostNearby$1$a.d;
            object2 = object2.iterator();
            while (bl = object2.hasNext()) {
                Object object3;
                Object object4 = object3 = object2.next();
                object4 = (PostSubjectItem)object3;
                if ((object3 = ((PostSubjectItem)object4).getLat()) != null && (object3 = ((PostSubjectItem)object4).getLon()) != null) {
                    object3 = s.a;
                    Float f9 = ((PostSubjectItem)object4).getLat();
                    Intrinsics.e(f9);
                    double d11 = f9.floatValue();
                    f9 = ((PostSubjectItem)object4).getLon();
                    Intrinsics.e(f9);
                    float f10 = f9.floatValue();
                    double d12 = f10;
                    object = object2;
                    object2 = object4;
                    object3 = ((s)object3).a(d9, d10, d11, d12);
                    ((PostSubjectItem)object4).setDistanceStr((String)object3);
                } else {
                    object = object2;
                }
                object2 = object;
            }
        }
        RoomPostViewModel.l(roomPostViewModel$getPostNearby$1$a.b).n(postSubjectBean2);
        return Unit.a;
    }
}

