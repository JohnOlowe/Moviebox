/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import java.util.List;
import java.util.UUID;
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

final class DownloadBottomAnalyzeFragment$initData$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $it;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    DownloadBottomAnalyzeFragment$initData$2$1(List list2, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Continuation continuation) {
        this.$it = list2;
        this.this$0 = downloadBottomAnalyzeFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$it;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
        object = new DownloadBottomAnalyzeFragment$initData$2$1(list2, downloadBottomAnalyzeFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadBottomAnalyzeFragment$initData$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadBottomAnalyzeFragment$initData$2$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        int n8;
        int n9;
        Object object2;
        boolean bl;
        int n10 = 1;
        Object object3 = IntrinsicsKt.f();
        int n11 = this.label;
        if (n11 != 0) {
            if (n11 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.$it;
            if (object == null) return Unit.a;
            bl = object.isEmpty();
            if (bl) {
                return Unit.a;
            }
            object = DownloadEsHelper.m.a();
            object2 = ((DownloadBean)this.$it.get(0)).getResourceId();
            if (object2 == null) {
                object2 = ((DownloadBean)this.$it.get(0)).getUrl();
            }
            this.label = n10;
            if ((object = ((DownloadEsHelper)object).p((String)object2, this)) == object3) {
                return object3;
            }
        }
        object = (DownloadBean)object;
        if (object != null) {
            object3 = a.a;
            n9 = 4;
            n8 = 0;
            string6 = null;
            object2 = "downloadAna";
            string5 = "single\uff0c get download bean from database";
            string4 = null;
            a$a.f((a$a)object3, (String)object2, string5, false, n9, null);
            object3 = this.this$0;
            DownloadBottomAnalyzeFragment.F0((DownloadBottomAnalyzeFragment)object3, (DownloadBean)object);
        } else {
            object2 = a.a;
            n8 = 4;
            string3 = null;
            string5 = "downloadAna";
            string4 = "single\uff0c create download bean from subject";
            n9 = 0;
            string2 = null;
            a$a.f((a$a)object2, string5, string4, false, n8, null);
            object = this.$it;
            bl = object.isEmpty();
            if (!bl) {
                object = this.this$0;
                object3 = (DownloadBean)this.$it.get(0);
                DownloadBottomAnalyzeFragment.F0((DownloadBottomAnalyzeFragment)object, (DownloadBean)object3);
            }
        }
        object = DownloadBottomAnalyzeFragment.u0(this.this$0);
        if (object == null) return Unit.a;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
        object3 = a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("single\uff0c add download task\uff0c ");
        ((StringBuilder)object2).append(object);
        string5 = ((StringBuilder)object2).toString();
        n9 = 4;
        n8 = 0;
        a$a.f((a$a)object3, "downloadAna", string5, false, n9, null);
        DownloadBottomAnalyzeFragment.G0(downloadBottomAnalyzeFragment, (DownloadBean)object);
        long l8 = System.currentTimeMillis();
        ((DownloadBean)object).setCreateAt(l8);
        l8 = System.currentTimeMillis();
        object3 = Boxing.e(l8);
        ((DownloadBean)object).setUpdateTimeStamp((Long)object3);
        object3 = DownloadBottomAnalyzeFragment.A0(downloadBottomAnalyzeFragment);
        ((DownloadBean)object).setPageFrom((String)object3);
        object3 = DownloadBottomAnalyzeFragment.x0(downloadBottomAnalyzeFragment);
        ((DownloadBean)object).setLastPageFrom((String)object3);
        object3 = DownloadBottomAnalyzeFragment.z0(downloadBottomAnalyzeFragment);
        ((DownloadBean)object).setOps((String)object3);
        String string7 = UUID.randomUUID().toString();
        Intrinsics.g(string7, "toString(...)");
        ((DownloadBean)object).setTaskId(string7);
        object2 = DownloadBottomAnalyzeFragment.A0(downloadBottomAnalyzeFragment);
        string5 = DownloadBottomAnalyzeFragment.x0(downloadBottomAnalyzeFragment);
        string4 = ((DownloadBean)object).getSubjectId();
        string2 = ((DownloadBean)object).getPostId();
        string6 = DownloadBottomAnalyzeFragment.z0(downloadBottomAnalyzeFragment);
        string3 = ((DownloadBean)object).getResourceId();
        object3 = downloadBottomAnalyzeFragment;
        DownloadBottomAnalyzeFragment.s0(downloadBottomAnalyzeFragment, (String)object2, string5, string4, string2, string6, string3, string7);
        DownloadBottomAnalyzeFragment.v0(downloadBottomAnalyzeFragment).p((DownloadBean)object);
        object3 = DownloadBottomAnalyzeFragment.B0(downloadBottomAnalyzeFragment);
        Object[] objectArray = new DownloadBean[n10];
        objectArray[0] = object;
        object = CollectionsKt.h(objectArray);
        ((StartDownloadHelper)object3).f((List)object);
        return Unit.a;
    }
}

