/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import android.os.BaseBundle;
import android.os.Bundle;
import com.blankj.utilcode.util.o;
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

final class ReportUtil$reportPageDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $copyFiles;
    final /* synthetic */ long $costTime;
    final /* synthetic */ int $deleteFiles;
    final /* synthetic */ long $downloadFileSize;
    final /* synthetic */ int $downloadFiles;
    final /* synthetic */ int $downloadedFiles;
    final /* synthetic */ boolean $isInterceptor;
    final /* synthetic */ long $totalFileSize;
    final /* synthetic */ int $totalFiles;
    final /* synthetic */ String $url;
    final /* synthetic */ String $versionCode;
    int label;

    ReportUtil$reportPageDownload$1(String string2, String string3, int n8, int n9, int n10, int n11, long l8, boolean bl, int n12, long l9, long l10, Continuation continuation) {
        this.$url = string2;
        this.$versionCode = string3;
        this.$deleteFiles = n8;
        this.$copyFiles = n9;
        this.$downloadFiles = n10;
        this.$totalFiles = n11;
        this.$costTime = l8;
        this.$isInterceptor = bl;
        this.$downloadedFiles = n12;
        this.$totalFileSize = l9;
        this.$downloadFileSize = l10;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$url;
        String string3 = this.$versionCode;
        int n8 = this.$deleteFiles;
        int n9 = this.$copyFiles;
        int n10 = this.$downloadFiles;
        int n11 = this.$totalFiles;
        long l8 = this.$costTime;
        boolean bl = this.$isInterceptor;
        int n12 = this.$downloadedFiles;
        long l9 = this.$totalFileSize;
        long l10 = this.$downloadFileSize;
        ReportUtil$reportPageDownload$1 reportUtil$reportPageDownload$1 = new ReportUtil$reportPageDownload$1(string2, string3, n8, n9, n10, n11, l8, bl, n12, l9, l10, continuation);
        return reportUtil$reportPageDownload$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ReportUtil$reportPageDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ReportUtil$reportPageDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2 = this;
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object3 = new LinkedHashMap();
            Object object4 = this.$url;
            String string2 = this.$versionCode;
            int n9 = this.$deleteFiles;
            int n10 = this.$copyFiles;
            int n11 = this.$downloadFiles;
            int n12 = this.$totalFiles;
            long l8 = this.$costTime;
            boolean bl = this.$isInterceptor;
            int n13 = this.$downloadedFiles;
            long l9 = this.$totalFileSize;
            long l10 = this.$downloadFileSize;
            object3.put("url", object4);
            object3.put("version", string2);
            object4 = Boxing.d(n9);
            object3.put("rfs", object4);
            object4 = Boxing.d(n10);
            object3.put("cfs", object4);
            object4 = Boxing.d(n11);
            object3.put("dfs", object4);
            object4 = Boxing.d(n12);
            object3.put("tfs", object4);
            object4 = Boxing.e(l8);
            object3.put("ct", object4);
            object2 = Boxing.a(bl);
            object3.put("intercept", object2);
            object4 = Boxing.d(n13);
            object3.put("dedfs", object4);
            object4 = Boxing.e(l9);
            object3.put("tfsize", object4);
            object4 = Boxing.e(l10);
            object3.put("dedfsize", object4);
            object2 = new Bundle();
            object3 = o.j(object3);
            ((BaseBundle)object2).putString("ext", (String)object3);
            i.a.h("files_download", (Bundle)object2, 2337);
            return Unit.a;
        }
        object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object2;
    }
}

