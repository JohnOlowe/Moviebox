package com.transsion.wrapperad.activate.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import ej.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import zx.b;
import zx.e;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsion/wrapperad/activate/ui/LongVodActivateAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "destroy", "()V", "Lcom/transsion/ad/ps/activate/PsActivateBean;", "activateAd", "Lcom/transsion/wrapperad/activate/ui/LongVodActivateDialog;", "longVodActivateDialog", "Lzx/e;", "listener", "showAd", "(Lcom/transsion/ad/ps/activate/PsActivateBean;Lcom/transsion/wrapperad/activate/ui/LongVodActivateDialog;Lzx/e;)V", "a", "Lzx/e;", "", "b", "Ljava/util/List;", "activateList", "c", "Lcom/transsion/ad/ps/activate/PsActivateBean;", "clickActivateBean", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LongVodActivateAdView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private e f70247a;

    /* renamed from: b  reason: collision with root package name */
    private final List f70248b;

    /* renamed from: c  reason: collision with root package name */
    private PsActivateBean f70249c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodActivateAdView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void c(TextView textView, LongVodActivateAdView longVodActivateAdView, LongVodActivateDialog longVodActivateDialog, e eVar, View view, View view2) {
        ImageView imageView;
        PsActivateBean b11 = PSActivateManager.f51529a.b();
        if (b11 != null) {
            longVodActivateAdView.showAd(b11, longVodActivateDialog, eVar);
            return;
        }
        a.C0299a.g(a.f27369a, "LongVodActivateAdView --> showAd() --> 没有广告了", false, 2, (Object) null);
        if (!(view == null || (imageView = (ImageView) view.findViewById(R$id.ivRefresh)) == null)) {
            imageView.setVisibility(8);
        }
        textView.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public static final void d(TextView textView, PsActivateBean psActivateBean, e eVar, LongVodActivateAdView longVodActivateAdView, LongVodActivateDialog longVodActivateDialog, View view) {
        if (ti.e.f63655a.b(textView.getContext(), psActivateBean.getPackageName())) {
            eVar.a(true);
        } else {
            eVar.a(false);
        }
        longVodActivateAdView.f70249c = psActivateBean;
        if (longVodActivateDialog != null) {
            longVodActivateDialog.q0(MRAIDPresenter.OPEN, psActivateBean.getPackageName());
        }
    }

    public final void showAd(PsActivateBean psActivateBean, LongVodActivateDialog longVodActivateDialog, e eVar) {
        View view;
        Intrinsics.h(psActivateBean, "activateAd");
        Intrinsics.h(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70247a = eVar;
        this.f70248b.add(psActivateBean);
        a.C0299a aVar = a.f27369a;
        a.C0299a.g(aVar, "LongVodActivateAdView --> showAd() --> " + psActivateBean, false, 2, (Object) null);
        if (TextUtils.isEmpty(psActivateBean.getShowContent())) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.long_vod_activate_ad_view_style_1_layout, (ViewGroup) null);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.long_vod_activate_ad_view_style_2_layout, (ViewGroup) null);
        }
        removeAllViews();
        addView(view);
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R$id.activateAdImage);
        if (appCompatImageView != null) {
            f.a aVar2 = f.f61182a;
            Context context = appCompatImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar2.m(context).g(psActivateBean.getShowContent()).d(appCompatImageView);
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(R$id.activateAdIcon);
        if (appCompatImageView2 != null) {
            f.a aVar3 = f.f61182a;
            Context context2 = appCompatImageView2.getContext();
            Intrinsics.g(context2, "getContext(...)");
            aVar3.m(context2).g(psActivateBean.getIconUrl()).d(appCompatImageView2);
        }
        TextView textView = (TextView) view.findViewById(R$id.activateAdTitle);
        if (textView != null) {
            textView.setText(psActivateBean.getAppName());
        }
        TextView textView2 = (TextView) view.findViewById(R$id.activateAdDescription);
        if (textView2 != null) {
            textView2.setText(psActivateBean.getSimpleDescription());
        }
        TextView textView3 = (TextView) view.findViewById(R$id.tvTryMore);
        if (textView3 != null) {
            textView3.setOnClickListener(new zx.a(textView3, this, longVodActivateDialog, eVar, view));
        }
        TextView textView4 = (TextView) view.findViewById(R$id.activateAdBtn);
        if (textView4 != null) {
            textView4.setText(psActivateBean.getButtonText());
            textView4.setOnClickListener(new b(textView4, psActivateBean, eVar, this, longVodActivateDialog));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodActivateAdView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodActivateAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f70248b = new ArrayList();
    }

    public final void destroy() {
    }
}
