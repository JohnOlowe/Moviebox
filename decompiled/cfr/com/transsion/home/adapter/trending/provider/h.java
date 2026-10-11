/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.home.R$dimen;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.f;
import com.transsion.home.adapter.trending.provider.g;
import com.transsion.home.adapter.trending.provider.h$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class h
extends BaseItemProvider {
    public static final h$a g;
    public static final int h;
    private final String e;
    private final String f;

    static {
        h$a h$a;
        g = h$a = new h$a(null);
        h = 8;
    }

    public h(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.e = string2;
        string2 = UUID.randomUUID().toString();
        Intrinsics.g(string2, "toString(...)");
        this.f = string2;
    }

    private static final Unit B(h object, OperateItem object2, MemberGuideBannerView memberGuideBannerView) {
        Object object3;
        Object object4;
        Object[] objectArray;
        String string2 = ((h)object).e;
        if ((object2 = ((OperateItem)object2).getFeedsSubject()) != null) {
            object2 = ((Subject)object2).getSubjectId();
            objectArray = object2;
        } else {
            objectArray = null;
        }
        String string3 = ((h)object).f;
        boolean bl = false;
        object = null;
        object2 = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        object2 = (IPremiumApi)TheRouter.d(clazz, (Object[])object2);
        if (object2 != null) {
            boolean bl2 = object2.c();
            object4 = object2 = Boolean.valueOf(bl2);
        } else {
            object4 = null;
        }
        object2 = new Object[]{};
        object2 = (IPremiumApi)TheRouter.d(clazz, (Object[])object2);
        Object object5 = object2 != null ? (object2 = object2.o()) : null;
        object = new Object[]{};
        object = (IPremiumApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            bl = object.u();
            object3 = object = Boolean.valueOf(bl);
        } else {
            object3 = null;
        }
        memberGuideBannerView.setMemberInfo("stream_detail", string2, string3, (String)objectArray, true, (Boolean)object4, (Integer)object5, (Boolean)object3);
        return Unit.a;
    }

    private static final void C(h object, View object2) {
        boolean bl = false;
        object2 = null;
        Object object3 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object3 = (IMemberApi)TheRouter.d(clazz, (Object[])object3)) != null) {
            bl = object3.f();
        }
        int n8 = 3;
        clazz = null;
        if (bl) {
            object2 = TheRouter.c("/member/MemberActivity");
            String string2 = ((h)object).e;
            String string3 = "scene_id";
            object2 = ((Navigator)object2).K(string3, string2);
            string2 = "trace_id";
            object = ((h)object).f;
            object = ((Navigator)object2).K(string2, (String)object);
            Navigator.x((Navigator)object, null, null, n8, null);
        } else {
            object = TheRouter.c("/rewards/center");
            Navigator.x((Navigator)object, null, null, n8, null);
        }
    }

    public static /* synthetic */ Unit y(h h9, OperateItem operateItem, MemberGuideBannerView memberGuideBannerView) {
        return com.transsion.home.adapter.trending.provider.h.B(h9, operateItem, memberGuideBannerView);
    }

    public static /* synthetic */ void z(h h9, View view) {
        com.transsion.home.adapter.trending.provider.h.C(h9, view);
    }

    /*
     * WARNING - void declaration
     */
    public void A(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        void var13_15;
        float f9;
        float f10;
        int bl3;
        h h9 = this;
        Object object = baseViewHolder;
        Object object2 = operateItem;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, "item");
        int n8 = R$id.member_guide_banner;
        MemberGuideBannerView memberGuideBannerView = (MemberGuideBannerView)baseViewHolder.getView(n8);
        Object object3 = new f(this, operateItem, memberGuideBannerView);
        memberGuideBannerView.setRefreshMemberInfo((Function0)object3);
        object3 = operateItem.getRemindData();
        Object object4 = new Object[]{};
        Object object5 = IRewardsCenterApi.class;
        object4 = (IRewardsCenterApi)TheRouter.d(object5, (Object[])object4);
        object4 = object4 != null ? object4.a() : null;
        if (object4 == null || (object5 = ((RewardsCenterData)object4).getLottery()) == null || (object5 = ((Lottery)object5).getActivityId()) == null) {
            object5 = "0";
        }
        if ((bl3 = Integer.parseInt((String)object5)) > 0) {
            bl3 = 1;
            f10 = Float.MIN_VALUE;
            int bl2 = bl3;
            f9 = f10;
        } else {
            boolean bl = false;
            f9 = 0.0f;
        }
        Object object6 = object4 != null && (object4 = ((RewardsCenterData)object4).getLottery()) != null ? (object4 = ((Lottery)object4).getBgImage()) : null;
        object = ((RecyclerView$b0)object).itemView.getContext();
        object4 = memberGuideBannerView.getLayoutParams();
        bl3 = object4 instanceof ConstraintLayout$b;
        object4 = bl3 != 0 ? (ConstraintLayout$b)object4 : null;
        if (object4 != null) {
            ((ViewGroup.MarginLayoutParams)object4).topMargin = 0;
            if (var13_15 != false) {
                int n9;
                object = ((Context)object).getResources();
                bl3 = R$dimen.dp_20;
                ((ViewGroup.MarginLayoutParams)object4).topMargin = n9 = ((Resources)object).getDimensionPixelSize(bl3) * -1;
            }
            memberGuideBannerView.setLayoutParams((ViewGroup.LayoutParams)object4);
        }
        if (object3 == null) {
            Object object7;
            Object object8;
            Object[] objectArray;
            object5 = h9.e;
            object = operateItem.getFeedsSubject();
            if (object != null) {
                object = ((Subject)object).getSubjectId();
                objectArray = object;
            } else {
                objectArray = null;
            }
            String string2 = h9.f;
            object = new Object[]{};
            object2 = IPremiumApi.class;
            object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
            if (object != null) {
                boolean bl = object.c();
                object8 = object = Boolean.valueOf(bl);
            } else {
                object8 = null;
            }
            object = new Object[]{};
            object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
            Object object9 = object != null ? (object = object.o()) : null;
            object = new Object[]{};
            object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
            if (object != null) {
                boolean bl = object.u();
                object7 = object = Boolean.valueOf(bl);
            } else {
                object7 = null;
            }
            object4 = "stream_detail";
            object3 = memberGuideBannerView;
            void var22_28 = var13_15;
            float f11 = f9;
            int n10 = 16;
            f9 = 2.2E-44f;
            boolean bl = false;
            object2 = MemberGuideBannerView.setMemberInfo$default(memberGuideBannerView, (String)object4, (String)object5, string2, (String)objectArray, false, (Boolean)object8, (Integer)object9, (Boolean)object7, n10, null);
            int n11 = 2;
            bl3 = var22_28;
            f10 = f11;
            object = MemberGuideBannerView.setZeroTreasureVisible$default((MemberGuideBannerView)object2, (boolean)var22_28, false, n11, null);
            object2 = new g(h9);
            ((MemberGuideBannerView)object).setBtnClickListener((View.OnClickListener)object2);
        } else {
            bl3 = var13_15;
            f10 = f9;
        }
        if (bl3 != 0) {
            if (object6 == null) {
                object6 = "";
            }
            object = object6;
            memberGuideBannerView.setZeroTreasureIcon((String)object6);
        }
    }

    public int l() {
        return PostItemType.MEMBER_BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_member_banner;
    }
}

