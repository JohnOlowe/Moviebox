/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.StageTaskAdView$a;
import com.transsion.rewardscenter.task.ad.StageTaskProgressLayout;
import com.transsion.rewardscenter.task.ad.a0;
import com.transsion.rewardscenter.task.ad.b0;
import com.transsion.rewardscenter.task.ad.c0;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$c;
import com.transsion.rewardscenter.task.ad.x;
import com.transsion.rewardscenter.task.ad.y;
import com.transsion.rewardscenter.task.ad.z;
import com.transsion.rewardscenterapi.MemberTaskItem;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vp.l;

public final class StageTaskAdView
extends ConstraintLayout {
    public static final int $stable = 8;
    private l a;
    private v$c b;
    private Function1 c;
    private BaseStageTaskAdHelper d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;

    public StageTaskAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public StageTaskAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public StageTaskAdView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = new x((Context)object);
        this.e = object2 = LazyKt.b((Function0)object2);
        object2 = new y((Context)object);
        this.f = object2 = LazyKt.b((Function0)object2);
        object2 = new z((Context)object);
        this.g = object2 = LazyKt.b((Function0)object2);
        this.a = object = l.c(LayoutInflater.from((Context)object), this, true);
        this.x();
    }

    public /* synthetic */ StageTaskAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final int getColorCompleted() {
        return ((Number)this.g.getValue()).intValue();
    }

    private final int getColorDownloading() {
        return ((Number)this.f.getValue()).intValue();
    }

    private final int getColorNormal() {
        return ((Number)this.e.getValue()).intValue();
    }

    public static /* synthetic */ int h(Context context) {
        return StageTaskAdView.q(context);
    }

    public static /* synthetic */ int i(Context context) {
        return StageTaskAdView.o(context);
    }

    public static /* synthetic */ Unit j(v$c v$c, StageTaskAdView stageTaskAdView) {
        return StageTaskAdView.s(v$c, stageTaskAdView);
    }

    public static /* synthetic */ int k(Context context) {
        return StageTaskAdView.p(context);
    }

    public static /* synthetic */ Unit l(v$c v$c, StageTaskAdView stageTaskAdView) {
        return StageTaskAdView.t(v$c, stageTaskAdView);
    }

    public static /* synthetic */ Unit m(StageTaskAdView stageTaskAdView, View view) {
        return StageTaskAdView.y(stageTaskAdView, view);
    }

    private final void n(v$c object) {
        Object object2 = this.d;
        if (object2 != null) {
            ((BaseStageTaskAdHelper)object2).c((v$c)object);
        }
        if ((object = ((v$c)object).h()) != null) {
            object2 = ((View)object).getParent();
            boolean bl = object2 instanceof ViewGroup;
            Object object3 = null;
            object2 = bl ? (ViewGroup)object2 : null;
            if (object2 != null) {
                ((ViewGroup)object2).removeView((View)object);
            }
            object2 = this.a;
            String string2 = "binding";
            if (object2 == null) {
                Intrinsics.z(string2);
                object2 = null;
            }
            ((l)object2).b.removeAllViews();
            object2 = this.a;
            if (object2 == null) {
                Intrinsics.z(string2);
            } else {
                object3 = object2;
            }
            object2 = ((l)object3).b;
            ((ViewGroup)object2).addView((View)object);
        }
    }

    private static final int o(Context context) {
        int n8 = R$color.white_30;
        return androidx.core.content.b.getColor(context, n8);
    }

    private static final int p(Context context) {
        int n8 = R$color.white_50;
        return androidx.core.content.b.getColor(context, n8);
    }

    private static final int q(Context context) {
        int n8 = R$color.white;
        return androidx.core.content.b.getColor(context, n8);
    }

    private final void r(v$c object) {
        Object object2 = this.c;
        if (object2 != null) {
            object2.invoke(object);
        }
        object2 = ((v$c)object).e();
        Object object3 = StageTaskAdView$a.a;
        int n8 = ((Enum)object2).ordinal();
        n8 = object3[n8];
        int n9 = 2;
        boolean bl = true;
        switch (n8) {
            default: {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            case 6: {
                object2 = this.d;
                if (object2 == null) break;
                object3 = new c0;
                object3((v$c)object, this);
                ((BaseStageTaskAdHelper)object2).z((v)object, (Function0)object3);
                break;
            }
            case 5: {
                this.u((v$c)object);
                break;
            }
            case 4: {
                object2 = AdTaskState.PLAYING;
                ((v$c)object).m((AdTaskState)((Object)object2));
                this.u((v$c)object);
                this.updateUI(bl);
                StageTaskAdView.w(this, (v$c)object, null, n9, null);
                break;
            }
            case 3: {
                object2 = this.d;
                if (object2 == null) break;
                object3 = new b0;
                object3((v$c)object, this);
                ((BaseStageTaskAdHelper)object2).z((v)object, (Function0)object3);
                break;
            }
            case 1: {
                object2 = AdTaskState.DOWNLOADING;
                ((v$c)object).m((AdTaskState)((Object)object2));
                long l8 = System.currentTimeMillis();
                ((v$c)object).o(l8);
                this.u((v$c)object);
                this.updateUI(bl);
                StageTaskAdView.w(this, (v$c)object, null, n9, null);
            }
            case 2: 
            case 7: 
        }
    }

    private static final Unit s(v$c v$c, StageTaskAdView stageTaskAdView) {
        AdTaskState adTaskState = AdTaskState.CLAIMED_STAGE1;
        v$c.m(adTaskState);
        stageTaskAdView.updateUI(true);
        StageTaskAdView.w(stageTaskAdView, v$c, null, 2, null);
        return Unit.a;
    }

    private final void setBtnAction(v$c object) {
        Object object2 = this.a;
        if (object2 == null) {
            Intrinsics.z("binding");
            object2 = null;
        }
        object2 = ((l)object2).d;
        object = ((v$c)object).e();
        int[] nArray = StageTaskAdView$a.a;
        int n8 = ((Enum)object).ordinal();
        int n9 = 2;
        if ((n8 = nArray[n8]) != n9) {
            n9 = 3;
            if (n8 != n9 && n8 != (n9 = 6)) {
                n9 = 7;
                if (n8 != n9) {
                    object = "Get Now";
                    ((TextView)object2).setText((CharSequence)object);
                    n8 = this.getColorNormal();
                    ((TextView)object2).setTextColor(n8);
                } else {
                    object = "Completed";
                    ((TextView)object2).setText((CharSequence)object);
                    n8 = this.getColorCompleted();
                    ((TextView)object2).setTextColor(n8);
                }
            } else {
                object = "Claim";
                ((TextView)object2).setText((CharSequence)object);
                n8 = this.getColorNormal();
                ((TextView)object2).setTextColor(n8);
            }
        } else {
            object = "Downloading...";
            ((TextView)object2).setText((CharSequence)object);
            n8 = this.getColorDownloading();
            ((TextView)object2).setTextColor(n8);
        }
    }

    private final void setProgress(v$c object) {
        float f9;
        String string2;
        Object object2 = this.a;
        Integer n8 = null;
        if (object2 == null) {
            Intrinsics.z("binding");
            object2 = null;
        }
        object2 = ((l)object2).e;
        Object object3 = ((v$c)object).e();
        Object object4 = StageTaskAdView$a.a;
        int n9 = ((Enum)object3).ordinal();
        n9 = object4[n9];
        object4 = null;
        long l8 = 30000L;
        int n10 = 1;
        float f10 = 1.0f;
        int n11 = 100;
        switch (n9) {
            default: {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            case 7: {
                ((StageTaskProgressLayout)object2).setFirstStageProgress(n11);
                ((StageTaskProgressLayout)object2).setSecondStageProgress(n11);
                ((StageTaskProgressLayout)object2).complete();
                break;
            }
            case 6: {
                ((StageTaskProgressLayout)object2).setFirstStageProgress(n11);
                ((StageTaskProgressLayout)object2).setSecondStageProgress(n11);
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object2, false, n10, null);
                break;
            }
            case 5: {
                float f11;
                long l9;
                long l10;
                ((StageTaskProgressLayout)object2).setFirstStageProgress(n11);
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object2, false, n10, null);
                object3 = this.d;
                if (object3 != null) {
                    string2 = ((v$c)object).c().getSceneId();
                    l8 = ((BaseStageTaskAdHelper)object3).e(string2);
                }
                if ((n9 = (int)((l10 = (l9 = ((v$c)object).j()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1))) < 0) {
                    l9 = ((v$c)object).j();
                    f11 = l9;
                    f9 = l8;
                    f10 = RangesKt.l(f11 /= f9, 0.0f, f10);
                }
                f11 = n11;
                int n12 = (int)(f10 *= f11);
                ((StageTaskProgressLayout)object2).setSecondStageProgress(n12);
                break;
            }
            case 4: {
                ((StageTaskProgressLayout)object2).setFirstStageProgress(n11);
                long l11 = ((v$c)object).j();
                long l12 = 0L;
                n9 = l11 == l12 ? 0 : (l11 < l12 ? -1 : 1);
                if (n9 > 0) {
                    float f12;
                    long l13;
                    object3 = this.d;
                    if (object3 != null) {
                        string2 = ((v$c)object).c().getSceneId();
                        l8 = ((BaseStageTaskAdHelper)object3).e(string2);
                    }
                    if ((n9 = (int)((l13 = (l11 = ((v$c)object).j()) - l8) == 0L ? 0 : (l13 < 0L ? -1 : 1))) < 0) {
                        l11 = ((v$c)object).j();
                        f12 = l11;
                        f9 = l8;
                        f10 = RangesKt.l(f12 /= f9, 0.0f, f10);
                    }
                    f12 = n11;
                    int n13 = (int)(f10 *= f12);
                    ((StageTaskProgressLayout)object2).setSecondStageProgress(n13);
                } else {
                    ((StageTaskProgressLayout)object2).setSecondStageProgress(0);
                }
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object2, false, n10, null);
                break;
            }
            case 3: {
                ((StageTaskProgressLayout)object2).stopFirstStageAnimation();
                ((StageTaskProgressLayout)object2).setFirstStageProgress(n11);
                break;
            }
            case 2: {
                ((StageTaskProgressLayout)object2).setFirstStageProgress(0);
                ((StageTaskProgressLayout)object2).startFirstStageAnimation();
                break;
            }
            case 1: {
                ((StageTaskProgressLayout)object2).reset();
            }
        }
        object = u.a;
        object3 = ((u)object).j();
        if (object3 != null) {
            object3 = ((MemberTaskItem)object3).getRewardAmount();
        } else {
            n9 = 0;
            object3 = null;
            f9 = 0.0f;
        }
        object4 = new StringBuilder;
        ((StringBuilder)object4)();
        string2 = "+";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object3);
        object3 = ((StringBuilder)object4).toString();
        ((StageTaskProgressLayout)object2).setFirstStagePoints((String)object3);
        object = ((u)object).k();
        if (object != null) {
            n8 = ((MemberTaskItem)object).getRewardAmount();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(n8);
        object = ((StringBuilder)object).toString();
        ((StageTaskProgressLayout)object2).setSecondStagePoints((String)object);
    }

    private static final Unit t(v$c object, StageTaskAdView object2) {
        Object object3 = AdTaskState.COMPLETED;
        ((v$c)object).m((AdTaskState)((Object)object3));
        ((StageTaskAdView)object2).updateUI(true);
        int n8 = 2;
        Integer n9 = null;
        StageTaskAdView.w((StageTaskAdView)object2, (v$c)object, null, n8, null);
        object3 = ((StageTaskAdView)object2).d;
        if (object3 != null) {
            String string2 = ((v$c)object).i();
            object2 = ((StageTaskAdView)object2).d;
            if (object2 != null) {
                object = ((v$c)object).c().getSceneId();
                int n10 = ((BaseStageTaskAdHelper)object2).q((String)object);
                n9 = n10;
            }
            ((BaseStageTaskAdHelper)object3).y(string2, n9);
        }
        return Unit.a;
    }

    private final void u(v$c object) {
        NativeWrapperAdView nativeWrapperAdView = ((v$c)object).h();
        if (nativeWrapperAdView != null) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = ((v$c)object).c();
            r r8 = ((v$c)object).d();
            object = ((v$c)object).k();
            nativeWrapperAdView.simulatingClick(biddingIntermediateMaterialBean, r8, (com.transsion.ad.bidding.base.u)object);
        }
    }

    public static /* synthetic */ void updateUI$default(StageTaskAdView stageTaskAdView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        stageTaskAdView.updateUI(bl);
    }

    private final void v(v$c object, AdTaskState adTaskState) {
        u u8 = u.a;
        object = ((v$c)object).i();
        u8.v((String)object, adTaskState);
    }

    static /* synthetic */ void w(StageTaskAdView stageTaskAdView, v$c v$c, AdTaskState adTaskState, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            adTaskState = v$c.e();
        }
        stageTaskAdView.v(v$c, adTaskState);
    }

    private final void x() {
        l l8 = this.a;
        if (l8 == null) {
            Intrinsics.z("binding");
            l8 = null;
        }
        AppCompatTextView appCompatTextView = l8.d;
        Intrinsics.g(appCompatTextView, "btnAction");
        a0 a02 = new a0(this);
        jg.c.c(appCompatTextView, 0L, a02, 1, null);
    }

    private static final Unit y(StageTaskAdView stageTaskAdView, View object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        object = stageTaskAdView.b;
        if (object != null) {
            stageTaskAdView.r((v$c)object);
        }
        return Unit.a;
    }

    public final void destroy() {
        l l8 = this.a;
        if (l8 == null) {
            Intrinsics.z("binding");
            l8 = null;
        }
        l8.e.stopFirstStageAnimation();
        this.b = null;
        this.d = null;
    }

    public final boolean isBind() {
        boolean bl;
        v$c v$c = this.b;
        if (v$c != null) {
            bl = true;
        } else {
            bl = false;
            v$c = null;
        }
        return bl;
    }

    public final void setAdHelper(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        this.d = baseStageTaskAdHelper;
    }

    public final void setClickCallback(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.c = function1;
    }

    public final void setData(v$c v$c) {
        this.b = v$c;
        if (v$c != null) {
            int n8 = 1;
            StageTaskAdView.updateUI$default(this, false, n8, null);
        }
    }

    public final void updateUI(boolean bl) {
        v$c v$c = this.b;
        if (v$c != null) {
            if (!bl) {
                this.n(v$c);
            }
            this.setProgress(v$c);
            this.setBtnAction(v$c);
        }
    }
}

