/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle.manager;

import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp;
import com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$resDownloadListener$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import ts.a;

final class ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    final /* synthetic */ boolean $isSuccess;
    int label;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp this$0;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp$resDownloadListener$1 this$1;

    ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, a a9, boolean bl, ShortTvVideoSubtitleManagerImp$resDownloadListener$1 var4_4, Continuation continuation) {
        this.this$0 = shortTvVideoSubtitleManagerImp;
        this.$bean = a9;
        this.$isSuccess = bl;
        this.this$1 = var4_4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this.this$0;
        a a9 = this.$bean;
        boolean bl = this.$isSuccess;
        ShortTvVideoSubtitleManagerImp$resDownloadListener$1 var6_6 = this.this$1;
        object = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(shortTvVideoSubtitleManagerImp, a9, bl, var6_6, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1)object).invokeSuspend(object2);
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
            object2 = this.$bean.g();
            this.label = bl2;
            object = ((ShortTvVideoSubtitleManagerImp)object).a((String)object2, this);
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
        String string5 = "short_tv_subtitle";
        int n9 = 0;
        a a9 = null;
        if (bl4) {
            object = lg.a.a;
            object2 = ShortTvVideoSubtitleManagerImp.k(this.this$0);
            String string6 = this.$bean.h();
            a a10 = this.$bean;
            int n10 = a10.a();
            a a11 = this.$bean;
            int n11 = a11.c();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(string4);
            stringBuilder.append((String)object3);
            stringBuilder.append("\uff0c\u6570\u636e\u5e93\u4e3a\u7a7a\uff0c\u6267\u884c\u68c0\u6d4b titleName:");
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(n10);
            stringBuilder.append(string2);
            stringBuilder.append(n11);
            object3 = stringBuilder.toString();
            ((a$a)object).u(string5, (String)object3, bl2);
            object = this.this$0;
            object3 = this.$bean;
            ShortTvVideoSubtitleManagerImp.n((ShortTvVideoSubtitleManagerImp)object, (a)object3, null, n8, null);
            return Unit.a;
        }
        object2 = this.this$1;
        boolean bl5 = ShortTvVideoSubtitleManagerImp$resDownloadListener$1.d((ShortTvVideoSubtitleManagerImp$resDownloadListener$1)object2, (List)object);
        if (bl5) {
            object = lg.a.a;
            object2 = ShortTvVideoSubtitleManagerImp.k(this.this$0);
            String string7 = this.$bean.h();
            a a12 = this.$bean;
            int n12 = a12.a();
            a a13 = this.$bean;
            int n13 = a13.c();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(string4);
            stringBuilder.append((String)object3);
            stringBuilder.append("\uff0c\u6709\u5931\u8d25\uff0c\u6267\u884c\u68c0\u6d4b titleName:");
            stringBuilder.append(string7);
            stringBuilder.append(string3);
            stringBuilder.append(n12);
            stringBuilder.append(string2);
            stringBuilder.append(n13);
            object3 = stringBuilder.toString();
            ((a$a)object).u(string5, (String)object3, bl2);
            object = this.this$0;
            object3 = this.$bean;
            ShortTvVideoSubtitleManagerImp.n((ShortTvVideoSubtitleManagerImp)object, (a)object3, null, n8, null);
            return Unit.a;
        }
        object = lg.a.a;
        object2 = ShortTvVideoSubtitleManagerImp.k(this.this$0);
        String string8 = this.$bean.h();
        a9 = this.$bean;
        n9 = a9.a();
        a a14 = this.$bean;
        int n14 = a14.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(string4);
        stringBuilder.append((String)object3);
        stringBuilder.append("\uff0c\u6709\u5b57\u5e55\u65e0\u9700\u68c0\u6d4b titleName:");
        stringBuilder.append(string8);
        stringBuilder.append(string3);
        stringBuilder.append(n9);
        stringBuilder.append(string2);
        stringBuilder.append(n14);
        object3 = stringBuilder.toString();
        ((a$a)object).u(string5, (String)object3, bl2);
        return Unit.a;
    }
}

