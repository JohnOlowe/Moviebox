/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.transsion.member.adapter.c;
import com.transsion.member.g;
import com.transsion.member.view.MemberBasicView;
import com.transsion.member.view.MemberProView;
import com.transsion.member.view.h0;
import com.transsion.member.view.i0;
import com.transsion.member.view.j0;
import com.transsion.member.view.k0;
import com.transsion.member.z0;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberAgreement;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.MembershipDetailType$a;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import wm.v;
import zm.f;

public final class PremiumContentView
extends LinearLayout {
    public static final int $stable = 8;
    private final v a;
    private c b;
    private boolean c;
    private String d;
    private String e;
    private boolean f;

    public PremiumContentView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public PremiumContentView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public PremiumContentView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from((Context)object);
        int n9 = 1;
        object = v.c((LayoutInflater)object, this, n9 != 0);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        this.setOrientation(n9);
        this.d = object = "";
        this.e = object;
    }

    public /* synthetic */ PremiumContentView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ Unit a(Function0 function0, View view) {
        return PremiumContentView.g(function0, view);
    }

    public static /* synthetic */ Unit b(Function0 function0, View view) {
        return PremiumContentView.h(function0, view);
    }

    public static /* synthetic */ Unit c(Function0 function0, View view) {
        return PremiumContentView.f(function0, view);
    }

    public static /* synthetic */ void d(PremiumContentView premiumContentView) {
        PremiumContentView.e(premiumContentView);
    }

    private static final void e(PremiumContentView premiumContentView) {
        premiumContentView.checkVisible();
    }

    private static final Unit f(Function0 function0, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final Unit g(Function0 function0, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    private static final Unit h(Function0 function0, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    /*
     * Unable to fully structure code
     */
    private final void i() {
        var1_1 = this.a.m;
        Intrinsics.g(var1_1, "viewFeedbackDivider");
        var2_2 = this.a.k;
        Intrinsics.g(var2_2, "tvFeedback");
        var3_3 = var2_2.getVisibility();
        var4_4 = 0;
        if (var3_3 != 0) ** GOTO lbl-1000
        var2_2 = this.a.l;
        var5_5 = "tvPromoCode";
        Intrinsics.g(var2_2, var5_5);
        var3_3 = var2_2.getVisibility();
        if (var3_3 == 0) {
            var3_3 = 1;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = 0;
            var2_2 = null;
        }
        if (var3_3 == 0) {
            var4_4 = 8;
        }
        var1_1.setVisibility(var4_4);
    }

    public static /* synthetic */ void setTrackerInfo$default(PremiumContentView premiumContentView, String string2, String string3, String string4, String string5, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string5 = null;
        }
        premiumContentView.setTrackerInfo(string2, string3, string4, string5);
    }

    public final void checkVisible() {
        int n8 = this.c;
        if (n8 == 0) {
            Object object = this.b;
            if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
                n8 = object.size();
            } else {
                n8 = 0;
                object = null;
            }
            z0 z02 = z0.a;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager)this.a.b.getLayoutManager();
            String string2 = this.d;
            n8 = z02.a(linearLayoutManager, n8, string2) ? 1 : 0;
            this.c = n8;
        }
    }

    public final String getSceneId() {
        return this.e;
    }

    public final void hideAgreement() {
        TextView textView = this.a.i;
        Intrinsics.g(textView, "tvAgreementTitle");
        int n8 = 8;
        textView.setVisibility(n8);
        textView = this.a.h;
        Intrinsics.g(textView, "tvAgreementContent");
        textView.setVisibility(n8);
    }

    public final void initMemberCard(Activity activity) {
        Intrinsics.h(activity, "activity");
        this.a.e.setActivity(activity);
        this.a.d.setActivity(activity);
        MemberProView memberProView = this.a.e;
        int n8 = 15;
        MemberProView.init$default(memberProView, null, null, null, null, n8, null);
        MemberBasicView.init$default(this.a.d, null, null, null, null, n8, null);
    }

    public final boolean isActivity() {
        return this.f;
    }

    public final void refreshFeaturesList(List object) {
        boolean bl;
        object = g.a.a((List)object);
        h0 h02 = null;
        Object object2 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object2 = (IMemberApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            bl = object2.f();
        } else {
            bl = false;
            object2 = null;
        }
        clazz = this.a.g;
        Intrinsics.g(clazz, "llFeatureRights");
        Collection collection = object;
        collection = (Collection)object;
        int n8 = collection.isEmpty();
        if (n8 == 0 && bl) {
            n8 = 1;
        } else {
            n8 = 0;
            collection = null;
        }
        if (n8 != 0) {
            n8 = 0;
            collection = null;
        } else {
            n8 = 8;
        }
        ((View)((Object)clazz)).setVisibility(n8);
        boolean bl2 = object.isEmpty();
        if (!bl2 && bl) {
            object2 = this.a.b.getLayoutManager();
            if (object2 == null) {
                clazz = this.getContext();
                object2 = new LinearLayoutManager((Context)((Object)clazz));
                ((LinearLayoutManager)object2).setSmoothScrollbarEnabled(false);
                clazz = this.a.b;
                ((RecyclerView)((Object)clazz)).setLayoutManager((RecyclerView$m)object2);
            }
            if ((object2 = this.b) == null) {
                object = CollectionsKt.U0((Collection)object);
                this.b = object2 = new c((List)object);
                this.a.b.setAdapter((RecyclerView$Adapter)object2);
                object = this.a.b;
                ((RecyclerView)object).setNestedScrollingEnabled(false);
            } else {
                object = (Collection)object;
                ((BaseQuickAdapter)object2).n1((Collection)object);
            }
            object = this.a.b;
            h02 = new h0(this);
            long l8 = 500L;
            ((View)object).postDelayed(h02, l8);
        }
    }

    public final void setActivity(boolean bl) {
        this.f = bl;
    }

    public final void setAgreement(String object, String string2) {
        boolean bl = this.f;
        if (bl) {
            TextView textView = this.a.i;
            Intrinsics.g(textView, "tvAgreementTitle");
            textView.setVisibility(0);
            textView = this.a.h;
            String string3 = "tvAgreementContent";
            Intrinsics.g(textView, string3);
            textView.setVisibility(0);
            textView = this.a.i;
            textView.setText((CharSequence)object);
            object = this.a.h;
            ((TextView)object).setText(string2);
        }
    }

    public final void setBasicFeatureData(List list2) {
        MemberBasicView memberBasicView = this.a.d;
        if (list2 == null) {
            list2 = CollectionsKt.l();
        }
        memberBasicView.setFeatureData(list2);
    }

    public final void setBasicStatusVisible(boolean n8) {
        LinearLayout linearLayout = this.a.f;
        String string2 = "layoutUserBasicStatus";
        Intrinsics.g(linearLayout, string2);
        n8 = n8 != 0 ? 0 : 8;
        linearLayout.setVisibility(n8);
    }

    public final void setBasicVisible(boolean n8) {
        MemberBasicView memberBasicView = this.a.d;
        String string2 = "layoutPremiumBasic";
        Intrinsics.g(memberBasicView, string2);
        n8 = n8 != 0 ? 0 : 8;
        memberBasicView.setVisibility(n8);
    }

    public final void setFeedbackContainerVisible(boolean n8) {
        LinearLayout linearLayout = this.a.c;
        String string2 = "layoutFeedback";
        Intrinsics.g(linearLayout, string2);
        n8 = n8 != 0 ? 0 : 8;
        linearLayout.setVisibility(n8);
    }

    public final void setFeedbackVisible(boolean n8) {
        TextView textView = this.a.k;
        String string2 = "tvFeedback";
        Intrinsics.g(textView, string2);
        n8 = n8 != 0 ? 0 : 8;
        textView.setVisibility(n8);
        this.i();
    }

    public final void setMemberDetail(MemberDetail object) {
        Object object2;
        boolean bl;
        String string2 = null;
        this.setBasicStatusVisible(false);
        Object object3 = new Object[]{};
        IMemberApi iMemberApi = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object3);
        if (iMemberApi != null) {
            bl = iMemberApi.f();
        } else {
            bl = false;
            iMemberApi = null;
        }
        this.setProVisible(bl);
        if (object != null) {
            object3 = MembershipDetailType.Companion;
            object2 = ((MemberDetail)object).getMemberInfo();
            object3 = ((MembershipDetailType$a)object3).a((MemberInfo)object2);
        } else {
            object3 = MembershipDetailType.GUEST;
        }
        object2 = MembershipDetailType.TRIAL;
        Object object4 = null;
        boolean bl2 = true;
        if (object3 != object2 && object3 != (object2 = MembershipDetailType.FINANCIAL_MEMBER) && object3 != (object2 = MembershipDetailType.SUBSCRIPTION_MEMBER)) {
            this.setBasicVisible(bl2);
        } else {
            boolean bl3;
            boolean bl4;
            if (object != null && (object3 = ((MemberDetail)object).getMemberInfo()) != null) {
                int bl42 = ((MemberInfo)object3).getVipLevel();
                object3 = bl42;
            } else {
                boolean bl5 = false;
                object3 = null;
            }
            if (object3 != null && (bl4 = ((Integer)object3).intValue()) == bl2) {
                if (bl) {
                    this.setBasicVisible(false);
                    this.setBasicStatusVisible(bl2);
                } else {
                    this.setProVisible(false);
                    this.setBasicVisible(bl2);
                    this.setBasicStatusVisible(false);
                }
            } else if (object3 != null && (bl3 = ((Integer)object3).intValue()) == (bl4 = 2 != 0)) {
                if (bl) {
                    this.setBasicVisible(false);
                } else {
                    this.setBasicVisible(bl2);
                }
                this.setBasicStatusVisible(false);
            } else {
                this.setBasicVisible(bl2);
            }
        }
        if (object != null && (object = ((MemberDetail)object).getMemberAgreements()) != null) {
            object4 = object = CollectionsKt.k0((List)object);
            object4 = (MemberAgreement)object;
        }
        if (object4 != null) {
            object = ((MemberAgreement)object4).getTitle();
            string2 = ((MemberAgreement)object4).getContent();
            this.setAgreement((String)object, string2);
        } else {
            this.hideAgreement();
        }
    }

    public final void setMemberGoodsData(List list2, List list3, List list4) {
        Intrinsics.h(list2, "proMembers");
        Intrinsics.h(list3, "basicMembers");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setMemberGoodsData: proMembers ->");
        stringBuilder.append(list2);
        stringBuilder.append(", basicMembers -> ");
        stringBuilder.append(list3);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "liyang", string2, false, 4, null);
        this.a.e.setMemberGoodsData(list2, list4);
        this.a.d.setMemberGoodsData(list3, list4);
    }

    public final void setOnBasicRenewClickListener(Function0 function0) {
        TextView textView = this.a.j;
        Intrinsics.g(textView, "tvBasicRenew");
        k0 k02 = new k0(function0);
        jg.c.c(textView, 0L, k02, 1, null);
    }

    public final void setOnFeedbackClickListener(Function0 function0) {
        TextView textView = this.a.k;
        Intrinsics.g(textView, "tvFeedback");
        j0 j02 = new j0(function0);
        jg.c.c(textView, 0L, j02, 1, null);
    }

    public final void setOnPromoCodeClickListener(Function0 function0) {
        TextView textView = this.a.l;
        Intrinsics.g(textView, "tvPromoCode");
        i0 i02 = new i0(function0);
        jg.c.c(textView, 0L, i02, 1, null);
    }

    public final void setOnPurchaseListener(f f9) {
        Intrinsics.h(f9, "listener");
        this.a.e.setOnPurchaseListener(f9);
        this.a.d.setOnPurchaseListener(f9);
    }

    public final void setProFeatureData(List list2) {
        MemberProView memberProView = this.a.e;
        if (list2 == null) {
            list2 = CollectionsKt.l();
        }
        memberProView.setFeatureData(list2);
    }

    public final void setProVisible(boolean n8) {
        MemberProView memberProView = this.a.e;
        String string2 = "layoutPremiumPro";
        Intrinsics.g(memberProView, string2);
        n8 = n8 != 0 ? 0 : 8;
        memberProView.setVisibility(n8);
    }

    public final void setPromoCodeVisible(boolean n8) {
        TextView textView = this.a.l;
        String string2 = "tvPromoCode";
        Intrinsics.g(textView, string2);
        n8 = n8 != 0 ? 0 : 8;
        textView.setVisibility(n8);
        this.i();
    }

    public final void setSceneId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.e = string2;
    }

    public final void setTrackerInfo(String object, String string2, String string3, String string4) {
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "traceId");
        this.a.e.setModuleName("pro");
        MemberBasicView memberBasicView = this.a.d;
        String string5 = "basic";
        memberBasicView.setModuleName(string5);
        this.d = string2;
        this.a.e.setPageName(string2);
        memberBasicView = this.a.d;
        memberBasicView.setPageName(string2);
        this.e = object;
        this.a.e.setSceneId((String)object);
        this.a.d.setSceneId((String)object);
        this.a.e.setTraceId(string3);
        this.a.d.setTraceId(string3);
        object = this.a.e;
        string2 = "";
        string3 = string4 == null ? string2 : string4;
        ((MemberProView)object).setSubjectId(string3);
        object = this.a.d;
        if (string4 == null) {
            string4 = string2;
        }
        ((MemberBasicView)object).setSubjectId(string4);
        object = this.a.i;
        string2 = "tvAgreementTitle";
        Intrinsics.g(object, string2);
        int n8 = this.f;
        int n9 = 8;
        string4 = null;
        if (n8 != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        ((View)object).setVisibility(n8);
        object = this.a.h;
        string2 = "tvAgreementContent";
        Intrinsics.g(object, string2);
        n8 = this.f ? 1 : 0;
        if (n8 != 0) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n9;
        }
        ((View)object).setVisibility(n8);
        object = this.a.c;
        string2 = "layoutFeedback";
        Intrinsics.g(object, string2);
        n8 = this.f ? 1 : 0;
        if (n8 != 0) {
            n9 = 0;
            string3 = null;
        }
        ((View)object).setVisibility(n9);
    }
}

