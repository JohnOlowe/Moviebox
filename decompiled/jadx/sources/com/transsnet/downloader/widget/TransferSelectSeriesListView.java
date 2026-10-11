package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.x0;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import lg.a;
import py.l1;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0016\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002XD¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104¨\u00065"}, d2 = {"Lcom/transsnet/downloader/widget/TransferSelectSeriesListView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "i", "()V", "f", "k", "Lcom/transsion/baselib/db/download/DownloadBean;", "data", "Landroid/view/View;", "view", "position", "o", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "curSeriesCollection", "", "n", "(Lcom/transsion/baselib/db/download/DownloadBean;)Z", "setDataList", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "show", "setVisibilityWitchAnima", "(Z)V", "", "a", "Ljava/lang/String;", "TAG", "Lpy/l1;", "b", "Lpy/l1;", "viewBinding", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "c", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Lcom/transsnet/downloader/adapter/x0;", "d", "Lcom/transsnet/downloader/adapter/x0;", "transferSelectAdapter", "e", "I", "transferTabIndex", "Lcom/transsion/baselib/db/download/DownloadBean;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class TransferSelectSeriesListView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f72124a;

    /* renamed from: b  reason: collision with root package name */
    private final l1 f72125b;

    /* renamed from: c  reason: collision with root package name */
    private final DownloadViewModel f72126c;

    /* renamed from: d  reason: collision with root package name */
    private x0 f72127d;

    /* renamed from: e  reason: collision with root package name */
    private int f72128e;

    /* renamed from: f  reason: collision with root package name */
    private DownloadBean f72129f;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72130a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72130a = function1;
        }

        public final Function a() {
            return this.f72130a;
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
            this.f72130a.invoke(obj);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TransferSelectSeriesListView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void f() {
        this.f72125b.f76553c.setOnClickListener(new q0(this));
        this.f72125b.f76556f.setOnClickListener(new r0(this));
    }

    /* access modifiers changed from: private */
    public static final void g(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        c.g(transferSelectSeriesListView);
    }

    /* access modifiers changed from: private */
    public static final void h(TransferSelectSeriesListView transferSelectSeriesListView, View view) {
        c.g(transferSelectSeriesListView);
    }

    private final void i() {
        RecyclerView recyclerView = this.f72125b.f76554d;
        recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
        x0 x0Var = new x0(new ArrayList());
        this.f72127d = x0Var;
        x0Var.w1(new s0(this));
        recyclerView.setAdapter(x0Var);
    }

    /* access modifiers changed from: private */
    public static final void j(TransferSelectSeriesListView transferSelectSeriesListView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DownloadBean downloadBean;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof DownloadBean) {
            downloadBean = (DownloadBean) item;
        } else {
            downloadBean = null;
        }
        transferSelectSeriesListView.o(downloadBean, view, i11);
    }

    private final void k() {
        b0 b02 = this.f72126c.b0();
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        b02.j((FragmentActivity) context, new a(new t0(this)));
        b0 k02 = this.f72126c.k0();
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        k02.j((FragmentActivity) context2, new a(new u0(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit l(TransferSelectSeriesListView transferSelectSeriesListView, DownloadBean downloadBean) {
        transferSelectSeriesListView.f72129f = downloadBean;
        Intrinsics.e(downloadBean);
        transferSelectSeriesListView.setDataList(downloadBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m(TransferSelectSeriesListView transferSelectSeriesListView, Integer num) {
        Intrinsics.e(num);
        transferSelectSeriesListView.f72128e = num.intValue();
        return Unit.f74408a;
    }

    private final boolean n(DownloadBean downloadBean) {
        List<DownloadBean> seriesList;
        boolean z10 = true;
        if (!(downloadBean == null || (seriesList = downloadBean.getSeriesList()) == null)) {
            for (DownloadBean isCheck : seriesList) {
                if (!isCheck.isCheck()) {
                    z10 = false;
                }
            }
        }
        return z10;
    }

    private final void o(DownloadBean downloadBean, View view, int i11) {
        List list;
        String str;
        List<DownloadBean> seriesList;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 500)) {
            this.f72126c.a0().q(TransferBottomToolsView.STATUS_SEND);
            b0 f02 = this.f72126c.f0(this.f72128e);
            if (f02 == null || (list = (List) f02.f()) == null) {
                list = new ArrayList();
            }
            DownloadBean downloadBean2 = null;
            boolean z10 = true;
            if (downloadBean == null || !downloadBean.isCheck()) {
                DownloadBean downloadBean3 = this.f72129f;
                if (downloadBean3 != null) {
                    downloadBean3.setCheck(true);
                }
                if (downloadBean != null) {
                    downloadBean.setCheck(true);
                }
                if (downloadBean != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        String subjectId = ((DownloadBean) next).getSubjectId();
                        DownloadBean downloadBean4 = this.f72129f;
                        if (downloadBean4 != null) {
                            str = downloadBean4.getSubjectId();
                        } else {
                            str = null;
                        }
                        if (Intrinsics.c(subjectId, str)) {
                            downloadBean2 = next;
                            break;
                        }
                    }
                    if (downloadBean2 == null) {
                        a.C0299a.f(lg.a.f27369a, this.f72124a, "onItemCheckClick 当前不在livedata中", false, 4, (Object) null);
                        DownloadBean downloadBean5 = this.f72129f;
                        if (downloadBean5 != null) {
                            list.add(downloadBean5);
                        }
                    }
                    DownloadBean downloadBean6 = this.f72129f;
                    if (downloadBean6 != null) {
                        downloadBean6.setSeriesAllCheck(n(downloadBean6));
                    }
                    b0 f03 = this.f72126c.f0(this.f72128e);
                    if (f03 != null) {
                        f03.q(list);
                    }
                }
            } else {
                downloadBean.setCheck(false);
                DownloadBean downloadBean7 = this.f72129f;
                if (!(downloadBean7 == null || (seriesList = downloadBean7.getSeriesList()) == null)) {
                    Iterator it2 = seriesList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((DownloadBean) next2).isCheck()) {
                            downloadBean2 = next2;
                            break;
                        }
                    }
                    if (downloadBean2 != null) {
                        z10 = false;
                    }
                }
                DownloadBean downloadBean8 = this.f72129f;
                if (downloadBean8 != null) {
                    downloadBean8.setSeriesAllCheck(false);
                }
                if (z10) {
                    DownloadBean downloadBean9 = this.f72129f;
                    if (downloadBean9 != null) {
                        downloadBean9.setCheck(false);
                    }
                    a.C0299a.f(lg.a.f27369a, this.f72124a, "onItemCheckClick 所有都被取消，移除整个数据", false, 4, (Object) null);
                    TypeIntrinsics.a(list).remove(this.f72129f);
                    b0 f04 = this.f72126c.f0(this.f72128e);
                    if (f04 != null) {
                        f04.q(list);
                    }
                }
            }
            a.C0299a.f(lg.a.f27369a, this.f72124a, "onItemCheckClick selectedList size:" + list.size(), false, 4, (Object) null);
            this.f72126c.i0().q(this.f72129f);
            this.f72126c.h0().q(Integer.valueOf(DownloadUtil.f2283a.w(list)));
            x0 x0Var = this.f72127d;
            if (x0Var != null) {
                x0Var.notifyItemChanged(i11, downloadBean);
            }
        }
    }

    private final void setDataList(DownloadBean downloadBean) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f72124a;
        int size = downloadBean.getSeriesList().size();
        a.C0299a.f(aVar, str, "setDataList size:" + size, false, 4, (Object) null);
        this.f72125b.f76555e.setText(downloadBean.getTitleName());
        x0 x0Var = this.f72127d;
        if (x0Var != null) {
            x0Var.n1(downloadBean.getSeriesList());
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TransferSelectSeriesListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransferSelectSeriesListView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f72124a = "TransferSelect-series";
        View.inflate(getContext(), R$layout.view_transfer_series_list, this);
        l1 a11 = l1.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72125b = a11;
        Context context2 = getContext();
        Intrinsics.f(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f72126c = (DownloadViewModel) new v0((y0) (FragmentActivity) context2).a(DownloadViewModel.class);
        setBackgroundResource(R$color.black_50);
        i();
        f();
        k();
    }

    public final void setVisibilityWitchAnima(boolean z10) {
    }
}
