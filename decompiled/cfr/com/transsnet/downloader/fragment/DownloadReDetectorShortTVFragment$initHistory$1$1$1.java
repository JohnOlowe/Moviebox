/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.content.Context;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import py.f0;

final class DownloadReDetectorShortTVFragment$initHistory$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTVPlayBean $history;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$initHistory$1$1$1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        this.$history = shortTVPlayBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        ShortTVPlayBean shortTVPlayBean = this.$history;
        object = new DownloadReDetectorShortTVFragment$initHistory$1$1$1(downloadReDetectorShortTVFragment, shortTVPlayBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$initHistory$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$initHistory$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (f0)this.this$0.getMViewBinding();
            if (object != null && (object = ((f0)object).z) != null) {
                Object object2 = this.$history;
                if (object2 != null) {
                    object2 = Utils.a();
                    int n9 = R$string.continue_watch;
                    object2 = ((Context)object2).getString(n9);
                } else {
                    object2 = Utils.a();
                    int n10 = com.transsion.baseui.R$string.play;
                    object2 = ((Context)object2).getString(n10);
                }
                ((TextView)object).setText((CharSequence)object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

