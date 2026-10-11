/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tn.lib.widget.R$color;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.task.ad.StageTaskProgressLayout;
import com.transsion.rewardscenter.task.dada.DadaActivateView$a;
import com.transsion.rewardscenter.task.dada.DadaActivateView$checkSetDefault$1;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$1;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$2;
import com.transsion.rewardscenter.task.dada.DadaTaskState;
import com.transsion.rewardscenter.task.dada.a;
import com.transsion.rewardscenter.task.dada.b;
import com.transsion.rewardscenter.task.dada.c;
import com.transsion.rewardscenter.task.dada.d;
import com.transsion.rewardscenter.task.dada.e;
import com.transsion.rewardscenter.task.dada.f;
import com.transsion.rewardscenter.task.dada.g;
import com.transsion.rewardscenter.task.dada.h;
import com.transsion.rewardscenter.task.dada.i;
import com.transsion.rewardscenter.task.dada.q;
import com.transsion.rewardscenter.task.dada.r;
import com.transsion.rewardscenter.utils.o;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a$a;

public final class DadaActivateView
extends ConstraintLayout {
    public static final int $stable = 8;
    private final String a;
    private wp.a b;
    private r c;
    private MemberTaskItem d;
    private MemberTaskItem e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final List i;
    private String j;
    private vp.g k;

    public DadaActivateView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public DadaActivateView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public DadaActivateView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "dada_keyboard";
        boolean bl = true;
        this.c = object2 = new r(null, bl ? 1 : 0, null);
        object2 = new a((Context)object);
        this.f = object2 = LazyKt.b((Function0)object2);
        object2 = new b((Context)object);
        this.g = object2 = LazyKt.b((Function0)object2);
        object2 = new c((Context)object);
        this.h = object2 = LazyKt.b((Function0)object2);
        this.i = object2 = CollectionsKt.o("com.dada.inputmethod", "com.dada.inputmethod.tecno", "com.dada.inputmethod.itel", "com.dada.inputmethod.infinix");
        this.j = "";
        object = vp.g.c(LayoutInflater.from((Context)object), this, bl);
        Intrinsics.g(object, "inflate(...)");
        this.k = object;
        this.x();
        this.w();
    }

    public /* synthetic */ DadaActivateView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private static final Unit A(DadaActivateView dadaActivateView, String string2, boolean bl) {
        if (!bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string3 = "RewardsCenter";
            String string4 = "Failed to open PalmPlay.";
            a$a.f(a$a, string3, string4, false, n8, null);
            i i8 = new i(dadaActivateView);
            int n9 = 2;
            DadaActivateView.N(dadaActivateView, string2, null, i8, n9, null);
        } else {
            string2 = "ps";
            dadaActivateView.H(string2);
        }
        return Unit.a;
    }

    private static final Unit B(DadaActivateView dadaActivateView, boolean bl) {
        if (!bl) {
            dadaActivateView.H("fail");
            dadaActivateView = null;
            String string2 = "Failed to open app store.";
            p.a(false, string2);
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string3 = "RewardsCenter";
            String string4 = "Failed to open Google Play.";
            a$a.f(a$a, string3, string4, false, n8, null);
        } else {
            String string5 = "gp";
            dadaActivateView.H(string5);
        }
        return Unit.a;
    }

    private static final Unit C(DadaActivateView object, String object2) {
        object2 = ((View)object).getContext();
        int n8 = R$string.dada_set_default_failed_tips;
        object2 = ((Context)object2).getString(n8);
        Intrinsics.g(object2, "getString(...)");
        p.a(false, (String)object2);
        object = ((DadaActivateView)object).c;
        object2 = DadaTaskState.CLAIMED_STAGE1;
        ((r)object).b((DadaTaskState)((Object)object2));
        return Unit.a;
    }

    private static final Unit D(DadaActivateView object, boolean bl) {
        if (!bl) {
            Object object2 = ((View)object).getContext();
            int n8 = R$string.dada_set_default_tips;
            Serializable serializable = ((DadaActivateView)object).e;
            int n9 = serializable != null && (serializable = ((MemberTaskItem)serializable).getRewardAmount()) != null ? (Integer)serializable : 10;
            serializable = Integer.valueOf(n9);
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            objectArray[0] = serializable;
            object2 = ((Context)object2).getString(n8, objectArray);
            String string2 = "getString(...)";
            Intrinsics.g(object2, string2);
            p.a(false, (String)object2);
            object = ((DadaActivateView)object).c;
            object2 = DadaTaskState.CLAIMED_STAGE1;
            ((r)object).b((DadaTaskState)((Object)object2));
        }
        return Unit.a;
    }

    private final void E() {
        String string2 = this.getInstalledDadaPkgName();
        boolean bl = StringsKt.q0(string2);
        if (bl) {
            this.z();
        } else {
            h h9 = new h();
            int n8 = 2;
            String string3 = "push://dada.com?action=openguide&utm_source=MBPoint";
            DadaActivateView.N(this, string3, null, h9, n8, null);
        }
    }

    private static final Unit F(boolean bl) {
        if (!bl) {
            bl = false;
            String string2 = "Failed to open app.";
            p.a(false, string2);
        }
        return Unit.a;
    }

    private final void G() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = this.a;
        hashMap.put("module_name", string2);
        hashMap.put("is_installed", "1");
        hj.i.a.z("broadcast", hashMap, "rewards_center");
    }

    private final void H(String string2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = this.a;
        hashMap.put("module_name", string3);
        String string4 = this.c.a().name();
        string3 = "ad_state";
        hashMap.put(string3, string4);
        if (string2 != null) {
            string4 = "source";
            hashMap.put(string4, string2);
        }
        hj.i.a.p("rewards_center", hashMap);
    }

    static /* synthetic */ void I(DadaActivateView dadaActivateView, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        dadaActivateView.H(string2);
    }

    private final void J() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "dada_keyboard";
        hashMap.put("module_name", string2);
        String string3 = this.j;
        boolean bl = StringsKt.q0(string3);
        string3 = !bl ? "1" : "0";
        hashMap.put("is_installed", string3);
        hj.i.a.D("rewards_center", hashMap);
    }

    private final void K() {
        AppCompatTextView appCompatTextView = this.k.b;
        Object object = this.c.a();
        int[] nArray = DadaActivateView$a.a;
        int n8 = object.ordinal();
        n8 = nArray[n8];
        switch (n8) {
            default: {
                object = "Get Now";
                appCompatTextView.setText((CharSequence)object);
                n8 = this.getColorNormal();
                appCompatTextView.setTextColor(n8);
                break;
            }
            case 7: {
                object = "Completed";
                appCompatTextView.setText((CharSequence)object);
                n8 = this.getColorCompleted();
                appCompatTextView.setTextColor(n8);
                break;
            }
            case 4: 
            case 5: {
                object = " Go ";
                appCompatTextView.setText((CharSequence)object);
                n8 = this.getColorNormal();
                appCompatTextView.setTextColor(n8);
                break;
            }
            case 3: 
            case 6: {
                object = "Claim";
                appCompatTextView.setText((CharSequence)object);
                n8 = this.getColorNormal();
                appCompatTextView.setTextColor(n8);
                break;
            }
            case 2: {
                object = "Downloading...";
                appCompatTextView.setText((CharSequence)object);
                n8 = this.getColorDownloading();
                appCompatTextView.setTextColor(n8);
            }
        }
    }

    private final void L() {
        Object object = this.k.d;
        Object object2 = this.c.a();
        Object object3 = DadaActivateView$a.a;
        int n8 = ((Enum)object2).ordinal();
        n8 = object3[n8];
        int n9 = 1;
        Integer n10 = null;
        String string2 = null;
        int n11 = 100;
        switch (n8) {
            default: {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            case 7: {
                ((StageTaskProgressLayout)object).setFirstStageProgress(n11);
                ((StageTaskProgressLayout)object).setSecondStageProgress(n11);
                ((StageTaskProgressLayout)object).complete();
                break;
            }
            case 6: {
                ((StageTaskProgressLayout)object).setFirstStageProgress(n11);
                ((StageTaskProgressLayout)object).setSecondStageProgress(n11);
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object, false, n9, null);
                break;
            }
            case 5: {
                ((StageTaskProgressLayout)object).setFirstStageProgress(n11);
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object, false, n9, null);
                ((StageTaskProgressLayout)object).setSecondStageProgress(0);
                break;
            }
            case 4: {
                ((StageTaskProgressLayout)object).setFirstStageProgress(n11);
                StageTaskProgressLayout.setFirstStagePointIcon$default((StageTaskProgressLayout)object, false, n9, null);
                break;
            }
            case 3: {
                ((StageTaskProgressLayout)object).stopFirstStageAnimation();
                ((StageTaskProgressLayout)object).setFirstStageProgress(n11);
                break;
            }
            case 2: {
                ((StageTaskProgressLayout)object).setFirstStageProgress(0);
                ((StageTaskProgressLayout)object).startFirstStageAnimation();
                break;
            }
            case 1: {
                ((StageTaskProgressLayout)object).reset();
            }
        }
        object2 = this.d;
        if (object2 != null) {
            object2 = ((MemberTaskItem)object2).getRewardAmount();
        } else {
            n8 = 0;
            object2 = null;
        }
        object3 = new StringBuilder;
        ((StringBuilder)object3)();
        string2 = "+";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(object2);
        object2 = ((StringBuilder)object3).toString();
        ((StageTaskProgressLayout)object).setFirstStagePoints((String)object2);
        object2 = this.e;
        if (object2 != null) {
            n10 = ((MemberTaskItem)object2).getRewardAmount();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(n10);
        object2 = ((StringBuilder)object2).toString();
        ((StageTaskProgressLayout)object).setSecondStagePoints((String)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void M(String object, String object2, Function1 function1) {
        String string2;
        Object object3;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    try {
                        object3 = Result.Companion;
                        string2 = "android.intent.action.VIEW";
                        object3 = new Intent(string2);
                        object = Uri.parse((String)object);
                        ((Intent)object3).setData((Uri)object);
                        if (object2 == null) break block3;
                        ((Intent)object3).setPackage((String)object2);
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                int n8 = 0x10000000;
                ((Intent)object3).addFlags(n8);
                object = this.getContext();
                ((Context)object).startActivity((Intent)object3);
                object = Boolean.TRUE;
                function1.invoke(object);
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block5;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object3 = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("--> Failed to open: ");
            ((StringBuilder)object2).append(object);
            String string3 = ((StringBuilder)object2).toString();
            int n9 = 4;
            string2 = "RewardsCenter";
            a$a.f((a$a)object3, string2, string3, false, n9, null);
            object = Boolean.FALSE;
            function1.invoke(object);
        }
    }

    static /* synthetic */ void N(DadaActivateView dadaActivateView, String string2, String string3, Function1 function1, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        dadaActivateView.M(string2, string3, function1);
    }

    private final void O() {
        this.L();
        this.K();
    }

    public static final /* synthetic */ wp.a access$getCtxConfig$p(DadaActivateView dadaActivateView) {
        return dadaActivateView.b;
    }

    public static final /* synthetic */ void access$setTaskState(DadaActivateView dadaActivateView, DadaTaskState dadaTaskState) {
        dadaActivateView.setTaskState(dadaTaskState);
    }

    private final int getColorCompleted() {
        return ((Number)this.h.getValue()).intValue();
    }

    private final int getColorDownloading() {
        return ((Number)this.g.getValue()).intValue();
    }

    private final int getColorNormal() {
        return ((Number)this.f.getValue()).intValue();
    }

    private final String getInstalledDadaPkgName() {
        boolean bl;
        Iterator iterator = this.i.iterator();
        while (bl = iterator.hasNext()) {
            String string2 = (String)iterator.next();
            o o8 = o.a;
            Context context = this.getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(context, string3);
            boolean bl2 = o8.a(context, string2);
            if (!bl2) continue;
            return string2;
        }
        return "";
    }

    public static /* synthetic */ Unit h(DadaActivateView dadaActivateView, boolean bl) {
        return DadaActivateView.D(dadaActivateView, bl);
    }

    public static /* synthetic */ int i(Context context) {
        return DadaActivateView.t(context);
    }

    public static /* synthetic */ Unit j(DadaActivateView dadaActivateView, boolean bl) {
        return DadaActivateView.B(dadaActivateView, bl);
    }

    public static /* synthetic */ Unit k(DadaActivateView dadaActivateView, String string2) {
        return DadaActivateView.C(dadaActivateView, string2);
    }

    public static /* synthetic */ Unit l(DadaActivateView dadaActivateView, View view) {
        return DadaActivateView.y(dadaActivateView, view);
    }

    public static /* synthetic */ int m(Context context) {
        return DadaActivateView.u(context);
    }

    public static /* synthetic */ int n(Context context) {
        return DadaActivateView.s(context);
    }

    public static /* synthetic */ Unit o(DadaActivateView dadaActivateView, String string2, boolean bl) {
        return DadaActivateView.A(dadaActivateView, string2, bl);
    }

    public static /* synthetic */ Unit p(boolean bl) {
        return DadaActivateView.F(bl);
    }

    private final void q(long l8, Function1 function1, Function1 function12) {
        n0 n02;
        Object object = this.b;
        if (object != null && (n02 = ((wp.a)object).b()) != null) {
            object = new DadaActivateView$checkSetDefault$1(this, l8, function1, function12, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, (Function2)object, n8, null);
        }
    }

    static /* synthetic */ void r(DadaActivateView dadaActivateView, long l8, Function1 function1, Function1 function12, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            l8 = 2000L;
        }
        if ((n9 = n8 & 2) != 0) {
            function1 = null;
        }
        if ((n8 &= 4) != 0) {
            function12 = null;
        }
        dadaActivateView.q(l8, function1, function12);
    }

    private static final int s(Context context) {
        int n8 = R$color.white_50;
        return androidx.core.content.b.getColor(context, n8);
    }

    private final void setTaskState(DadaTaskState object) {
        this.c.b((DadaTaskState)((Object)object));
        this.O();
        object = q.a;
        String string2 = this.j;
        DadaTaskState dadaTaskState = this.c.a();
        ((q)object).e(string2, dadaTaskState);
    }

    private static final int t(Context context) {
        int n8 = R$color.white_50;
        return androidx.core.content.b.getColor(context, n8);
    }

    private static final int u(Context context) {
        int n8 = R$color.white;
        return androidx.core.content.b.getColor(context, n8);
    }

    private final void v() {
        Object object;
        Object object2;
        Object object3 = this.c.a();
        if (object3 != (object2 = DadaTaskState.NORMAL)) {
            object = 1;
            DadaActivateView.I(this, null, object, null);
        }
        object3 = this.c.a();
        object2 = DadaActivateView$a.a;
        object = object3.ordinal();
        object = (Object)object2[object];
        switch (object) {
            default: {
                object3 = new NoWhenBranchMatchedException();
                throw object3;
            }
            case 6: {
                n0 n02;
                object3 = this.b;
                if (object3 == null || (n02 = ((wp.a)object3).b()) == null) break;
                DadaActivateView$handleActionClick$2 dadaActivateView$handleActionClick$2 = new DadaActivateView$handleActionClick$2(this, null);
                int n8 = 3;
                kotlinx.coroutines.i.d(n02, null, null, dadaActivateView$handleActionClick$2, n8, null);
                break;
            }
            case 4: {
                this.E();
                object3 = this.c;
                object2 = DadaTaskState.SETTING;
                ((r)object3).b((DadaTaskState)((Object)object2));
                this.O();
                break;
            }
            case 3: {
                n0 n03;
                object3 = this.b;
                if (object3 == null || (n03 = ((wp.a)object3).b()) == null) break;
                DadaActivateView$handleActionClick$1 dadaActivateView$handleActionClick$1 = new DadaActivateView$handleActionClick$1(this, null);
                int n9 = 3;
                kotlinx.coroutines.i.d(n03, null, null, dadaActivateView$handleActionClick$1, n9, null);
                break;
            }
            case 1: {
                this.z();
                object3 = this.c;
                object2 = DadaTaskState.DOWNLOADING;
                ((r)object3).b((DadaTaskState)((Object)object2));
                this.O();
            }
            case 2: 
            case 5: 
            case 7: 
        }
    }

    private final void w() {
        boolean bl;
        Object object = this.c;
        Object object2 = q.a;
        Object object3 = this.i;
        if ((object2 = object2.c((List)object3)) == null) {
            object2 = DadaTaskState.NORMAL;
        }
        ((r)object).b((DadaTaskState)((Object)object2));
        object3 = lg.a.a;
        object = this.c;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("check DaDa task state, taskState = ");
        ((StringBuilder)object2).append(object);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "RewardsCenter";
        a$a.f((a$a)object3, string3, string2, false, n8, null);
        this.j = object = this.getInstalledDadaPkgName();
        object = this.c.a();
        object2 = DadaTaskState.NORMAL;
        if (!(object != object2 && (object = this.c.a()) != (object2 = DadaTaskState.DOWNLOADING) || (bl = StringsKt.q0((CharSequence)(object = this.j))))) {
            object = DadaTaskState.INSTALLED;
            this.setTaskState((DadaTaskState)((Object)object));
        }
        this.J();
    }

    private final void x() {
        StageTaskProgressLayout stageTaskProgressLayout = this.k.d;
        Object object = this.getResources();
        int n8 = R$string.dada_first_stage;
        object = ((Resources)object).getString(n8);
        String string2 = "getString(...)";
        Intrinsics.g(object, string2);
        stageTaskProgressLayout.setFirstStageText((String)object);
        stageTaskProgressLayout = this.k.d;
        object = this.getResources();
        int n9 = R$string.dada_second_stage;
        object = ((Resources)object).getString(n9);
        Intrinsics.g(object, string2);
        stageTaskProgressLayout.setSecondStageText((String)object);
        object = this.k.b;
        Intrinsics.g(object, "btnAction");
        f f9 = new f(this);
        jg.c.c((View)object, 0L, f9, 1, null);
    }

    private static final Unit y(DadaActivateView dadaActivateView, View view) {
        Intrinsics.h(view, "it");
        dadaActivateView.v();
        return Unit.a;
    }

    private final void z() {
        g g9 = new g(this, "https://play.google.com/store/apps/details?id=com.dada.inputmethod&referrer=MBPoint");
        this.M("palmplay://thirdlauncher.com/?entryType=AppDetail&packageName=com.dada.inputmethod&_source=CrossPro_MBPonit_dada&referrer=CrossPro_MBPoint_dada", "com.transsnet.store", g9);
    }

    public final void destroy() {
        this.k.d.stopFirstStageAnimation();
        this.b = null;
    }

    public final MemberTaskItem getStage1stTaskInfo() {
        return this.d;
    }

    public final MemberTaskItem getStage2ndTaskInfo() {
        return this.e;
    }

    public final boolean isCompleted() {
        boolean bl;
        DadaTaskState dadaTaskState;
        DadaTaskState dadaTaskState2 = this.c.a();
        if (dadaTaskState2 == (dadaTaskState = DadaTaskState.COMPLETED)) {
            bl = true;
        } else {
            bl = false;
            dadaTaskState2 = null;
        }
        return bl;
    }

    public final void onPackageInstall(String object) {
        Intrinsics.h(object, "pkgName");
        Object object2 = this.i;
        boolean bl = object2.contains(object);
        if (bl) {
            this.j = object;
            object = this.c.a();
            if (object == (object2 = DadaTaskState.NORMAL) || (object = this.c.a()) == (object2 = DadaTaskState.DOWNLOADING)) {
                object = DadaTaskState.INSTALLED;
                this.setTaskState((DadaTaskState)((Object)object));
                this.G();
            }
        }
    }

    public final void onResume() {
        DadaTaskState dadaTaskState;
        DadaTaskState dadaTaskState2 = this.c.a();
        if (dadaTaskState2 == (dadaTaskState = DadaTaskState.SETTING)) {
            d d9 = new d(this);
            e e9 = new e(this);
            int n8 = 1;
            long l8 = 0L;
            DadaActivateView.r(this, l8, d9, e9, n8, null);
        }
    }

    public final void setCtxConfig(wp.a object, List object2) {
        boolean bl;
        TaskType taskType;
        Object object3;
        int n8;
        int n9;
        int n10;
        Object object4;
        Object object5;
        block4: {
            block3: {
                object5 = "tasks";
                Intrinsics.h(object2, (String)object5);
                this.b = object;
                object2 = (Iterable)object2;
                object = object2.iterator();
                do {
                    n8 = object.hasNext();
                    object3 = null;
                    if (n8 == 0) break block3;
                    object4 = object5 = object.next();
                    object4 = ((MemberTaskItem)object5).getTaskSubType();
                    taskType = TaskType.DADA_STAGE_1ST;
                    n9 = taskType.getValue();
                } while (object4 == null || (n10 = ((Integer)object4).intValue()) != n9);
                break block4;
            }
            n8 = 0;
            object5 = null;
        }
        this.d = object5 = (MemberTaskItem)object5;
        object = object2.iterator();
        while (bl = object.hasNext()) {
            object5 = object2 = object.next();
            object5 = ((MemberTaskItem)object2).getTaskSubType();
            object4 = TaskType.DADA_STAGE_2ND;
            n10 = ((TaskType)((Object)object4)).getValue();
            if (object5 == null || (n8 = ((Integer)object5).intValue()) != n10) continue;
            object3 = object2;
            break;
        }
        this.e = object3 = (MemberTaskItem)object3;
        object = this.c.a();
        if (object == (object2 = DadaTaskState.CLAIMED_STAGE1)) {
            int n11 = 6;
            long l8 = 0L;
            n9 = 0;
            taskType = null;
            object5 = this;
            DadaActivateView.r(this, l8, null, null, n11, null);
        }
        a$a a$a = lg.a.a;
        object = this.c.a();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("---> setCtxConfig state:");
        ((StringBuilder)object2).append(object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "RewardsCenter", string2, false, 4, null);
        this.O();
    }

    public final void setStage1stTaskInfo(MemberTaskItem memberTaskItem) {
        this.d = memberTaskItem;
    }

    public final void setStage2ndTaskInfo(MemberTaskItem memberTaskItem) {
        this.e = memberTaskItem;
    }
}

