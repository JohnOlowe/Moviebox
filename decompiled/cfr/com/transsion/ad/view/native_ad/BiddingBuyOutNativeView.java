/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.request.BaseRequestOptions;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.strategy.i;
import com.transsion.ad.view.AdTagView;
import com.transsion.ad.view.native_ad.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;
import ti.g;

public final class BiddingBuyOutNativeView
extends AbsBiddingBuyOutView {
    private w p;
    private boolean q;

    public BiddingBuyOutNativeView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingBuyOutNativeView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.q = true;
    }

    public /* synthetic */ BiddingBuyOutNativeView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ Unit j(BiddingBuyOutNativeView biddingBuyOutNativeView, View view) {
        return BiddingBuyOutNativeView.k(biddingBuyOutNativeView, view);
    }

    private static final Unit k(BiddingBuyOutNativeView biddingBuyOutNativeView, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutNativeView.onAdClick();
        return Unit.a;
    }

    public final void bindNativeView(r object) {
        Object object2 = this.getAdPlans();
        if (object2 != null && object != null) {
            int n8;
            Object object3;
            Object object4;
            int n9;
            int n10;
            object2 = this.getContext();
            int n11 = object2 instanceof Activity;
            Object object5 = null;
            if (n11 != 0) {
                object2 = (Activity)object2;
            } else {
                n10 = 0;
                object2 = null;
            }
            if (object2 != null && (n10 = ((Activity)object2).isDestroyed()) == (n11 = 1)) {
                BiddingBuyOutNativeView biddingBuyOutNativeView = this;
                b$a.c(this, 5, "bindNativeView() --> \u5f53\u524dActivity\u9500\u6bc1\uff0c\u5e7f\u544a\u5c31\u4e0d\u9700\u8981\u5c55\u793a\u4e86", null, false, 4, null);
                return;
            }
            this.p = object2 = ((r)object).g();
            this.q = n9 = ((r)object).B();
            object = ((w)object2).l();
            if (object != null) {
                n9 = ((Number)object).intValue();
                object4 = ((w)object2).i();
                object = (TextView)((View)object4).findViewById(n9);
                if (object != null) {
                    object4 = this.getAdMaterialList();
                    if (object4 != null) {
                        object4 = ((AdMaterialList)object4).getTitle();
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    ((TextView)object).setText((CharSequence)object4);
                }
            }
            if ((object = ((w)object2).g()) != null) {
                n9 = ((Number)object).intValue();
                object4 = ((w)object2).i();
                object = (TextView)((View)object4).findViewById(n9);
                if (object != null) {
                    object4 = this.getAdMaterialList();
                    if (object4 != null) {
                        object4 = ((AdMaterialList)object4).getDesc();
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    ((TextView)object).setText((CharSequence)object4);
                }
            }
            if ((object = ((w)object2).f()) != null) {
                n9 = ((Number)object).intValue();
                object4 = ((w)object2).i();
                object = (TextView)((View)object4).findViewById(n9);
                if (object != null) {
                    object4 = this.getAdMaterialList();
                    if (object4 != null) {
                        object4 = ((AdMaterialList)object4).getButtonText();
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    n11 = TextUtils.isEmpty((CharSequence)object4);
                    if (n11 != 0 && (object4 = this.getAdMaterialList()) != null) {
                        object3 = "GO";
                        ((AdMaterialList)object4).setButtonText((String)object3);
                    }
                    if ((object4 = this.getAdMaterialList()) != null) {
                        object4 = ((AdMaterialList)object4).getButtonText();
                    } else {
                        n11 = 0;
                        object4 = null;
                    }
                    ((TextView)object).setText((CharSequence)object4);
                    a a9 = new a(this);
                    int n12 = 1;
                    long l8 = 0L;
                    object3 = object4;
                    object4 = new g(l8, a9, n12, null);
                    ((View)object).setOnClickListener((View.OnClickListener)object4);
                }
            }
            if ((object = ((w)object2).h()) != null) {
                n9 = ((Number)object).intValue();
                object4 = ((w)object2).i();
                object = (FrameLayout)((View)object4).findViewById(n9);
                if (object != null) {
                    ((ViewGroup)object).removeAllViews();
                    object3 = ((View)object).getContext();
                    object4 = new ImageView((Context)object3);
                    object3 = ImageView.ScaleType.FIT_CENTER;
                    ((ImageView)object4).setScaleType((ImageView.ScaleType)((Object)object3));
                    object3 = this.getAdPlans();
                    if (object3 != null) {
                        object3 = ((AdPlans)object3).getAdvertiserAvatarPath();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    n8 = TextUtils.isEmpty((CharSequence)object3);
                    if (n8 != 0) {
                        object3 = Glide.with(((View)object).getContext());
                        Object object6 = this.getAdPlans();
                        object6 = object6 != null ? ((AdPlans)object6).getAdvertiserAvatar() : null;
                        object3 = (RequestBuilder)((RequestManager)object3).load((String)object6).fitCenter();
                        ((RequestBuilder)object3).into((ImageView)object4);
                    } else {
                        object3 = Glide.with(((View)object).getContext());
                        Object object7 = this.getAdPlans();
                        object7 = object7 != null ? ((AdPlans)object7).getAdvertiserAvatarPath() : null;
                        object3 = (RequestBuilder)((RequestManager)object3).load((String)object7).fitCenter();
                        ((RequestBuilder)object3).into((ImageView)object4);
                    }
                    ((ViewGroup)object).addView((View)object4);
                }
            }
            if ((object = this.getAdMaterialList()) != null) {
                object = ((AdMaterialList)object).getType();
            } else {
                n9 = 0;
                object = null;
            }
            object4 = "TextAdMaterial";
            n9 = Intrinsics.c(object, object4) ? 1 : 0;
            if (n9 != 0 && (object = ((w)object2).e()) != null) {
                n9 = ((Number)object).intValue();
                object = (ImageView)((w)object2).i().findViewById(n9);
                object4 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object).setScaleType((ImageView.ScaleType)((Object)object4));
                object4 = this.getAdMaterialList();
                if (object4 != null && (object4 = ((AdMaterialList)object4).getImage()) != null) {
                    object4 = ((MbAdImage)object4).getPath();
                } else {
                    n11 = 0;
                    object4 = null;
                }
                n11 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
                if (n11 != 0) {
                    object4 = this.getAdMaterialList();
                    if (object4 != null && (object4 = ((AdMaterialList)object4).getImage()) != null) {
                        object5 = ((MbAdImage)object4).getUrl();
                    }
                } else {
                    object4 = this.getAdMaterialList();
                    if (object4 != null && (object4 = ((AdMaterialList)object4).getImage()) != null) {
                        object5 = ((MbAdImage)object4).getPath();
                    }
                }
                object4 = Glide.with(this.getContext()).load((String)object5);
                n8 = 25;
                object5 = new wi.a(n8);
                object4 = (RequestBuilder)((BaseRequestOptions)object4).transform((Transformation)object5);
                ((RequestBuilder)object4).into((ImageView)object);
            }
            if ((object = ((w)object2).c()) != null) {
                n9 = ((Number)object).intValue();
                object4 = ((w)object2).i();
                object = (AdTagView)((View)object4).findViewById(n9);
                if (object != null) {
                    object4 = i.a;
                    ((i)object4).a((View)object);
                }
            }
            this.showMedia();
            this.removeAllViews();
            object = ((w)object2).i();
            n11 = -1;
            object2 = new FrameLayout.LayoutParams(n11, n11);
            this.addView((View)object, (ViewGroup.LayoutParams)object2);
        }
    }

    public String getLogTag() {
        return "ad_n";
    }

    public FrameLayout getMediaContainer() {
        Object object = this.p;
        Object object2 = null;
        if (object != null && (object = ((w)object).j()) != null) {
            int n8 = ((Number)object).intValue();
            Object object3 = this.p;
            if (object3 != null && (object3 = ((w)object3).i()) != null) {
                object2 = object = ((View)object3).findViewById(n8);
                object2 = (FrameLayout)object;
            }
            return object2;
        }
        object = this.p;
        if (object != null && (object = ((w)object).h()) != null) {
            int n9 = ((Number)object).intValue();
            Object object4 = this.p;
            if (object4 != null && (object4 = ((w)object4).i()) != null) {
                object2 = object = ((View)object4).findViewById(n9);
                object2 = (FrameLayout)object;
            }
        }
        return object2;
    }

    public FrameLayout getVolumeContainer() {
        Object object = this.p;
        Object object2 = null;
        if (object != null && (object = ((w)object).m()) != null) {
            int n8 = ((Number)object).intValue();
            Object object3 = this.p;
            if (object3 != null && (object3 = ((w)object3).i()) != null) {
                object2 = object = ((View)object3).findViewById(n8);
                object2 = (FrameLayout)object;
            }
        }
        return object2;
    }

    public boolean isShowVolumeIcon() {
        return this.q;
    }
}

