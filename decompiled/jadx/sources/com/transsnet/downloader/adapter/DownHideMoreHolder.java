package com.transsnet.downloader.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/transsnet/downloader/adapter/DownHideMoreHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/adapter/u0;", "Landroid/view/View;", "view", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "<init>", "(Landroid/view/View;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "", "position", "Ln6/a;", "item", "", "c", "(ILn6/a;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownHideMoreHolder extends BaseViewHolder implements u0 {

    /* renamed from: a  reason: collision with root package name */
    private final View f70520a;

    /* renamed from: b  reason: collision with root package name */
    private final BiddingNativeManager f70521b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownHideMoreHolder(View view, BiddingNativeManager biddingNativeManager) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.f70520a = view;
        this.f70521b = biddingNativeManager;
    }

    /* access modifiers changed from: private */
    public static final void g(DownHideMoreHolder downHideMoreHolder, View view) {
        DownloadListManager.a aVar = DownloadListManager.f2287m;
        DownloadListManager.I(aVar.a(), !aVar.a().V(), false, downHideMoreHolder.f70521b, 2, (Object) null);
    }

    public void a(u0.b bVar) {
        u0.a.b(this, bVar);
    }

    public void b(int i11, a aVar) {
        u0.a.a(this, i11, aVar);
    }

    public void c(int i11, a aVar) {
        Drawable drawable;
        if (aVar instanceof DownloadBean) {
            ImageView imageView = (ImageView) getView(R$id.iv_hide_more);
            DownloadBean downloadBean = (DownloadBean) aVar;
            ((TextView) getView(R$id.tv_title)).setText(downloadBean.getName());
            if (downloadBean.isMore()) {
                drawable = b.getDrawable(imageView.getContext(), R$mipmap.libui_ic_down_more);
            } else {
                drawable = b.getDrawable(imageView.getContext(), R$mipmap.libui_ic_up_hide);
            }
            imageView.setImageDrawable(drawable);
            this.f70520a.setOnClickListener(new b(this));
        }
    }
}
