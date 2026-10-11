package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenterapi.MemberTaskItem;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import vp.l;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001e\u0010\u0010J0\u0010#\u001a\u00020\n2!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020%¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\fR\u0016\u0010/\u001a\u00020,8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R3\u00104\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001b\u0010B\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;¨\u0006C"}, d2 = {"Lcom/transsion/rewardscenter/task/ad/StageTaskAdView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "x", "()V", "Lcom/transsion/rewardscenter/task/ad/v$c;", "item", "n", "(Lcom/transsion/rewardscenter/task/ad/v$c;)V", "setProgress", "setBtnAction", "r", "u", "Lcom/transsion/rewardscenter/task/ad/AdTaskState;", "adTaskState", "v", "(Lcom/transsion/rewardscenter/task/ad/v$c;Lcom/transsion/rewardscenter/task/ad/AdTaskState;)V", "Lcom/transsion/rewardscenter/task/ad/BaseStageTaskAdHelper;", "helper", "setAdHelper", "(Lcom/transsion/rewardscenter/task/ad/BaseStageTaskAdHelper;)V", "stageItem", "setData", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callback", "setClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "", "skipAd", "updateUI", "(Z)V", "isBind", "()Z", "destroy", "Lvp/l;", "a", "Lvp/l;", "binding", "b", "Lcom/transsion/rewardscenter/task/ad/v$c;", "c", "Lkotlin/jvm/functions/Function1;", "clickCallback", "d", "Lcom/transsion/rewardscenter/task/ad/BaseStageTaskAdHelper;", "adHelper", "e", "Lkotlin/Lazy;", "getColorNormal", "()I", "colorNormal", "f", "getColorDownloading", "colorDownloading", "g", "getColorCompleted", "colorCompleted", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StageTaskAdView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private l f59913a;

    /* renamed from: b  reason: collision with root package name */
    private v.c f59914b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f59915c;

    /* renamed from: d  reason: collision with root package name */
    private BaseStageTaskAdHelper f59916d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f59917e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f59918f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f59919g;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59920a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.rewardscenter.task.ad.AdTaskState[] r0 = com.transsion.rewardscenter.task.ad.AdTaskState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.NORMAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.DOWNLOADING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.INSTALLED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.CLAIMED_STAGE1     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.PLAYING     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.PLAYED     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.rewardscenter.task.ad.AdTaskState r1 = com.transsion.rewardscenter.task.ad.AdTaskState.COMPLETED     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f59920a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.StageTaskAdView.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final int getColorCompleted() {
        return ((Number) this.f59919g.getValue()).intValue();
    }

    private final int getColorDownloading() {
        return ((Number) this.f59918f.getValue()).intValue();
    }

    private final int getColorNormal() {
        return ((Number) this.f59917e.getValue()).intValue();
    }

    private final void n(v.c cVar) {
        ViewGroup viewGroup;
        BaseStageTaskAdHelper baseStageTaskAdHelper = this.f59916d;
        if (baseStageTaskAdHelper != null) {
            baseStageTaskAdHelper.c(cVar);
        }
        NativeWrapperAdView h11 = cVar.h();
        if (h11 != null) {
            ViewParent parent = h11.getParent();
            l lVar = null;
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(h11);
            }
            l lVar2 = this.f59913a;
            if (lVar2 == null) {
                Intrinsics.z("binding");
                lVar2 = null;
            }
            lVar2.f63990b.removeAllViews();
            l lVar3 = this.f59913a;
            if (lVar3 == null) {
                Intrinsics.z("binding");
            } else {
                lVar = lVar3;
            }
            lVar.f63990b.addView(h11);
        }
    }

    /* access modifiers changed from: private */
    public static final int o(Context context) {
        return b.getColor(context, R$color.white_30);
    }

    /* access modifiers changed from: private */
    public static final int p(Context context) {
        return b.getColor(context, R$color.white_50);
    }

    /* access modifiers changed from: private */
    public static final int q(Context context) {
        return b.getColor(context, R$color.white);
    }

    private final void r(v.c cVar) {
        Function1 function1 = this.f59915c;
        if (function1 != null) {
            function1.invoke(cVar);
        }
        switch (a.f59920a[cVar.e().ordinal()]) {
            case 1:
                cVar.m(AdTaskState.DOWNLOADING);
                cVar.o(System.currentTimeMillis());
                u(cVar);
                updateUI(true);
                w(this, cVar, (AdTaskState) null, 2, (Object) null);
                return;
            case 2:
            case 7:
                return;
            case 3:
                BaseStageTaskAdHelper baseStageTaskAdHelper = this.f59916d;
                if (baseStageTaskAdHelper != null) {
                    baseStageTaskAdHelper.z(cVar, new b0(cVar, this));
                    return;
                }
                return;
            case 4:
                cVar.m(AdTaskState.PLAYING);
                u(cVar);
                updateUI(true);
                w(this, cVar, (AdTaskState) null, 2, (Object) null);
                return;
            case 5:
                u(cVar);
                return;
            case 6:
                BaseStageTaskAdHelper baseStageTaskAdHelper2 = this.f59916d;
                if (baseStageTaskAdHelper2 != null) {
                    baseStageTaskAdHelper2.z(cVar, new c0(cVar, this));
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit s(v.c cVar, StageTaskAdView stageTaskAdView) {
        cVar.m(AdTaskState.CLAIMED_STAGE1);
        stageTaskAdView.updateUI(true);
        w(stageTaskAdView, cVar, (AdTaskState) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void setBtnAction(v.c cVar) {
        l lVar = this.f59913a;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        AppCompatTextView appCompatTextView = lVar.f63992d;
        int i11 = a.f59920a[cVar.e().ordinal()];
        if (i11 == 2) {
            appCompatTextView.setText("Downloading...");
            appCompatTextView.setTextColor(getColorDownloading());
        } else if (i11 == 3 || i11 == 6) {
            appCompatTextView.setText("Claim");
            appCompatTextView.setTextColor(getColorNormal());
        } else if (i11 != 7) {
            appCompatTextView.setText("Get Now");
            appCompatTextView.setTextColor(getColorNormal());
        } else {
            appCompatTextView.setText("Completed");
            appCompatTextView.setTextColor(getColorCompleted());
        }
    }

    private final void setProgress(v.c cVar) {
        Integer num;
        l lVar = this.f59913a;
        Integer num2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        StageTaskProgressLayout stageTaskProgressLayout = lVar.f63993e;
        long j11 = 30000;
        float f11 = 1.0f;
        switch (a.f59920a[cVar.e().ordinal()]) {
            case 1:
                stageTaskProgressLayout.reset();
                break;
            case 2:
                stageTaskProgressLayout.setFirstStageProgress(0);
                stageTaskProgressLayout.startFirstStageAnimation();
                break;
            case 3:
                stageTaskProgressLayout.stopFirstStageAnimation();
                stageTaskProgressLayout.setFirstStageProgress(100);
                break;
            case 4:
                stageTaskProgressLayout.setFirstStageProgress(100);
                if (cVar.j() > 0) {
                    BaseStageTaskAdHelper baseStageTaskAdHelper = this.f59916d;
                    if (baseStageTaskAdHelper != null) {
                        j11 = baseStageTaskAdHelper.e(cVar.c().getSceneId());
                    }
                    if (cVar.j() < j11) {
                        f11 = RangesKt.l(((float) cVar.j()) / ((float) j11), 0.0f, 1.0f);
                    }
                    stageTaskProgressLayout.setSecondStageProgress((int) (f11 * ((float) 100)));
                } else {
                    stageTaskProgressLayout.setSecondStageProgress(0);
                }
                StageTaskProgressLayout.setFirstStagePointIcon$default(stageTaskProgressLayout, false, 1, (Object) null);
                break;
            case 5:
                stageTaskProgressLayout.setFirstStageProgress(100);
                StageTaskProgressLayout.setFirstStagePointIcon$default(stageTaskProgressLayout, false, 1, (Object) null);
                BaseStageTaskAdHelper baseStageTaskAdHelper2 = this.f59916d;
                if (baseStageTaskAdHelper2 != null) {
                    j11 = baseStageTaskAdHelper2.e(cVar.c().getSceneId());
                }
                if (cVar.j() < j11) {
                    f11 = RangesKt.l(((float) cVar.j()) / ((float) j11), 0.0f, 1.0f);
                }
                stageTaskProgressLayout.setSecondStageProgress((int) (f11 * ((float) 100)));
                break;
            case 6:
                stageTaskProgressLayout.setFirstStageProgress(100);
                stageTaskProgressLayout.setSecondStageProgress(100);
                StageTaskProgressLayout.setFirstStagePointIcon$default(stageTaskProgressLayout, false, 1, (Object) null);
                break;
            case 7:
                stageTaskProgressLayout.setFirstStageProgress(100);
                stageTaskProgressLayout.setSecondStageProgress(100);
                stageTaskProgressLayout.complete();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        u uVar = u.f59977a;
        MemberTaskItem j12 = uVar.j();
        if (j12 != null) {
            num = j12.getRewardAmount();
        } else {
            num = null;
        }
        stageTaskProgressLayout.setFirstStagePoints("+" + num);
        MemberTaskItem k11 = uVar.k();
        if (k11 != null) {
            num2 = k11.getRewardAmount();
        }
        stageTaskProgressLayout.setSecondStagePoints("+" + num2);
    }

    /* access modifiers changed from: private */
    public static final Unit t(v.c cVar, StageTaskAdView stageTaskAdView) {
        cVar.m(AdTaskState.COMPLETED);
        stageTaskAdView.updateUI(true);
        Integer num = null;
        w(stageTaskAdView, cVar, (AdTaskState) null, 2, (Object) null);
        BaseStageTaskAdHelper baseStageTaskAdHelper = stageTaskAdView.f59916d;
        if (baseStageTaskAdHelper != null) {
            String i11 = cVar.i();
            BaseStageTaskAdHelper baseStageTaskAdHelper2 = stageTaskAdView.f59916d;
            if (baseStageTaskAdHelper2 != null) {
                num = Integer.valueOf(baseStageTaskAdHelper2.q(cVar.c().getSceneId()));
            }
            baseStageTaskAdHelper.y(i11, num);
        }
        return Unit.f74408a;
    }

    private final void u(v.c cVar) {
        NativeWrapperAdView h11 = cVar.h();
        if (h11 != null) {
            h11.simulatingClick(cVar.c(), cVar.d(), cVar.k());
        }
    }

    public static /* synthetic */ void updateUI$default(StageTaskAdView stageTaskAdView, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        stageTaskAdView.updateUI(z10);
    }

    private final void v(v.c cVar, AdTaskState adTaskState) {
        u.f59977a.v(cVar.i(), adTaskState);
    }

    static /* synthetic */ void w(StageTaskAdView stageTaskAdView, v.c cVar, AdTaskState adTaskState, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            adTaskState = cVar.e();
        }
        stageTaskAdView.v(cVar, adTaskState);
    }

    private final void x() {
        l lVar = this.f59913a;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        AppCompatTextView appCompatTextView = lVar.f63992d;
        Intrinsics.g(appCompatTextView, "btnAction");
        c.c(appCompatTextView, 0, new a0(this), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit y(StageTaskAdView stageTaskAdView, View view) {
        Intrinsics.h(view, "it");
        v.c cVar = stageTaskAdView.f59914b;
        if (cVar != null) {
            stageTaskAdView.r(cVar);
        }
        return Unit.f74408a;
    }

    public final void destroy() {
        l lVar = this.f59913a;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        lVar.f63993e.stopFirstStageAnimation();
        this.f59914b = null;
        this.f59916d = null;
    }

    public final boolean isBind() {
        if (this.f59914b != null) {
            return true;
        }
        return false;
    }

    public final void setAdHelper(BaseStageTaskAdHelper baseStageTaskAdHelper) {
        this.f59916d = baseStageTaskAdHelper;
    }

    public final void setClickCallback(Function1<? super v.c, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f59915c = function1;
    }

    public final void setData(v.c cVar) {
        this.f59914b = cVar;
        if (cVar != null) {
            updateUI$default(this, false, 1, (Object) null);
        }
    }

    public final void updateUI(boolean z10) {
        v.c cVar = this.f59914b;
        if (cVar != null) {
            if (!z10) {
                n(cVar);
            }
            setProgress(cVar);
            setBtnAction(cVar);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StageTaskAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StageTaskAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f59917e = LazyKt.b(new x(context));
        this.f59918f = LazyKt.b(new y(context));
        this.f59919g = LazyKt.b(new z(context));
        this.f59913a = l.c(LayoutInflater.from(context), this, true);
        x();
    }
}
