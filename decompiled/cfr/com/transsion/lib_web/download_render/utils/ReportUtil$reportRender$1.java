/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import android.os.BaseBundle;
import android.os.Bundle;
import com.blankj.utilcode.util.o;
import com.transsion.lib_web.download_render.utils.RenderStage;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ReportUtil$reportRender$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RenderStage $renderStage;
    int label;

    ReportUtil$reportRender$1(RenderStage renderStage, Continuation continuation) {
        this.$renderStage = renderStage;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RenderStage renderStage = this.$renderStage;
        object = new ReportUtil$reportRender$1(renderStage, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ReportUtil$reportRender$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ReportUtil$reportRender$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            boolean bl2;
            boolean bl3;
            ResultKt.b(object);
            object = this.$renderStage;
            if (object != null && (bl3 = ((RenderStage)object).getNeedReport()) && !(bl2 = ((RenderStage)object).getReported())) {
                boolean bl4 = true;
                ((RenderStage)object).setReported(bl4);
                Object object2 = new LinkedHashMap();
                Object object3 = ((RenderStage)object).getUrl();
                object2.put("url", object3);
                String string2 = ((RenderStage)object).getSource();
                object2.put("source", string2);
                string2 = ((RenderStage)object).getType();
                object2.put("type", string2);
                object3 = Boxing.a(((RenderStage)object).getRenderWithDownload());
                object2.put("rwd", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getScore());
                object2.put("s1_score", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getFileDataNull());
                object2.put("s1_fdn", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getFileOperateStatusAbort());
                object2.put("s1_fosa", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getFileUnExist());
                object2.put("s1_fue", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getException());
                object2.put("s1_exp", object3);
                object3 = Boxing.e(((RenderStage)object).getStage1().getRenderTime());
                object2.put("s1_rt", object3);
                object3 = Boxing.d(((RenderStage)object).getStage1().getHtmlFromRemote());
                object2.put("s1_hfr", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getScore());
                object2.put("s2_score", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getFileDataNull());
                object2.put("s2_fdn", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getFileOperateStatusAbort());
                object2.put("s2_fosa", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getFileUnExist());
                object2.put("s2_fue", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getException());
                object2.put("s2_exp", object3);
                object3 = Boxing.e(((RenderStage)object).getStage2().getRenderTime());
                object2.put("s2_rt", object3);
                object3 = Boxing.d(((RenderStage)object).getStage2().getHtmlFromRemote());
                object2.put("s2_hfr", object3);
                object3 = Boxing.d(((RenderStage)object).getStage3().getScore());
                object2.put("s3_score", object3);
                object3 = Boxing.d(((RenderStage)object).getStage3().getFileDataNull());
                object2.put("s3_fdn", object3);
                object3 = Boxing.d(((RenderStage)object).getStage3().getFileOperateStatusAbort());
                object2.put("s3_fosa", object3);
                object3 = Boxing.d(((RenderStage)object).getStage3().getFileUnExist());
                object2.put("s3_fue", object3);
                int n8 = ((RenderStage)object).getStage3().getException();
                object3 = Boxing.d(n8);
                object2.put("s3_exp", object3);
                long l8 = ((RenderStage)object).getStage3().getRenderTime();
                object3 = Boxing.e(l8);
                string2 = "s3_rt";
                object2.put(string2, object3);
                int n9 = ((RenderStage)object).getStage3().getHtmlFromRemote();
                object = Boxing.d(n9);
                object2.put("s3_hfr", object);
                object = new Bundle();
                object2 = o.j(object2);
                ((BaseBundle)object).putString("ext", (String)object2);
                object2 = i.a;
                object3 = "render";
                int n10 = 2337;
                ((i)object2).h((String)object3, (Bundle)object, n10);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

