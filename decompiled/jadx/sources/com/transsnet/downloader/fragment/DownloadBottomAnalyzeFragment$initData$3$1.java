package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.manager.DownloadEsHelper;
import hj.b;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.internal.http2.Settings;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$initData$3$1", f = "DownloadBottomAnalyzeFragment.kt", l = {226}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadBottomAnalyzeFragment$initData$3$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Subject $it;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadBottomAnalyzeFragment$initData$3$1(Subject subject, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Continuation<? super DownloadBottomAnalyzeFragment$initData$3$1> continuation) {
        super(2, continuation);
        this.$it = subject;
        this.this$0 = downloadBottomAnalyzeFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadBottomAnalyzeFragment$initData$3$1(this.$it, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        HashMap g11;
        String str;
        String str2;
        String str3;
        String str4;
        Long l11;
        String resourceLink;
        String str5;
        String str6;
        String resourceId;
        String downloadUrl;
        String str7;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        String str8 = "";
        String str9 = null;
        if (i11 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            ResourceDetectors resourceDetector = this.$it.getResourceDetector();
            if (resourceDetector == null || (str7 = resourceDetector.getResourceId()) == null) {
                ResourceDetectors resourceDetector2 = this.$it.getResourceDetector();
                if (resourceDetector2 != null) {
                    str7 = resourceDetector2.getDownloadUrl();
                } else {
                    str7 = null;
                }
                if (str7 == null) {
                    str7 = str8;
                }
            }
            this.label = 1;
            obj2 = a11.p(str7, this);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DownloadBean downloadBean = (DownloadBean) obj2;
        if (downloadBean != null) {
            a.C0299a.f(a.f27369a, "downloadAna", "single， get download bean from database", false, 4, (Object) null);
            this.this$0.f70866n = downloadBean;
        } else {
            DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
            ResourceDetectors resourceDetector3 = this.$it.getResourceDetector();
            if (resourceDetector3 == null || (downloadUrl = resourceDetector3.getDownloadUrl()) == null) {
                str = str8;
            } else {
                str = downloadUrl;
            }
            ResourceDetectors resourceDetector4 = this.$it.getResourceDetector();
            if (resourceDetector4 == null || (resourceId = resourceDetector4.getResourceId()) == null) {
                str2 = str8;
            } else {
                str2 = resourceId;
            }
            String title = this.$it.getTitle();
            if (title == null) {
                str3 = str8;
            } else {
                str3 = title;
            }
            Cover cover = this.$it.getCover();
            if (cover != null) {
                str4 = cover.getUrl();
            } else {
                str4 = null;
            }
            ResourceDetectors resourceDetector5 = this.$it.getResourceDetector();
            if (resourceDetector5 != null) {
                l11 = resourceDetector5.getTotalSize();
            } else {
                l11 = null;
            }
            downloadBottomAnalyzeFragment.f70866n = new DownloadBean(str, str2, str3, str4, l11, (String) null, (String) null, (String) null, (Long) null, (Long) null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, 0, (String) null, (String) null, 0, 0, 0, (String) null, 0, (String) null, (String) null, false, false, 0, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, -32, -1, Settings.DEFAULT_INITIAL_WINDOW_SIZE, (DefaultConstructorMarker) null);
            DownloadBean u02 = this.this$0.f70866n;
            if (u02 != null) {
                ResourceDetectors resourceDetector6 = this.$it.getResourceDetector();
                if (resourceDetector6 != null) {
                    str6 = resourceDetector6.getPostId();
                } else {
                    str6 = null;
                }
                u02.setPostId(str6);
            }
            DownloadBean u03 = this.this$0.f70866n;
            if (u03 != null) {
                u03.setSubjectId(this.$it.getSubjectId());
            }
            DownloadBean u04 = this.this$0.f70866n;
            if (u04 != null) {
                u04.setGroupId(this.this$0.f70859g);
            }
            DownloadBean u05 = this.this$0.f70866n;
            if (u05 != null) {
                u05.setSubjectName(this.$it.getTitle());
            }
            DownloadBean u06 = this.this$0.f70866n;
            if (u06 != null) {
                u06.setType(DownloadBean.Companion.c(this.$it.getSubjectType()));
            }
            DownloadBean u07 = this.this$0.f70866n;
            if (u07 != null) {
                ResourceDetectors resourceDetector7 = this.$it.getResourceDetector();
                if (resourceDetector7 != null) {
                    str5 = resourceDetector7.getUploadBy();
                } else {
                    str5 = null;
                }
                u07.setUploadBy(str5);
            }
            DownloadBean u08 = this.this$0.f70866n;
            if (u08 != null) {
                ResourceDetectors resourceDetector8 = this.$it.getResourceDetector();
                if (!(resourceDetector8 == null || (resourceLink = resourceDetector8.getResourceLink()) == null)) {
                    str8 = resourceLink;
                }
                u08.setSourceUrl(str8);
            }
        }
        DownloadBean u09 = this.this$0.f70866n;
        if (u09 != null) {
            DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment2 = this.this$0;
            Subject subject = this.$it;
            a.C0299a.f(a.f27369a, "downloadAna", "single， add download task， " + u09, false, 4, (Object) null);
            downloadBottomAnalyzeFragment2.U0(u09);
            u09.setCreateAt(System.currentTimeMillis());
            u09.setUpdateTimeStamp(Boxing.e(System.currentTimeMillis()));
            u09.setPageFrom(downloadBottomAnalyzeFragment2.f70856d);
            u09.setLastPageFrom(downloadBottomAnalyzeFragment2.f70857e);
            u09.setOps(downloadBottomAnalyzeFragment2.f70863k);
            String uuid = UUID.randomUUID().toString();
            Intrinsics.g(uuid, "toString(...)");
            u09.setTaskId(uuid);
            u09.setDuration(Boxing.e(subject.getResourceAboutDuration()));
            String A0 = downloadBottomAnalyzeFragment2.f70856d;
            String x02 = downloadBottomAnalyzeFragment2.f70857e;
            String subjectId = subject.getSubjectId();
            String postId = u09.getPostId();
            String z02 = downloadBottomAnalyzeFragment2.f70863k;
            ResourceDetectors resourceDetector9 = subject.getResourceDetector();
            if (resourceDetector9 != null) {
                str9 = resourceDetector9.getResourceId();
            }
            downloadBottomAnalyzeFragment2.J0(A0, x02, subjectId, postId, z02, str9, uuid);
            downloadBottomAnalyzeFragment2.K0().p(u09);
            downloadBottomAnalyzeFragment2.L0().f(CollectionsKt.h(u09));
        }
        b logViewConfig = this.this$0.getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            g11.put("subject_id", this.$it.getSubjectId());
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadBottomAnalyzeFragment$initData$3$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
