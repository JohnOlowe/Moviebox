package com.transsnet.downloader.fragment;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.e;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.manager.StartDownloadHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import g4.a;
import hj.i;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import oh.b;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JU\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0005R$\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0015R\"\u0010%\u001a\u00020\u001e8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorSingleResBaseFragment;", "Lg4/a;", "T", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "<init>", "()V", "", "pageName", "pageFrom", "subjectId", "postId", "ops", "resourceId", "taskId", "", "J0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "initViewModel", "Lcom/transsion/baselib/db/download/DownloadBean;", "item", "Q0", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "R0", "onDestroy", "l", "Lcom/transsion/baselib/db/download/DownloadBean;", "K0", "()Lcom/transsion/baselib/db/download/DownloadBean;", "N0", "downloadBean", "", "m", "Z", "getExecuteDownload", "()Z", "O0", "(Z)V", "executeDownload", "n", "Ljava/lang/String;", "getModuleName", "()Ljava/lang/String;", "P0", "(Ljava/lang/String;)V", "moduleName", "Lcom/transsnet/downloader/manager/StartDownloadHelper;", "o", "Lkotlin/Lazy;", "L0", "()Lcom/transsnet/downloader/manager/StartDownloadHelper;", "startDownloadHelper", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class DownloadReDetectorSingleResBaseFragment<T extends g4.a> extends DownloadReDetectorBaseFragment<T> {

    /* renamed from: l  reason: collision with root package name */
    private DownloadBean f71075l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f71076m;

    /* renamed from: n  reason: collision with root package name */
    private String f71077n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f71078o = LazyKt.b(new s4());

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71079a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71079a = function1;
        }

        public final Function a() {
            return this.f71079a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f71079a.invoke(obj);
        }
    }

    private final void J0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("subject_id", str3);
        hashMap.put("post_id", str4);
        hashMap.put("ops", str5);
        hashMap.put("resource_id", str6);
        hashMap.put("task_id", str7);
        hashMap.put("module_name", this.f71077n);
        i iVar = i.f61672a;
        if (str == null) {
            str = "download_click";
        }
        iVar.s(str, "download_click", hashMap);
        Bundle bundle = new Bundle();
        bundle.putString("resource_id", str6);
        bundle.putString("subject_id", str3);
        e.f1667a.l("download_click", bundle, getContext());
    }

    private final StartDownloadHelper L0() {
        return (StartDownloadHelper) this.f71078o.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit M0(DownloadReDetectorSingleResBaseFragment downloadReDetectorSingleResBaseFragment, DownloadBean downloadBean) {
        t1 unused = k.d(v.a(downloadReDetectorSingleResBaseFragment), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorSingleResBaseFragment$initViewModel$1$1(downloadBean, downloadReDetectorSingleResBaseFragment, (Continuation<? super DownloadReDetectorSingleResBaseFragment$initViewModel$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final StartDownloadHelper S0() {
        return new StartDownloadHelper();
    }

    /* access modifiers changed from: protected */
    public final DownloadBean K0() {
        return this.f71075l;
    }

    /* access modifiers changed from: protected */
    public final void N0(DownloadBean downloadBean) {
        this.f71075l = downloadBean;
    }

    /* access modifiers changed from: protected */
    public final void O0(boolean z10) {
        this.f71076m = z10;
    }

    /* access modifiers changed from: protected */
    public final void P0(String str) {
        this.f71077n = str;
    }

    public void Q0(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, WebConstants.FIELD_ITEM);
    }

    /* access modifiers changed from: protected */
    public final void R0() {
        long j11;
        DownloadBean downloadBean;
        b0 p11;
        String str;
        b0 i11;
        Long size;
        DownloadBean downloadBean2 = this.f71075l;
        if (downloadBean2 == null || (size = downloadBean2.getSize()) == null) {
            j11 = 0;
        } else {
            j11 = size.longValue();
        }
        if (!u0(j11) && (downloadBean = this.f71075l) != null) {
            a.C0299a aVar = lg.a.f27369a;
            String subjectId = downloadBean.getSubjectId();
            String resourceId = downloadBean.getResourceId();
            String totalTitleName = downloadBean.getTotalTitleName();
            aVar.p("download", new String[]{"单资源，下载点击，开始下载:subjectId = " + subjectId + ", resourceId = " + resourceId + ", name = " + totalTitleName}, true);
            J0(downloadBean.getPageFrom(), downloadBean.getLastPageFrom(), downloadBean.getSubjectId(), downloadBean.getPostId(), downloadBean.getOps(), downloadBean.getResourceId(), downloadBean.getTaskId());
            p0().p(downloadBean);
            L0().f(CollectionsKt.h(downloadBean));
            DownloadBean downloadBean3 = this.f71075l;
            if (downloadBean3 != null) {
                Long size2 = downloadBean3.getSize();
                if (size2 == null || (str = b.a(size2.longValue(), 1)) == null) {
                    str = "";
                }
                DownloadResourcesDetectorViewModel s02 = s0();
                if (!(s02 == null || (i11 = s02.i()) == null)) {
                    i11.q(new com.transsnet.downloader.viewmodel.b(1, str, downloadBean3, false));
                }
            }
            DownloadResourcesDetectorViewModel s03 = s0();
            if (s03 != null && (p11 = s03.p()) != null) {
                p11.q(3);
            }
        }
    }

    public void initViewModel() {
        b0 D;
        if (this.f71076m && (D = DownloadListManager.f2287m.a().D()) != null) {
            D.j(this, new a(new r4(this)));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        aVar.a().Y((b0) null);
        aVar.a().Z((b0) null);
        aVar.a().b0((b0) null);
    }
}
