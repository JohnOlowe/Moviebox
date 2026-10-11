package com.transsion.ad.view.native_ad;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Transformation;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.strategy.i;
import com.transsion.ad.view.AdTagView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import ti.g;
import wi.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/ad/view/native_ad/BiddingBuyOutNativeView;", "Lcom/transsion/ad/bidding/base/AbsBiddingBuyOutView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/FrameLayout;", "getMediaContainer", "()Landroid/widget/FrameLayout;", "getVolumeContainer", "", "isShowVolumeIcon", "()Z", "", "getLogTag", "()Ljava/lang/String;", "Lcom/transsion/ad/bidding/base/r;", "adLayoutProvider", "", "bindNativeView", "(Lcom/transsion/ad/bidding/base/r;)V", "Lcom/transsion/ad/bidding/base/w;", "p", "Lcom/transsion/ad/bidding/base/w;", "adProviderBean", "q", "Z", "mIsShowVolumeIcon", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingBuyOutNativeView extends AbsBiddingBuyOutView {

    /* renamed from: p  reason: collision with root package name */
    private w f51772p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f51773q;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingBuyOutNativeView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit k(BiddingBuyOutNativeView biddingBuyOutNativeView, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutNativeView.onAdClick();
        return Unit.f74408a;
    }

    public final void bindNativeView(r rVar) {
        Activity activity;
        String str;
        Integer e11;
        String str2;
        MbAdImage image;
        MbAdImage image2;
        MbAdImage image3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        AdMaterialList adMaterialList;
        String str8;
        String str9;
        if (getAdPlans() != null && rVar != null) {
            Context context = getContext();
            String str10 = null;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || !activity.isDestroyed()) {
                w g11 = rVar.g();
                this.f51772p = g11;
                this.f51773q = rVar.B();
                Integer l11 = g11.l();
                if (l11 != null) {
                    TextView textView = (TextView) g11.i().findViewById(l11.intValue());
                    if (textView != null) {
                        AdMaterialList adMaterialList2 = getAdMaterialList();
                        if (adMaterialList2 != null) {
                            str9 = adMaterialList2.getTitle();
                        } else {
                            str9 = null;
                        }
                        textView.setText(str9);
                    }
                }
                Integer g12 = g11.g();
                if (g12 != null) {
                    TextView textView2 = (TextView) g11.i().findViewById(g12.intValue());
                    if (textView2 != null) {
                        AdMaterialList adMaterialList3 = getAdMaterialList();
                        if (adMaterialList3 != null) {
                            str8 = adMaterialList3.getDesc();
                        } else {
                            str8 = null;
                        }
                        textView2.setText(str8);
                    }
                }
                Integer f11 = g11.f();
                if (f11 != null) {
                    TextView textView3 = (TextView) g11.i().findViewById(f11.intValue());
                    if (textView3 != null) {
                        AdMaterialList adMaterialList4 = getAdMaterialList();
                        if (adMaterialList4 != null) {
                            str6 = adMaterialList4.getButtonText();
                        } else {
                            str6 = null;
                        }
                        if (TextUtils.isEmpty(str6) && (adMaterialList = getAdMaterialList()) != null) {
                            adMaterialList.setButtonText("GO");
                        }
                        AdMaterialList adMaterialList5 = getAdMaterialList();
                        if (adMaterialList5 != null) {
                            str7 = adMaterialList5.getButtonText();
                        } else {
                            str7 = null;
                        }
                        textView3.setText(str7);
                        textView3.setOnClickListener(new g(0, new a(this), 1, (DefaultConstructorMarker) null));
                    }
                }
                Integer h11 = g11.h();
                if (h11 != null) {
                    FrameLayout frameLayout = (FrameLayout) g11.i().findViewById(h11.intValue());
                    if (frameLayout != null) {
                        frameLayout.removeAllViews();
                        ImageView imageView = new ImageView(frameLayout.getContext());
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        AdPlans adPlans = getAdPlans();
                        if (adPlans != null) {
                            str3 = adPlans.getAdvertiserAvatarPath();
                        } else {
                            str3 = null;
                        }
                        if (TextUtils.isEmpty(str3)) {
                            RequestManager with = Glide.with(frameLayout.getContext());
                            AdPlans adPlans2 = getAdPlans();
                            if (adPlans2 != null) {
                                str5 = adPlans2.getAdvertiserAvatar();
                            } else {
                                str5 = null;
                            }
                            ((RequestBuilder) with.load(str5).fitCenter()).into(imageView);
                        } else {
                            RequestManager with2 = Glide.with(frameLayout.getContext());
                            AdPlans adPlans3 = getAdPlans();
                            if (adPlans3 != null) {
                                str4 = adPlans3.getAdvertiserAvatarPath();
                            } else {
                                str4 = null;
                            }
                            ((RequestBuilder) with2.load(str4).fitCenter()).into(imageView);
                        }
                        frameLayout.addView(imageView);
                    }
                }
                AdMaterialList adMaterialList6 = getAdMaterialList();
                if (adMaterialList6 != null) {
                    str = adMaterialList6.getType();
                } else {
                    str = null;
                }
                if (Intrinsics.c(str, AdMaterialList.NON_AD_TYPE_TEXT) && (e11 = g11.e()) != null) {
                    ImageView imageView2 = (ImageView) g11.i().findViewById(e11.intValue());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    AdMaterialList adMaterialList7 = getAdMaterialList();
                    if (adMaterialList7 == null || (image3 = adMaterialList7.getImage()) == null) {
                        str2 = null;
                    } else {
                        str2 = image3.getPath();
                    }
                    if (TextUtils.isEmpty(str2)) {
                        AdMaterialList adMaterialList8 = getAdMaterialList();
                        if (!(adMaterialList8 == null || (image2 = adMaterialList8.getImage()) == null)) {
                            str10 = image2.getUrl();
                        }
                    } else {
                        AdMaterialList adMaterialList9 = getAdMaterialList();
                        if (!(adMaterialList9 == null || (image = adMaterialList9.getImage()) == null)) {
                            str10 = image.getPath();
                        }
                    }
                    ((RequestBuilder) Glide.with(getContext()).load(str10).transform((Transformation<Bitmap>) new a(25))).into(imageView2);
                }
                Integer c11 = g11.c();
                if (c11 != null) {
                    AdTagView adTagView = (AdTagView) g11.i().findViewById(c11.intValue());
                    if (adTagView != null) {
                        i.f51593a.a(adTagView);
                    }
                }
                showMedia();
                removeAllViews();
                addView(g11.i(), new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            b.a.c(this, 5, "bindNativeView() --> 当前Activity销毁，广告就不需要展示了", (String) null, false, 4, (Object) null);
        }
    }

    public String getLogTag() {
        return "ad_n";
    }

    public FrameLayout getMediaContainer() {
        Integer h11;
        View i11;
        Integer j11;
        View i12;
        w wVar = this.f51772p;
        if (wVar == null || (j11 = wVar.j()) == null) {
            w wVar2 = this.f51772p;
            if (wVar2 == null || (h11 = wVar2.h()) == null) {
                return null;
            }
            int intValue = h11.intValue();
            w wVar3 = this.f51772p;
            if (wVar3 == null || (i11 = wVar3.i()) == null) {
                return null;
            }
            return (FrameLayout) i11.findViewById(intValue);
        }
        int intValue2 = j11.intValue();
        w wVar4 = this.f51772p;
        if (wVar4 == null || (i12 = wVar4.i()) == null) {
            return null;
        }
        return (FrameLayout) i12.findViewById(intValue2);
    }

    public FrameLayout getVolumeContainer() {
        Integer m11;
        View i11;
        w wVar = this.f51772p;
        if (wVar == null || (m11 = wVar.m()) == null) {
            return null;
        }
        int intValue = m11.intValue();
        w wVar2 = this.f51772p;
        if (wVar2 == null || (i11 = wVar2.i()) == null) {
            return null;
        }
        return (FrameLayout) i11.findViewById(intValue);
    }

    public boolean isShowVolumeIcon() {
        return this.f51773q;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingBuyOutNativeView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingBuyOutNativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f51773q = true;
    }
}
