/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ts.b;

final class ShortTVSubtitleControlImp$selectSubtitle$6
extends SuspendLambda
implements Function2 {
    final /* synthetic */ b $bean;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    ShortTVSubtitleControlImp$selectSubtitle$6(b b9, ShortTVSubtitleControlImp shortTVSubtitleControlImp, Continuation continuation) {
        this.$bean = b9;
        this.this$0 = shortTVSubtitleControlImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        b b9 = this.$bean;
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
        object = new ShortTVSubtitleControlImp$selectSubtitle$6(b9, shortTVSubtitleControlImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVSubtitleControlImp$selectSubtitle$6)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVSubtitleControlImp$selectSubtitle$6)object).invokeSuspend(object2);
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
            object = this.$bean;
            if (object == null) return Unit.a;
            if ((object = ((b)object).a()) == null) return Unit.a;
            if ((object = ((SubtitleDownloadTable)object).getId()) == null) return Unit.a;
            Object object3 = this.this$0;
            Object object4 = ShortTVSubtitleControlImp.t((ShortTVSubtitleControlImp)object3);
            if (object4 == null) return Unit.a;
            if ((object4 = ((ShortTvViewModel)object4).A0()) == null) return Unit.a;
            object3 = ShortTVSubtitleControlImp.q((ShortTVSubtitleControlImp)object3).e();
            this.label = n9;
            if ((object = object4.b((String)object3, (String)object, this)) != object2) return Unit.a;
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

