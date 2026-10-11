/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import my.e;

final class MusicDetailFragment$saveDownloadHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $progress;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MusicDetailFragment this$0;

    MusicDetailFragment$saveDownloadHistory$1(MusicDetailFragment musicDetailFragment, long l8, Continuation continuation) {
        this.this$0 = musicDetailFragment;
        this.$progress = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicDetailFragment musicDetailFragment = this.this$0;
        long l8 = this.$progress;
        object = new MusicDetailFragment$saveDownloadHistory$1(musicDetailFragment, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicDetailFragment$saveDownloadHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicDetailFragment$saveDownloadHistory$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            boolean bl;
            Object object2;
            String string2;
            long l8;
            Object object3;
            Object object4;
            boolean bl2;
            Object object5;
            block7: {
                block5: {
                    block6: {
                        object5 = IntrinsicsKt.f();
                        boolean bl3 = this.label;
                        bl2 = true;
                        if (!bl3) break block5;
                        if (bl3 != bl2) break block6;
                        long l9 = this.J$0;
                        object4 = (String)this.L$1;
                        object3 = (MusicDetailFragment)this.L$0;
                        ResultKt.b(object);
                        l8 = l9;
                        string2 = object4;
                        break block7;
                    }
                    object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object5;
                }
                ResultKt.b(object);
                object2 = MusicDetailFragment.P0(this.this$0);
                if (object2 == null || (object4 = ((DownloadBean)object2).getResourceId()) == null) break block8;
                long l10 = this.$progress;
                object2 = this.this$0;
                Object object6 = DownloadEsHelper.m.a();
                this.L$0 = object2;
                this.L$1 = object4;
                this.J$0 = l10;
                this.label = bl2;
                if ((object6 = ((DownloadEsHelper)object6).e0((String)object4, l10, this)) == object5) {
                    return object5;
                }
                string2 = object4;
                l8 = l10;
                object3 = object2;
            }
            object2 = MusicDetailFragment.P0((MusicDetailFragment)object3);
            long l11 = 0L;
            long l12 = object2 != null && (object2 = ((DownloadBean)object2).getDuration()) != null ? (Long)object2 : l11;
            int n8 = 16;
            Object object7 = object5;
            object5 = new LocalVideoEvent(string2, l8, l12, false, false, n8, null);
            object2 = AppScopeVMlProvider.INSTANCE;
            object4 = FlowEventBus.class;
            object7 = (FlowEventBus)((AppScopeVMlProvider)object2).getApplicationScopeViewModel((Class)object4);
            string2 = LocalVideoEvent.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            ((FlowEventBus)object7).postEvent(string2, object5, l11);
            object3 = MusicDetailFragment.P0((MusicDetailFragment)object3);
            boolean bl4 = false;
            object7 = null;
            if (object3 != null && (bl = ((DownloadBean)object3).isOutside()) == bl2) {
                bl4 = bl2;
            }
            object5 = new e(bl2, bl4);
            object2 = (FlowEventBus)((AppScopeVMlProvider)object2).getApplicationScopeViewModel((Class)object4);
            String string4 = e.class.getName();
            Intrinsics.g(string4, string3);
            ((FlowEventBus)object2).postEvent(string4, object5, l11);
        }
        return Unit.a;
    }
}

