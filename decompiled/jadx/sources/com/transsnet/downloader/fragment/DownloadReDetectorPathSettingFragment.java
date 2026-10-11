package com.transsnet.downloader.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsnet.downloader.adapter.n;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import py.d0;
import py.z0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadReDetectorPathSettingFragment;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/d0;", "<init>", "()V", "", "P0", "Lmy/b;", "info", "", "position", "M0", "(Lmy/b;I)V", "Landroid/view/LayoutInflater;", "inflater", "L0", "(Landroid/view/LayoutInflater;)Lpy/d0;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "", "isAudioShowNoNetworkLayout", "()Z", "isMonitorNetworkState", "initViewData", "initViewModel", "initListener", "retryLoadData", "Lcom/transsnet/downloader/adapter/n;", "l", "Lcom/transsnet/downloader/adapter/n;", "listAdapter", "m", "I", "pageType", "n", "selectedPosition", "o", "itemClickedPosition", "p", "Lmy/b;", "selectedInfo", "q", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadReDetectorPathSettingFragment extends DownloadReDetectorBaseFragment<d0> {

    /* renamed from: q  reason: collision with root package name */
    public static final a f71041q = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private n f71042l;

    /* renamed from: m  reason: collision with root package name */
    private int f71043m = 1;

    /* renamed from: n  reason: collision with root package name */
    private int f71044n = -1;

    /* renamed from: o  reason: collision with root package name */
    private int f71045o = -1;

    /* renamed from: p  reason: collision with root package name */
    private my.b f71046p;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadReDetectorPathSettingFragment a(int i11) {
            DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment = new DownloadReDetectorPathSettingFragment();
            downloadReDetectorPathSettingFragment.setArguments(d.b(TuplesKt.a("extra_download_page_type", Integer.valueOf(i11))));
            return downloadReDetectorPathSettingFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71047a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71047a = function1;
        }

        public final Function a() {
            return this.f71047a;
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
            this.f71047a.invoke(obj);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: my.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M0(my.b r10, int r11) {
        /*
            r9 = this;
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r9.getTAG()
            java.lang.String r2 = "<get-TAG>(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            int r2 = r9.f71045o
            r6 = 0
            if (r10 == 0) goto L_0x0015
            java.lang.String r3 = r10.d()
            goto L_0x0016
        L_0x0015:
            r3 = r6
        L_0x0016:
            if (r10 == 0) goto L_0x001d
            java.lang.String r4 = r10.b()
            goto L_0x001e
        L_0x001d:
            r4 = r6
        L_0x001e:
            if (r10 == 0) goto L_0x0025
            java.lang.String r5 = r10.c()
            goto L_0x0026
        L_0x0025:
            r5 = r6
        L_0x0026:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "\n            path， handleItemClick, position = "
            r7.append(r8)
            r7.append(r11)
            java.lang.String r8 = ", selectedPosition = "
            r7.append(r8)
            r7.append(r2)
            java.lang.String r2 = " \n                pathName =  "
            r7.append(r2)
            r7.append(r3)
            java.lang.String r2 = " ,downloadPath =  "
            r7.append(r2)
            r7.append(r4)
            java.lang.String r2 = " ,downloadShowPath =  "
            r7.append(r2)
            r7.append(r5)
            java.lang.String r2 = "\n        "
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            java.lang.String r2 = kotlin.text.StringsKt.n(r2)
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            int r0 = r9.f71045o
            if (r0 != r11) goto L_0x006b
            return
        L_0x006b:
            if (r0 < 0) goto L_0x0089
            com.transsnet.downloader.adapter.n r1 = r9.f71042l
            if (r1 == 0) goto L_0x0078
            java.lang.Object r0 = r1.getItem(r0)
            r6 = r0
            my.b r6 = (my.b) r6
        L_0x0078:
            if (r6 == 0) goto L_0x007e
            r0 = 0
            r6.g(r0)
        L_0x007e:
            com.transsnet.downloader.adapter.n r0 = r9.f71042l
            if (r0 == 0) goto L_0x0089
            int r1 = r9.f71045o
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.notifyItemChanged(r1, r2)
        L_0x0089:
            r9.f71045o = r11
            if (r10 == 0) goto L_0x0091
            r0 = 1
            r10.g(r0)
        L_0x0091:
            com.transsnet.downloader.adapter.n r0 = r9.f71042l
            if (r0 == 0) goto L_0x009a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.notifyItemChanged(r11, r1)
        L_0x009a:
            r9.f71046p = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorPathSettingFragment.M0(my.b, int):void");
    }

    /* access modifiers changed from: private */
    public static final void N0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, View view) {
        int i11;
        b0 p11;
        my.b bVar;
        List<Object> data;
        n nVar = downloadReDetectorPathSettingFragment.f71042l;
        if (nVar == null || (data = nVar.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        int i12 = downloadReDetectorPathSettingFragment.f71044n;
        if (i11 > i12) {
            n nVar2 = downloadReDetectorPathSettingFragment.f71042l;
            if (nVar2 != null) {
                bVar = (my.b) nVar2.getItem(i12);
            } else {
                bVar = null;
            }
            downloadReDetectorPathSettingFragment.M0(bVar, downloadReDetectorPathSettingFragment.f71044n);
        }
        if (downloadReDetectorPathSettingFragment.f71043m != 4) {
            DownloadResourcesDetectorViewModel s02 = downloadReDetectorPathSettingFragment.s0();
            if (s02 != null && (p11 = s02.p()) != null) {
                p11.q(Integer.valueOf(downloadReDetectorPathSettingFragment.f71043m));
                return;
            }
            return;
        }
        downloadReDetectorPathSettingFragment.m0();
    }

    /* access modifiers changed from: private */
    public static final void O0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, View view) {
        b0 p11;
        b0 B;
        a.C0299a aVar = lg.a.f27369a;
        my.b bVar = downloadReDetectorPathSettingFragment.f71046p;
        a.C0299a.f(aVar, "DownloadReDetector", "Confirm click ----selectedInfo = " + bVar, false, 4, (Object) null);
        my.b bVar2 = downloadReDetectorPathSettingFragment.f71046p;
        if (bVar2 != null) {
            com.transsion.baselib.report.launch.b bVar3 = com.transsion.baselib.report.launch.b.f1681a;
            bVar3.b().putString("download_root_path", bVar2.b());
            bVar3.b().putString("download_root_path_name", bVar2.d());
            bVar3.b().putInt("download_root_path_type", bVar2.e());
            DownloadEsHelper.a aVar2 = DownloadEsHelper.f2194m;
            aVar2.a().X(bVar2.b());
            aVar2.a().Y(bVar2.d());
            aVar2.a().Z(bVar2.e());
        }
        DownloadResourcesDetectorViewModel s02 = downloadReDetectorPathSettingFragment.s0();
        if (!(s02 == null || (B = s02.B()) == null)) {
            B.q(downloadReDetectorPathSettingFragment.f71046p);
        }
        downloadReDetectorPathSettingFragment.f71044n = downloadReDetectorPathSettingFragment.f71045o;
        if (downloadReDetectorPathSettingFragment.f71043m != 4) {
            DownloadResourcesDetectorViewModel s03 = downloadReDetectorPathSettingFragment.s0();
            if (s03 != null && (p11 = s03.p()) != null) {
                p11.q(Integer.valueOf(downloadReDetectorPathSettingFragment.f71043m));
                return;
            }
            return;
        }
        downloadReDetectorPathSettingFragment.m0();
    }

    private final void P0() {
        z0 z0Var;
        RecyclerView recyclerView;
        n nVar = new n(false, new ArrayList());
        nVar.w1(new o3(this));
        this.f71042l = nVar;
        d0 d0Var = (d0) getMViewBinding();
        if (d0Var != null && (z0Var = d0Var.f76380b) != null && (recyclerView = z0Var.f76725g) != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = q0();
            }
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f71042l);
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        my.b bVar;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof my.b) {
            bVar = (my.b) item;
        } else {
            bVar = null;
        }
        if (bVar == null || bVar.getItemType() != 4) {
            downloadReDetectorPathSettingFragment.M0(bVar, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(DownloadReDetectorPathSettingFragment downloadReDetectorPathSettingFragment, List list) {
        a.C0299a aVar = lg.a.f27369a;
        String tag = downloadReDetectorPathSettingFragment.getTAG();
        Intrinsics.g(tag, "<get-TAG>(...)");
        int size = list.size();
        a.C0299a.r(aVar, tag, new String[]{"path setting size = " + size + " "}, false, 4, (Object) null);
        Intrinsics.e(list);
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            my.b bVar = (my.b) next;
            if (bVar.f()) {
                downloadReDetectorPathSettingFragment.f71044n = i11;
                downloadReDetectorPathSettingFragment.f71045o = i11;
                downloadReDetectorPathSettingFragment.f71046p = bVar;
            }
            i11 = i12;
        }
        n nVar = downloadReDetectorPathSettingFragment.f71042l;
        if (nVar != null) {
            nVar.n1(list);
        }
        return Unit.f74408a;
    }

    /* renamed from: L0 */
    public d0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        d0 c11 = d0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        z0 z0Var;
        AppCompatTextView appCompatTextView;
        z0 z0Var2;
        ImageView imageView;
        d0 d0Var = (d0) getMViewBinding();
        if (!(d0Var == null || (z0Var2 = d0Var.f76380b) == null || (imageView = z0Var2.f76721c) == null)) {
            imageView.setOnClickListener(new p3(this));
        }
        d0 d0Var2 = (d0) getMViewBinding();
        if (d0Var2 != null && (z0Var = d0Var2.f76380b) != null && (appCompatTextView = z0Var.f76726h) != null) {
            appCompatTextView.setOnClickListener(new q3(this));
        }
    }

    public void initViewData() {
        int i11;
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadReDetectorPathSettingFragment --> initViewData()", false, 4, (Object) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("extra_download_page_type");
        } else {
            i11 = 1;
        }
        this.f71043m = i11;
        P0();
    }

    public void initViewModel() {
        b0 r11;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            a.C0299a aVar = lg.a.f27369a;
            String tag = getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            a.C0299a.r(aVar, tag, new String[]{"initViewModel "}, false, 4, (Object) null);
            DownloadResourcesDetectorViewModel s02 = s0();
            if (!(s02 == null || (r11 = s02.r()) == null)) {
                r11.j(parentFragment, new b(new r3(this)));
            }
        }
        DownloadResourcesDetectorViewModel s03 = s0();
        if (s03 != null) {
            s03.v();
        }
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public void retryLoadData() {
    }
}
