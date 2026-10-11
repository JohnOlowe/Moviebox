/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import my.e;

final class HistoryListManager$insert$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AudioBean $audioBean;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$insert$1(AudioBean audioBean, HistoryListManager historyListManager, Continuation continuation) {
        this.$audioBean = audioBean;
        this.this$0 = historyListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AudioBean audioBean = this.$audioBean;
        HistoryListManager historyListManager = this.this$0;
        object = new HistoryListManager$insert$1(audioBean, historyListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$insert$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$insert$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        int n8;
        int n9;
        long l8;
        Object object3;
        block7: {
            Long l9;
            long l10;
            block8: {
                block4: {
                    block5: {
                        block6: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            l8 = 0L;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block4;
                            if (n10 == n8) break block5;
                            if (n10 != n9) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object = this.$audioBean;
                l10 = System.currentTimeMillis();
                object2 = Boxing.e(l10);
                ((AudioBean)object).setUpdateTimeStamp((Long)object2);
                object = HistoryListManager.f(this.this$0);
                if (object != null) {
                    object2 = this.$audioBean;
                    this.label = n8;
                    if ((object = object.h((AudioBean)object2, this)) == object3) {
                        return object3;
                    }
                }
            }
            object = DownloadEsHelper.m.a();
            object2 = this.$audioBean.getResourceId();
            if (object2 == null) {
                object2 = this.$audioBean.getAudioUrl();
            }
            l10 = (l9 = this.$audioBean.getReadProcess()) != null ? l9 : l8;
            this.label = n9;
            if ((object = ((DownloadEsHelper)object).e0((String)object2, l10, this)) == object3) {
                return object3;
            }
        }
        a$a.g(a.a, "audio insert ok", false, n9, null);
        object = new e(n8 != 0, false);
        object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = e.class.getName();
        Intrinsics.g(object2, "getName(...)");
        ((FlowEventBus)object3).postEvent((String)object2, object, l8);
        return Unit.a;
    }
}

