/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$playerListener$1$onPrepare$1$1;
import com.transsnet.downloader.manager.DownloadEsHelper;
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

final class LocalVideoDetailFragment$playerListener$1$onPrepare$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$playerListener$1$onPrepare$1(LocalVideoDetailFragment localVideoDetailFragment, Continuation continuation) {
        this.this$0 = localVideoDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        object = new LocalVideoDetailFragment$playerListener$1$onPrepare$1(localVideoDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$playerListener$1$onPrepare$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$playerListener$1$onPrepare$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            String string2;
            Object object2;
            int n8;
            Object object3;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (LocalVideoDetailFragment)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = this.this$0;
                object = DownloadEsHelper.m.a();
                string2 = LocalVideoDetailFragment.b1(this.this$0);
                this.L$0 = object2;
                this.label = n9;
                object = ((DownloadEsHelper)object).p(string2, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (DownloadBean)object;
            LocalVideoDetailFragment.x1((LocalVideoDetailFragment)object2, (DownloadBean)object);
            object = y0.c();
            LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
            string2 = null;
            object2 = new LocalVideoDetailFragment$playerListener$1$onPrepare$1$1(localVideoDetailFragment, null);
            this.L$0 = null;
            this.label = n8;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

