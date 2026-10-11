/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$a;
import com.transsion.rewardscenter.task.ad.MemberTaskAdView;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.member.MemberTaskView;
import com.transsion.rewardscenter.view.RewardsCenterTaskView$a;
import com.transsion.rewardscenterapi.Task;
import com.transsion.rewardscenterapi.TaskGroup;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import vp.i;
import wp.a;
import xp.d;

public final class RewardsCenterTaskView
extends ConstraintLayout {
    public static final int $stable = 8;
    private i a;
    private Task b;
    private List c;
    private List d;
    private List e;
    private a f;
    private DadaActivateView g;
    private MemberTaskAdView h;
    private MemberTaskView i;
    private final RewardsCenterTaskView$a j;

    public RewardsCenterTaskView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RewardsCenterTaskView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RewardsCenterTaskView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = object2 = vp.i.c(LayoutInflater.from((Context)object), this, true);
        this.h = object2 = new MemberTaskAdView((Context)object, null, 0, 6, null);
        this.i = object2 = new MemberTaskView((Context)object, null, 0, 6, null);
        this.j = object = new RewardsCenterTaskView$a(this);
    }

    public /* synthetic */ RewardsCenterTaskView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static final /* synthetic */ a access$getCtxConfig$p(RewardsCenterTaskView rewardsCenterTaskView) {
        return rewardsCenterTaskView.f;
    }

    public static /* synthetic */ void h(RewardsCenterTaskView rewardsCenterTaskView) {
        RewardsCenterTaskView.i(rewardsCenterTaskView);
    }

    private static final void i(RewardsCenterTaskView rewardsCenterTaskView) {
        Object object = rewardsCenterTaskView.getParent();
        while (object != null) {
            float f9;
            int n8 = object instanceof NestedScrollView;
            if (n8 != 0) {
                Rect rect = new Rect();
                rewardsCenterTaskView.getDrawingRect(rect);
                object = (NestedScrollView)object;
                ((ViewGroup)object).offsetDescendantRectToMyCoords(rewardsCenterTaskView, rect);
                f9 = 8;
                float f10 = rewardsCenterTaskView.getResources().getDisplayMetrics().density;
                int n9 = (int)(f9 * f10);
                n8 = rect.top - n9;
                n8 = Math.max(0, n8);
                ((NestedScrollView)object).smoothScrollTo(0, n8);
                return;
            }
            n8 = object instanceof View;
            f9 = 0.0f;
            object = n8 != 0 ? (View)object : null;
            if (object != null) {
                object = ((View)object).getParent();
                continue;
            }
            object = null;
        }
    }

    public final void destroy() {
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            ((DadaActivateView)constraintLayout).destroy();
        }
        if ((constraintLayout = this.h) != null) {
            ((MemberTaskAdView)constraintLayout).setClaimListener(null);
        }
        if ((constraintLayout = this.h) != null) {
            ((MemberTaskAdView)constraintLayout).destroy();
        }
        if ((constraintLayout = this.i) != null) {
            ((MemberTaskView)constraintLayout).destroy();
        }
        this.f = null;
    }

    public final void onPackageInstall(String string2) {
        if (string2 != null) {
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                ((DadaActivateView)constraintLayout).onPackageInstall(string2);
            }
            if ((constraintLayout = this.h) != null) {
                ((MemberTaskAdView)constraintLayout).onPackageInstall(string2);
            }
        }
    }

    public final void onPause() {
        MemberTaskAdView memberTaskAdView = this.h;
        if (memberTaskAdView != null) {
            memberTaskAdView.onPause();
        }
    }

    public final void onResume() {
        ConstraintLayout constraintLayout = this.g;
        if (constraintLayout != null) {
            ((DadaActivateView)constraintLayout).onResume();
        }
        if ((constraintLayout = this.h) != null) {
            ((MemberTaskAdView)constraintLayout).onResume();
        }
        if ((constraintLayout = this.i) != null) {
            ((MemberTaskView)constraintLayout).onResume();
        }
    }

    public final void scrollToSelf() {
        d d9 = new d(this);
        this.post(d9);
    }

    public final void setCtxConfig(a a9) {
        Object object = "config";
        Intrinsics.h(a9, (String)object);
        this.f = a9;
        if (a9 != null) {
            object = this.h;
            if (object != null) {
                ((MemberTaskAdView)object).setCtxConfig(a9);
            }
            if ((object = this.i) != null) {
                ((MemberTaskView)object).setCtxConfig(a9);
            }
        }
    }

    public final void setTaskData(Task iterator) {
        int n8;
        Object object;
        int n9;
        int n10;
        int n11;
        Object object2;
        Object object3;
        int n12;
        this.b = iterator;
        Object object4 = this.a;
        if (object4 != null && (object4 = ((i)object4).c) != null) {
            ((ViewGroup)object4).removeAllViews();
        }
        this.g = null;
        object4 = new Object();
        if (iterator != null && (iterator = ((Task)((Object)iterator)).getTaskGroups()) != null) {
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n12 = iterator.hasNext()) != 0) {
                Object object5;
                object3 = (TaskGroup)iterator.next();
                object2 = ((TaskGroup)object3).getGroupType();
                if (object2 == null) continue;
                n11 = ((String)object2).hashCode();
                if (n11 != (n10 = 116765)) {
                    n10 = 3075514;
                    if (n11 != n10) {
                        n10 = 106845584;
                        if (n11 != n10 || (n9 = (int)(((String)object2).equals(object5 = "point") ? 1 : 0)) == 0) continue;
                        this.d = object3 = ((TaskGroup)object3).getTasks();
                        if (object3 == null) continue;
                        object2 = u.a;
                        ((u)object2).r((List)object3);
                        object3 = this.h;
                        if (object3 != null) {
                            object2 = this.j;
                            ((MemberTaskAdView)object3).setClaimListener((BaseStageTaskAdHelper$a)object2);
                        }
                        if ((object3 = this.h) == null) continue;
                        object4.add(object3);
                        continue;
                    }
                    object5 = "dada";
                    n9 = ((String)object2).equals(object5) ? 1 : 0;
                    if (n9 == 0) continue;
                    this.c = object3 = ((TaskGroup)object3).getTasks();
                    if (object3 == null || (n9 = (int)(object3.isEmpty() ? 1 : 0)) != 0) continue;
                    object = this.getContext();
                    Intrinsics.g(object, "getContext(...)");
                    int n13 = 6;
                    n8 = 0;
                    int n14 = 0;
                    object5 = object2;
                    object2 = new DadaActivateView((Context)object, null, 0, n13, null);
                    object5 = this.f;
                    ((DadaActivateView)object2).setCtxConfig((a)object5, (List)object3);
                    this.g = object2;
                    n12 = ((DadaActivateView)object2).isCompleted() ? 1 : 0;
                    if (n12 == 0) {
                        object3 = this.g;
                        if (object3 == null) continue;
                        object4.add(object3);
                        continue;
                    }
                    object2 = lg.a.a;
                    n14 = 4;
                    n13 = 0;
                    object5 = "RewardsCenter";
                    object = "---> dada task completed";
                    n8 = 0;
                    a$a.f((a$a)object2, (String)object5, (String)object, false, n14, null);
                    continue;
                }
                object5 = "vip";
                n9 = ((String)object2).equals(object5) ? 1 : 0;
                if (n9 == 0) continue;
                this.e = object3 = ((TaskGroup)object3).getTasks();
                if (object3 == null) continue;
                object2 = this.i;
                if (object2 != null) {
                    ((MemberTaskView)object2).setTaskData((List)object3);
                }
                if ((object3 = this.i) == null) continue;
                object4.add(object3);
            }
        }
        iterator = object4.iterator();
        n12 = 0;
        object3 = null;
        while ((n9 = iterator.hasNext()) != 0) {
            object2 = iterator.next();
            n11 = n12 + 1;
            if (n12 < 0) {
                CollectionsKt.u();
            }
            object2 = (View)object2;
            object = this.a;
            if (object != null && (object = ((i)object).c) != null) {
                ((ViewGroup)object).addView((View)object2);
            }
            n9 = object4.size();
            n10 = 1;
            if (n12 < (n9 -= n10)) {
                object2 = this.getContext();
                object3 = new View((Context)object2);
                n8 = -1;
                object2 = new LinearLayout.LayoutParams(n8, n10);
                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object2);
                n9 = Color.parseColor("#0F000000");
                ((View)object3).setBackgroundColor(n9);
                object2 = this.a;
                if (object2 != null && (object2 = ((i)object2).c) != null) {
                    ((ViewGroup)object2).addView((View)object3);
                }
            }
            n12 = n11;
        }
    }
}

