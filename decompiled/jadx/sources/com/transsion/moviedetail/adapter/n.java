package com.transsion.moviedetail.adapter;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetail.R$id;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.SubjectType;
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

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/transsion/moviedetail/adapter/n;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/moviedetailapi/DownloadItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "title", "duration", "", "list", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "", "J1", "()V", "holder", "item", "I1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/DownloadItem;)Ljava/lang/String;", "H1", "(I)Ljava/lang/String;", "position", "D1", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/moviedetailapi/DownloadItem;)V", "Lcom/transsion/baselib/db/download/VipInfo;", "vipInfo", "M1", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "L1", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "F", "Ljava/lang/String;", "G1", "()Ljava/lang/String;", "G", "E1", "H", "Ljava/util/List;", "F1", "()Ljava/util/List;", "I", "Ljava/lang/Integer;", "", "J", "Z", "isAudio", "K", "Lcom/transsion/baselib/db/download/VipInfo;", "L", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class n extends BaseQuickAdapter {
    private final String F;
    private final String G;
    private final List<DownloadItem> H;
    private final Integer I;
    private final boolean J;
    private VipInfo K;
    private Subject L;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(String str, String str2, List<DownloadItem> list, Integer num) {
        super(R$layout.adapter_resource_detector_collection_layout, list);
        boolean z10;
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(list, "list");
        this.F = str;
        this.G = str2;
        this.H = list;
        this.I = num;
        int value = SubjectType.AUDIO.getValue();
        if (num != null && num.intValue() == value) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.J = z10;
    }

    private final String D1(int i11) {
        if (i11 >= 10) {
            return String.valueOf(i11);
        }
        return "0" + i11;
    }

    private final String H1(int i11) {
        if (this.J) {
            String D1 = D1(i11);
            return "Chapter " + D1;
        }
        String D12 = D1(i11);
        return "Episode " + D12;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0066  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String I1(com.chad.library.adapter.base.viewholder.BaseViewHolder r5, com.transsion.moviedetailapi.DownloadItem r6) {
        /*
            r4 = this;
            int r5 = r6.getEp()
            r0 = 0
            java.lang.String r1 = ""
            if (r5 > 0) goto L_0x002d
            int r5 = r6.getSe()
            if (r5 <= 0) goto L_0x0010
            goto L_0x002d
        L_0x0010:
            java.lang.Integer r5 = r6.getEpse()
            if (r5 == 0) goto L_0x001b
            int r5 = r5.intValue()
            goto L_0x001c
        L_0x001b:
            r5 = r0
        L_0x001c:
            if (r5 <= 0) goto L_0x0074
            java.lang.Integer r5 = r6.getEpse()
            if (r5 == 0) goto L_0x0028
            int r0 = r5.intValue()
        L_0x0028:
            java.lang.String r1 = r4.H1(r0)
            goto L_0x0074
        L_0x002d:
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x0050 }
            java.text.DecimalFormat r5 = new java.text.DecimalFormat     // Catch:{ all -> 0x0050 }
            java.lang.String r2 = "00"
            r5.<init>(r2)     // Catch:{ all -> 0x0050 }
            int r2 = r6.getEp()     // Catch:{ all -> 0x0050 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0050 }
            java.lang.String r5 = r5.format(r2)     // Catch:{ all -> 0x0050 }
            java.lang.String r2 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r2)     // Catch:{ all -> 0x0050 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x004e }
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x004e }
            goto L_0x005e
        L_0x004e:
            r1 = move-exception
            goto L_0x0054
        L_0x0050:
            r5 = move-exception
            r3 = r1
            r1 = r5
            r5 = r3
        L_0x0054:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.a(r1)
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)
        L_0x005e:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r1)
            if (r1 != 0) goto L_0x0066
            r1 = r5
            goto L_0x0074
        L_0x0066:
            java.lang.Integer r5 = r6.getEpse()
            if (r5 == 0) goto L_0x0070
            int r0 = r5.intValue()
        L_0x0070:
            java.lang.String r1 = r4.H1(r0)
        L_0x0074:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetail.adapter.n.I1(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.moviedetailapi.DownloadItem):java.lang.String");
    }

    private final void J1() {
        Context context = getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        m mVar = new m(this);
        FlowEventBus flowEventBus = (FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        flowEventBus.observeEvent((AppCompatActivity) context, name, Lifecycle.State.CREATED, y0.c().d(), false, mVar);
    }

    /* access modifiers changed from: private */
    public static final Unit K1(n nVar, AddToDownloadEvent addToDownloadEvent) {
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            Iterator<Object> it = nVar.getData().iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                DownloadItem downloadItem = (DownloadItem) it.next();
                if (!TextUtils.isEmpty(addToDownloadEvent.getResourceId()) && TextUtils.equals(downloadItem.getResourceId(), addToDownloadEvent.getResourceId())) {
                    break;
                }
                i11++;
            }
            if (i11 >= 0) {
                nVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, DownloadItem downloadItem) {
        long j11;
        Subject subject;
        Integer requireMemberType;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(downloadItem, WebConstants.FIELD_ITEM);
        a.C0299a aVar = a.f27369a;
        int layoutPosition = baseViewHolder.getLayoutPosition();
        String name = downloadItem.getName();
        a.C0299a.g(aVar, "ResourceDetectorCollectionAdapter " + layoutPosition + "  " + name, false, 2, (Object) null);
        ((Group) baseViewHolder.getView(R$id.group)).setVisibility(0);
        baseViewHolder.setGone(R$id.tvAll, true);
        baseViewHolder.setText(R$id.tvTitle, (CharSequence) I1(baseViewHolder, downloadItem));
        int i11 = R$id.tvSize;
        Long size = downloadItem.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        baseViewHolder.setText(i11, (CharSequence) b.a(j11, 1));
        DownloadView.setShowType$default((DownloadView) baseViewHolder.getView(R$id.innerIvDownload), (String) null, downloadItem.getResourceId(), Boolean.FALSE, false, 0, 16, (Object) null);
        Subject subject2 = this.L;
        if ((subject2 == null || !subject2.isMusicType()) && ((subject = this.L) == null || subject.isEduType())) {
            VipInfo vipInfo = this.K;
            if (vipInfo == null || (requireMemberType = vipInfo.getRequireMemberType()) == null || requireMemberType.intValue() != 1) {
                ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(8);
            } else {
                ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(0);
            }
        } else {
            ((AppCompatImageView) baseViewHolder.getView(R$id.vipIcon)).setVisibility(8);
        }
    }

    public final String E1() {
        return this.G;
    }

    public final List<DownloadItem> F1() {
        return this.H;
    }

    public final String G1() {
        return this.F;
    }

    public final void L1(Subject subject) {
        this.L = subject;
    }

    public final void M1(VipInfo vipInfo) {
        this.K = vipInfo;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.h(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        J1();
    }
}
