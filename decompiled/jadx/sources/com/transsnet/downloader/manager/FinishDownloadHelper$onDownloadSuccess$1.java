package com.transsnet.downloader.manager;

import bh.b;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.bean.StartRequestBean;
import com.transsnet.downloader.bean.StartlDownloadBean;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.RequestBody;
import qy.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.FinishDownloadHelper$onDownloadSuccess$1", f = "FinishDownloadHelper.kt", l = {57, 68}, m = "invokeSuspend")
/* compiled from: source */
final class FinishDownloadHelper$onDownloadSuccess$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $bean;
    int label;
    final /* synthetic */ FinishDownloadHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FinishDownloadHelper$onDownloadSuccess$1(DownloadBean downloadBean, FinishDownloadHelper finishDownloadHelper, Continuation<? super FinishDownloadHelper$onDownloadSuccess$1> continuation) {
        super(2, continuation);
        this.$bean = downloadBean;
        this.this$0 = finishDownloadHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FinishDownloadHelper$onDownloadSuccess$1(this.$bean, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.$bean.isUGCVideo()) {
                String ugcVideoId = this.$bean.getUgcVideoId();
                if (ugcVideoId != null) {
                    if (ugcVideoId.length() != 0) {
                        String resourceId = this.$bean.getResourceId();
                        if (resourceId != null) {
                            if (resourceId.length() != 0) {
                                List singletonList = Collections.singletonList(new UGCStartDownloadBean(this.$bean.getUgcVideoId(), this.$bean.getResourceId(), this.$bean.getSubtitleIdType()));
                                a.C0299a aVar = a.f27369a;
                                String k11 = this.this$0.f2244a;
                                String name = this.$bean.getName();
                                String ugcVideoId2 = this.$bean.getUgcVideoId();
                                String resourceId2 = this.$bean.getResourceId();
                                String subtitleIdType = this.$bean.getSubtitleIdType();
                                a.C0299a.f(aVar, k11, "onDownloadSuccess UGC, name = " + name + ", ugcVideoId = " + ugcVideoId2 + ", resourceId = " + resourceId2 + ", idType = " + subtitleIdType, false, 4, (Object) null);
                                qy.a j11 = this.this$0.n();
                                String a11 = vg.a.f27554a.a();
                                b.a aVar2 = b.f21719a;
                                String j12 = o.j(new UGCStartRequestBean(singletonList));
                                Intrinsics.g(j12, "toJson(...)");
                                RequestBody a12 = aVar2.a(j12);
                                this.label = 1;
                                obj = j11.j(a11, a12, this);
                                if (obj == f11) {
                                    return f11;
                                }
                            }
                        }
                    }
                }
                a.C0299a aVar3 = a.f27369a;
                String k12 = this.this$0.f2244a;
                String name2 = this.$bean.getName();
                a.C0299a.f(aVar3, k12, "onDownloadSuccess UGC fail, has no ugcVideoId or resourceId, name = " + name2, false, 4, (Object) null);
                return Unit.f74408a;
            }
            List singletonList2 = Collections.singletonList(new StartlDownloadBean(this.$bean.getSubjectId(), this.$bean.getResourceId(), Boxing.d(this.$bean.getEpse())));
            a.C0299a aVar4 = a.f27369a;
            String k13 = this.this$0.f2244a;
            String name3 = this.$bean.getName();
            String subjectId = this.$bean.getSubjectId();
            String resourceId3 = this.$bean.getResourceId();
            int epse = this.$bean.getEpse();
            a.C0299a.f(aVar4, k13, "onDownloadSuccess, name = " + name3 + ", subjectId = " + subjectId + ", resourceId = " + resourceId3 + ", episode = " + epse, false, 4, (Object) null);
            qy.a j13 = this.this$0.n();
            b.a aVar5 = b.f21719a;
            String j14 = o.j(new StartRequestBean(singletonList2));
            Intrinsics.g(j14, "toJson(...)");
            RequestBody a13 = aVar5.a(j14);
            this.label = 2;
            obj = a.C0837a.b(j13, (String) null, a13, this, 1, (Object) null);
            if (obj == f11) {
                return f11;
            }
            BaseDto baseDto = (BaseDto) obj;
            return Unit.f74408a;
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            try {
                ResultKt.b(obj);
                BaseDto baseDto2 = (BaseDto) obj;
            } catch (Exception e11) {
                a.C0299a.k(lg.a.f27369a, this.this$0.f2244a, "onDownloadSuccess error", e11, false, 8, (Object) null);
                e11.printStackTrace();
            }
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto3 = (BaseDto) obj;
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FinishDownloadHelper$onDownloadSuccess$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
