/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import android.content.Context;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ms.d;

final class ShortTVDownloadReFragment$initHistory$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTvInnerPlayBean $history;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$initHistory$1$1$1(ShortTVDownloadReFragment shortTVDownloadReFragment, ShortTvInnerPlayBean shortTvInnerPlayBean, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        this.$history = shortTvInnerPlayBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        ShortTvInnerPlayBean shortTvInnerPlayBean = this.$history;
        object = new ShortTVDownloadReFragment$initHistory$1$1$1(shortTVDownloadReFragment, shortTvInnerPlayBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$initHistory$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$initHistory$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (d)this.this$0.getMViewBinding();
            if (object != null && (object = ((d)object).z) != null) {
                Object object2 = this.$history;
                if (object2 != null) {
                    object2 = Utils.a();
                    int n9 = R$string.short_tv_continue_watch;
                    object2 = ((Context)object2).getString(n9);
                } else {
                    object2 = Utils.a();
                    int n10 = R$string.short_tv_play;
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

