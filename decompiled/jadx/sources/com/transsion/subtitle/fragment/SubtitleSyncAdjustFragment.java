package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.b0;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.subtitle.helper.j;
import com.transsion.subtitle.view.SubtitleSyncAdjustView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import eu.a;
import fu.h;
import hu.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleSyncAdjustFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/h;", "<init>", "()V", "", "l0", "", "Leu/a;", "list", "n0", "(Ljava/util/List;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "j0", "(Landroid/view/LayoutInflater;)Lfu/h;", "initView", "", "hidden", "onHiddenChanged", "(Z)V", "lazyLoadData", "Lhu/b;", "mCallback", "m0", "(Lhu/b;)V", "Lcom/transsion/subtitle/helper/j;", "g", "Lcom/transsion/subtitle/helper/j;", "stHelper", "h", "ndHelper", "i", "Lhu/b;", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SubtitleSyncAdjustFragment extends SubtitleBaseFragment<h> {

    /* renamed from: g  reason: collision with root package name */
    private j f66995g;

    /* renamed from: h  reason: collision with root package name */
    private j f66996h;

    /* renamed from: i  reason: collision with root package name */
    private b f66997i;

    /* access modifiers changed from: private */
    public static final void k0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, View view) {
        b0 h11;
        SubtitleDownloadViewModel b02 = subtitleSyncAdjustFragment.b0();
        if (b02 != null && (h11 = b02.h()) != null) {
            h11.q("SELECT_SUBTITLE");
        }
    }

    private final void l0() {
        List<a> list;
        ArrayList arrayList = new ArrayList();
        b bVar = this.f66997i;
        if (bVar == null || (list = bVar.j()) == null) {
            list = CollectionsKt.l();
        }
        for (a aVar : list) {
            if (aVar.f()) {
                arrayList.add(aVar);
            }
        }
        n0(arrayList);
    }

    private final void n0(List list) {
        h hVar;
        SubtitleSyncAdjustView subtitleSyncAdjustView;
        h hVar2;
        SubtitleSyncAdjustView subtitleSyncAdjustView2;
        Space space;
        Space space2;
        SubtitleSyncAdjustView subtitleSyncAdjustView3;
        SubtitleSyncAdjustView subtitleSyncAdjustView4;
        SubtitleSyncAdjustView subtitleSyncAdjustView5;
        com.transsion.subtitle.a aVar = com.transsion.subtitle.a.f66886a;
        String simpleName = SubtitleSyncAdjustFragment.class.getSimpleName();
        int size = list.size();
        aVar.a(simpleName + " --> showSyncAdjustLayout() --> list.size = " + size);
        h hVar3 = (h) getMViewBinding();
        if (!(hVar3 == null || (subtitleSyncAdjustView5 = hVar3.f73140f) == null)) {
            subtitleSyncAdjustView5.setVisibility(8);
        }
        h hVar4 = (h) getMViewBinding();
        if (!(hVar4 == null || (subtitleSyncAdjustView4 = hVar4.f73139e) == null)) {
            subtitleSyncAdjustView4.setVisibility(8);
        }
        if (list.size() == 1) {
            a aVar2 = (a) list.get(0);
            h hVar5 = (h) getMViewBinding();
            if (!(hVar5 == null || (subtitleSyncAdjustView3 = hVar5.f73140f) == null)) {
                subtitleSyncAdjustView3.setVisibility(0);
                subtitleSyncAdjustView3.setTitle("");
                j jVar = this.f66995g;
                if (jVar != null) {
                    jVar.r(aVar2);
                }
                j jVar2 = this.f66995g;
                if (jVar2 != null) {
                    jVar2.q(new b0(this));
                }
            }
            h hVar6 = (h) getMViewBinding();
            if (hVar6 != null && (space2 = hVar6.f73137c) != null) {
                space2.setVisibility(8);
                return;
            }
            return;
        }
        h hVar7 = (h) getMViewBinding();
        if (!(hVar7 == null || (space = hVar7.f73137c) == null)) {
            space.setVisibility(0);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar3 = (a) it.next();
            if (!(!TextUtils.equals(aVar3.a(), "1st") || (hVar2 = (h) getMViewBinding()) == null || (subtitleSyncAdjustView2 = hVar2.f73140f) == null)) {
                subtitleSyncAdjustView2.setVisibility(0);
                String name = aVar3.b().getName();
                subtitleSyncAdjustView2.setTitle("1st " + name);
                j jVar3 = this.f66995g;
                if (jVar3 != null) {
                    jVar3.r(aVar3);
                }
                j jVar4 = this.f66995g;
                if (jVar4 != null) {
                    jVar4.q(new c0(this));
                }
            }
            if (!(!TextUtils.equals(aVar3.a(), "2nd") || (hVar = (h) getMViewBinding()) == null || (subtitleSyncAdjustView = hVar.f73139e) == null)) {
                subtitleSyncAdjustView.setVisibility(0);
                String name2 = aVar3.b().getName();
                subtitleSyncAdjustView.setTitle("2nd " + name2);
                j jVar5 = this.f66996h;
                if (jVar5 != null) {
                    jVar5.r(aVar3);
                }
                j jVar6 = this.f66996h;
                if (jVar6 != null) {
                    jVar6.q(new d0(this));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, a aVar, long j11) {
        b bVar = subtitleSyncAdjustFragment.f66997i;
        if (bVar != null) {
            bVar.d(aVar, j11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, a aVar, long j11) {
        b bVar = subtitleSyncAdjustFragment.f66997i;
        if (bVar != null) {
            bVar.d(aVar, j11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit q0(SubtitleSyncAdjustFragment subtitleSyncAdjustFragment, a aVar, long j11) {
        b bVar = subtitleSyncAdjustFragment.f66997i;
        if (bVar != null) {
            bVar.d(aVar, j11);
        }
        return Unit.f74408a;
    }

    public void initView(View view, Bundle bundle) {
        SubtitleSyncAdjustView subtitleSyncAdjustView;
        SubtitleSyncAdjustView subtitleSyncAdjustView2;
        AppCompatImageView appCompatImageView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (appCompatImageView = hVar.f73136b) == null)) {
            appCompatImageView.setOnClickListener(new a0(this));
        }
        h hVar2 = (h) getMViewBinding();
        if (hVar2 != null) {
            subtitleSyncAdjustView = hVar2.f73140f;
        } else {
            subtitleSyncAdjustView = null;
        }
        j jVar = new j(subtitleSyncAdjustView);
        jVar.o((Function2) null);
        this.f66995g = jVar;
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null) {
            subtitleSyncAdjustView2 = hVar3.f73139e;
        } else {
            subtitleSyncAdjustView2 = null;
        }
        j jVar2 = new j(subtitleSyncAdjustView2);
        jVar2.o((Function2) null);
        this.f66996h = jVar2;
    }

    /* renamed from: j0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
        l0();
    }

    public final void m0(b bVar) {
        this.f66997i = bVar;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            l0();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        e0("dialog_subtitle_sync_adjust");
    }
}
