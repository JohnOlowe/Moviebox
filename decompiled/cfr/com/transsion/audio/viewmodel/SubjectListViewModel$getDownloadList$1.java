/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.SubjectListViewModel;
import com.transsion.audio.viewmodel.SubjectListViewModel$getDownloadList$1$1;
import com.transsion.audio.viewmodel.SubjectListViewModel$getDownloadList$1$2;
import com.transsion.audio.viewmodel.SubjectListViewModel$getDownloadList$1$a;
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

final class SubjectListViewModel$getDownloadList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ boolean $loadMore;
    final /* synthetic */ String $nextPage;
    final /* synthetic */ int $pagerMode;
    final /* synthetic */ int $perPage;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ SubjectListViewModel this$0;

    SubjectListViewModel$getDownloadList$1(SubjectListViewModel subjectListViewModel, String string2, String string3, int n8, int n9, int n10, int n11, boolean bl, Continuation continuation) {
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
        object = new SubjectListViewModel$getDownloadList$1(subjectListViewModel, string2, string3, n8, n9, n10, n11, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListViewModel$getDownloadList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListViewModel$getDownloadList$1)object).invokeSuspend(object2);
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
            SubjectListViewModel subjectListViewModel = this.this$0;
            String string2 = this.$subjectId;
            String string3 = this.$nextPage;
            int n10 = this.$perPage;
            int n11 = this.$startPosition;
            int n12 = this.$endPosition;
            int n13 = this.$pagerMode;
            boolean bl = this.$loadMore;
            Object object3 = object;
            object = new SubjectListViewModel$getDownloadList$1$1(subjectListViewModel, string2, string3, n10, n11, n12, n13, bl, null);
            object = d.s((Function2)object);
            Object object4 = new SubjectListViewModel$getDownloadList$1$2(null);
            object = d.f((b)object, (Function3)object4);
            object3 = this.this$0;
            object4 = new SubjectListViewModel$getDownloadList$1$a((SubjectListViewModel)object3);
            this.label = n9;
            object = object.a((c)object4, this);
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

