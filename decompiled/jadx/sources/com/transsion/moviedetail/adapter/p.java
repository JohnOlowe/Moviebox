package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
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
import oh.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/transsion/moviedetail/adapter/p;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/DownloadItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/moviedetailapi/bean/Subject;", "movieDetailBean", "", "list", "<init>", "(Lcom/transsion/moviedetailapi/bean/Subject;Ljava/util/List;)V", "", "E1", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/DownloadItem;)V", "Lcom/transsion/baselib/db/download/VipInfo;", "vipInfo", "H1", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "", "F", "Ljava/lang/String;", "resourceId", "G", "Lcom/transsion/moviedetailapi/bean/Subject;", "D1", "()Lcom/transsion/moviedetailapi/bean/Subject;", "G1", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "mMovieDetailBean", "Lcom/transsnet/downloader/widget/DownloadView;", "H", "Lcom/transsnet/downloader/widget/DownloadView;", "downloadView", "I", "Lcom/transsion/baselib/db/download/VipInfo;", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class p extends BaseQuickAdapter {
    private String F;
    private Subject G;
    private DownloadView H;
    private VipInfo I;

    public p(Subject subject, List<DownloadItem> list) {
        super(R$layout.adapter_resource_detector_alone_layout, list);
        this.G = subject;
    }

    private final void E1() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        o oVar = new o(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, oVar);
    }

    /* access modifiers changed from: private */
    public static final Unit F1(p pVar, AddToDownloadEvent addToDownloadEvent) {
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            Iterator<Object> it = pVar.getData().iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (TextUtils.equals(((DownloadItem) it.next()).getResourceId(), addToDownloadEvent.getResourceId())) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                pVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        String str;
        long j11;
        long j12;
        Subject subject;
        Integer requireMemberType;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, WebConstants.FIELD_ITEM);
        int i11 = R$id.tvTitle;
        Integer resolution = downloadItem.getResolution();
        Subject subject2 = this.G;
        Boolean bool = null;
        if (subject2 != null) {
            str = subject2.getTitle();
        } else {
            str = null;
        }
        baseViewHolder.setText(i11, (CharSequence) resolution + "P " + str);
        Long size = downloadItem.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        Long duration = downloadItem.getDuration();
        if (duration != null) {
            j12 = duration.longValue();
        } else {
            j12 = 0;
        }
        String a11 = b.a(j11, 1);
        if (j12 > 0) {
            a11 = a11 + " · " + TimeUtilKt.n(j12 * 1000);
        }
        baseViewHolder.setText(R$id.tvSize, (CharSequence) a11);
        DownloadView downloadView = (DownloadView) baseViewHolder.getView(R$id.innerIvDownload);
        this.H = downloadView;
        if (downloadView != null) {
            downloadView.setPageFrom("subjectdetail");
        }
        String resourceId = downloadItem.getResourceId();
        this.F = resourceId;
        DownloadView downloadView2 = this.H;
        if (downloadView2 != null) {
            Subject subject3 = this.G;
            if (subject3 != null) {
                bool = Boolean.valueOf(subject3.isSeries());
            }
            DownloadView.setShowType$default(downloadView2, (String) null, resourceId, bool, false, 0, 24, (Object) null);
        }
        Subject subject4 = this.G;
        if ((subject4 == null || !subject4.isMusicType()) && ((subject = this.G) == null || !subject.isEduType())) {
            VipInfo vipInfo = this.I;
            if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(8);
            } else {
                ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(0);
            }
        } else {
            ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(8);
        }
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
