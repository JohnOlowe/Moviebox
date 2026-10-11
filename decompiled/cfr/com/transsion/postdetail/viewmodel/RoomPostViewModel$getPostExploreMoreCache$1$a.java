/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$getPostExploreMoreCache$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ RoomPostViewModel b;

    RoomPostViewModel$getPostExploreMoreCache$1$a(boolean bl, RoomPostViewModel roomPostViewModel) {
        this.a = bl;
        this.b = roomPostViewModel;
    }

    public final Object a(PostSubjectBean postSubjectBean, Continuation object) {
        a$a a$a = lg.a.a;
        if (postSubjectBean != null && (object = postSubjectBean.getItems()) != null) {
            int bl = object.size();
            object = Boxing.d(bl);
        } else {
            boolean bl = false;
            object = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getPostExploreMoreCache success, size:");
        charSequence.append(object);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "RoomPostVM";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        if (postSubjectBean != null) {
            boolean bl = this.a;
            postSubjectBean.setRefresh(bl);
        }
        RoomPostViewModel.k(this.b).n(postSubjectBean);
        return Unit.a;
    }
}

