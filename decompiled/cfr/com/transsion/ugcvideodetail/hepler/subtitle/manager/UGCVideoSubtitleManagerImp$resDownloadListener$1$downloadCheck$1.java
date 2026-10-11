/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.a;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$resDownloadListener$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;

final class UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ boolean $isSuccess;
    int label;
    final /* synthetic */ UGCVideoSubtitleManagerImp this$0;
    final /* synthetic */ UGCVideoSubtitleManagerImp$resDownloadListener$1 this$1;

    UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, DownloadBean downloadBean, boolean bl, UGCVideoSubtitleManagerImp$resDownloadListener$1 var4_4, Continuation continuation) {
        this.this$0 = uGCVideoSubtitleManagerImp;
        this.$bean = downloadBean;
        this.$isSuccess = bl;
        this.this$1 = var4_4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = this.this$0;
        DownloadBean downloadBean = this.$bean;
        boolean bl = this.$isSuccess;
        UGCVideoSubtitleManagerImp$resDownloadListener$1 var6_6 = this.this$1;
        object = new UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(uGCVideoSubtitleManagerImp, downloadBean, bl, var6_6, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            object2 = this.$bean.getSubtitleResId();
            this.label = bl2;
            object = ((UGCVideoSubtitleManagerImp)object).a((String)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (List)object;
        boolean bl3 = this.$isSuccess;
        object3 = bl3 ? "\u4e0b\u8f7d\u5b8c\u6210" : "\u8d44\u6e90\u7ee7\u7eed\u4e0b\u8f7d";
        boolean bl4 = object.isEmpty();
        int n8 = 2;
        String string2 = " se:";
        String string3 = ", ep:";
        String string4 = " ";
        String string5 = null;
        if (bl4) {
            object = lg.a.a;
            object2 = a.a.a();
            String string6 = UGCVideoSubtitleManagerImp.i(this.this$0);
            String string7 = this.$bean.getTitleName();
            DownloadBean downloadBean = this.$bean;
            int n9 = downloadBean.getEp();
            DownloadBean downloadBean2 = this.$bean;
            int n10 = downloadBean2.getSe();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(string4);
            stringBuilder.append((String)object3);
            stringBuilder.append("\uff0c\u6570\u636e\u5e93\u4e3a\u7a7a\uff0c\u6267\u884c\u68c0\u6d4b titleName:");
            stringBuilder.append(string7);
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            stringBuilder.append(string2);
            stringBuilder.append(n10);
            object3 = stringBuilder.toString();
            ((a$a)object).u((String)object2, (String)object3, bl2);
            object = this.this$0;
            object3 = this.$bean;
            UGCVideoSubtitleManagerImp.l((UGCVideoSubtitleManagerImp)object, (DownloadBean)object3, null, n8, null);
            return Unit.a;
        }
        object2 = this.this$1;
        boolean bl5 = UGCVideoSubtitleManagerImp$resDownloadListener$1.d((UGCVideoSubtitleManagerImp$resDownloadListener$1)object2, (List)object);
        if (bl5) {
            object = lg.a.a;
            object2 = a.a.a();
            String string8 = UGCVideoSubtitleManagerImp.i(this.this$0);
            String string9 = this.$bean.getTitleName();
            DownloadBean downloadBean = this.$bean;
            int n11 = downloadBean.getEp();
            DownloadBean downloadBean3 = this.$bean;
            int n12 = downloadBean3.getSe();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string8);
            stringBuilder.append(string4);
            stringBuilder.append((String)object3);
            stringBuilder.append("\uff0c\u6709\u5931\u8d25\uff0c\u6267\u884c\u68c0\u6d4b titleName:");
            stringBuilder.append(string9);
            stringBuilder.append(string3);
            stringBuilder.append(n11);
            stringBuilder.append(string2);
            stringBuilder.append(n12);
            object3 = stringBuilder.toString();
            ((a$a)object).u((String)object2, (String)object3, bl2);
            object = this.this$0;
            object3 = this.$bean;
            UGCVideoSubtitleManagerImp.l((UGCVideoSubtitleManagerImp)object, (DownloadBean)object3, null, n8, null);
            return Unit.a;
        }
        object = lg.a.a;
        object2 = a.a.a();
        String string10 = UGCVideoSubtitleManagerImp.i(this.this$0);
        string5 = this.$bean.getTitleName();
        DownloadBean downloadBean = this.$bean;
        int n13 = downloadBean.getEp();
        DownloadBean downloadBean4 = this.$bean;
        int n14 = downloadBean4.getSe();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string10);
        stringBuilder.append(string4);
        stringBuilder.append((String)object3);
        stringBuilder.append("\uff0c\u6709\u5b57\u5e55\u65e0\u9700\u68c0\u6d4b titleName:");
        stringBuilder.append(string5);
        stringBuilder.append(string3);
        stringBuilder.append(n13);
        stringBuilder.append(string2);
        stringBuilder.append(n14);
        object3 = stringBuilder.toString();
        ((a$a)object).u((String)object2, (String)object3, bl2);
        return Unit.a;
    }
}

