/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cloud.hisavana.sdk.api.view.TNativeView;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TMediaView;
import com.hisavana.mediation.ad.TNativeAd;
import com.hisavana.mediation.ad.ViewBinder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$a;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.view.native_ad.BiddingBuyOutNativeView;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.a;
import z6.d;

public final class NativeWrapperAdView
extends FrameLayout {
    private BiddingBuyOutNativeView a;
    private TAdNativeView b;
    private TNativeView c;
    private ImageView.ScaleType d;

    public NativeWrapperAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public NativeWrapperAdView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        object = ImageView.ScaleType.FIT_CENTER;
        this.d = object;
    }

    public /* synthetic */ NativeWrapperAdView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    private final void a(BiddingNativeManager biddingNativeManager, r object, BiddingIntermediateMaterialBean object2) {
        Object object3;
        Object object4 = this.a;
        String string2 = null;
        if (object4 == null) {
            object3 = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object3, string3);
            int n8 = 2;
            this.a = object4 = new BiddingBuyOutNativeView((Context)object3, null, n8, null);
            this.addView((View)object4);
        }
        if ((object4 = this.a) != null) {
            boolean bl;
            if (object2 != null && (object3 = ((BiddingIntermediateMaterialBean)object2).isExpend()) != null) {
                bl = (Boolean)object3;
            } else {
                bl = false;
                object3 = null;
            }
            object4.isReportAdDisplay(bl);
        }
        if ((object4 = this.a) != null) {
            object4.setEcpmObject((BiddingIntermediateMaterialBean)object2);
        }
        if ((object2 = this.a) != null) {
            if (biddingNativeManager != null) {
                string2 = biddingNativeManager.getSceneId();
            }
            ((AbsBiddingBuyOutView)object2).setSceneId(string2);
        }
        if ((object2 = this.a) != null) {
            object4 = this.d;
            ((AbsBiddingBuyOutView)object2).setScaleType((ImageView.ScaleType)((Object)object4));
        }
        if ((object2 = this.a) != null) {
            ((BiddingBuyOutNativeView)object2).bindNativeView((r)object);
        }
        if ((object = this.a) != null) {
            ((AbsBiddingBuyOutView)object).setListener(biddingNativeManager);
        }
        if (biddingNativeManager != null) {
            object = this.a;
            biddingNativeManager.S0((BiddingBuyOutNativeView)object);
        }
    }

    private final void b(BiddingSspNativeManager biddingSspNativeManager, r object, BiddingIntermediateMaterialBean object2) {
        Object object3;
        Object object4 = this.a;
        String string2 = null;
        if (object4 == null) {
            object3 = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object3, string3);
            int n8 = 2;
            this.a = object4 = new BiddingBuyOutNativeView((Context)object3, null, n8, null);
            this.addView((View)object4);
        }
        if ((object4 = this.a) != null) {
            boolean bl;
            if (object2 != null && (object3 = ((BiddingIntermediateMaterialBean)object2).isExpend()) != null) {
                bl = (Boolean)object3;
            } else {
                bl = false;
                object3 = null;
            }
            object4.isReportAdDisplay(bl);
        }
        if ((object4 = this.a) != null) {
            object4.setEcpmObject((BiddingIntermediateMaterialBean)object2);
        }
        if ((object2 = this.a) != null) {
            if (biddingSspNativeManager != null) {
                string2 = biddingSspNativeManager.getSceneId();
            }
            ((AbsBiddingBuyOutView)object2).setSceneId(string2);
        }
        if ((object2 = this.a) != null) {
            object4 = this.d;
            ((AbsBiddingBuyOutView)object2).setScaleType((ImageView.ScaleType)((Object)object4));
        }
        if ((object2 = this.a) != null) {
            ((BiddingBuyOutNativeView)object2).bindNativeView((r)object);
        }
        if ((object = this.a) != null) {
            ((AbsBiddingBuyOutView)object).setListener(biddingSspNativeManager);
        }
        if (biddingSspNativeManager != null) {
            object = this.a;
            biddingSspNativeManager.V0((BiddingBuyOutNativeView)object);
        }
    }

    public static /* synthetic */ void bindNativeView$default(NativeWrapperAdView nativeWrapperAdView, BiddingNativeManager biddingNativeManager, r r8, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            r8 = null;
        }
        nativeWrapperAdView.bindNativeView(biddingNativeManager, r8, biddingIntermediateMaterialBean);
    }

    public static /* synthetic */ void bindSspNativeView$default(NativeWrapperAdView nativeWrapperAdView, BiddingSspNativeManager biddingSspNativeManager, r r8, u u8, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            r8 = null;
        }
        if ((n8 &= 4) != 0) {
            u8 = null;
        }
        nativeWrapperAdView.bindSspNativeView(biddingSspNativeManager, r8, u8, biddingIntermediateMaterialBean);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void c(BiddingNativeManager object, r object2, BiddingIntermediateMaterialBean object3) {
        Throwable throwable2;
        block7: {
            Object object4;
            Object object5 = this.b;
            if (object5 == null) {
                object4 = this.getContext();
                this.b = object5 = new TAdNativeView((Context)object4);
                this.addView((View)object5);
            }
            if (object != null) {
                object5 = this.b;
                ((BiddingNativeManager)object).T0((TAdNativeView)object5);
            }
            try {
                object5 = Result.Companion;
                object5 = null;
                object4 = object3 != null ? ((BiddingIntermediateMaterialBean)object3).getNativeInfo() : null;
            }
            catch (Throwable throwable2) {
                break block7;
            }
            Object object6 = this.b;
            if (object6 != null && object2 != null && object4 != null) {
                object6 = ((r)object2).g();
                object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo();
                object2 = ((r)object2).q((w)object6, (TAdNativeInfo)object3);
                object3 = BiddingHiSavanaNativeProvider.j;
                object = object != null ? ((AbsAdBidding)object).getSceneId() : null;
                if ((object = ((BiddingHiSavanaNativeProvider$a)object3).b((String)object)) != null) {
                    object5 = ((BiddingHiSavanaNativeProvider)object).l();
                }
                if (object5 != null) {
                    object = this.b;
                    Intrinsics.e(object);
                    ((TNativeAd)object5).bindNativeView((TAdNativeView)object, (TAdNativeInfo)object4, (ViewBinder)object2);
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object7 = ResultKt.a(throwable2);
        Result.constructor-impl(object7);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d(BiddingSspNativeManager object, u object2, BiddingIntermediateMaterialBean object3) {
        block7: {
            Object object4;
            Object object5;
            Object object6;
            block8: {
                Throwable throwable2;
                block6: {
                    object6 = null;
                    object3 = object3 != null ? ((BiddingIntermediateMaterialBean)object3).getSspNativeInfo() : null;
                    object5 = this.c;
                    if (object5 == null) {
                        object4 = this.getContext();
                        object5 = new TNativeView((Context)object4);
                        this.c = object5;
                        this.addView((View)object5);
                    }
                    if (object != null) {
                        object5 = this.c;
                        ((BiddingSspNativeManager)object).W0((TNativeView)object5);
                    }
                    if ((object5 = this.c) == null || object2 == null) break block7;
                    try {
                        object4 = Result.Companion;
                        object4 = BiddingHiSspNativeProvider.h;
                        object = object != null ? ((AbsAdBidding)object).getSceneId() : null;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                    object = ((BiddingHiSspNativeProvider$a)object4).b((String)object);
                    object = object != null ? ((BiddingHiSspNativeProvider)object).k() : null;
                    Intrinsics.e(object3);
                    object2 = ((u)object2).d((TNativeView)object5, (TaNativeInfo)object3);
                    if (object != null) {
                        ((d)object).y((ViewGroup)object5, (List)object2, (TaNativeInfo)object3);
                        object6 = Unit.a;
                    }
                    object = Result.constructor-impl(object6);
                    break block8;
                }
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object2 = Result.exceptionOrNull-impl(object);
            if (object2 != null) {
                object6 = oi.a.a;
                object5 = this.getClassTag();
                object2 = ((Throwable)object2).getMessage();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("-----> bindNativeView --> error: ");
                ((StringBuilder)object3).append((String)object2);
                object4 = ((StringBuilder)object3).toString();
                int n8 = 12;
                oi.a.o((a)object6, (String)object5, (String)object4, 0, false, n8, null);
            }
            Result.box-impl(object);
        }
    }

    private final boolean e(BiddingIntermediateMaterialBean object) {
        boolean bl;
        if (object != null) {
            object = ((BiddingIntermediateMaterialBean)object).getNativeInfo();
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private final boolean f(BiddingIntermediateMaterialBean object) {
        boolean bl;
        if (object != null) {
            object = ((BiddingIntermediateMaterialBean)object).getSspNativeInfo();
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private final String getClassTag() {
        String string2 = NativeWrapperAdView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ void simulatingClick$default(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, r r8, u u8, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            r8 = null;
        }
        if ((n8 &= 4) != 0) {
            u8 = null;
        }
        nativeWrapperAdView.simulatingClick(biddingIntermediateMaterialBean, r8, u8);
    }

    public final void bindNativeView(BiddingNativeManager object, r r8, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if (object != null && biddingIntermediateMaterialBean != null && r8 != null) {
            boolean bl = this.e(biddingIntermediateMaterialBean);
            int n8 = 8;
            if (bl) {
                this.c((BiddingNativeManager)object, r8, biddingIntermediateMaterialBean);
                object = this.a;
                if (object != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.c) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.b) != null) {
                    ((View)object).setVisibility(0);
                }
            } else {
                this.a((BiddingNativeManager)object, r8, biddingIntermediateMaterialBean);
                object = this.a;
                if (object != null) {
                    ((View)object).setVisibility(0);
                }
                if ((object = this.b) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.c) != null) {
                    ((View)object).setVisibility(n8);
                }
            }
            return;
        }
        a a9 = oi.a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> bindNativeView() --> \u53c2\u6570\u4e3a\u7a7a --> maxEcpmObject = ");
        stringBuilder.append(biddingIntermediateMaterialBean);
        stringBuilder.append(" --> adLayoutProvider = ");
        stringBuilder.append(r8);
        String string2 = stringBuilder.toString();
        oi.a.o(a9, "ad_n", string2, 6, false, 8, null);
    }

    public final void bindSspNativeView(BiddingSspNativeManager object, r object2, u u8, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if (object != null && biddingIntermediateMaterialBean != null) {
            boolean bl = this.f(biddingIntermediateMaterialBean);
            int n8 = 8;
            if (bl) {
                this.d((BiddingSspNativeManager)object, u8, biddingIntermediateMaterialBean);
                object = this.a;
                if (object != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.b) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.c) != null) {
                    ((View)object).setVisibility(0);
                }
            } else {
                this.b((BiddingSspNativeManager)object, (r)object2, biddingIntermediateMaterialBean);
                object = this.a;
                if (object != null) {
                    ((View)object).setVisibility(0);
                }
                if ((object = this.b) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.c) != null) {
                    ((View)object).setVisibility(n8);
                }
            }
            return;
        }
        a a9 = oi.a.a;
        object = this.getClassTag();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> bindSspNativeView() --> \u53c2\u6570\u4e3a\u7a7a --> maxEcpmObject = ");
        ((StringBuilder)object2).append(biddingIntermediateMaterialBean);
        String string2 = ((StringBuilder)object2).toString();
        oi.a.o(a9, "ad_n", string2, 6, false, 8, null);
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.h((Object)scaleType, "scaleType");
        this.d = scaleType;
    }

    /*
     * WARNING - void declaration
     */
    public final void simulatingClick(BiddingIntermediateMaterialBean object, r object2, u u8) {
        block18: {
            Object object3;
            block15: {
                block17: {
                    int n8;
                    block16: {
                        void var4_7;
                        Integer n9;
                        boolean n10 = this.e((BiddingIntermediateMaterialBean)object);
                        object3 = null;
                        if (!n10) break block15;
                        object = this.b;
                        n8 = 0;
                        u8 = null;
                        if (object == null) break block16;
                        if (object2 != null && (n9 = ((r)object2).v()) != null) {
                            int n11 = n9;
                        } else {
                            boolean bl = false;
                            n9 = null;
                        }
                        object = (TMediaView)((View)object).findViewById((int)var4_7);
                        if (object != null) break block17;
                    }
                    if ((object = this.b) != null) {
                        if (object2 != null && (object2 = ((r)object2).s()) != null) {
                            n8 = (Integer)object2;
                        }
                        object3 = object = ((View)object).findViewById(n8);
                        object3 = (TIconView)object;
                    }
                    object = object3;
                }
                if (object != null) {
                    ((View)object).performClick();
                }
                break block18;
            }
            boolean bl = this.f((BiddingIntermediateMaterialBean)object);
            if (bl) {
                if (u8 == null || (object = u8.g()) == null) {
                    if (u8 != null) {
                        object3 = u8.f();
                    }
                    object = object3;
                }
                if (object != null) {
                    ((View)object).performClick();
                }
            } else {
                object = this.a;
                if (object != null) {
                    ((AbsBiddingBuyOutView)object).onAdClick();
                }
            }
        }
    }
}

