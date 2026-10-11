package com.transsion.ad.view.native_ad;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsion/ad/view/native_ad/BiddingIconView;", "Lcom/transsion/ad/bidding/base/AbsBiddingBuyOutView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/FrameLayout;", "getMediaContainer", "()Landroid/widget/FrameLayout;", "", "isShowVolumeIcon", "()Z", "", "getLogTag", "()Ljava/lang/String;", "", "iconPerformClick", "()V", "Lcom/transsion/ad/bidding/base/r;", "adLayoutProvider", "bindIconView", "(Lcom/transsion/ad/bidding/base/r;)V", "Lcom/transsion/ad/bidding/base/w;", "p", "Lcom/transsion/ad/bidding/base/w;", "adProviderBean", "q", "Z", "mIsShowVolumeIcon", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingIconView extends AbsBiddingBuyOutView {

    /* renamed from: p  reason: collision with root package name */
    private w f51788p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f51789q;

    /* compiled from: source */
    public static final class a implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiddingIconView f51790a;

        a(BiddingIconView biddingIconView) {
            this.f51790a = biddingIconView;
        }

        /* renamed from: a */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            if (drawable instanceof GifDrawable) {
                ((GifDrawable) drawable).start();
            }
            this.f51790a.setAdMaterialShow(true);
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            String str;
            Intrinsics.h(target, "target");
            BiddingIconView biddingIconView = this.f51790a;
            if (glideException != null) {
                str = glideException.getMessage();
            } else {
                str = null;
            }
            biddingIconView.f("图片加载失败 --> " + str);
            return false;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingIconView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void bindIconView(r rVar) {
        Activity activity;
        String str;
        String str2;
        ItemDetail detail;
        String str3;
        String str4;
        String str5;
        ItemDetail detail2;
        String str6;
        ItemDetail detail3;
        if (getRecommendInfo() != null && rVar != null) {
            Context context = getContext();
            String str7 = null;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity == null || !activity.isDestroyed()) {
                w g11 = rVar.g();
                this.f51788p = g11;
                this.f51789q = rVar.B();
                Integer l11 = g11.l();
                if (l11 != null) {
                    TextView textView = (TextView) g11.i().findViewById(l11.intValue());
                    if (textView != null) {
                        RecommendInfo recommendInfo = getRecommendInfo();
                        if (recommendInfo == null || (detail3 = recommendInfo.getDetail()) == null) {
                            str6 = null;
                        } else {
                            str6 = detail3.getName();
                        }
                        textView.setText(str6);
                    }
                }
                Integer g12 = g11.g();
                if (g12 != null) {
                    TextView textView2 = (TextView) g11.i().findViewById(g12.intValue());
                    if (textView2 != null) {
                        RecommendInfo recommendInfo2 = getRecommendInfo();
                        if (recommendInfo2 == null || (detail2 = recommendInfo2.getDetail()) == null) {
                            str5 = null;
                        } else {
                            str5 = detail2.getSimpleDescription();
                        }
                        textView2.setText(str5);
                    }
                }
                Integer f11 = g11.f();
                if (f11 != null) {
                    TextView textView3 = (TextView) g11.i().findViewById(f11.intValue());
                    if (textView3 != null) {
                        RecommendInfo recommendInfo3 = getRecommendInfo();
                        if (recommendInfo3 != null) {
                            str3 = recommendInfo3.getButtonText();
                        } else {
                            str3 = null;
                        }
                        textView3.setText(str3);
                        RecommendInfo recommendInfo4 = getRecommendInfo();
                        if (recommendInfo4 != null) {
                            str4 = recommendInfo4.getButtonText();
                        } else {
                            str4 = null;
                        }
                        if (TextUtils.isEmpty(str4)) {
                            textView3.setVisibility(8);
                        }
                    }
                }
                Object unused = j.b((CoroutineContext) null, new BiddingIconView$bindIconView$4(g11, this, (Continuation<? super BiddingIconView$bindIconView$4>) null), 1, (Object) null);
                Integer k11 = g11.k();
                if (k11 != null) {
                    TextView textView4 = (TextView) g11.i().findViewById(k11.intValue());
                    if (textView4 != null) {
                        RecommendInfo recommendInfo5 = getRecommendInfo();
                        if (recommendInfo5 == null || (detail = recommendInfo5.getDetail()) == null) {
                            str2 = null;
                        } else {
                            str2 = detail.getStar();
                        }
                        textView4.setText(str2);
                    }
                }
                Integer h11 = g11.h();
                if (h11 != null) {
                    FrameLayout frameLayout = (FrameLayout) g11.i().findViewById(h11.intValue());
                    if (frameLayout != null) {
                        frameLayout.removeAllViews();
                        ImageView imageView = new ImageView(frameLayout.getContext());
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        RequestManager with = Glide.with(frameLayout.getContext());
                        RecommendInfo recommendInfo6 = getRecommendInfo();
                        if (recommendInfo6 != null) {
                            str = recommendInfo6.getIconUrl();
                        } else {
                            str = null;
                        }
                        with.load(str).listener(new a(this)).into(imageView);
                        frameLayout.addView(imageView);
                    }
                }
                Integer e11 = g11.e();
                if (e11 != null) {
                    ImageView imageView2 = (ImageView) g11.i().findViewById(e11.intValue());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    RequestManager with2 = Glide.with(getContext());
                    RecommendInfo recommendInfo7 = getRecommendInfo();
                    if (recommendInfo7 != null) {
                        str7 = recommendInfo7.getIconUrl();
                    }
                    ((RequestBuilder) with2.load(str7).transform((Transformation<Bitmap>) new wi.a(25))).into(imageView2);
                }
                addSession();
                removeAllViews();
                addView(g11.i(), new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            b.a.c(this, 5, "当前Activity销毁，广告就不需要展示了", (String) null, false, 4, (Object) null);
        }
    }

    public String getLogTag() {
        return "ad_ic";
    }

    public FrameLayout getMediaContainer() {
        Integer h11;
        View i11;
        Integer j11;
        View i12;
        w wVar = this.f51788p;
        if (wVar == null || (j11 = wVar.j()) == null) {
            w wVar2 = this.f51788p;
            if (wVar2 == null || (h11 = wVar2.h()) == null) {
                return null;
            }
            int intValue = h11.intValue();
            w wVar3 = this.f51788p;
            if (wVar3 == null || (i11 = wVar3.i()) == null) {
                return null;
            }
            return (FrameLayout) i11.findViewById(intValue);
        }
        int intValue2 = j11.intValue();
        w wVar4 = this.f51788p;
        if (wVar4 == null || (i12 = wVar4.i()) == null) {
            return null;
        }
        return (FrameLayout) i12.findViewById(intValue2);
    }

    public final void iconPerformClick() {
        onAdClick();
    }

    public boolean isShowVolumeIcon() {
        return this.f51789q;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingIconView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f51789q = true;
    }
}
