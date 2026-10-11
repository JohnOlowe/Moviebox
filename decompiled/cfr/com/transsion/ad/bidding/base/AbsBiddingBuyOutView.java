/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import ao.e;
import bo.d;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.RequestListener;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView$a;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView$b;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.s;
import com.transsion.ad.bidding.base.t;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.ad.strategy.r$a$a;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.g$a;
import di.a;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import oi.b$a;
import ti.q;

public abstract class AbsBiddingBuyOutView
extends FrameLayout
implements r$a,
b {
    private String a;
    private a b;
    private AdPlans c;
    private BiddingIntermediateMaterialBean d;
    private AdMaterialList e;
    private RecommendInfo f;
    private g g;
    private boolean h;
    private final ImageView i;
    private final TextureView j;
    private AtomicBoolean k;
    private ImageView.ScaleType l;
    private boolean m;
    private AtomicBoolean n;
    private long o;

    public AbsBiddingBuyOutView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public AbsBiddingBuyOutView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.h = true;
        object2 = this.getContext();
        this.i = object = new ImageView((Context)object2);
        object2 = this.getContext();
        this.j = object = new TextureView((Context)object2);
        this.k = object = new AtomicBoolean(false);
        object = ImageView.ScaleType.FIT_CENTER;
        this.l = object;
        s s8 = new s(this);
        object = new ti.g(0L, s8, 1, null);
        this.setOnClickListener((View.OnClickListener)object);
        object = new AtomicBoolean(false);
        this.n = object;
    }

    public /* synthetic */ AbsBiddingBuyOutView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ Unit a(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        return AbsBiddingBuyOutView.c(absBiddingBuyOutView, view);
    }

    public static final /* synthetic */ AtomicBoolean access$isAdMaterialShow$p(AbsBiddingBuyOutView absBiddingBuyOutView) {
        return absBiddingBuyOutView.k;
    }

    public static /* synthetic */ void b(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        AbsBiddingBuyOutView.h(absBiddingBuyOutView, view);
    }

    private static final Unit c(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        Intrinsics.h(view, "it");
        absBiddingBuyOutView.onAdClick();
        return Unit.a;
    }

    private final void d() {
        Object object;
        Object object2 = this.getAdPlans();
        if (object2 != null && (object2 = this.getListener()) != null) {
            object = this.d;
            ((a)object2).c((BiddingIntermediateMaterialBean)object);
        }
        if ((object2 = this.getRecommendInfo()) != null && (object = this.getListener()) != null) {
            ((a)object).t((RecommendInfo)object2);
        }
    }

    private final void e(long l8) {
        Object object;
        Object object2 = this.getAdPlans();
        if (object2 != null && (object2 = this.getListener()) != null) {
            object = this.d;
            ((a)object2).d((BiddingIntermediateMaterialBean)object, l8);
        }
        if ((object2 = this.getRecommendInfo()) != null && (object = this.getListener()) != null) {
            ((a)object).s((RecommendInfo)object2, l8);
        }
    }

    private final void g(AdMaterialList adMaterialList2) {
        AbsBiddingBuyOutView absBiddingBuyOutView = this;
        Object object = this.getMediaContainer();
        if (object != null) {
            boolean bl;
            boolean bl2;
            Object object2 = this.getOrPlayer();
            if (object2 != null) {
                object2.release();
            }
            ((ViewGroup)object).removeAllViews();
            absBiddingBuyOutView.h = bl2 = true;
            Object object3 = q.a;
            Object object4 = absBiddingBuyOutView.j;
            ((q)object3).a((View)object4);
            object4 = absBiddingBuyOutView.j;
            ((ViewGroup)object).addView((View)object4);
            boolean bl3 = this.isShowVolumeIcon();
            if (bl3) {
                int n8 = -1;
                object4 = new FrameLayout.LayoutParams(n8, n8);
                ((FrameLayout.LayoutParams)object4).gravity = n8 = 17;
                absBiddingBuyOutView.i.setTag("adVolumeImage");
                object4 = absBiddingBuyOutView.i;
                t t8 = new t(absBiddingBuyOutView);
                ((View)object4).setOnClickListener(t8);
                object4 = absBiddingBuyOutView.i;
                absBiddingBuyOutView.setVolumeImage((ImageView)object4);
                object4 = absBiddingBuyOutView.i;
                ((q)object3).a((View)object4);
                object3 = this.getVolumeContainer();
                if (object3 != null) {
                    object4 = absBiddingBuyOutView.i;
                    ((ViewGroup)object3).addView((View)object4);
                }
            }
            object = ((View)object).getContext();
            object4 = "getContext(...)";
            Intrinsics.g(object, (String)object4);
            object3 = new g$a((Context)object);
            int n9 = 94207;
            Object object5 = null;
            Object object6 = null;
            int n10 = 0;
            long l8 = 0L;
            object = new d(null, false, 0, 0, 0, 0, 0, 0, l8, 0, 0, false, false, false, false, false, null, n9, null);
            object = ((g$a)object3).b((d)object).a();
            object.setMute(bl2);
            object3 = absBiddingBuyOutView.j;
            object.setTextureView((TextureView)object3);
            object3 = ScaleMode.SCALE_ASPECT_FILL;
            object.setScaleMode((ScaleMode)((Object)object3));
            object.setLooping(bl2);
            object2 = new AbsBiddingBuyOutView$a(absBiddingBuyOutView, (g)object);
            object.setPlayerListener((f)object2);
            absBiddingBuyOutView.g = object;
            if (adMaterialList2 != null && (object = adMaterialList2.getVideo()) != null) {
                object = ((MbAdVideo)object).getPath();
            } else {
                bl = false;
                object = null;
            }
            bl = TextUtils.isEmpty((CharSequence)object);
            object2 = "";
            if (bl) {
                object = absBiddingBuyOutView.g;
                if (object != null) {
                    object5 = adMaterialList2 != null && (object4 = adMaterialList2.getVideo()) != null && (object4 = ((MbAdVideo)object4).getUrl()) != null ? object4 : object2;
                    object6 = adMaterialList2 != null && (object4 = adMaterialList2.getVideo()) != null && (object4 = ((MbAdVideo)object4).getUrl()) != null ? object4 : object2;
                    n10 = 28;
                    object3 = new e((String)object5, (String)object6, 0, null, null, n10, null);
                    object.setDataSource((e)object3);
                }
            } else {
                object = absBiddingBuyOutView.g;
                if (object != null) {
                    object5 = adMaterialList2 != null && (object4 = adMaterialList2.getVideo()) != null && (object4 = ((MbAdVideo)object4).getPath()) != null ? object4 : object2;
                    object6 = adMaterialList2 != null && (object4 = adMaterialList2.getVideo()) != null && (object4 = ((MbAdVideo)object4).getPath()) != null ? object4 : object2;
                    n10 = 28;
                    object3 = new e((String)object5, (String)object6, 0, null, null, n10, null);
                    object.setDataSource((e)object3);
                }
            }
            if ((object = absBiddingBuyOutView.g) != null) {
                object.prepare();
            }
        } else {
            int n11 = 12;
            int n12 = 6;
            String string2 = "playVideo() --> getMediaContainer() == null";
            boolean bl = false;
            Object var7_10 = null;
            boolean bl4 = false;
            Object var10_16 = null;
            object = this;
            b$a.c(this, n12, string2, null, false, n11, null);
        }
    }

    private static final void h(AbsBiddingBuyOutView absBiddingBuyOutView, View view) {
        boolean bl;
        int n8 = 4;
        int n9 = 3;
        String string2 = "playVideo() --> \u70b9\u51fb\u4e86\u97f3\u9891\u6309\u94ae";
        Object object = absBiddingBuyOutView;
        b$a.c(absBiddingBuyOutView, n9, string2, null, false, n8, null);
        absBiddingBuyOutView.h = bl = absBiddingBuyOutView.h ^ true;
        object = absBiddingBuyOutView.g;
        if (object != null) {
            object.setMute(bl);
        }
        view = absBiddingBuyOutView.i;
        absBiddingBuyOutView.setVolumeImage((ImageView)view);
    }

    private final void i(AdMaterialList object) {
        boolean bl;
        Object object2;
        FrameLayout frameLayout = this.getMediaContainer();
        if (frameLayout == null) {
            return;
        }
        Object object3 = frameLayout.getContext();
        boolean bl2 = object3 instanceof Activity;
        Object object4 = null;
        if (bl2) {
            object2 = object3;
            object2 = (Activity)object3;
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 != null && ((bl = ((Activity)object2).isFinishing()) || (bl2 = ((Activity)object2).isDestroyed()))) {
            return;
        }
        frameLayout.removeAllViews();
        object2 = new ImageView((Context)object3);
        object3 = this.l;
        ((ImageView)object2).setScaleType((ImageView.ScaleType)((Object)object3));
        object3 = object != null && (object3 = ((AdMaterialList)object).getImage()) != null ? ((MbAdImage)object3).getPath() : null;
        object = object != null && (object = ((AdMaterialList)object).getImage()) != null ? ((MbAdImage)object).getUrl() : null;
        if (object3 != null) {
            File file = new File((String)object3);
            bl = file.exists();
            if (bl) {
                object4 = object3;
            }
            if (object4 != null) {
                object = new File((String)object4);
            }
        }
        object3 = Glide.with(frameLayout);
        object = ((RequestManager)object3).load(object);
        object3 = new AbsBiddingBuyOutView$b(this);
        object = ((RequestBuilder)object).listener((RequestListener)object3);
        object = ((RequestBuilder)object).into((ImageView)object2);
        try {
            Intrinsics.e(object);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            object = illegalArgumentException.getMessage();
            object3 = new StringBuilder();
            object4 = "\u52a0\u8f7d\u56fe\u7247\u5931\u8d25 --> ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            this.f((String)object);
        }
        frameLayout.addView((View)object2);
    }

    private final void setVolumeImage(ImageView imageView) {
        int n8 = this.h;
        if (n8 != 0) {
            n8 = R$mipmap.ad_volumeoff;
            imageView.setImageResource(n8);
        } else {
            n8 = R$mipmap.ad_volumeon;
            imageView.setImageResource(n8);
        }
    }

    public final void addSession() {
        r.a.g(this);
    }

    public final void destroy() {
        this.n.set(false);
        this.reset();
        r.a.n(this);
    }

    protected final void f(String object) {
        Object object2 = this.getAdPlans();
        if (object2 != null) {
            object2 = this.d;
            if (object2 != null) {
                ((BiddingIntermediateMaterialBean)object2).setErrorMsg((String)object);
            }
            if ((object = this.getListener()) != null) {
                object2 = this.d;
                ((a)object).p((BiddingIntermediateMaterialBean)object2);
            }
        }
        if ((object = this.getRecommendInfo()) != null && (object2 = this.getListener()) != null) {
            ((a)object2).u((RecommendInfo)object);
        }
    }

    public final AdMaterialList getAdMaterialList() {
        return this.e;
    }

    public final AdPlans getAdPlans() {
        return this.c;
    }

    public String getClassTag() {
        return b$a.a(this);
    }

    public final a getListener() {
        return this.b;
    }

    public abstract /* synthetic */ String getLogTag();

    public final BiddingIntermediateMaterialBean getMaxEcpmObject() {
        return this.d;
    }

    public abstract FrameLayout getMediaContainer();

    protected final g getOrPlayer() {
        return this.g;
    }

    public final RecommendInfo getRecommendInfo() {
        return this.f;
    }

    public String getSceneId() {
        return this.a;
    }

    public double getVisibilityThreshold() {
        return r$a$a.a(this);
    }

    public View getVisibilityView() {
        return this.getMediaContainer();
    }

    public FrameLayout getVolumeContainer() {
        return null;
    }

    public final void isReportAdDisplay(boolean bl) {
        this.n.set(bl);
    }

    public abstract boolean isShowVolumeIcon();

    public final void onAdClick() {
        Object object;
        Object object2 = this.getAdPlans();
        if (object2 != null && (object2 = this.getListener()) != null) {
            object = this.d;
            ((a)object2).a((BiddingIntermediateMaterialBean)object);
        }
        if ((object2 = this.getRecommendInfo()) != null && (object = this.getListener()) != null) {
            ((a)object).r((RecommendInfo)object2);
        }
    }

    public void onLog(int n8, String string2, String string3, boolean bl) {
        b$a.b(this, n8, string2, string3, bl);
    }

    public void onVisibilityChanged(boolean n8) {
        a a9;
        boolean bl = this.m;
        if (!bl && n8 != 0 && (a9 = this.getListener()) != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.d;
            a9.f(biddingIntermediateMaterialBean);
        }
        this.m = n8;
        long l8 = 0L;
        if (n8 != 0) {
            Object object;
            long l9 = this.o;
            long l10 = l9 - l8;
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 == 0) {
                this.o = l8 = SystemClock.elapsedRealtime();
            }
            if ((n8 = (int)(((AtomicBoolean)(object = this.n)).get() ? 1 : 0)) == 0 && (n8 = (int)(((AtomicBoolean)(object = this.k)).get() ? 1 : 0)) != 0) {
                object = this.n;
                bl = true;
                ((AtomicBoolean)object).set(bl);
                this.d();
            }
            if ((object = this.getOrPlayer()) != null && (n8 = (int)(object.isPlaying() ? 1 : 0)) == 0 && (object = this.getOrPlayer()) != null) {
                object.play();
            }
        } else {
            long l11 = this.o;
            long l12 = l11 - l8;
            n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (n8 > 0) {
                l11 = SystemClock.elapsedRealtime();
                long l13 = this.o;
                this.e(l11 -= l13);
            }
            this.o = l8;
            g g9 = this.getOrPlayer();
            if (g9 != null) {
                g9.pause();
            }
        }
    }

    public final void reset() {
        long l8 = this.o;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.o;
            this.e(l8 -= l9);
        }
        l11 = 0;
        this.setListener(null);
        this.removeAllViews();
        g g9 = this.g;
        if (g9 != null) {
            g9.release();
        }
    }

    public final void setAdMaterialShow(boolean bl) {
        this.k.set(bl);
    }

    public final void setEcpmObject(BiddingIntermediateMaterialBean object) {
        boolean bl;
        this.d = object;
        Object object2 = null;
        if (object != null) {
            object = ((BiddingIntermediateMaterialBean)object).getPlans();
        } else {
            bl = false;
            object = null;
        }
        this.c = object;
        if (object != null && (object = ((AdPlans)object).getAdMaterialList()) != null) {
            object = (Collection)object;
            bl = object.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                object = this.c;
                if (object != null && (object = ((AdPlans)object).getAdMaterialList()) != null) {
                    object2 = object = CollectionsKt.k0((List)object);
                    object2 = (AdMaterialList)object;
                }
                this.e = object2;
            }
        }
    }

    public final void setListener(a a9) {
        this.b = a9;
    }

    public final void setRecommendInfo(RecommendInfo recommendInfo) {
        this.f = recommendInfo;
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.h((Object)scaleType, "scaleType");
        this.l = scaleType;
    }

    public final void setSceneId(String string2) {
        this.a = string2;
    }

    public final void showMedia() {
        boolean bl;
        Object object = this.getAdMaterialList();
        if (object == null) {
            return;
        }
        object = this.getAdMaterialList();
        if (object != null) {
            object = ((AdMaterialList)object).getType();
        } else {
            bl = false;
            object = null;
        }
        String string2 = "TextAdMaterial";
        bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.getAdMaterialList();
            this.i((AdMaterialList)object);
        } else {
            object = this.getAdMaterialList();
            this.g((AdMaterialList)object);
        }
        this.addSession();
    }
}

