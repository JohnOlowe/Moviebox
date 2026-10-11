/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import qy.a;
import qy.a$a;

final class DownloadResourcesDetectorViewModel$getDownloadList$1$1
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
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DownloadResourcesDetectorViewModel this$0;

    DownloadResourcesDetectorViewModel$getDownloadList$1$1(DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel, String string2, String string3, int n8, int n9, int n10, int n11, int n12, int n13, int n14, int n15, Continuation continuation) {
        this.this$0 = downloadResourcesDetectorViewModel;
        this.$subjectId = string2;
        this.$nextPage = string3;
        this.$perPage = n8;
        this.$startPosition = n9;
        this.$endPosition = n10;
        this.$pagerMode = n11;
        this.$resolution = n12;
        this.$se = n13;
        this.$epFrom = n14;
        this.$epTo = n15;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel = this.this$0;
        String string2 = this.$subjectId;
        String string3 = this.$nextPage;
        int n8 = this.$perPage;
        int n9 = this.$startPosition;
        int n10 = this.$endPosition;
        int n11 = this.$pagerMode;
        int n12 = this.$resolution;
        int n13 = this.$se;
        int n14 = this.$epFrom;
        int n15 = this.$epTo;
        DownloadResourcesDetectorViewModel$getDownloadList$1$1 downloadResourcesDetectorViewModel$getDownloadList$1$1 = new DownloadResourcesDetectorViewModel$getDownloadList$1$1(downloadResourcesDetectorViewModel, string2, string3, n8, n9, n10, n11, n12, n13, n14, n15, continuation);
        downloadResourcesDetectorViewModel$getDownloadList$1$1.L$0 = object;
        return downloadResourcesDetectorViewModel$getDownloadList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (DownloadResourcesDetectorViewModel$getDownloadList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResourcesDetectorViewModel$getDownloadList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            String string2;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n9;
            block9: {
                int n10;
                int n11;
                int n12;
                Object object6;
                DownloadResourcesDetectorViewModel$getDownloadList$1$1 downloadResourcesDetectorViewModel$getDownloadList$1$1;
                block6: {
                    block7: {
                        downloadResourcesDetectorViewModel$getDownloadList$1$1 = this;
                        object6 = IntrinsicsKt.f();
                        n9 = this.label;
                        n12 = 3;
                        n11 = 2;
                        n10 = 1;
                        if (n9 == 0) break block6;
                        if (n9 == n10) break block7;
                        if (n9 != n11 && n9 != n12) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        DownloadResourcesDetectorViewModel$getDownloadList$1$1 downloadResourcesDetectorViewModel$getDownloadList$1$12 = downloadResourcesDetectorViewModel$getDownloadList$1$1;
                        break block8;
                    }
                    object5 = (c)this.L$0;
                    ResultKt.b(object);
                    object4 = object5;
                    object3 = object6;
                    object5 = object;
                    break block9;
                }
                ResultKt.b(object);
                Object object7 = object5 = this.L$0;
                object7 = (c)object5;
                object5 = DownloadResourcesDetectorViewModel.e(this.this$0);
                object4 = vg.a.a.a();
                object2 = this.$subjectId;
                string2 = this.$nextPage;
                int n13 = this.$perPage;
                int n14 = this.$startPosition;
                int n15 = this.$endPosition;
                int n16 = this.$pagerMode;
                int n17 = this.$resolution;
                Integer n18 = Boxing.d(n17);
                int n19 = this.$se;
                n11 = this.$epFrom;
                n12 = this.$epTo;
                this.L$0 = object7;
                this.label = n10;
                int n20 = 16;
                object3 = object4;
                object4 = object2;
                object2 = string2;
                n8 = n13;
                n13 = 0;
                int n21 = n11;
                n11 = n12;
                downloadResourcesDetectorViewModel$getDownloadList$1$1 = null;
                object5 = a$a.c((a)object5, (String)object3, (String)object4, string2, n8, 0, n14, n15, n16, n18, n19, n21, n12, this, n20, null);
                object3 = object6;
                if (object5 == object6) {
                    return object6;
                }
                object4 = object7;
            }
            object5 = (BaseDto)object5;
            object2 = ((BaseDto)object5).getCode();
            boolean bl = Intrinsics.c(object2, "0");
            n8 = 0;
            string2 = null;
            if (!bl) {
                object2 = this;
                this.L$0 = null;
                this.label = n9 = 2;
                object5 = object4.emit(null, this);
                if (object5 == object3) {
                    return object3;
                }
            } else {
                object2 = this;
                object5 = ((BaseDto)object5).getData();
                this.L$0 = null;
                this.label = n8 = 3;
                if ((object5 = object4.emit(object5, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

