package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.core.os.d;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import com.mbridge.msdk.MBridgeConstans;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadEpisodesListFragment;", "Lcom/transsnet/downloader/fragment/DownloadedBaseFragment;", "<init>", "()V", "", "k1", "n1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewModel", "Lcom/transsnet/downloader/adapter/k;", "adapter", "o0", "(Lcom/transsnet/downloader/adapter/k;)V", "Landroid/view/View;", "view", "", "position", "A0", "(Lcom/transsnet/downloader/adapter/k;Landroid/view/View;I)V", "", "getPageName", "()Ljava/lang/String;", "e1", "()I", "k", "Ljava/lang/String;", "subjectId", "l", "I", "parentPosition", "m", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadEpisodesListFragment extends DownloadedBaseFragment {

    /* renamed from: m  reason: collision with root package name */
    public static final a f70877m = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private String f70878k;

    /* renamed from: l  reason: collision with root package name */
    private int f70879l = -1;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadEpisodesListFragment a(String str, int i11) {
            DownloadEpisodesListFragment downloadEpisodesListFragment = new DownloadEpisodesListFragment();
            downloadEpisodesListFragment.setArguments(d.b(TuplesKt.a("extra_subject_id", str), TuplesKt.a("extra_parent_position", Integer.valueOf(i11))));
            return downloadEpisodesListFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f70880a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f70880a = function1;
        }

        public final Function a() {
            return this.f70880a;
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
            this.f70880a.invoke(obj);
        }
    }

    private final void k1() {
        y yVar = new y(this);
        String name = my.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, yVar);
    }

    /* access modifiers changed from: private */
    public static final Unit l1(DownloadEpisodesListFragment downloadEpisodesListFragment, my.a aVar) {
        Intrinsics.h(aVar, "it");
        try {
            downloadEpisodesListFragment.s0().U(downloadEpisodesListFragment.f70878k);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m1(DownloadEpisodesListFragment downloadEpisodesListFragment, List list) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return Unit.f74408a;
        }
        downloadEpisodesListFragment.D0(list);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: com.transsion.baselib.db.download.DownloadBean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n1() {
        /*
            r67 = this;
            com.transsnet.downloader.adapter.k r0 = r67.r0()
            r1 = 0
            if (r0 == 0) goto L_0x000c
            java.util.List r0 = r0.getData()
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0156
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0019
            goto L_0x0156
        L_0x0019:
            com.transsnet.downloader.adapter.k r0 = r67.r0()
            if (r0 == 0) goto L_0x0042
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x0042
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x002b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0040
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            int r3 = r3.getStatus()
            r4 = 7
            if (r3 > r4) goto L_0x002b
            r1 = r2
        L_0x0040:
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
        L_0x0042:
            if (r1 != 0) goto L_0x0054
            uh.b$a r0 = uh.b.f35468a
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            int r2 = com.tn.lib.widget.R$string.no_error_content
            java.lang.String r1 = r1.getString(r2)
            r0.e(r1)
            return
        L_0x0054:
            com.transsion.moviedetailapi.bean.Subject r0 = new com.transsion.moviedetailapi.bean.Subject
            r2 = r0
            r65 = 134217727(0x7ffffff, float:3.8518597E-34)
            r66 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = -1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r43, r44, r45, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            java.lang.String r2 = r1.getSubjectId()
            r0.setSubjectId(r2)
            java.lang.String r2 = r1.getOps()
            r0.setOps(r2)
            java.lang.String r2 = r1.getSubjectName()
            r0.setTitle(r2)
            com.transsion.baselib.db.download.DownloadBean$a r2 = com.transsion.baselib.db.download.DownloadBean.Companion
            int r3 = r1.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r2 = r2.a(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.setSubjectType(r2)
            boolean r2 = r1.isShotTV()
            if (r2 == 0) goto L_0x0125
            com.transsnet.downloader.DownloadManagerApi$a r1 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r2 = r1.a()
            android.content.Context r1 = r67.getContext()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r1, r3)
            r3 = r1
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            com.transsnet.downloader.api.DownloadPageType r1 = com.transsnet.downloader.api.DownloadPageType.SERIES
            java.lang.String r4 = r1.getPageName()
            java.lang.String r6 = r0.getOps()
            r12 = 384(0x180, float:5.38E-43)
            r13 = 0
            java.lang.String r5 = ""
            java.lang.String r7 = "download_subject"
            r8 = 1
            r10 = 0
            r11 = 0
            r9 = r0
            com.transsnet.downloader.DownloadManagerApi.e0(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        L_0x0125:
            com.transsnet.downloader.DownloadManagerApi$a r2 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r2 = r2.a()
            androidx.fragment.app.FragmentActivity r3 = r67.requireActivity()
            java.lang.String r4 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            com.transsnet.downloader.api.DownloadPageType r4 = com.transsnet.downloader.api.DownloadPageType.SERIES
            java.lang.String r5 = r4.getPageName()
            java.lang.String r6 = r1.getGroupId()
            java.lang.String r7 = r1.getOps()
            java.lang.String r1 = r1.getSourceUrl()
            if (r1 != 0) goto L_0x014a
            java.lang.String r1 = ""
        L_0x014a:
            r8 = r1
            r13 = 960(0x3c0, float:1.345E-42)
            r14 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r4 = r0
            com.transsnet.downloader.DownloadManagerApi.M(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L_0x0156:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadEpisodesListFragment.n1():void");
    }

    public void A0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.A0(kVar, view, i11);
        if (view.getId() == R$id.v_all_ep_btn) {
            n1();
        }
    }

    public int e1() {
        return this.f70879l;
    }

    public String getPageName() {
        return DownloadPageType.SERIES.getPageName();
    }

    public void initViewModel() {
        super.initViewModel();
        s0().V().j(this, new b(new x(this)));
    }

    public void o0(k kVar) {
        Intrinsics.h(kVar, "adapter");
        super.o0(kVar);
        kVar.l(R$id.v_all_ep_btn);
    }

    public void onCreate(Bundle bundle) {
        String str;
        int i11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("extra_subject_id");
        } else {
            str = null;
        }
        this.f70878k = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i11 = arguments2.getInt("extra_parent_position");
        } else {
            i11 = -1;
        }
        this.f70879l = i11;
        s0().U(this.f70878k);
        k1();
    }
}
