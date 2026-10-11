/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class HotViewModel$getPostSubject$1$a
implements c {
    final /* synthetic */ HotViewModel a;

    HotViewModel$getPostSubject$1$a(HotViewModel hotViewModel) {
        this.a = hotViewModel;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation object) {
        if (postSubjectBean != null) {
            object = this.a;
            Object object2 = postSubjectBean.getPager();
            int n8 = object2 != null && (object2 = ((Pager)object2).getPerPage()) != null ? (Integer)object2 : 10;
            ((HotViewModel)object).k0(n8);
            object2 = postSubjectBean.getPager();
            if (object2 == null || (object2 = ((Pager)object2).getNextPage()) == null) {
                object2 = "0";
            }
            HotViewModel.W((HotViewModel)object, (String)object2);
        }
        HotViewModel.T(this.a).q(postSubjectBean);
        return Unit.a;
    }
}

