/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.AdTaskType;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.j;
import com.transsion.rewardscenter.task.ad.k;
import com.transsion.rewardscenter.task.ad.l;
import com.transsion.rewardscenter.task.ad.m$a;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenterapi.MemberTaskItem;
import hj.i;
import java.util.HashMap;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class m
extends BaseItemProvider {
    private final MemberTaskAdHelper e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private final int j;
    private final int k;

    public m(MemberTaskAdHelper memberTaskAdHelper) {
        int n8;
        this.e = memberTaskAdHelper;
        this.j = n8 = AdTaskType.REGULAR_AD.getValue();
        this.k = n8 = R$layout.member_task_regular_item_layout;
    }

    public static /* synthetic */ Unit A(v$a v$a, m m8, BaseViewHolder baseViewHolder) {
        return m.L(v$a, m8, baseViewHolder);
    }

    private final void C(v$a v$a) {
        NativeWrapperAdView nativeWrapperAdView = v$a.h();
        if (nativeWrapperAdView != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = v$a.c();
            com.transsion.ad.bidding.base.u u8 = v$a.j();
            int n8 = 2;
            NativeWrapperAdView.simulatingClick$default(nativeWrapperAdView, biddingIntermediateMaterialBean, null, u8, n8, null);
        }
    }

    private final void D(v$a object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("module_name", "member_ad_task_regular");
        String string2 = ((v$a)object).e().name();
        hashMap.put("ad_state", string2);
        object = String.valueOf(((v$a)object).k());
        hashMap.put("pull_new", object);
        hj.i.a.p("MemberAdTask", hashMap);
    }

    private final void E() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "member_ad_task_regular");
        hj.i.a.D("MemberAdTask", hashMap);
    }

    private final void F(BaseViewHolder object, v$a object2) {
        int n8 = R$id.ad_container;
        object = (FrameLayout)((BaseViewHolder)object).getView(n8);
        Object object3 = this.e;
        if (object3 != null) {
            ((MemberTaskAdHelper)object3).Q((v$a)object2);
        }
        if ((object2 = ((v$a)object2).h()) != null) {
            object3 = ((View)object2).getParent();
            boolean bl = object3 instanceof ViewGroup;
            if (bl) {
                object3 = (ViewGroup)object3;
            } else {
                n8 = 0;
                object3 = null;
            }
            if (object3 != null) {
                ((ViewGroup)object3).removeView((View)object2);
            }
            ((ViewGroup)object).removeAllViews();
            ((ViewGroup)object).addView((View)object2);
        }
    }

    private final void G(v$a object) {
        u u8 = u.a;
        String string2 = object.i();
        object = object.e();
        u8.v(string2, (AdTaskState)((Object)object));
    }

    private final void H(BaseViewHolder object, v$a object2, boolean bl) {
        int n8 = R$id.btn_action;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((v$a)object2).e();
        int[] nArray = m$a.a;
        int n9 = ((Enum)object2).ordinal();
        n8 = 1;
        if ((n9 = nArray[n9]) != n8) {
            n8 = 2;
            if (n9 != n8 && n9 != (n8 = 3)) {
                n8 = 4;
                if (n9 != n8) {
                    object2 = bl ? "Install" : "Open";
                    ((TextView)object).setText((CharSequence)object2);
                    n9 = this.g;
                    ((TextView)object).setTextColor(n9);
                } else {
                    object2 = "Completed";
                    ((TextView)object).setText((CharSequence)object2);
                    n9 = this.i;
                    ((TextView)object).setTextColor(n9);
                }
            } else {
                object2 = "Claim";
                ((TextView)object).setText((CharSequence)object2);
                n9 = this.g;
                ((TextView)object).setTextColor(n9);
            }
        } else {
            object2 = "Downloading...";
            ((TextView)object).setText((CharSequence)object2);
            n9 = this.h;
            ((TextView)object).setTextColor(n9);
        }
    }

    static /* synthetic */ void I(m m8, BaseViewHolder baseViewHolder, v$a v$a, boolean bl, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        m8.H(baseViewHolder, v$a, bl);
    }

    private final void J(BaseViewHolder baseViewHolder, v$a v$a, boolean bl) {
        View view;
        int n8 = R$id.btn_action;
        View view2 = view = baseViewHolder.getView(n8);
        view2 = (TextView)view;
        j j8 = new j(this, v$a, bl, baseViewHolder);
        c.c(view2, 0L, j8, 1, null);
    }

    private static final Unit K(m m8, v$a v$a, boolean bl, BaseViewHolder baseViewHolder, View object) {
        Intrinsics.h(object, "it");
        m8.D(v$a);
        object = v$a.e();
        Object object2 = m$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = object2[n8];
        int n9 = 2;
        if (n8 != n9) {
            n9 = 3;
            if (n8 != n9) {
                n9 = 5;
                if (n8 == n9) {
                    if (bl) {
                        AdTaskState adTaskState = AdTaskState.DOWNLOADING;
                        v$a.m(adTaskState);
                        long l8 = System.currentTimeMillis();
                        v$a.o(l8);
                    } else {
                        AdTaskState adTaskState = AdTaskState.PLAYING;
                        v$a.m(adTaskState);
                    }
                    int n10 = 4;
                    object2 = m8;
                    m.I(m8, baseViewHolder, v$a, false, n10, null);
                    m8.G(v$a);
                    m8.C(v$a);
                }
            } else {
                MemberTaskAdHelper memberTaskAdHelper = m8.e;
                if (memberTaskAdHelper != null) {
                    object = new l(v$a, m8, baseViewHolder);
                    memberTaskAdHelper.z(v$a, (Function0)object);
                }
            }
        } else {
            MemberTaskAdHelper memberTaskAdHelper = m8.e;
            if (memberTaskAdHelper != null) {
                object = new k(v$a, m8, baseViewHolder);
                memberTaskAdHelper.z(v$a, (Function0)object);
            }
        }
        return Unit.a;
    }

    private static final Unit L(v$a v$a, m object, BaseViewHolder object2) {
        Object object3 = AdTaskState.COMPLETED;
        v$a.m((AdTaskState)((Object)object3));
        Object object4 = object;
        m.I((m)object, (BaseViewHolder)object2, v$a, false, 4, null);
        ((m)object).G(v$a);
        object2 = ((m)object).e;
        object3 = v$a.i();
        object = ((m)object).e;
        object4 = v$a.c().getSceneId();
        object = ((BaseStageTaskAdHelper)object).q((String)object4);
        ((BaseStageTaskAdHelper)object2).y((String)object3, (Integer)object);
        u.a.q(v$a);
        return Unit.a;
    }

    private static final Unit M(v$a v$a, m m8, BaseViewHolder baseViewHolder) {
        AdTaskState adTaskState = AdTaskState.COMPLETED;
        v$a.m(adTaskState);
        m.I(m8, baseViewHolder, v$a, false, 4, null);
        m8.G(v$a);
        return Unit.a;
    }

    private final void N(BaseViewHolder object, boolean bl) {
        int n8 = R$id.member_point;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        String string2 = " points";
        String string3 = "+";
        Integer n9 = null;
        if (bl) {
            Object object2 = u.a.h();
            if (object2 != null) {
                n9 = ((MemberTaskItem)object2).getRewardAmount();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(n9);
            ((StringBuilder)object2).append(string2);
            object2 = ((StringBuilder)object2).toString();
            ((TextView)object).setText((CharSequence)object2);
        } else {
            Object object3 = u.a.g();
            if (object3 != null) {
                n9 = ((MemberTaskItem)object3).getRewardAmount();
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(n9);
            ((StringBuilder)object3).append(string2);
            object3 = ((StringBuilder)object3).toString();
            ((TextView)object).setText((CharSequence)object3);
        }
    }

    public static /* synthetic */ Unit y(v$a v$a, m m8, BaseViewHolder baseViewHolder) {
        return m.M(v$a, m8, baseViewHolder);
    }

    public static /* synthetic */ Unit z(m m8, v$a v$a, boolean bl, BaseViewHolder baseViewHolder, View view) {
        return m.K(m8, v$a, bl, baseViewHolder, view);
    }

    public void B(BaseViewHolder baseViewHolder, v v8) {
        AdTaskState adTaskState;
        AdTaskState adTaskState2;
        Intrinsics.h(baseViewHolder, "helper");
        String string2 = "item";
        Intrinsics.h(v8, string2);
        boolean bl = v8 instanceof v$a;
        if (!bl) {
            return;
        }
        v8 = (v$a)v8;
        this.F(baseViewHolder, (v$a)v8);
        bl = ((v$a)v8).k();
        this.N(baseViewHolder, bl);
        if (!bl && (adTaskState2 = ((v$a)v8).e()) == (adTaskState = AdTaskState.COMPLETED)) {
            adTaskState2 = AdTaskState.NORMAL;
            ((v$a)v8).m(adTaskState2);
        }
        this.H(baseViewHolder, (v$a)v8, bl);
        this.J(baseViewHolder, (v$a)v8, bl);
        boolean bl2 = this.f;
        if (!bl2) {
            this.f = bl2 = true;
            this.E();
        }
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return this.k;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        int n9;
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(((View)object).getContext());
        int n10 = this.m();
        object2 = ((LayoutInflater)object2).inflate(n10, (ViewGroup)object, false);
        Context context = ((View)object).getContext();
        int n11 = R$color.white;
        this.g = n10 = b.getColor(context, n11);
        context = ((View)object).getContext();
        n11 = R$color.white_50;
        this.h = n10 = b.getColor(context, n11);
        object = ((View)object).getContext();
        n10 = R$color.white_40;
        this.i = n9 = b.getColor((Context)object, n10);
        Intrinsics.e(object2);
        object = new BaseViewHolder((View)object2);
        return object;
    }
}

