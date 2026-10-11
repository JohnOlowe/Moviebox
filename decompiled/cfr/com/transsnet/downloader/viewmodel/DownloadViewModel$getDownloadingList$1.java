/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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
import lg.a;
import lg.a$a;

final class DownloadViewModel$getDownloadingList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    DownloadViewModel$getDownloadingList$1(DownloadViewModel downloadViewModel, Continuation continuation) {
        this.this$0 = downloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadViewModel downloadViewModel = this.this$0;
        object = new DownloadViewModel$getDownloadingList$1(downloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadViewModel$getDownloadingList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadViewModel$getDownloadingList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        ArrayList arrayList = IntrinsicsKt.f();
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
            object = DownloadEsHelper.m.a();
            this.label = n9;
            object = ((DownloadEsHelper)object).C(this);
            if (object == arrayList) {
                return arrayList;
            }
        }
        object = (List)object;
        arrayList = new ArrayList();
        Iterator iterator = object;
        iterator = (Collection)object;
        if (iterator != null && (n8 = (int)(iterator.isEmpty() ? 1 : 0)) == 0) {
            int n10;
            block8: {
                boolean bl;
                iterator = object.iterator();
                n9 = 0;
                string2 = null;
                n10 = 0;
                Object var8_8 = null;
                while (bl = iterator.hasNext()) {
                    DownloadBean downloadBean = (DownloadBean)iterator.next();
                    boolean bl2 = downloadBean.isDownloading();
                    if (!bl2 || (bl = downloadBean.isPreDownload())) {
                        ++n10;
                        continue;
                    }
                    break block8;
                }
                n10 = -1;
            }
            if (n10 > 0) {
                Collections.swap(object, n10, 0);
            }
            object = (Collection)object;
            arrayList.addAll(object);
        }
        iterator = a.a;
        string2 = DownloadViewModel.y(this.this$0);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        int n11 = arrayList.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getDownloadingList, size = ");
        stringBuilder.append(n11);
        String string3 = stringBuilder.toString();
        a$a.f(iterator, string2, string3, false, 4, null);
        DownloadViewModel.v(this.this$0).n(arrayList);
        return Unit.a;
    }
}

