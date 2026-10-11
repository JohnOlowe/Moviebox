/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadViewModel$getUGCCollectionList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    DownloadViewModel$getUGCCollectionList$1(String string2, DownloadViewModel downloadViewModel, Continuation continuation) {
        this.$collectionId = string2;
        this.this$0 = downloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$collectionId;
        DownloadViewModel downloadViewModel = this.this$0;
        object = new DownloadViewModel$getUGCCollectionList$1(string2, downloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadViewModel$getUGCCollectionList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadViewModel$getUGCCollectionList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object list2) {
        Object object;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                list2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw list2;
            }
            ResultKt.b(list2);
        } else {
            ResultKt.b(list2);
            list2 = DownloadEsHelper.m.a();
            object = this.$collectionId;
            if (object == null) {
                object = "";
            }
            this.label = n9;
            if ((list2 = ((DownloadEsHelper)((Object)list2)).P((String)object, this)) == object2) {
                return object2;
            }
        }
        list2 = list2;
        int n10 = 0;
        object2 = null;
        list2 = list2 != null ? CollectionsKt.U0(list2) : null;
        object = a.a;
        String string2 = DownloadViewModel.y(this.this$0);
        CharSequence charSequence = "access$getTAG$p(...)";
        Intrinsics.g(string2, (String)charSequence);
        if (list2 != null) {
            n10 = list2.size();
            object2 = Boxing.d(n10);
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("getUGCCollectionList, size = ");
        ((StringBuilder)charSequence).append(object2);
        charSequence = ((StringBuilder)charSequence).toString();
        a$a.v((a$a)object, string2, (String)charSequence, false, 4, null);
        DownloadViewModel.B(this.this$0, list2);
        DownloadViewModel.s(this.this$0).n(list2);
        return Unit.a;
    }
}

