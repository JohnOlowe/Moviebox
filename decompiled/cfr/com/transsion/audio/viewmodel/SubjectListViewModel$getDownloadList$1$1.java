/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import qy.a;
import qy.a$a;

final class SubjectListViewModel$getDownloadList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ boolean $loadMore;
    final /* synthetic */ String $nextPage;
    final /* synthetic */ int $pagerMode;
    final /* synthetic */ int $perPage;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubjectListViewModel this$0;

    SubjectListViewModel$getDownloadList$1$1(SubjectListViewModel subjectListViewModel, String string2, String string3, int n8, int n9, int n10, int n11, boolean bl, Continuation continuation) {
        this.this$0 = subjectListViewModel;
        this.$subjectId = string2;
        this.$nextPage = string3;
        this.$perPage = n8;
        this.$startPosition = n9;
        this.$endPosition = n10;
        this.$pagerMode = n11;
        this.$loadMore = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubjectListViewModel subjectListViewModel = this.this$0;
        String string2 = this.$subjectId;
        String string3 = this.$nextPage;
        int n8 = this.$perPage;
        int n9 = this.$startPosition;
        int n10 = this.$endPosition;
        int n11 = this.$pagerMode;
        boolean bl = this.$loadMore;
        SubjectListViewModel$getDownloadList$1$1 subjectListViewModel$getDownloadList$1$1 = new SubjectListViewModel$getDownloadList$1$1(subjectListViewModel, string2, string3, n8, n9, n10, n11, bl, continuation);
        subjectListViewModel$getDownloadList$1$1.L$0 = object;
        return subjectListViewModel$getDownloadList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (SubjectListViewModel$getDownloadList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListViewModel$getDownloadList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block9: {
            DownloadListBean downloadListBean;
            int n8;
            int n9;
            String string2;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            int n10;
            block10: {
                int n11;
                int n12;
                Object object6;
                SubjectListViewModel$getDownloadList$1$1 subjectListViewModel$getDownloadList$1$1;
                block7: {
                    block8: {
                        subjectListViewModel$getDownloadList$1$1 = this;
                        object6 = IntrinsicsKt.f();
                        n10 = this.label;
                        int n13 = 3;
                        n12 = 2;
                        n11 = 1;
                        if (n10 == 0) break block7;
                        if (n10 == n11) break block8;
                        if (n10 != n12 && n10 != n13) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        SubjectListViewModel$getDownloadList$1$1 subjectListViewModel$getDownloadList$1$12 = subjectListViewModel$getDownloadList$1$1;
                        break block9;
                    }
                    object5 = (c)this.L$0;
                    ResultKt.b(object);
                    object4 = object5;
                    object3 = object6;
                    object5 = object;
                    break block10;
                }
                ResultKt.b(object);
                Object object7 = object5 = this.L$0;
                object7 = (c)object5;
                object5 = SubjectListViewModel.d(this.this$0);
                object4 = vg.a.a.a();
                object2 = this.$subjectId;
                string2 = this.$nextPage;
                int n14 = this.$perPage;
                n9 = this.$startPosition;
                int n15 = this.$endPosition;
                int n16 = this.$pagerMode;
                this.L$0 = object7;
                this.label = n11;
                int n17 = 3856;
                object3 = object4;
                object4 = object2;
                object2 = string2;
                n8 = n14;
                n14 = 0;
                downloadListBean = null;
                Object object8 = object7;
                object7 = null;
                n12 = 0;
                subjectListViewModel$getDownloadList$1$1 = null;
                object5 = a$a.c((a)object5, (String)object3, (String)object4, string2, n8, 0, n9, n15, n16, null, 0, 0, 0, this, n17, null);
                object3 = object6;
                if (object5 == object6) {
                    return object6;
                }
                object4 = object8;
            }
            object5 = (BaseDto)object5;
            object2 = ((BaseDto)object5).getCode();
            boolean bl = Intrinsics.c(object2, "0");
            n8 = 0;
            string2 = null;
            if (!bl) {
                object2 = this;
                this.L$0 = null;
                this.label = n10 = 2;
                object5 = object4.emit(null, this);
                if (object5 == object3) {
                    return object3;
                }
            } else {
                object2 = this;
                downloadListBean = (DownloadListBean)((BaseDto)object5).getData();
                if (downloadListBean != null) {
                    n9 = this.$loadMore ? 1 : 0;
                    downloadListBean.setLoadMore(n9 != 0);
                }
                object5 = ((BaseDto)object5).getData();
                ((SubjectListViewModel$getDownloadList$1$1)object2).L$0 = null;
                ((SubjectListViewModel$getDownloadList$1$1)object2).label = n8 = 3;
                if ((object5 = object4.emit(object5, (Continuation)object2)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

