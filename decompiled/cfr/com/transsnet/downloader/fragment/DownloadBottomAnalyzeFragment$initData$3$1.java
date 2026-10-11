/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import hj.b;
import java.util.ArrayList;
import java.util.HashMap;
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

final class DownloadBottomAnalyzeFragment$initData$3$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $it;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    DownloadBottomAnalyzeFragment$initData$3$1(Subject subject, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Continuation continuation) {
        this.$it = subject;
        this.this$0 = downloadBottomAnalyzeFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$it;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
        object = new DownloadBottomAnalyzeFragment$initData$3$1(subject, downloadBottomAnalyzeFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadBottomAnalyzeFragment$initData$3$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadBottomAnalyzeFragment$initData$3$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        HashMap hashMap;
        b b9;
        String string2;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Object object6;
        int n8;
        Object object7;
        Object object8;
        DownloadBottomAnalyzeFragment$initData$3$1 downloadBottomAnalyzeFragment$initData$3$1 = this;
        int n9 = 1;
        Object object9 = IntrinsicsKt.f();
        int n10 = this.label;
        Object object10 = "";
        String string3 = null;
        if (n10 != 0) {
            if (n10 != n9) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw illegalStateException;
            }
            ResultKt.b(object);
            object8 = object;
        } else {
            ResultKt.b(object);
            object8 = DownloadEsHelper.m.a();
            object7 = this.$it.getResourceDetector();
            if ((object7 == null || (object7 = ((ResourceDetectors)object7).getResourceId()) == null) && (object7 = (object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector()) != null ? ((ResourceDetectors)object7).getDownloadUrl() : null) == null) {
                object7 = object10;
            }
            downloadBottomAnalyzeFragment$initData$3$1.label = n9;
            if ((object8 = ((DownloadEsHelper)object8).p((String)object7, downloadBottomAnalyzeFragment$initData$3$1)) == object9) {
                return object9;
            }
        }
        object8 = (DownloadBean)object8;
        if (object8 != null) {
            object7 = a.a;
            n8 = 4;
            object6 = null;
            object5 = "downloadAna";
            object4 = "single\uff0c get download bean from database";
            object3 = null;
            a$a.f((a$a)object7, (String)object5, (String)object4, false, n8, null);
            object9 = downloadBottomAnalyzeFragment$initData$3$1.this$0;
            DownloadBottomAnalyzeFragment.F0((DownloadBottomAnalyzeFragment)object9, (DownloadBean)object8);
        } else {
            object9 = downloadBottomAnalyzeFragment$initData$3$1.this$0;
            object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
            object5 = object7 != null && (object7 = ((ResourceDetectors)object7).getDownloadUrl()) != null ? object7 : object10;
            object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
            object4 = object7 != null && (object7 = ((ResourceDetectors)object7).getResourceId()) != null ? object7 : object10;
            object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getTitle();
            object3 = object7 == null ? object10 : object7;
            object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getCover();
            if (object7 != null) {
                object2 = object7 = ((Cover)object7).getUrl();
            } else {
                n8 = 0;
                object2 = null;
            }
            object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
            object6 = object7 != null ? (object7 = ((ResourceDetectors)object7).getTotalSize()) : null;
            char c9 = (char)-1;
            string2 = null;
            long l8 = 0L;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            int n11 = -32;
            int n12 = -1;
            object7 = object8;
            object8 = new DownloadBean((String)object5, (String)object4, (String)object3, (String)object2, (Long)object6, null, null, null, null, null, l8, 0, 0, 0, l9, l10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l11, 0, 0, null, null, l12, null, null, l13, 0, l14, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n12, c9, null);
            DownloadBottomAnalyzeFragment.F0((DownloadBottomAnalyzeFragment)object9, (DownloadBean)object8);
            object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0);
            if (object9 != null) {
                object8 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
                if (object8 != null) {
                    object8 = ((ResourceDetectors)object8).getPostId();
                } else {
                    n10 = 0;
                    object8 = null;
                }
                ((DownloadBean)object9).setPostId((String)object8);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = downloadBottomAnalyzeFragment$initData$3$1.$it.getSubjectId();
                ((DownloadBean)object9).setSubjectId((String)object8);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = DownloadBottomAnalyzeFragment.w0(downloadBottomAnalyzeFragment$initData$3$1.this$0);
                ((DownloadBean)object9).setGroupId((String)object8);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = downloadBottomAnalyzeFragment$initData$3$1.$it.getTitle();
                ((DownloadBean)object9).setSubjectName((String)object8);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = DownloadBean.Companion;
                object7 = downloadBottomAnalyzeFragment$initData$3$1.$it.getSubjectType();
                n10 = ((DownloadBean$a)object8).c((Integer)object7);
                ((DownloadBean)object9).setType(n10);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
                if (object8 != null) {
                    object8 = ((ResourceDetectors)object8).getUploadBy();
                } else {
                    n10 = 0;
                    object8 = null;
                }
                ((DownloadBean)object9).setUploadBy((String)object8);
            }
            if ((object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0)) != null) {
                object8 = downloadBottomAnalyzeFragment$initData$3$1.$it.getResourceDetector();
                if (object8 != null && (object8 = ((ResourceDetectors)object8).getResourceLink()) != null) {
                    object10 = object8;
                }
                ((DownloadBean)object9).setSourceUrl((String)object10);
            }
        }
        object9 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$initData$3$1.this$0);
        if (object9 != null) {
            object8 = downloadBottomAnalyzeFragment$initData$3$1.this$0;
            object10 = downloadBottomAnalyzeFragment$initData$3$1.$it;
            object7 = a.a;
            object5 = new StringBuilder();
            ((StringBuilder)object5).append("single\uff0c add download task\uff0c ");
            ((StringBuilder)object5).append(object9);
            object4 = ((StringBuilder)object5).toString();
            n8 = 4;
            a$a.f((a$a)object7, "downloadAna", (String)object4, false, n8, null);
            DownloadBottomAnalyzeFragment.G0((DownloadBottomAnalyzeFragment)object8, (DownloadBean)object9);
            long l15 = System.currentTimeMillis();
            ((DownloadBean)object9).setCreateAt(l15);
            object7 = Boxing.e(System.currentTimeMillis());
            ((DownloadBean)object9).setUpdateTimeStamp((Long)object7);
            object7 = DownloadBottomAnalyzeFragment.A0((DownloadBottomAnalyzeFragment)object8);
            ((DownloadBean)object9).setPageFrom((String)object7);
            object7 = DownloadBottomAnalyzeFragment.x0((DownloadBottomAnalyzeFragment)object8);
            ((DownloadBean)object9).setLastPageFrom((String)object7);
            object7 = DownloadBottomAnalyzeFragment.z0((DownloadBottomAnalyzeFragment)object8);
            ((DownloadBean)object9).setOps((String)object7);
            string2 = UUID.randomUUID().toString();
            Intrinsics.g(string2, "toString(...)");
            ((DownloadBean)object9).setTaskId(string2);
            l15 = ((Subject)object10).getResourceAboutDuration();
            object7 = Boxing.e(l15);
            ((DownloadBean)object9).setDuration((Long)object7);
            object5 = DownloadBottomAnalyzeFragment.A0((DownloadBottomAnalyzeFragment)object8);
            object4 = DownloadBottomAnalyzeFragment.x0((DownloadBottomAnalyzeFragment)object8);
            object3 = ((Subject)object10).getSubjectId();
            object2 = ((DownloadBean)object9).getPostId();
            object6 = DownloadBottomAnalyzeFragment.z0((DownloadBottomAnalyzeFragment)object8);
            object10 = ((Subject)object10).getResourceDetector();
            if (object10 != null) {
                string3 = ((ResourceDetectors)object10).getResourceId();
            }
            object7 = object8;
            DownloadBottomAnalyzeFragment.s0((DownloadBottomAnalyzeFragment)object8, (String)object5, (String)object4, (String)object3, (String)object2, (String)object6, string3, string2);
            DownloadBottomAnalyzeFragment.v0((DownloadBottomAnalyzeFragment)object8).p((DownloadBean)object9);
            object8 = DownloadBottomAnalyzeFragment.B0((DownloadBottomAnalyzeFragment)object8);
            Object[] objectArray = new DownloadBean[n9];
            object10 = null;
            objectArray[0] = object9;
            ArrayList arrayList = CollectionsKt.h(objectArray);
            ((StartDownloadHelper)object8).f(arrayList);
        }
        if ((b9 = downloadBottomAnalyzeFragment$initData$3$1.this$0.getLogViewConfig()) != null && (hashMap = b9.g()) != null) {
            object9 = downloadBottomAnalyzeFragment$initData$3$1.$it.getSubjectId();
            object8 = "subject_id";
            hashMap.put(object8, object9);
        }
        return Unit.a;
    }
}

