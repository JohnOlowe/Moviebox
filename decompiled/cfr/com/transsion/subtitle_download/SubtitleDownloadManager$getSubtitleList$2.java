/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase$d;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.e;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class SubtitleDownloadManager$getSubtitleList$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    int label;

    SubtitleDownloadManager$getSubtitleList$2(String string2, Continuation continuation) {
        this.$resourceId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        object = new SubtitleDownloadManager$getSubtitleList$2(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleDownloadManager$getSubtitleList$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleDownloadManager$getSubtitleList$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        Object object2;
        Iterator iterator = IntrinsicsKt.f();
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
            string2 = "getApp(...)";
            Intrinsics.g(object2, string2);
            object = ((SubtitleDownloadDatabase$d)object).b((Context)object2).l0();
            object2 = this.$resourceId;
            this.label = n9;
            object = object.a((String)object2, this);
            if (object == iterator) {
                return iterator;
            }
        }
        object = (List)object;
        if (object != null) {
            iterator = object;
            iterator = ((Iterable)object).iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                e e9 = e.a;
                object2 = (SubtitleDownloadTable)iterator.next();
                string2 = ((SubtitleDownloadTable)object2).getPath();
                n9 = e9.i(string2) ? 1 : 0;
                if (n9 != 0) continue;
                n9 = 0;
                e9 = null;
                ((SubtitleDownloadTable)object2).setStatus(0);
            }
        }
        return object;
    }
}

