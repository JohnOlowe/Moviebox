package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.util.c;
import com.transsnet.downloader.R$layout;
import ig.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import py.v0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadGridTabView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "Lcom/transsnet/downloader/widget/e;", "item", "", "b", "(ILcom/transsnet/downloader/widget/e;)V", "Lkotlin/Function2;", "callback", "setItemClickCallback", "(Lkotlin/jvm/functions/Function2;)V", "", "dataList", "setDataList", "(Ljava/util/List;)V", "Lpy/v0;", "a", "Lpy/v0;", "viewBinding", "Lcom/transsnet/downloader/widget/d;", "Lcom/transsnet/downloader/widget/d;", "mAdapter", "c", "I", "curIndex", "d", "Lkotlin/jvm/functions/Function2;", "itemClickCallback", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadGridTabView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final v0 f72065a;

    /* renamed from: b  reason: collision with root package name */
    private d f72066b;

    /* renamed from: c  reason: collision with root package name */
    private int f72067c;

    /* renamed from: d  reason: collision with root package name */
    private Function2 f72068d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadGridTabView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void b(int i11, e eVar) {
        int size = this.f72066b.getData().size();
        int i12 = this.f72067c;
        if (size > i12) {
            ((e) this.f72066b.getItem(i12)).c(false);
            this.f72066b.notifyItemChanged(this.f72067c, Boolean.FALSE);
        }
        if (this.f72066b.getData().size() > i11) {
            this.f72067c = i11;
            eVar.c(true);
            this.f72066b.notifyItemChanged(i11, Boolean.TRUE);
        }
        Function2 function2 = this.f72068d;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i11), eVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(d dVar, DownloadGridTabView downloadGridTabView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c.f52699a.a(view.getId(), 500)) {
            downloadGridTabView.b(i11, (e) dVar.getItem(i11));
        }
    }

    public final void setDataList(List<e> list) {
        Intrinsics.h(list, "dataList");
        Iterator<e> it = list.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (it.next().b()) {
                break;
            } else {
                i11++;
            }
        }
        this.f72067c = i11;
        if (i11 < 0) {
            this.f72067c = 0;
        }
        this.f72066b.n1(list);
    }

    public final void setItemClickCallback(Function2<? super Integer, ? super e, Unit> function2) {
        Intrinsics.h(function2, "callback");
        this.f72068d = function2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadGridTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadGridTabView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.layout_download_grid_tab, this);
        v0 a11 = v0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72065a = a11;
        d dVar = new d();
        dVar.w1(new f(dVar, this));
        this.f72066b = dVar;
        RecyclerView recyclerView = a11.f76664b;
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 4));
        recyclerView.addItemDecoration(new a(dk.a.b(8), dk.a.b(8), 0, 0));
        recyclerView.setAdapter(this.f72066b);
    }
}
