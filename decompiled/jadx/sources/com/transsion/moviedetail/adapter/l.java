package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/transsion/moviedetail/adapter/l;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/bean/ResourceDetectors;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "list", "<init>", "(Lcom/transsion/moviedetailapi/bean/Subject;Ljava/util/List;)V", "", "E1", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/bean/ResourceDetectors;)V", "Lcom/transsion/baselib/db/download/VipInfo;", "vipInfo", "H1", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "", "F", "Ljava/lang/String;", "resourceId", "G", "Lcom/transsion/moviedetailapi/bean/Subject;", "D1", "()Lcom/transsion/moviedetailapi/bean/Subject;", "G1", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "mMovieDetailBean", "Lcom/transsnet/downloader/widget/DownloadView;", "H", "Lcom/transsnet/downloader/widget/DownloadView;", "downloadView", "I", "Lcom/transsion/baselib/db/download/VipInfo;", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class l extends BaseQuickAdapter {
    private String F;
    private Subject G;
    private DownloadView H;
    private VipInfo I;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(Subject subject, List<ResourceDetectors> list) {
        super(R$layout.adapter_resource_detector_alone_layout, list);
        Intrinsics.h(list, "list");
        this.G = subject;
    }

    private final void E1() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        k kVar = new k(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, kVar);
    }

    /* access modifiers changed from: private */
    public static final Unit F1(l lVar, AddToDownloadEvent addToDownloadEvent) {
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            Iterator<Object> it = lVar.getData().iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (TextUtils.equals(((ResourceDetectors) it.next()).getResourceId(), addToDownloadEvent.getResourceId())) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                lVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0073, code lost:
        if (r12.setText(com.transsion.moviedetail.R$id.tvSize, (java.lang.CharSequence) oh.b.a(r3, 1) + " · " + com.transsion.baseui.util.TimeUtilKt.n(((long) r0) * 1000)) == null) goto L_0x0075;
     */
    /* renamed from: C1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r12, com.transsion.moviedetailapi.bean.ResourceDetectors r13) {
        /*
            r11 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            int r0 = com.transsion.moviedetail.R$id.tvTitle
            com.transsion.moviedetailapi.bean.Subject r1 = r11.G
            r2 = 0
            if (r1 == 0) goto L_0x0016
            java.lang.String r1 = r1.getTitle()
            goto L_0x0017
        L_0x0016:
            r1 = r2
        L_0x0017:
            r12.setText((int) r0, (java.lang.CharSequence) r1)
            java.lang.Integer r0 = r13.getType()
            r3 = 0
            if (r0 != 0) goto L_0x0023
            goto L_0x0034
        L_0x0023:
            int r0 = r0.intValue()
            if (r0 != 0) goto L_0x0034
            java.lang.Long r0 = r13.getTotalSize()
            if (r0 == 0) goto L_0x003e
            long r3 = r0.longValue()
            goto L_0x003e
        L_0x0034:
            java.lang.Long r0 = r13.getFirstSize()
            if (r0 == 0) goto L_0x003e
            long r3 = r0.longValue()
        L_0x003e:
            com.transsion.moviedetailapi.bean.Subject r0 = r11.G
            r1 = 1
            if (r0 == 0) goto L_0x0075
            java.lang.Integer r0 = r0.getDurationSeconds()
            if (r0 == 0) goto L_0x0075
            int r0 = r0.intValue()
            int r5 = com.transsion.moviedetail.R$id.tvSize
            java.lang.String r6 = oh.b.a(r3, r1)
            long r7 = (long) r0
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r9
            java.lang.String r0 = com.transsion.baseui.util.TimeUtilKt.n(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = " · "
            r7.append(r6)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            com.chad.library.adapter.base.viewholder.BaseViewHolder r0 = r12.setText((int) r5, (java.lang.CharSequence) r0)
            if (r0 != 0) goto L_0x007e
        L_0x0075:
            int r0 = com.transsion.moviedetail.R$id.tvSize
            java.lang.String r3 = oh.b.a(r3, r1)
            r12.setText((int) r0, (java.lang.CharSequence) r3)
        L_0x007e:
            int r0 = com.transsion.moviedetail.R$id.innerIvDownload
            android.view.View r0 = r12.getView(r0)
            com.transsnet.downloader.widget.DownloadView r0 = (com.transsnet.downloader.widget.DownloadView) r0
            r11.H = r0
            if (r0 == 0) goto L_0x008f
            java.lang.String r3 = "subjectdetail"
            r0.setPageFrom(r3)
        L_0x008f:
            java.lang.String r13 = r13.getResourceId()
            r11.F = r13
            com.transsnet.downloader.widget.DownloadView r3 = r11.H
            if (r3 == 0) goto L_0x00bb
            com.transsion.moviedetailapi.bean.Subject r13 = r11.G
            if (r13 == 0) goto L_0x00a3
            java.lang.String r13 = r13.getSubjectId()
            r4 = r13
            goto L_0x00a4
        L_0x00a3:
            r4 = r2
        L_0x00a4:
            java.lang.String r5 = r11.F
            com.transsion.moviedetailapi.bean.Subject r13 = r11.G
            if (r13 == 0) goto L_0x00b2
            boolean r13 = r13.isSeries()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)
        L_0x00b2:
            r6 = r2
            r9 = 24
            r10 = 0
            r7 = 0
            r8 = 0
            com.transsnet.downloader.widget.DownloadView.setShowType$default(r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x00bb:
            com.transsion.moviedetailapi.bean.Subject r13 = r11.G
            r0 = 8
            if (r13 == 0) goto L_0x00c8
            boolean r13 = r13.isMusicType()
            if (r13 != r1) goto L_0x00c8
            goto L_0x00d2
        L_0x00c8:
            com.transsion.moviedetailapi.bean.Subject r13 = r11.G
            if (r13 == 0) goto L_0x00de
            boolean r13 = r13.isEduType()
            if (r13 != r1) goto L_0x00de
        L_0x00d2:
            int r13 = com.transsion.moviedetail.R$id.vipIcon
            android.view.View r12 = r12.getView(r13)
            androidx.appcompat.widget.AppCompatImageView r12 = (androidx.appcompat.widget.AppCompatImageView) r12
            r12.setVisibility(r0)
            goto L_0x0107
        L_0x00de:
            com.transsion.baselib.db.download.VipInfo r13 = r11.I
            if (r13 == 0) goto L_0x00fc
            java.lang.Integer r13 = r13.getRequireMemberType()
            if (r13 != 0) goto L_0x00e9
            goto L_0x00fc
        L_0x00e9:
            int r13 = r13.intValue()
            if (r13 != r1) goto L_0x00fc
            int r13 = com.transsion.moviedetail.R$id.vipIcon
            android.view.View r12 = r12.getView(r13)
            androidx.appcompat.widget.AppCompatImageView r12 = (androidx.appcompat.widget.AppCompatImageView) r12
            r13 = 0
            r12.setVisibility(r13)
            goto L_0x0107
        L_0x00fc:
            int r13 = com.transsion.moviedetail.R$id.vipIcon
            android.view.View r12 = r12.getView(r13)
            androidx.appcompat.widget.AppCompatImageView r12 = (androidx.appcompat.widget.AppCompatImageView) r12
            r12.setVisibility(r0)
        L_0x0107:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.adapter.l.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.moviedetailapi.bean.ResourceDetectors):void");
    }

    public final Subject D1() {
        return this.G;
    }

    public final void G1(Subject subject) {
        this.G = subject;
    }

    public final void H1(VipInfo vipInfo) {
        this.I = vipInfo;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        E1();
    }
}
