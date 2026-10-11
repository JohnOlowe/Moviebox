package com.transsnet.downloader.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.os.d;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.DubsInfoData;
import com.transsnet.downloader.adapter.e;
import com.transsnet.downloader.fragment.DownloadReDetectorBaseFragment;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import py.u;

@SourceDebugExtension
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadAudioTrackSelectDialog;", "Lcom/transsnet/downloader/fragment/DownloadReDetectorBaseFragment;", "Lpy/u;", "<init>", "()V", "", "M0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/moviedetailapi/bean/DubsInfoData;", "dubsInfoData", "N0", "(Lcom/transsion/moviedetailapi/bean/DubsInfoData;)V", "Landroid/view/LayoutInflater;", "inflater", "J0", "(Landroid/view/LayoutInflater;)Lpy/u;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewModel", "initListener", "retryLoadData", "initViewData", "l", "Lcom/transsion/moviedetailapi/bean/DubsInfoData;", "Lcom/transsnet/downloader/adapter/e;", "m", "Lcom/transsnet/downloader/adapter/e;", "adapter", "", "n", "J", "lastClickTime", "o", "Ljava/lang/String;", "curSubjectId", "", "p", "Z", "dialogStyle", "q", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadAudioTrackSelectDialog extends DownloadReDetectorBaseFragment<u> {

    /* renamed from: q  reason: collision with root package name */
    public static final a f70726q = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private DubsInfoData f70727l;

    /* renamed from: m  reason: collision with root package name */
    private e f70728m;

    /* renamed from: n  reason: collision with root package name */
    private long f70729n;

    /* renamed from: o  reason: collision with root package name */
    private String f70730o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f70731p = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadAudioTrackSelectDialog a(DubsInfoData dubsInfoData, boolean z10) {
            DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog = new DownloadAudioTrackSelectDialog();
            downloadAudioTrackSelectDialog.setArguments(d.b(TuplesKt.a("extra_dialog_style", Boolean.valueOf(z10))));
            downloadAudioTrackSelectDialog.N0(dubsInfoData);
            return downloadAudioTrackSelectDialog;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, View view) {
        downloadAudioTrackSelectDialog.M0();
    }

    /* access modifiers changed from: private */
    public static final void L0(DownloadAudioTrackSelectDialog downloadAudioTrackSelectDialog, e eVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        b0 g11;
        b0 o11;
        List<Object> data;
        List<Object> data2;
        DubsInfo dubsInfo;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (downloadAudioTrackSelectDialog.f70729n == 0 || System.currentTimeMillis() - downloadAudioTrackSelectDialog.f70729n > 1000) {
            downloadAudioTrackSelectDialog.f70729n = System.currentTimeMillis();
            e eVar2 = downloadAudioTrackSelectDialog.f70728m;
            if (!(eVar2 == null || (data = eVar2.getData()) == null)) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i12 = -1;
                        break;
                    } else if (Intrinsics.c(downloadAudioTrackSelectDialog.f70730o, ((DubsInfo) it.next()).getSubjectId())) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    e eVar3 = downloadAudioTrackSelectDialog.f70728m;
                    if (!(eVar3 == null || (data2 = eVar3.getData()) == null || (dubsInfo = (DubsInfo) data2.get(i12)) == null)) {
                        dubsInfo.setSelected(false);
                    }
                    e eVar4 = downloadAudioTrackSelectDialog.f70728m;
                    if (eVar4 != null) {
                        eVar4.notifyItemChanged(i12);
                    }
                }
            }
            DubsInfo dubsInfo2 = (DubsInfo) eVar.getItem(i11);
            downloadAudioTrackSelectDialog.f70730o = dubsInfo2.getSubjectId();
            dubsInfo2.setSelected(true);
            e eVar5 = downloadAudioTrackSelectDialog.f70728m;
            if (eVar5 != null) {
                eVar5.notifyItemChanged(i11);
            }
            DownloadResourcesDetectorViewModel s02 = downloadAudioTrackSelectDialog.s0();
            if (!(s02 == null || (o11 = s02.o()) == null)) {
                o11.q(dubsInfo2);
            }
            DownloadResourcesDetectorViewModel s03 = downloadAudioTrackSelectDialog.s0();
            if (!(s03 == null || (g11 = s03.g()) == null)) {
                g11.q(dubsInfo2.getSubjectId());
            }
            downloadAudioTrackSelectDialog.M0();
        }
    }

    private final void M0() {
        b0 p11;
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 != null && (p11 = s02.p()) != null) {
            p11.q(2);
        }
    }

    /* renamed from: J0 */
    public u getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        u c11 = u.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void N0(DubsInfoData dubsInfoData) {
        this.f70727l = dubsInfoData;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData() {
        String str;
        List<DubsInfo> dubs;
        b0 g11;
        RecyclerView.m mVar;
        a.C0299a.f(lg.a.f27369a, "premium_d", "DownloadAudioTrackSelectDialog --> initViewData()", false, 4, (Object) null);
        u uVar = (u) getMViewBinding();
        if (uVar != null) {
            if (!this.f70731p) {
                uVar.f76645b.setBackground(new DrawableCreator.Builder().setSolidColor(requireActivity().getResources().getColor(R$color.gray_dark_00)).build());
            }
            uVar.f76645b.getLayoutParams().height = o0();
            uVar.f76647d.setOnClickListener(new c(this));
            RecyclerView recyclerView = uVar.f76648e;
            Context context = getContext();
            if (context == null || !b.a(context)) {
                mVar = new NpaLinearLayoutManager(requireContext(), 1, false);
            } else {
                mVar = new NpaGridLayoutManager(requireContext(), 2);
            }
            recyclerView.setLayoutManager(mVar);
            RecyclerView recyclerView2 = uVar.f76648e;
            e eVar = new e();
            this.f70728m = eVar;
            eVar.w1(new d(this, eVar));
            recyclerView2.setAdapter(eVar);
        }
        DownloadResourcesDetectorViewModel s02 = s0();
        if (s02 == null || (g11 = s02.g()) == null) {
            str = null;
        } else {
            str = (String) g11.f();
        }
        this.f70730o = str;
        DubsInfoData dubsInfoData = this.f70727l;
        if (dubsInfoData != null && (dubs = dubsInfoData.getDubs()) != null) {
            Iterable<DubsInfo> iterable = dubs;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (DubsInfo dubsInfo : iterable) {
                dubsInfo.setSelected(Intrinsics.c(dubsInfo.getSubjectId(), str));
                arrayList.add(dubsInfo);
            }
            e eVar2 = this.f70728m;
            if (eVar2 != null) {
                eVar2.n1(arrayList);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("extra_dialog_style");
        } else {
            z10 = true;
        }
        this.f70731p = z10;
    }

    public void initListener() {
    }

    public void initViewModel() {
    }

    public void retryLoadData() {
    }
}
