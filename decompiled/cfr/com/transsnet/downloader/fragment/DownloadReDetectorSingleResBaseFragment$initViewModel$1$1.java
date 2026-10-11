/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorSingleResBaseFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import hj.b;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadReDetectorSingleResBaseFragment$initViewModel$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $it;
    int label;
    final /* synthetic */ DownloadReDetectorSingleResBaseFragment this$0;

    DownloadReDetectorSingleResBaseFragment$initViewModel$1$1(DownloadBean downloadBean, DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment, Continuation continuation) {
        this.$it = downloadBean;
        this.this$0 = downloadReDetectorSingleResBaseFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$it;
        DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment = this.this$0;
        object = new DownloadReDetectorSingleResBaseFragment$initViewModel$1$1(downloadBean, downloadReDetectorSingleResBaseFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorSingleResBaseFragment$initViewModel$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorSingleResBaseFragment$initViewModel$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        int n8;
        String string3;
        Object object2;
        Object object3;
        Object object4 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = DownloadEsHelper.m.a();
            object3 = this.$it.getResourceId();
            if (object3 == null) {
                object3 = this.$it.getUrl();
            }
            this.label = n10;
            if ((object = ((DownloadEsHelper)object).p((String)object3, this)) == object4) {
                return object4;
            }
        }
        object = (DownloadBean)object;
        object4 = this.this$0;
        object3 = "<get-TAG>(...)";
        if (object != null) {
            object2 = a.a;
            string3 = ((DownloadReDetectorBaseFragment)object4).getTAG();
            Intrinsics.g(string3, (String)object3);
            n8 = 4;
            string2 = "single\uff0c get download bean from database";
            a$a.f((a$a)object2, string3, string2, false, n8, null);
        } else {
            a$a a$a = a.a;
            String string4 = ((DownloadReDetectorBaseFragment)object4).getTAG();
            Intrinsics.g(string4, (String)object3);
            int n11 = 4;
            String string5 = "single\uff0c create download bean from observe";
            a$a.f(a$a, string4, string5, false, n11, null);
            object = this.$it;
        }
        ((DownloadReDetectorSingleResBaseFragment)object4).N0((DownloadBean)object);
        object = this.this$0.K0();
        if (object != null) {
            object4 = this.this$0;
            object2 = a.a;
            string3 = ((DownloadReDetectorBaseFragment)object4).getTAG();
            Intrinsics.g(string3, (String)object3);
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("single\uff0c add download task\uff0c ");
            ((StringBuilder)object3).append(object);
            string2 = ((StringBuilder)object3).toString();
            n8 = 4;
            a$a.f((a$a)object2, string3, string2, false, n8, null);
            ((DownloadReDetectorSingleResBaseFragment)object4).Q0((DownloadBean)object);
            long l8 = System.currentTimeMillis();
            ((DownloadBean)object).setCreateAt(l8);
            l8 = System.currentTimeMillis();
            object3 = Boxing.e(l8);
            ((DownloadBean)object).setUpdateTimeStamp((Long)object3);
            object3 = UUID.randomUUID().toString();
            ((DownloadBean)object).setTaskId((String)object3);
            object3 = ((PageStatusFragment)object4).getLogViewConfig();
            if (object3 != null && (object3 = ((b)object3).g()) != null) {
                object2 = "page_from";
                string3 = ((DownloadBean)object).getPageFrom();
                object3.put(object2, string3);
            }
            if ((object3 = ((PageStatusFragment)object4).getLogViewConfig()) != null && (object3 = ((b)object3).g()) != null) {
                object2 = "last_page_from";
                string3 = ((DownloadBean)object).getLastPageFrom();
                object3.put(object2, string3);
            }
            if ((object4 = ((PageStatusFragment)object4).getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
                object3 = "ops";
                object = ((DownloadBean)object).getOps();
                object4.put(object3, object);
            }
        }
        return Unit.a;
    }
}

