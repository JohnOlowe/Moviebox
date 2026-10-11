/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getStaggeredPostPageList$1$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getStaggeredPostPageList$1$2;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getStaggeredPostPageList$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class RoomPostViewModel$getStaggeredPostPageList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $entryPostId;
    final /* synthetic */ boolean $isFirstLoad;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $tabId;
    int label;
    final /* synthetic */ RoomPostViewModel this$0;

    RoomPostViewModel$getStaggeredPostPageList$1(boolean bl, String string2, boolean bl2, RoomPostViewModel roomPostViewModel, String string3, int n8, String string4, Continuation continuation) {
        this.$isFirstLoad = bl;
        this.$tabId = string2;
        this.$isRefresh = bl2;
        this.this$0 = roomPostViewModel;
        this.$page = string3;
        this.$perPage = n8;
        this.$entryPostId = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isFirstLoad;
        String string2 = this.$tabId;
        boolean bl2 = this.$isRefresh;
        RoomPostViewModel roomPostViewModel = this.this$0;
        String string3 = this.$page;
        int n8 = this.$perPage;
        String string4 = this.$entryPostId;
        object = new RoomPostViewModel$getStaggeredPostPageList$1(bl, string2, bl2, roomPostViewModel, string3, n8, string4, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomPostViewModel$getStaggeredPostPageList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomPostViewModel$getStaggeredPostPageList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        RoomPostViewModel$getStaggeredPostPageList$1$1 roomPostViewModel$getStaggeredPostPageList$1$1;
        String string2;
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        boolean bl = this.$isFirstLoad;
        n8 = 0;
        kotlinx.coroutines.flow.b b9 = null;
        if (bl) {
            object = b.a.b();
            object3 = this.$tabId;
            object2 = new StringBuilder();
            string2 = "post_staggered_page_cache_";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object3);
            object3 = ((StringBuilder)object2).toString();
            object = ((MMKV)object).getString((String)object3, null);
            if (object != null && (bl = object.length())) {
                bl = false;
                object = null;
            } else {
                bl = this.$isRefresh;
            }
        } else {
            bl = this.$isRefresh;
        }
        object2 = this.this$0;
        string2 = this.$tabId;
        String string3 = this.$page;
        int n10 = this.$perPage;
        String string4 = this.$entryPostId;
        object3 = roomPostViewModel$getStaggeredPostPageList$1$1;
        roomPostViewModel$getStaggeredPostPageList$1$1 = new RoomPostViewModel$getStaggeredPostPageList$1$1((RoomPostViewModel)object2, string2, string3, n10, string4, null);
        object3 = d.s(roomPostViewModel$getStaggeredPostPageList$1$1);
        object2 = y0.b();
        object3 = d.u((kotlinx.coroutines.flow.b)object3, (CoroutineContext)object2);
        object2 = new RoomPostViewModel$getStaggeredPostPageList$1$2(null);
        b9 = d.f((kotlinx.coroutines.flow.b)object3, (Function3)object2);
        object2 = this.this$0;
        object3 = new RoomPostViewModel$getStaggeredPostPageList$1$a(bl, (RoomPostViewModel)object2);
        this.label = n9;
        object = b9.a((c)object3, this);
        if (object != object4) return Unit.a;
        return object4;
    }
}

