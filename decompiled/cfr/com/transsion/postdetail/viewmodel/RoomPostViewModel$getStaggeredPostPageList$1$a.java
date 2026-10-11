/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.util.g;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$getStaggeredPostPageList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ RoomPostViewModel b;

    RoomPostViewModel$getStaggeredPostPageList$1$a(boolean bl, RoomPostViewModel roomPostViewModel) {
        this.a = bl;
        this.b = roomPostViewModel;
    }

    public final Object a(PostSubjectBean object, Continuation object2) {
        boolean bl;
        if (object != null) {
            bl = this.a;
            ((PostSubjectBean)object).setRefresh(bl);
        }
        a$a a$a = lg.a.a;
        if (object != null) {
            bl = ((PostSubjectBean)object).isRefresh();
            object2 = Boxing.a(bl);
        } else {
            bl = false;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getPostSubPageList net,isRefresh:");
        charSequence.append(object2);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "RoomPostVM";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        object2 = RoomPostViewModel.q(this.b);
        ((b0)object2).n(object);
        if (object != null && (object = ((PostSubjectBean)object).getItems()) != null) {
            object2 = g.a;
            ((g)object2).b((List)object);
        }
        return Unit.a;
    }
}

