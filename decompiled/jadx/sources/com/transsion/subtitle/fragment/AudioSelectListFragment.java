package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.os.d;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.R$string;
import fu.c;
import hu.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J!\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/transsion/subtitle/fragment/AudioSelectListFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/c;", "<init>", "()V", "", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "list", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "", "k0", "(Ljava/util/List;Lcom/transsion/baselib/db/download/DownloadBean;)V", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lfu/c;", "lazyLoadData", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lhu/b;", "callback", "j0", "(Lhu/b;)V", "", "g", "Ljava/util/List;", "dataList", "h", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lcom/transsion/subtitle/adapter/a;", "i", "Lcom/transsion/subtitle/adapter/a;", "listAdapter", "", "j", "I", "selectedPosition", "k", "Lhu/b;", "mCallback", "l", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AudioSelectListFragment extends SubtitleBaseFragment<c> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f66922l = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private List f66923g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private DownloadBean f66924h;

    /* renamed from: i  reason: collision with root package name */
    private com.transsion.subtitle.adapter.a f66925i;

    /* renamed from: j  reason: collision with root package name */
    private int f66926j = -1;

    /* renamed from: k  reason: collision with root package name */
    private b f66927k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AudioSelectListFragment a(List list, DownloadBean downloadBean, String str) {
            Intrinsics.h(list, "list");
            AudioSelectListFragment audioSelectListFragment = new AudioSelectListFragment();
            audioSelectListFragment.k0(list, downloadBean);
            audioSelectListFragment.setArguments(d.b(TuplesKt.a("KEY_PAGE_NAME", str)));
            return audioSelectListFragment;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(AudioSelectListFragment audioSelectListFragment, com.transsion.subtitle.adapter.a aVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        if (i11 != audioSelectListFragment.f66926j) {
            DubsInfo dubsInfo = (DubsInfo) audioSelectListFragment.f66923g.get(i11);
            int i12 = audioSelectListFragment.f66926j;
            if (i12 >= 0) {
                ((DubsInfo) audioSelectListFragment.f66923g.get(i12)).setSelected(false);
                baseQuickAdapter.notifyItemChanged(audioSelectListFragment.f66926j);
            }
            audioSelectListFragment.f66926j = i11;
            dubsInfo.setSelected(true);
            baseQuickAdapter.notifyItemChanged(i11);
            a.C0299a aVar2 = lg.a.f27369a;
            String tag = audioSelectListFragment.getTAG();
            Intrinsics.g(tag, "<get-TAG>(...)");
            String lanName = dubsInfo.getLanName();
            String lanCode = dubsInfo.getLanCode();
            aVar2.c(tag, "item select, " + lanName + ", code = " + lanCode, true);
            b bVar = audioSelectListFragment.f66927k;
            if (bVar != null) {
                bVar.h(dubsInfo);
            }
            b bVar2 = audioSelectListFragment.f66927k;
            if (bVar2 != null) {
                String string = aVar.getContext().getString(R$string.audio_switch_toast);
                Intrinsics.g(string, "getString(...)");
                bVar2.c(string);
            }
            audioSelectListFragment.a0();
        }
    }

    /* access modifiers changed from: private */
    public final void k0(List list, DownloadBean downloadBean) {
        this.f66924h = downloadBean;
        this.f66923g.clear();
        this.f66923g.addAll(list);
        int size = this.f66923g.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((DubsInfo) this.f66923g.get(i11)).isSelected()) {
                this.f66926j = i11;
                return;
            }
        }
    }

    /* renamed from: h0 */
    public c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        c c11 = c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        com.transsion.subtitle.adapter.a aVar = new com.transsion.subtitle.adapter.a(this.f66923g);
        aVar.w1(new a(this, aVar));
        this.f66925i = aVar;
        c cVar = (c) getMViewBinding();
        if (cVar != null && (recyclerView = cVar.f73099b) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f66925i);
        }
    }

    public final void j0(b bVar) {
        this.f66927k = bVar;
    }

    public void lazyLoadData() {
    }
}
