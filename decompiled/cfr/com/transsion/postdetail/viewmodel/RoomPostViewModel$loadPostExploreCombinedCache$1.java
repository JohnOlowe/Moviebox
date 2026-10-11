/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class RoomPostViewModel$loadPostExploreCombinedCache$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$loadPostExploreCombinedCache$1(RoomPostViewModel roomPostViewModel, Continuation continuation) {
        this.this$0 = roomPostViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomPostViewModel roomPostViewModel = this.this$0;
        object = new RoomPostViewModel$loadPostExploreCombinedCache$1(roomPostViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$loadPostExploreCombinedCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$loadPostExploreCombinedCache$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = RoomPostViewModel.s(this.this$0);
            List list2 = RoomPostViewModel.u(this.this$0, "post_explore_net_cache_exp", "loadExpNetCacheItems");
            List list3 = RoomPostViewModel.t(this.this$0);
            PostSubjectBean postSubjectBean = RoomPostViewModel.v(this.this$0, (List)object, list2, list3);
            if (postSubjectBean != null) {
                a$a a$a = a.a;
                int n9 = object.size();
                n8 = list2.size();
                int n10 = list3.size();
                Object object2 = postSubjectBean.getItems();
                if (object2 != null) {
                    int n11 = object2.size();
                    object2 = Boxing.d(n11);
                } else {
                    boolean bl = false;
                    object2 = null;
                }
                CharSequence charSequence = new StringBuilder();
                charSequence.append("loadPostExploreCombinedCache [\u5b9e\u9a8c\u7ec4], \u5df2\u66dd\u5149:");
                charSequence.append(n9);
                charSequence.append(", \u7f51\u7edc:");
                charSequence.append(n8);
                charSequence.append(", \u624b\u52a8:");
                charSequence.append(n10);
                charSequence.append(", \u5408\u5e76:");
                charSequence.append(object2);
                charSequence = charSequence.toString();
                int n12 = 4;
                object2 = "RoomPostVM";
                a$a.f(a$a, (String)object2, (String)charSequence, false, n12, null);
                object = RoomPostViewModel.j(this.this$0);
                ((b0)object).n(postSubjectBean);
            } else {
                a$a a$a = a.a;
                int n13 = 4;
                String string2 = "RoomPostVM";
                String string3 = "loadPostExploreCombinedCache [\u5b9e\u9a8c\u7ec4], \u65e0\u7f13\u5b58\u6570\u636e";
                a$a.f(a$a, string2, string3, false, n13, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

