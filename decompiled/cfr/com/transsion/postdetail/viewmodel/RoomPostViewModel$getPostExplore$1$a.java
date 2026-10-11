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
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$getPostExplore$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ Ref$BooleanRef b;
    final /* synthetic */ RoomPostViewModel c;

    RoomPostViewModel$getPostExplore$1$a(boolean bl, Ref$BooleanRef ref$BooleanRef, RoomPostViewModel roomPostViewModel) {
        this.a = bl;
        this.b = ref$BooleanRef;
        this.c = roomPostViewModel;
    }

    public final Object a(PostSubjectBean object, Continuation object2) {
        String string2;
        Object object3;
        Object object4;
        a$a a$a;
        int n8 = this.a;
        if (n8) {
            long l8;
            long l9;
            long l10;
            object2 = this.b;
            n8 = ((Ref$BooleanRef)object2).element;
            if (n8 && (n8 = (l10 = (l9 = RoomPostViewModel.g((RoomPostViewModel)(object2 = this.c))) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                l9 = System.currentTimeMillis();
                object2 = this.c;
                long l11 = RoomPostViewModel.g((RoomPostViewModel)object2);
                long l12 = (l9 -= l11) - (l11 = 2000L);
                n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (n8 <= 0) {
                    n8 = 1;
                } else {
                    n8 = 0;
                    object2 = null;
                }
                RoomPostViewModel.w(this.c, l8);
                a$a = lg.a.a;
                object4 = new StringBuilder();
                object3 = "getPostExplore success--needRefreshBuiltIn:";
                ((StringBuilder)object4).append((String)object3);
                ((StringBuilder)object4).append(n8 != 0);
                string2 = ((StringBuilder)object4).toString();
                int n9 = 4;
                String string3 = "RoomPostVM";
                a$a.f(a$a, string3, string2, false, n9, null);
                object4 = this.b;
                ((Ref$BooleanRef)object4).element = n8;
            }
        }
        object3 = lg.a.a;
        object2 = this.b;
        n8 = ((Ref$BooleanRef)object2).element;
        if (object != null && (object4 = ((PostSubjectBean)object).getItems()) != null) {
            int n10 = object4.size();
            object4 = Boxing.d(n10);
        } else {
            boolean bl = false;
            object4 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("getPostExplore success--isRefreshNew:");
        charSequence.append(n8 != 0);
        object2 = ", size\uff1a";
        charSequence.append((String)object2);
        charSequence.append(object4);
        String string4 = charSequence.toString();
        int n11 = 4;
        string2 = null;
        charSequence = "RoomPostVM";
        a$a = null;
        a$a.f((a$a)object3, (String)charSequence, string4, false, n11, null);
        if (object != null) {
            object2 = this.b;
            n8 = ((Ref$BooleanRef)object2).element ? 1 : 0;
            ((PostSubjectBean)object).setRefresh(n8 != 0);
        }
        object2 = RoomPostViewModel.j(this.c);
        ((b0)object2).n(object);
        if (object != null && (object = ((PostSubjectBean)object).getItems()) != null) {
            object2 = g.a;
            ((g)object2).b((List)object);
        }
        return Unit.a;
    }
}

