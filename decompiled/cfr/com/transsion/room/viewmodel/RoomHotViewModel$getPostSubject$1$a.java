/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.room.viewmodel.RoomHotViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class RoomHotViewModel$getPostSubject$1$a
implements c {
    final /* synthetic */ RoomHotViewModel a;

    RoomHotViewModel$getPostSubject$1$a(RoomHotViewModel roomHotViewModel) {
        this.a = roomHotViewModel;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation object) {
        if (postSubjectBean != null) {
            object = this.a;
            Object object2 = postSubjectBean.getPager();
            int n8 = object2 != null && (object2 = ((Pager)object2).getPerPage()) != null ? (Integer)object2 : 10;
            ((RoomHotViewModel)object).e0(n8);
            object2 = postSubjectBean.getPager();
            if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
                object2 = "0";
            }
            RoomHotViewModel.V((RoomHotViewModel)object, (String)object2);
        }
        RoomHotViewModel.T(this.a).q(postSubjectBean);
        return Unit.a;
    }
}

