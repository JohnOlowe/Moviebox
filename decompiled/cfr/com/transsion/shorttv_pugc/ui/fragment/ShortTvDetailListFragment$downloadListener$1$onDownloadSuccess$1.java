/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import ao.e;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $ugcVideoId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1(ShortTvDetailListFragment shortTvDetailListFragment, String string2, Continuation continuation) {
        this.this$0 = shortTvDetailListFragment;
        this.$ugcVideoId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.this$0;
        String string2 = this.$ugcVideoId;
        object = new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1(shortTvDetailListFragment, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block11: {
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            block10: {
                int n8;
                block7: {
                    boolean bl;
                    block8: {
                        block9: {
                            object6 = IntrinsicsKt.f();
                            int bl2 = this.label;
                            n8 = 1;
                            if (bl2 == 0) break block8;
                            if (bl2 != n8) break block9;
                            object6 = (ShorttvModel$UGCVideo)this.L$1;
                            object5 = (ShortTvDetailListFragment)this.L$0;
                            ResultKt.b(object);
                            break block10;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    object = ShortTvDetailListFragment.t0(this.this$0).z();
                    object5 = this.$ugcVideoId;
                    object = object.iterator();
                    while (bl = object.hasNext()) {
                        object4 = object.next();
                        object3 = object4;
                        object3 = ((ShorttvModel$UGCVideo)object4).getUgcVideoId();
                        boolean bl3 = Intrinsics.c(object3, object5);
                        if (!bl3) continue;
                        break block7;
                    }
                    bl = false;
                    object4 = null;
                }
                object = object4;
                object = (ShorttvModel$UGCVideo)object4;
                if (object == null) break block11;
                object5 = this.this$0;
                object4 = this.$ugcVideoId;
                object3 = ShortTvDetailListFragment.t0((ShortTvDetailListFragment)object5);
                this.L$0 = object5;
                this.L$1 = object;
                this.label = n8;
                object2 = ((ShortTvViewModel)object3).w((String)object4, this);
                if (object2 == object6) {
                    return object6;
                }
                object6 = object;
                object = object2;
            }
            object = (ShorttvModel$UGCVideo)object;
            if (object != null && (object = ((ShorttvModel$UGCVideo)object).getPlayUrl()) != null) {
                if ((object5 = ShortTvDetailListFragment.q0((ShortTvDetailListFragment)object5)) != null) {
                    e e9;
                    int n9 = ((ShorttvModel$UGCVideo)object6).getEp();
                    int n10 = 24;
                    object2 = e9;
                    object4 = object;
                    object3 = object;
                    e9 = new e((String)object, (String)object, n9, null, null, n10, null);
                    e9.t((String)object);
                    boolean bl = object5.b(e9);
                    Boxing.a(bl);
                }
                ((ShorttvModel$UGCVideo)object6).setPlayUrl((String)object);
            }
        }
        return Unit.a;
    }
}

