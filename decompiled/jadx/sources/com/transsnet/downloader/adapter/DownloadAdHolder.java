package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.u0;
import cy.b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadAdHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "position", "Ln6/a;", "info", "", "c", "(ILn6/a;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadAdHolder extends BaseViewHolder implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final View f70523a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadAdHolder(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f70523a = view;
    }

    public void a(u0.b bVar) {
        u0.a.b(this, bVar);
    }

    public void b(int i11, a aVar) {
        u0.a.a(this, i11, aVar);
    }

    public void c(int i11, a aVar) {
        BiddingNativeManager biddingNativeManager;
        NativeWrapperAdView nativeWrapperAdView;
        if (aVar instanceof DownloadBean) {
            try {
                Result.Companion companion = Result.Companion;
                TAdditionalListener wrapNativeManager = ((DownloadBean) aVar).getWrapNativeManager();
                Unit unit = null;
                if (wrapNativeManager instanceof BiddingNativeManager) {
                    biddingNativeManager = (BiddingNativeManager) wrapNativeManager;
                } else {
                    biddingNativeManager = null;
                }
                if (!(biddingNativeManager == null || (nativeWrapperAdView = (NativeWrapperAdView) this.f70523a.findViewById(R$id.flRoot)) == null)) {
                    b bVar = b.f72870a;
                    Context context = nativeWrapperAdView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    nativeWrapperAdView.bindNativeView(biddingNativeManager, bVar.a(context, biddingNativeManager.getSceneId()), biddingNativeManager.n0());
                    unit = Unit.f74408a;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }
}
