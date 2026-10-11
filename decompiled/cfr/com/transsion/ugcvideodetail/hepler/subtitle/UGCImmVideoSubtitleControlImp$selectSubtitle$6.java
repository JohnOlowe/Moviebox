/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import eu.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class UGCImmVideoSubtitleControlImp$selectSubtitle$6
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    UGCImmVideoSubtitleControlImp$selectSubtitle$6(a a9, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, Continuation continuation) {
        this.$bean = a9;
        this.this$0 = uGCImmVideoSubtitleControlImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$bean;
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
        object = new UGCImmVideoSubtitleControlImp$selectSubtitle$6(a9, uGCImmVideoSubtitleControlImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoSubtitleControlImp$selectSubtitle$6)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoSubtitleControlImp$selectSubtitle$6)object).invokeSuspend(object2);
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
            if ((object = ((a)object).b()) == null) return Unit.a;
            if ((object = ((SubtitleDownloadTable)object).getId()) == null) return Unit.a;
            Object object3 = UGCImmVideoSubtitleControlImp.r(this.this$0);
            if (object3 == null) return Unit.a;
            if ((object3 = ((UGCImmVideo)object3).getUgcVideo()) == null) return Unit.a;
            if ((object3 = ((UGCVideo)object3).getUgcVideoId()) == null) return Unit.a;
            Object object4 = AppDatabase.p;
            Application application = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(application, string2);
            object4 = ((AppDatabase$g1)object4).b(application).C1();
            this.label = n9;
            object = object4.b((String)object3, (String)object, this);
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

