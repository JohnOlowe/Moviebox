/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.memberapi.MemberInfo;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.me.adapter.o;
import com.transsion.usercenter.me.adapter.v;
import com.transsion.usercenter.me.adapter.w;
import com.transsion.usercenter.me.adapter.x$a;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsnet.loginapi.ILoginApi;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class x
extends BaseItemProvider {
    private final o e;
    private long f;
    private LiveData g;

    public x() {
        this(null, 1, null);
    }

    public x(o o8) {
        this.e = o8;
    }

    public /* synthetic */ x(o o8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            o8 = null;
        }
        this(o8);
    }

    private static final Unit B(MemberInfo object, TextView textView, ImageView objectArray, TextView textView2, TextView textView3, x x8, Integer n8) {
        int n9 = 1;
        int n10 = n8;
        int n11 = 8;
        if (n10 > 0 && object != null) {
            n10 = ((MemberInfo)object).getMemberType();
            String string2 = "999+";
            int n12 = 999;
            if (n10 != 0 && (n10 = ((MemberInfo)object).getMemberType()) != n9) {
                int n13 = ((MemberInfo)object).getMemberType();
                if (n13 == (n10 = 2)) {
                    Object object2 = new Object[0];
                    object = (ILoginApi)TheRouter.d(ILoginApi.class, object2);
                    if (object != null) {
                        n13 = object.a() ? 1 : 0;
                        object = n13 != 0;
                    } else {
                        n13 = 0;
                        object = null;
                    }
                    object2 = Boolean.TRUE;
                    n13 = Intrinsics.c(object, object2);
                    if (n13 != 0) {
                        n13 = n8;
                        if (n13 <= n12) {
                            string2 = n8.toString();
                        }
                        textView.setText(string2);
                        textView.setVisibility(0);
                        objectArray.setVisibility(0);
                        textView2.setVisibility(n11);
                    } else {
                        textView2.setVisibility(0);
                        textView.setVisibility(n11);
                        objectArray.setVisibility(n11);
                        object = n8.toString();
                        textView2.setText((CharSequence)object);
                    }
                }
            } else {
                int n14 = n8;
                if (n14 <= n12) {
                    string2 = n8.toString();
                }
                textView.setText(string2);
                textView.setVisibility(0);
                objectArray.setVisibility(0);
                textView2.setVisibility(n11);
            }
            object = x8.k();
            int n15 = R$string.unclaimed_rewards;
            objectArray = new Object[n9];
            objectArray[0] = n8;
            object = ((Context)object).getString(n15, objectArray);
            textView3.setText((CharSequence)object);
        } else {
            textView.setVisibility(n11);
            objectArray.setVisibility(n11);
            textView2.setVisibility(n11);
            object = x8.k();
            int n16 = R$string.reward_win_big_prizes;
            object = ((Context)object).getString(n16);
            textView3.setText((CharSequence)object);
        }
        return Unit.a;
    }

    private static final Unit C(x object, MeItemInfo meItemInfo, View object2) {
        Intrinsics.h(object2, "it");
        object2 = TheRouter.c("/rewards/center");
        String string2 = "PROFILE_DETAIL";
        object2 = ((Navigator)object2).K("source", string2);
        int n8 = 3;
        Navigator.x((Navigator)object2, null, null, n8, null);
        object = ((x)object).e;
        if (object != null && (object = ((o)object).Q1()) != null) {
            object.invoke(meItemInfo);
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit y(MemberInfo memberInfo, TextView textView, ImageView imageView, TextView textView2, TextView textView3, x x8, Integer n8) {
        return x.B(memberInfo, textView, imageView, textView2, textView3, x8, n8);
    }

    public static /* synthetic */ Unit z(x x8, MeItemInfo meItemInfo, View view) {
        return x.C(x8, meItemInfo, view);
    }

    public void A(BaseViewHolder baseViewHolder, MeItemInfo meItemInfo) {
        Object object;
        Object object2;
        block5: {
            Object object3;
            Class<IRewardsCenterApi> clazz;
            Object object4;
            Object object5;
            int n8;
            Context context;
            block7: {
                long l8;
                block6: {
                    Intrinsics.h(baseViewHolder, "helper");
                    Intrinsics.h(meItemInfo, "item");
                    context = this.k();
                    n8 = context instanceof BaseActivity;
                    object5 = null;
                    context = n8 != 0 ? (BaseActivity)context : null;
                    if (context == null) break block5;
                    n8 = 0;
                    object4 = new Object[]{};
                    clazz = IRewardsCenterApi.class;
                    if ((object4 = (IRewardsCenterApi)TheRouter.d(clazz, (Object[])object4)) == null) break block5;
                    l8 = System.currentTimeMillis();
                    object3 = this.g;
                    if (object3 == null) break block6;
                    long l9 = this.f;
                    long l10 = 30000L;
                    long l11 = (l9 = l8 - l9) - l10;
                    long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (l12 < 0) break block7;
                }
                this.f = l8;
                this.g = object4 = object4.d();
            }
            n8 = R$id.badgeTv;
            object2 = object4 = baseViewHolder.getView(n8);
            object2 = (TextView)object4;
            n8 = R$id.desTv;
            Object object6 = object4 = baseViewHolder.getView(n8);
            object6 = (TextView)object4;
            n8 = R$id.tv_rewards_number;
            object3 = object4 = baseViewHolder.getView(n8);
            object3 = (TextView)object4;
            n8 = R$id.icIV;
            Object object7 = object4 = baseViewHolder.getView(n8);
            object7 = (ImageView)object4;
            object4 = meItemInfo.getData();
            boolean bl = object4 instanceof MemberInfo;
            if (bl) {
                object5 = object4;
                object5 = (MemberInfo)object4;
            }
            object = object5;
            object4 = this.g;
            if (object4 != null) {
                clazz = object5;
                object5 = new v((MemberInfo)object, (TextView)object3, (ImageView)object7, (TextView)object2, (TextView)object6, this);
                clazz = new x$a((Function1)object5);
                ((LiveData)object4).j((u)((Object)context), (c0)((Object)clazz));
            }
        }
        object = baseViewHolder.itemView;
        Intrinsics.g(object, "itemView");
        object2 = new w(this, meItemInfo);
        c.c((View)object, 0L, (Function1)object2, 1, null);
    }

    public int l() {
        return 11;
    }

    public int m() {
        return R$layout.mine_item_rewards_center_layout;
    }
}

