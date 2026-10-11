/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment$initViewModel$2$4$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class RoomPostExploreFragment$initViewModel$2$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PostSubjectBean $data;
    final /* synthetic */ Lifecycle $lifecycle;
    int label;

    RoomPostExploreFragment$initViewModel$2$4(PostSubjectBean postSubjectBean, Lifecycle lifecycle, Continuation continuation) {
        this.$data = postSubjectBean;
        this.$lifecycle = lifecycle;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostSubjectBean postSubjectBean = this.$data;
        Lifecycle lifecycle = this.$lifecycle;
        object = new RoomPostExploreFragment$initViewModel$2$4(postSubjectBean, lifecycle, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostExploreFragment$initViewModel$2$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostExploreFragment$initViewModel$2$4)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = b.a.b();
            Object object3 = o.j(this.$data);
            ((MMKV)object).putString("room_cache_data", (String)object3);
            object = y0.c();
            Lifecycle lifecycle = this.$lifecycle;
            object3 = new RoomPostExploreFragment$initViewModel$2$4$1(lifecycle, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, (Function2)object3, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

