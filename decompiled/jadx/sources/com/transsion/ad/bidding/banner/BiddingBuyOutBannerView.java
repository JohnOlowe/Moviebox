package com.transsion.ad.bidding.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.strategy.i;
import com.transsion.ad.view.AdTagView;
import com.transsion.player.orplayer.g;
import di.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nR\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/ad/bidding/banner/BiddingBuyOutBannerView;", "Lcom/transsion/ad/bidding/base/AbsBiddingBuyOutView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "l", "()V", "Landroid/view/View;", "nonBannerRoot", "setMute", "(Landroid/view/View;)V", "setClick", "Landroid/widget/FrameLayout;", "getMediaContainer", "()Landroid/widget/FrameLayout;", "", "isShowVolumeIcon", "()Z", "", "getLogTag", "()Ljava/lang/String;", "showAd", "p", "Z", "isMute", "q", "Landroid/widget/FrameLayout;", "mediaContainer", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutBannerView extends AbsBiddingBuyOutView {

    /* renamed from: p  reason: collision with root package name */
    private boolean f51141p;

    /* renamed from: q  reason: collision with root package name */
    private FrameLayout f51142q;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingBuyOutBannerView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void l() {
        if (getAdPlans() == null) {
            a listener = getListener();
            if (listener != null) {
                listener.h(new TAdErrorCode(1103, "adPlans is null"), getMaxEcpmObject());
                return;
            }
            return;
        }
        View inflate = LayoutInflater.from(Utils.a()).inflate(R$layout.bidding_buy_out_banner_view, this, false);
        this.f51142q = (FrameLayout) inflate.findViewById(R$id.flAdContainer);
        setClick(inflate);
        setMute(inflate);
        AdTagView adTagView = (AdTagView) inflate.findViewById(R$id.adIcon);
        if (adTagView != null) {
            i.f51593a.a(adTagView);
        }
        showMedia();
        addView(inflate, new ViewGroup.LayoutParams(-1, -1));
    }

    /* access modifiers changed from: private */
    public static final Unit m(BiddingBuyOutBannerView biddingBuyOutBannerView, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutBannerView.onAdClick();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void n(BiddingBuyOutBannerView biddingBuyOutBannerView, AppCompatImageView appCompatImageView, View view) {
        g orPlayer = biddingBuyOutBannerView.getOrPlayer();
        if (orPlayer == null || !orPlayer.isMute()) {
            g orPlayer2 = biddingBuyOutBannerView.getOrPlayer();
            if (orPlayer2 != null) {
                orPlayer2.setMute(true);
            }
            appCompatImageView.setImageResource(R$mipmap.ad_volumeoff);
            return;
        }
        g orPlayer3 = biddingBuyOutBannerView.getOrPlayer();
        if (orPlayer3 != null) {
            orPlayer3.setMute(false);
        }
        appCompatImageView.setImageResource(R$mipmap.ad_volumeon);
    }

    private final void setClick(View view) {
        if (view != null) {
            view.setOnClickListener(new ti.g(0, new b(this), 1, (DefaultConstructorMarker) null));
        }
    }

    private final void setMute(View view) {
        AppCompatImageView appCompatImageView;
        int i11;
        if (view != null && (appCompatImageView = (AppCompatImageView) view.findViewById(R$id.mute)) != null) {
            if (this.f51141p) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            appCompatImageView.setVisibility(i11);
            appCompatImageView.setOnClickListener(new c(this, appCompatImageView));
        }
    }

    public String getLogTag() {
        return "ad_b";
    }

    public FrameLayout getMediaContainer() {
        return this.f51142q;
    }

    public boolean isShowVolumeIcon() {
        return true;
    }

    public final void showAd() {
        l();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingBuyOutBannerView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingBuyOutBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
    }
}
