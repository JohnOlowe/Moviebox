/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocalVideoDetailViewModel$getSeriesFromLocal$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $curBean;
    int label;
    final /* synthetic */ LocalVideoDetailViewModel this$0;

    LocalVideoDetailViewModel$getSeriesFromLocal$1(DownloadBean downloadBean, LocalVideoDetailViewModel localVideoDetailViewModel, Continuation continuation) {
        this.$curBean = downloadBean;
        this.this$0 = localVideoDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$curBean;
        LocalVideoDetailViewModel localVideoDetailViewModel = this.this$0;
        object = new LocalVideoDetailViewModel$getSeriesFromLocal$1(downloadBean, localVideoDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailViewModel$getSeriesFromLocal$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailViewModel$getSeriesFromLocal$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object iterator) {
        Object object;
        ArrayList<Object> arrayList = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
                throw iterator;
            }
            ResultKt.b(iterator);
        } else {
            ResultKt.b(iterator);
            iterator = DownloadEsHelper.m.a();
            object = this.$curBean;
            if (object == null || (object = ((DownloadBean)object).getSubjectId()) == null) {
                object = "";
            }
            this.label = n9;
            if ((iterator = ((DownloadEsHelper)((Object)iterator)).H((String)object, this)) == arrayList) {
                return arrayList;
            }
        }
        iterator = (List)((Object)iterator);
        arrayList = new ArrayList<Object>();
        if (iterator != null) {
            boolean bl;
            iterator = (Iterable)((Object)iterator);
            object = this.this$0;
            DownloadBean downloadBean = this.$curBean;
            iterator = iterator.iterator();
            int n10 = 0;
            String string2 = null;
            while (bl = iterator.hasNext()) {
                Object object2 = iterator.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                object2 = (DownloadBean)object2;
                Object object3 = a.a;
                String string3 = LocalVideoDetailViewModel.c((LocalVideoDetailViewModel)object);
                int n12 = ((DownloadBean)object2).getEpse();
                int n13 = downloadBean != null ? downloadBean.getEpse() : -1;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("on get series, episode = ");
                stringBuilder.append(n12);
                stringBuilder.append(", cur epse = ");
                stringBuilder.append(n13);
                stringBuilder.append(", index = ");
                stringBuilder.append(n10);
                String string4 = stringBuilder.toString();
                int n14 = 4;
                n13 = 0;
                a$a.f((a$a)object3, string3, string4, false, n14, null);
                n10 = ((DownloadBean)object2).isSeries() ? 1 : 0;
                if (n10 != 0) {
                    if (downloadBean != null) {
                        string2 = downloadBean.getResourceId();
                    } else {
                        n10 = 0;
                        string2 = null;
                    }
                    object3 = ((DownloadBean)object2).getResourceId();
                    n10 = Intrinsics.c(string2, object3) ? 1 : 0;
                    if (n10 == 0) {
                        ((DownloadBean)object2).setPlaying(false);
                    }
                    arrayList.add(object2);
                }
                n10 = n11;
            }
        }
        this.this$0.i().n(arrayList);
        return Unit.a;
    }
}

