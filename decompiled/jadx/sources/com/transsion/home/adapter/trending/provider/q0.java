package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import cy.b;
import cy.b0;
import cy.d0;
import cy.y;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q0 extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final WeakHashMap f53942e = new WeakHashMap();

    /* compiled from: source */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f53943a;

        a(Function0 function0) {
            this.f53943a = function0;
        }

        public void onViewAttachedToWindow(View view) {
            Intrinsics.h(view, "v");
            this.f53943a.invoke();
        }

        public void onViewDetachedFromWindow(View view) {
            Intrinsics.h(view, "v");
        }
    }

    private final void A(NativeWrapperAdView nativeWrapperAdView, OperateItem operateItem, Function0 function0) {
        if (nativeWrapperAdView.getTag(R$id.tag_attach_listener_item) != operateItem) {
            nativeWrapperAdView.setTag(R$id.tag_attach_listener_item, operateItem);
            nativeWrapperAdView.addOnAttachStateChangeListener(new a(function0));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C(r rVar, NativeWrapperAdView nativeWrapperAdView) {
        ((b0) rVar).J(nativeWrapperAdView);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D(r rVar, NativeWrapperAdView nativeWrapperAdView) {
        ((d0) rVar).I(nativeWrapperAdView);
        return Unit.f74408a;
    }

    /* renamed from: B */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        BiddingNativeManager nonAdDelegate = operateItem.getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (nonAdDelegate != null) {
            str = nonAdDelegate.getSceneId();
        } else {
            str = null;
        }
        Object obj = this.f53942e.get(operateItem);
        if (obj == null) {
            obj = b.f72870a.a(k(), str);
            if (obj != null) {
                this.f53942e.put(operateItem, obj);
            } else {
                return;
            }
        }
        r rVar = (r) obj;
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.nativeView);
        if (nativeWrapperAdView != null) {
            BiddingNativeManager nonAdDelegate2 = operateItem.getNonAdDelegate();
            BiddingNativeManager nonAdDelegate3 = operateItem.getNonAdDelegate();
            if (nonAdDelegate3 != null) {
                biddingIntermediateMaterialBean = nonAdDelegate3.n0();
            }
            nativeWrapperAdView.bindNativeView(nonAdDelegate2, rVar, biddingIntermediateMaterialBean);
            if (rVar instanceof y) {
                return;
            }
            if (rVar instanceof b0) {
                b0 b0Var = (b0) rVar;
                b0Var.H(nativeWrapperAdView);
                di.a I = b0Var.I(nativeWrapperAdView);
                BiddingNativeManager nonAdDelegate4 = operateItem.getNonAdDelegate();
                if (nonAdDelegate4 != null) {
                    nonAdDelegate4.N0(I);
                }
                A(nativeWrapperAdView, operateItem, new o0(rVar, nativeWrapperAdView));
            } else if (rVar instanceof d0) {
                d0 d0Var = (d0) rVar;
                d0Var.G(nativeWrapperAdView);
                di.a H = d0Var.H(nativeWrapperAdView);
                BiddingNativeManager nonAdDelegate5 = operateItem.getNonAdDelegate();
                if (nonAdDelegate5 != null) {
                    nonAdDelegate5.N0(H);
                }
                A(nativeWrapperAdView, operateItem, new p0(rVar, nativeWrapperAdView));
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
