/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class SubtitleDownloadManager$migration$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $dbBean;
    int label;

    SubtitleDownloadManager$migration$2(SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.$dbBean = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleDownloadTable subtitleDownloadTable = this.$dbBean;
        object = new SubtitleDownloadManager$migration$2(subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadManager$migration$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadManager$migration$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = SubtitleDownloadDatabase.p;
            object2 = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(object2, string2);
            object2 = ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0();
            String string3 = this.$dbBean.getId();
            SubtitleDownloadTable subtitleDownloadTable = this.$dbBean;
            int n10 = subtitleDownloadTable.getResourceStreamType();
            object2 = object2.c(string3, n10);
            if (object2 != null) {
                object = b.a;
                object3 = SubtitleDownloadManager.a(SubtitleDownloadManager.a);
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(" --> migration() --> \u5b57\u5e55\u8fc1\u79fb --> \u5df2\u7ecf\u5b58\u5728 --> \u4e0d\u9700\u8981\u63d2\u5165\u6570\u636e\u5e93");
                object3 = ((StringBuilder)object2).toString();
                ((b)object).a((String)object3);
                return Unit.a;
            }
            object2 = Utils.a();
            Intrinsics.g(object2, string2);
            object = ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0();
            object2 = this.$dbBean;
            this.label = n9;
            object = object.e((SubtitleDownloadTable)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = b.a;
        object3 = SubtitleDownloadManager.a(SubtitleDownloadManager.a);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(" --> migration() --> \u5b57\u5e55\u8fc1\u79fb --> \u63d2\u5165\u6570\u636e\u5e93 -- success");
        object3 = ((StringBuilder)object2).toString();
        ((b)object).a((String)object3);
        return Unit.a;
    }
}

