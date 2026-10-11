/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getDownloadList$1$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getDownloadList$1$2;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel$getDownloadList$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadResourcesDetectorViewModel$getDownloadList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $epFrom;
    final /* synthetic */ int $epTo;
    final /* synthetic */ String $nextPage;
    final /* synthetic */ int $pagerMode;
    final /* synthetic */ int $perPage;
    final /* synthetic */ int $resolution;
    final /* synthetic */ int $se;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $subjectTitle;
    int label;
    final /* synthetic */ DownloadResourcesDetectorViewModel this$0;

    DownloadResourcesDetectorViewModel$getDownloadList$1(int n8, String string2, int n9, int n10, int n11, DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, String string3, int n12, int n13, int n14, int n15, String string4, Continuation continuation) {
        this.$resolution = n8;
        this.$subjectId = string2;
        this.$startPosition = n9;
        this.$endPosition = n10;
        this.$pagerMode = n11;
        this.this$0 = downloadResourcesDetectorViewModel;
        this.$nextPage = string3;
        this.$perPage = n12;
        this.$se = n13;
        this.$epFrom = n14;
        this.$epTo = n15;
        this.$subjectTitle = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$resolution;
        String string2 = this.$subjectId;
        int n9 = this.$startPosition;
        int n10 = this.$endPosition;
        int n11 = this.$pagerMode;
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.this$0;
        String string3 = this.$nextPage;
        int n12 = this.$perPage;
        int n13 = this.$se;
        int n14 = this.$epFrom;
        int n15 = this.$epTo;
        String string4 = this.$subjectTitle;
        DownloadResourcesDetectorViewModel$getDownloadList$1 downloadResourcesDetectorViewModel$getDownloadList$1 = new DownloadResourcesDetectorViewModel$getDownloadList$1(n8, string2, n9, n10, n11, downloadResourcesDetectorViewModel, string3, n12, n13, n14, n15, string4, continuation);
        return downloadResourcesDetectorViewModel$getDownloadList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadResourcesDetectorViewModel$getDownloadList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResourcesDetectorViewModel$getDownloadList$1)object).invokeSuspend(object2);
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
            n8 = this.$resolution;
            String string2 = this.$subjectId;
            int n10 = this.$startPosition;
            int n11 = this.$endPosition;
            int n12 = this.$pagerMode;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getBottomList, resolution\uff1a");
            stringBuilder.append(n8);
            stringBuilder.append(",subjectId:");
            stringBuilder.append(string2);
            stringBuilder.append(", start:");
            stringBuilder.append(n10);
            stringBuilder.append(", end:");
            stringBuilder.append(n11);
            stringBuilder.append(", pagerMode:");
            stringBuilder.append(n12);
            stringBuilder.append(" ");
            Object object4 = stringBuilder.toString();
            stringBuilder = null;
            a$a.v((a$a)object3, "DownloadReDetector", (String)object4, false, 4, null);
            DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.this$0;
            String string3 = this.$subjectId;
            String string4 = this.$nextPage;
            int n13 = this.$perPage;
            int n14 = this.$startPosition;
            int n15 = this.$endPosition;
            int n16 = this.$pagerMode;
            n10 = this.$resolution;
            n11 = this.$se;
            n12 = this.$epFrom;
            int n17 = this.$epTo;
            Object object5 = new DownloadResourcesDetectorViewModel$getDownloadList$1$1(downloadResourcesDetectorViewModel, string3, string4, n13, n14, n15, n16, n10, n11, n12, n17, null);
            object5 = d.s((Function2)object5);
            n16 = 0;
            object3 = new DownloadResourcesDetectorViewModel$getDownloadList$1$2(null);
            object5 = d.f((b)object5, (Function3)object3);
            string2 = this.$subjectTitle;
            object4 = this.this$0;
            object3 = new DownloadResourcesDetectorViewModel$getDownloadList$1$a(string2, (DownloadResourcesDetectorViewModel)object4);
            this.label = n9;
            object5 = object5.a((c)object3, this);
            if (object5 != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object2;
    }
}

