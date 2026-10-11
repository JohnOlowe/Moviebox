/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.utils.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class SubtitleDownloadManager$deleteSubtitle$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    int label;

    SubtitleDownloadManager$deleteSubtitle$2(String string2, Continuation continuation) {
        this.$resourceId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        object = new SubtitleDownloadManager$deleteSubtitle$2(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadManager$deleteSubtitle$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadManager$deleteSubtitle$2)object).invokeSuspend(object2);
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
            object = b.a;
            Object object3 = SubtitleDownloadManager.a(SubtitleDownloadManager.a);
            String string2 = this.$resourceId;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> deleteSubtitle() --> deleteByResourceId(resourceId) --> resourceId = ");
            stringBuilder.append(string2);
            object3 = stringBuilder.toString();
            ((b)object).b((String)object3);
            object = SubtitleDownloadDatabase.p;
            object3 = Utils.a();
            string2 = "getApp(...)";
            Intrinsics.g(object3, string2);
            object = ((SubtitleDownloadDatabase$d)object).b((Context)object3).l0();
            object3 = this.$resourceId;
            this.label = n9;
            object = object.b((String)object3, this);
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

