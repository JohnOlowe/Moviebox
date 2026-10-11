/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.o0;
import com.transsion.home.adapter.trending.provider.p0;
import com.transsion.home.adapter.trending.provider.q0$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import cy.b;
import cy.b0;
import cy.d0;
import cy.y;
import di.a;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class q0
extends BaseItemProvider {
    private final WeakHashMap e;

    public q0() {
        WeakHashMap weakHashMap;
        this.e = weakHashMap = new WeakHashMap();
    }

    private final void A(NativeWrapperAdView nativeWrapperAdView, OperateItem object, Function0 function0) {
        int n8 = R$id.tag_attach_listener_item;
        Object object2 = nativeWrapperAdView.getTag(n8);
        if (object2 == object) {
            return;
        }
        n8 = R$id.tag_attach_listener_item;
        nativeWrapperAdView.setTag(n8, object);
        object = new q0$a(function0);
        nativeWrapperAdView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener)object);
    }

    private static final Unit C(r r8, NativeWrapperAdView nativeWrapperAdView) {
        ((b0)r8).J(nativeWrapperAdView);
        return Unit.a;
    }

    private static final Unit D(r r8, NativeWrapperAdView nativeWrapperAdView) {
        ((d0)r8).I(nativeWrapperAdView);
        return Unit.a;
    }

    public static /* synthetic */ Unit y(r r8, NativeWrapperAdView nativeWrapperAdView) {
        return q0.C(r8, nativeWrapperAdView);
    }

    public static /* synthetic */ Unit z(r r8, NativeWrapperAdView nativeWrapperAdView) {
        return q0.D(r8, nativeWrapperAdView);
    }

    public void B(BaseViewHolder object, OperateItem operateItem) {
        Object object2;
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Object object3 = operateItem.getNonAdDelegate();
        Object object4 = null;
        if (object3 != null) {
            object3 = ((AbsAdBidding)object3).getSceneId();
        } else {
            n8 = 0;
            object3 = null;
        }
        Object object5 = this.e.get(operateItem);
        if (object5 == null) {
            object5 = b.a;
            object2 = this.k();
            if ((object5 = ((b)object5).a((Context)object2, (String)object3)) == null) {
                return;
            }
            object3 = this.e;
            object3.put(operateItem, object5);
        }
        object5 = (r)object5;
        n8 = R$id.nativeView;
        if ((object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8)) == null) {
            return;
        }
        object3 = operateItem.getNonAdDelegate();
        object2 = operateItem.getNonAdDelegate();
        if (object2 != null) {
            object4 = ((AbsAdBidding)object2).n0();
        }
        ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object3, (r)object5, (BiddingIntermediateMaterialBean)object4);
        n8 = object5 instanceof y;
        if (n8 == 0) {
            n8 = object5 instanceof b0;
            if (n8 != 0) {
                object3 = object5;
                object3 = (b0)object5;
                ((b0)object3).H((View)object);
                object3 = ((b0)object3).I((View)object);
                object4 = operateItem.getNonAdDelegate();
                if (object4 != null) {
                    ((AbsAdBidding)object4).N0((a)object3);
                }
                object3 = new o0((r)object5, (NativeWrapperAdView)object);
                this.A((NativeWrapperAdView)object, operateItem, (Function0)object3);
            } else {
                n8 = object5 instanceof d0;
                if (n8 != 0) {
                    object3 = object5;
                    object3 = (d0)object5;
                    ((d0)object3).G((View)object);
                    object3 = ((d0)object3).H((View)object);
                    object4 = operateItem.getNonAdDelegate();
                    if (object4 != null) {
                        ((AbsAdBidding)object4).N0((a)object3);
                    }
                    object3 = new p0((r)object5, (NativeWrapperAdView)object);
                    this.A((NativeWrapperAdView)object, operateItem, (Function0)object3);
                }
            }
        }
    }

    public int l() {
        return PostItemType.TRENDING_NATIVE_AD.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_native_ad_layout;
    }
}

