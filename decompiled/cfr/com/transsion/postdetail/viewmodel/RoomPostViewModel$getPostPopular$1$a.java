/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomPostViewModel$getPostPopular$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ RoomPostViewModel b;

    RoomPostViewModel$getPostPopular$1$a(boolean bl, RoomPostViewModel roomPostViewModel) {
        this.a = bl;
        this.b = roomPostViewModel;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation continuation) {
        if (postSubjectBean != null) {
            boolean bl = this.a;
            postSubjectBean.setRefresh(bl);
        }
        RoomPostViewModel.n(this.b).n(postSubjectBean);
        return Unit.a;
    }
}

