/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$getShortTVList$1$1;
import com.transsnet.downloader.viewmodel.DownloadListManager$getShortTVList$1$2;
import com.transsnet.downloader.viewmodel.DownloadListManager$getShortTVList$1$a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadListManager$getShortTVList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $resolution;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $subjectTitle;
    int label;
    final /* synthetic */ DownloadListManager this$0;

    DownloadListManager$getShortTVList$1(int n8, DownloadListManager downloadListManager, String string2, int n9, int n10, String string3, Continuation continuation) {
        this.$resolution = n8;
        this.this$0 = downloadListManager;
        this.$subjectId = string2;
        this.$startPosition = n9;
        this.$endPosition = n10;
        this.$subjectTitle = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$resolution;
        DownloadListManager downloadListManager = this.this$0;
        String string2 = this.$subjectId;
        int n9 = this.$startPosition;
        int n10 = this.$endPosition;
        String string3 = this.$subjectTitle;
        object = new DownloadListManager$getShortTVList$1(n8, downloadListManager, string2, n9, n10, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadListManager$getShortTVList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadListManager$getShortTVList$1)object).invokeSuspend(object2);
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
            Object object3 = a.a;
            int n10 = this.$resolution;
            Object object4 = new StringBuilder();
            ((StringBuilder)object4).append("getBottomList,  resolution = ");
            ((StringBuilder)object4).append(n10);
            String string2 = ((StringBuilder)object4).toString();
            a$a.f((a$a)object3, "DownloadReDetector", string2, false, 4, null);
            object = this.this$0;
            n8 = this.$resolution;
            ((DownloadListManager)object).r(n8);
            object = this.this$0.A();
            n8 = this.$resolution;
            object4 = Boxing.d(n8);
            object = (b0)((ConcurrentHashMap)object).get(object4);
            Object object5 = this.this$0;
            string2 = this.$subjectId;
            int n11 = this.$startPosition;
            int n12 = this.$endPosition;
            int n13 = this.$resolution;
            object3 = object4;
            object4 = new DownloadListManager$getShortTVList$1$1((DownloadListManager)object5, string2, n11, n12, n13, null);
            object4 = d.s((Function2)object4);
            object3 = new DownloadListManager$getShortTVList$1$2(null);
            object4 = d.f((b)object4, (Function3)object3);
            object5 = this.$subjectTitle;
            int n14 = this.$endPosition;
            n11 = this.$startPosition;
            object3 = new DownloadListManager$getShortTVList$1$a((String)object5, n14, n11, (b0)object);
            this.label = n9;
            object = object4.a((c)object3, this);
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

