package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import bg.c;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.memberapi.MemberInfo;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class x extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final o f69114e;

    /* renamed from: f  reason: collision with root package name */
    private long f69115f;

    /* renamed from: g  reason: collision with root package name */
    private LiveData f69116g;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69117a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69117a = function1;
        }

        public final Function a() {
            return this.f69117a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69117a.invoke(obj);
        }
    }

    public x() {
        this((o) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final Unit B(MemberInfo memberInfo, TextView textView, ImageView imageView, TextView textView2, TextView textView3, x xVar, Integer num) {
        Boolean bool;
        if (num.intValue() <= 0 || memberInfo == null) {
            textView.setVisibility(8);
            imageView.setVisibility(8);
            textView2.setVisibility(8);
            textView3.setText(xVar.k().getString(R$string.reward_win_big_prizes));
        } else {
            String str = "999+";
            if (memberInfo.getMemberType() == 0 || memberInfo.getMemberType() == 1) {
                if (num.intValue() <= 999) {
                    str = num.toString();
                }
                textView.setText(str);
                textView.setVisibility(0);
                imageView.setVisibility(0);
                textView2.setVisibility(8);
            } else if (memberInfo.getMemberType() == 2) {
                ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
                if (iLoginApi != null) {
                    bool = Boolean.valueOf(iLoginApi.a());
                } else {
                    bool = null;
                }
                if (Intrinsics.c(bool, Boolean.TRUE)) {
                    if (num.intValue() <= 999) {
                        str = num.toString();
                    }
                    textView.setText(str);
                    textView.setVisibility(0);
                    imageView.setVisibility(0);
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView.setVisibility(8);
                    imageView.setVisibility(8);
                    textView2.setText(num.toString());
                }
            }
            textView3.setText(xVar.k().getString(R$string.unclaimed_rewards, new Object[]{num}));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C(x xVar, MeItemInfo meItemInfo, View view) {
        Function1<MeItemInfo, Unit> Q1;
        Intrinsics.h(view, "it");
        Navigator.x(TheRouter.c("/rewards/center").K(EventConstants.KEY_SOURCE, "PROFILE_DETAIL"), (Context) null, (c) null, 3, (Object) null);
        o oVar = xVar.f69114e;
        if (!(oVar == null || (Q1 = oVar.Q1()) == null)) {
            Q1.invoke(meItemInfo);
        }
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.transsion.memberapi.MemberInfo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: A */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder r11, com.transsion.usercenter.profile.bean.MeItemInfo r12) {
        /*
            r10 = this;
            java.lang.String r0 = "helper"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            android.content.Context r0 = r10.k()
            boolean r1 = r0 instanceof com.transsion.baseui.activity.BaseActivity
            r2 = 0
            if (r1 == 0) goto L_0x0016
            com.transsion.baseui.activity.BaseActivity r0 = (com.transsion.baseui.activity.BaseActivity) r0
            goto L_0x0017
        L_0x0016:
            r0 = r2
        L_0x0017:
            if (r0 == 0) goto L_0x0084
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Class<com.transsion.rewardscenterapi.IRewardsCenterApi> r3 = com.transsion.rewardscenterapi.IRewardsCenterApi.class
            java.lang.Object r1 = com.therouter.TheRouter.d(r3, r1)
            com.transsion.rewardscenterapi.IRewardsCenterApi r1 = (com.transsion.rewardscenterapi.IRewardsCenterApi) r1
            if (r1 != 0) goto L_0x0027
            goto L_0x0084
        L_0x0027:
            long r3 = java.lang.System.currentTimeMillis()
            androidx.lifecycle.LiveData r5 = r10.f69116g
            if (r5 == 0) goto L_0x0039
            long r5 = r10.f69115f
            long r5 = r3 - r5
            r7 = 30000(0x7530, double:1.4822E-319)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L_0x0041
        L_0x0039:
            r10.f69115f = r3
            androidx.lifecycle.LiveData r1 = r1.d()
            r10.f69116g = r1
        L_0x0041:
            int r1 = com.transsion.usercenter.R$id.badgeTv
            android.view.View r1 = r11.getView(r1)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            int r1 = com.transsion.usercenter.R$id.desTv
            android.view.View r1 = r11.getView(r1)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            int r1 = com.transsion.usercenter.R$id.tv_rewards_number
            android.view.View r1 = r11.getView(r1)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            int r1 = com.transsion.usercenter.R$id.icIV
            android.view.View r1 = r11.getView(r1)
            r6 = r1
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            java.lang.Object r1 = r12.getData()
            boolean r3 = r1 instanceof com.transsion.memberapi.MemberInfo
            if (r3 == 0) goto L_0x0070
            r2 = r1
            com.transsion.memberapi.MemberInfo r2 = (com.transsion.memberapi.MemberInfo) r2
        L_0x0070:
            r4 = r2
            androidx.lifecycle.LiveData r1 = r10.f69116g
            if (r1 == 0) goto L_0x0084
            com.transsion.usercenter.me.adapter.v r2 = new com.transsion.usercenter.me.adapter.v
            r3 = r2
            r9 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.transsion.usercenter.me.adapter.x$a r3 = new com.transsion.usercenter.me.adapter.x$a
            r3.<init>(r2)
            r1.j(r0, r3)
        L_0x0084:
            android.view.View r4 = r11.itemView
            java.lang.String r11 = "itemView"
            kotlin.jvm.internal.Intrinsics.g(r4, r11)
            com.transsion.usercenter.me.adapter.w r7 = new com.transsion.usercenter.me.adapter.w
            r7.<init>(r10, r12)
            r8 = 1
            r9 = 0
            r5 = 0
            jg.c.c(r4, r5, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.adapter.x.b(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.usercenter.profile.bean.MeItemInfo):void");
    }

    public int l() {
        return 11;
    }

    public int m() {
        return R$layout.mine_item_rewards_center_layout;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(o oVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : oVar);
    }

    public x(o oVar) {
        this.f69114e = oVar;
    }
}
