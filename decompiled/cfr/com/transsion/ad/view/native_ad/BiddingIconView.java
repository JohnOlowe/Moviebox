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
import com.bumptech.glide.request.RequestListener;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.view.native_ad.BiddingIconView$a;
import com.transsion.ad.view.native_ad.BiddingIconView$bindIconView$4;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import oi.b$a;
import wi.a;

public final class BiddingIconView
extends AbsBiddingBuyOutView {
    private w p;
    private boolean q;

    public BiddingIconView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingIconView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.q = true;
    }

    public /* synthetic */ BiddingIconView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static final /* synthetic */ void access$onShowErrorCallback(BiddingIconView biddingIconView, String string2) {
        biddingIconView.f(string2);
    }

    public final void bindIconView(r object) {
        Object object2 = this.getRecommendInfo();
        if (object2 != null && object != null) {
            Object object3;
            int n8;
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
            n11 = 1;
            if (object2 != null && (n10 = ((Activity)object2).isDestroyed()) == n11) {
                BiddingIconView biddingIconView = this;
                b$a.c(this, 5, "\u5f53\u524dActivity\u9500\u6bc1\uff0c\u5e7f\u544a\u5c31\u4e0d\u9700\u8981\u5c55\u793a\u4e86", null, false, 4, null);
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
                    object4 = this.getRecommendInfo();
                    if (object4 != null && (object4 = ((RecommendInfo)object4).getDetail()) != null) {
                        object4 = ((ItemDetail)object4).getName();
                    } else {
                        n8 = 0;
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
                    object4 = this.getRecommendInfo();
                    if (object4 != null && (object4 = ((RecommendInfo)object4).getDetail()) != null) {
                        object4 = ((ItemDetail)object4).getSimpleDescription();
                    } else {
                        n8 = 0;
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
                    object4 = this.getRecommendInfo();
                    if (object4 != null) {
                        object4 = ((RecommendInfo)object4).getButtonText();
                    } else {
                        n8 = 0;
                        object4 = null;
                    }
                    ((TextView)object).setText((CharSequence)object4);
                    object4 = this.getRecommendInfo();
                    if (object4 != null) {
                        object4 = ((RecommendInfo)object4).getButtonText();
                    } else {
                        n8 = 0;
                        object4 = null;
                    }
                    n8 = TextUtils.isEmpty((CharSequence)object4);
                    if (n8 != 0) {
                        n8 = 8;
                        ((View)object).setVisibility(n8);
                    }
                }
            }
            object = new BiddingIconView$bindIconView$4((w)object2, this, null);
            i.f(null, (Function2)object, n11, null);
            object = ((w)object2).k();
            if (object != null) {
                n9 = ((Number)object).intValue();
                object3 = ((w)object2).i();
                object = (TextView)((View)object3).findViewById(n9);
                if (object != null) {
                    object3 = this.getRecommendInfo();
                    if (object3 != null && (object3 = ((RecommendInfo)object3).getDetail()) != null) {
                        object3 = ((ItemDetail)object3).getStar();
                    } else {
                        n11 = 0;
                        object3 = null;
                    }
                    ((TextView)object).setText((CharSequence)object3);
                }
            }
            if ((object = ((w)object2).h()) != null) {
                n9 = ((Number)object).intValue();
                object3 = ((w)object2).i();
                object = (FrameLayout)((View)object3).findViewById(n9);
                if (object != null) {
                    ((ViewGroup)object).removeAllViews();
                    object4 = ((View)object).getContext();
                    object3 = new ImageView((Context)object4);
                    object4 = ImageView.ScaleType.FIT_CENTER;
                    ((ImageView)object3).setScaleType((ImageView.ScaleType)((Object)object4));
                    object4 = Glide.with(((View)object).getContext());
                    Object object6 = this.getRecommendInfo();
                    object6 = object6 != null ? ((RecommendInfo)object6).getIconUrl() : null;
                    object4 = ((RequestManager)object4).load((String)object6);
                    object6 = new BiddingIconView$a(this);
                    object4 = ((RequestBuilder)object4).listener((RequestListener)object6);
                    ((RequestBuilder)object4).into((ImageView)object3);
                    ((ViewGroup)object).addView((View)object3);
                }
            }
            if ((object = ((w)object2).e()) != null) {
                n9 = ((Number)object).intValue();
                object = (ImageView)((w)object2).i().findViewById(n9);
                object3 = ImageView.ScaleType.CENTER_CROP;
                ((ImageView)object).setScaleType((ImageView.ScaleType)((Object)object3));
                object3 = Glide.with(this.getContext());
                object4 = this.getRecommendInfo();
                if (object4 != null) {
                    object5 = ((RecommendInfo)object4).getIconUrl();
                }
                object3 = ((RequestManager)object3).load((String)object5);
                n8 = 25;
                object5 = new a(n8);
                object3 = (RequestBuilder)((BaseRequestOptions)object3).transform((Transformation)object5);
                ((RequestBuilder)object3).into((ImageView)object);
            }
            this.addSession();
            this.removeAllViews();
            object = ((w)object2).i();
            n11 = -1;
            object2 = new FrameLayout.LayoutParams(n11, n11);
            this.addView((View)object, (ViewGroup.LayoutParams)object2);
        }
    }

    public String getLogTag() {
        return "ad_ic";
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

    public final void iconPerformClick() {
        this.onAdClick();
    }

    public boolean isShowVolumeIcon() {
        return this.q;
    }
}

