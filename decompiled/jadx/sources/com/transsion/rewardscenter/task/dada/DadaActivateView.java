package com.transsion.rewardscenter.task.dada;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.cloud.tmc.component_api_ps.ipc.constants.MiniAppIpcConfig;
import com.cloud.tmc.integration.event.EventConstants;
import com.tn.lib.widget.R$color;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.task.ad.StageTaskProgressLayout;
import com.transsion.rewardscenter.utils.o;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import hj.i;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import lg.a;
import org.mvel2.ast.ASTNode;
import vp.g;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJF\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n0\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 Ji\u0010&\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2'\b\u0002\u0010$\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\n\u0018\u00010\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010\fJ\u001b\u0010.\u001a\u00020\n2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\fJ%\u00106\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u0001012\f\u00105\u001a\b\u0012\u0004\u0012\u00020403¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010/J\r\u0010:\u001a\u00020\n¢\u0006\u0004\b:\u0010\fJ\r\u0010;\u001a\u00020\n¢\u0006\u0004\b;\u0010\fJ\r\u0010<\u001a\u00020\u001a¢\u0006\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u000e8\u0002XD¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010N\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010R\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u001b\u0010W\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\bX\u0010T\u001a\u0004\bY\u0010VR\u001b\u0010]\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b[\u0010T\u001a\u0004\b\\\u0010VR\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000e038\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010?R\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lcom/transsion/rewardscenter/task/dada/DadaActivateView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "x", "()V", "w", "", "getInstalledDadaPkgName", "()Ljava/lang/String;", "O", "L", "K", "v", "z", "E", "url", "packageName", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "success", "callback", "M", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "time", "msg", "onFailure", "onSuccess", "q", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/transsion/rewardscenter/task/dada/DadaTaskState;", "state", "setTaskState", "(Lcom/transsion/rewardscenter/task/dada/DadaTaskState;)V", "J", "source", "H", "(Ljava/lang/String;)V", "G", "Lwp/a;", "config", "", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "tasks", "setCtxConfig", "(Lwp/a;Ljava/util/List;)V", "pkgName", "onPackageInstall", "onResume", "destroy", "isCompleted", "()Z", "a", "Ljava/lang/String;", "moduleName", "b", "Lwp/a;", "ctxConfig", "Lcom/transsion/rewardscenter/task/dada/r;", "c", "Lcom/transsion/rewardscenter/task/dada/r;", "stageItem", "d", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "getStage1stTaskInfo", "()Lcom/transsion/rewardscenterapi/MemberTaskItem;", "setStage1stTaskInfo", "(Lcom/transsion/rewardscenterapi/MemberTaskItem;)V", "stage1stTaskInfo", "e", "getStage2ndTaskInfo", "setStage2ndTaskInfo", "stage2ndTaskInfo", "f", "Lkotlin/Lazy;", "getColorNormal", "()I", "colorNormal", "g", "getColorDownloading", "colorDownloading", "h", "getColorCompleted", "colorCompleted", "i", "Ljava/util/List;", "pkgNameList", "j", "installedPkgName", "Lvp/g;", "k", "Lvp/g;", "binding", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DadaActivateView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private final String f60011a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public wp.a f60012b;

    /* renamed from: c  reason: collision with root package name */
    private r f60013c;

    /* renamed from: d  reason: collision with root package name */
    private MemberTaskItem f60014d;

    /* renamed from: e  reason: collision with root package name */
    private MemberTaskItem f60015e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f60016f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f60017g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f60018h;

    /* renamed from: i  reason: collision with root package name */
    private final List f60019i;

    /* renamed from: j  reason: collision with root package name */
    private String f60020j;

    /* renamed from: k  reason: collision with root package name */
    private g f60021k;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f60022a;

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
                com.transsion.rewardscenter.task.dada.DadaTaskState[] r0 = com.transsion.rewardscenter.task.dada.DadaTaskState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.NORMAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.DOWNLOADING     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.INSTALLED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.CLAIMED_STAGE1     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.SETTING     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.SET_DEFAULT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.rewardscenter.task.dada.DadaTaskState r1 = com.transsion.rewardscenter.task.dada.DadaTaskState.COMPLETED     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f60022a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.dada.DadaActivateView.a.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DadaActivateView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final Unit A(DadaActivateView dadaActivateView, String str, boolean z10) {
        if (!z10) {
            a.C0299a.f(lg.a.f27369a, "RewardsCenter", "Failed to open PalmPlay.", false, 4, (Object) null);
            N(dadaActivateView, str, (String) null, new i(dadaActivateView), 2, (Object) null);
        } else {
            dadaActivateView.H("ps");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B(DadaActivateView dadaActivateView, boolean z10) {
        if (!z10) {
            dadaActivateView.H("fail");
            p.a(false, "Failed to open app store.");
            a.C0299a.f(lg.a.f27369a, "RewardsCenter", "Failed to open Google Play.", false, 4, (Object) null);
        } else {
            dadaActivateView.H("gp");
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C(DadaActivateView dadaActivateView, String str) {
        String string = dadaActivateView.getContext().getString(R$string.dada_set_default_failed_tips);
        Intrinsics.g(string, "getString(...)");
        p.a(false, string);
        dadaActivateView.f60013c.b(DadaTaskState.CLAIMED_STAGE1);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D(DadaActivateView dadaActivateView, boolean z10) {
        int i11;
        Integer rewardAmount;
        if (!z10) {
            Context context = dadaActivateView.getContext();
            int i12 = R$string.dada_set_default_tips;
            MemberTaskItem memberTaskItem = dadaActivateView.f60015e;
            if (memberTaskItem == null || (rewardAmount = memberTaskItem.getRewardAmount()) == null) {
                i11 = 10;
            } else {
                i11 = rewardAmount.intValue();
            }
            String string = context.getString(i12, new Object[]{Integer.valueOf(i11)});
            Intrinsics.g(string, "getString(...)");
            p.a(false, string);
            dadaActivateView.f60013c.b(DadaTaskState.CLAIMED_STAGE1);
        }
        return Unit.f74408a;
    }

    private final void E() {
        if (StringsKt.q0(getInstalledDadaPkgName())) {
            z();
            return;
        }
        N(this, "push://dada.com?action=openguide&utm_source=MBPoint", (String) null, new h(), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit F(boolean z10) {
        if (!z10) {
            p.a(false, "Failed to open app.");
        }
        return Unit.f74408a;
    }

    private final void G() {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", this.f60011a);
        hashMap.put("is_installed", "1");
        i.f61672a.z("broadcast", hashMap, "rewards_center");
    }

    private final void H(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", this.f60011a);
        hashMap.put("ad_state", this.f60013c.a().name());
        if (str != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str);
        }
        i.f61672a.p("rewards_center", hashMap);
    }

    static /* synthetic */ void I(DadaActivateView dadaActivateView, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        dadaActivateView.H(str);
    }

    private final void J() {
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "dada_keyboard");
        if (!StringsKt.q0(this.f60020j)) {
            str = "1";
        } else {
            str = "0";
        }
        hashMap.put("is_installed", str);
        i.f61672a.D("rewards_center", hashMap);
    }

    private final void K() {
        AppCompatTextView appCompatTextView = this.f60021k.f63960b;
        switch (a.f60022a[this.f60013c.a().ordinal()]) {
            case 2:
                appCompatTextView.setText("Downloading...");
                appCompatTextView.setTextColor(getColorDownloading());
                return;
            case 3:
            case 6:
                appCompatTextView.setText("Claim");
                appCompatTextView.setTextColor(getColorNormal());
                return;
            case 4:
            case 5:
                appCompatTextView.setText(" Go ");
                appCompatTextView.setTextColor(getColorNormal());
                return;
            case 7:
                appCompatTextView.setText("Completed");
                appCompatTextView.setTextColor(getColorCompleted());
                return;
            default:
                appCompatTextView.setText("Get Now");
                appCompatTextView.setTextColor(getColorNormal());
                return;
        }
    }

    private final void L() {
        Integer num;
        StageTaskProgressLayout stageTaskProgressLayout = this.f60021k.f63962d;
        Integer num2 = null;
        switch (a.f60022a[this.f60013c.a().ordinal()]) {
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
                StageTaskProgressLayout.setFirstStagePointIcon$default(stageTaskProgressLayout, false, 1, (Object) null);
                break;
            case 5:
                stageTaskProgressLayout.setFirstStageProgress(100);
                StageTaskProgressLayout.setFirstStagePointIcon$default(stageTaskProgressLayout, false, 1, (Object) null);
                stageTaskProgressLayout.setSecondStageProgress(0);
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
        MemberTaskItem memberTaskItem = this.f60014d;
        if (memberTaskItem != null) {
            num = memberTaskItem.getRewardAmount();
        } else {
            num = null;
        }
        stageTaskProgressLayout.setFirstStagePoints("+" + num);
        MemberTaskItem memberTaskItem2 = this.f60015e;
        if (memberTaskItem2 != null) {
            num2 = memberTaskItem2.getRewardAmount();
        }
        stageTaskProgressLayout.setSecondStagePoints("+" + num2);
    }

    private final void M(String str, String str2, Function1 function1) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            if (str2 != null) {
                intent.setPackage(str2);
            }
            intent.addFlags(ASTNode.DEOP);
            getContext().startActivity(intent);
            function1.invoke(Boolean.TRUE);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r72 = Result.m4exceptionOrNullimpl(obj);
        if (r72 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "RewardsCenter", "--> Failed to open: " + r72, false, 4, (Object) null);
            function1.invoke(Boolean.FALSE);
        }
    }

    static /* synthetic */ void N(DadaActivateView dadaActivateView, String str, String str2, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        dadaActivateView.M(str, str2, function1);
    }

    private final void O() {
        L();
        K();
    }

    private final int getColorCompleted() {
        return ((Number) this.f60018h.getValue()).intValue();
    }

    private final int getColorDownloading() {
        return ((Number) this.f60017g.getValue()).intValue();
    }

    private final int getColorNormal() {
        return ((Number) this.f60016f.getValue()).intValue();
    }

    private final String getInstalledDadaPkgName() {
        for (String str : this.f60019i) {
            o oVar = o.f60166a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            if (oVar.a(context, str)) {
                return str;
            }
        }
        return "";
    }

    private final void q(long j11, Function1 function1, Function1 function12) {
        n0 b11;
        wp.a aVar = this.f60012b;
        if (aVar != null && (b11 = aVar.b()) != null) {
            t1 unused = k.d(b11, (CoroutineContext) null, (CoroutineStart) null, new DadaActivateView$checkSetDefault$1(this, j11, function1, function12, (Continuation<? super DadaActivateView$checkSetDefault$1>) null), 3, (Object) null);
        }
    }

    static /* synthetic */ void r(DadaActivateView dadaActivateView, long j11, Function1 function1, Function1 function12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 2000;
        }
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if ((i11 & 4) != 0) {
            function12 = null;
        }
        dadaActivateView.q(j11, function1, function12);
    }

    /* access modifiers changed from: private */
    public static final int s(Context context) {
        return b.getColor(context, R$color.white_50);
    }

    /* access modifiers changed from: private */
    public final void setTaskState(DadaTaskState dadaTaskState) {
        this.f60013c.b(dadaTaskState);
        O();
        q.f60040a.e(this.f60020j, this.f60013c.a());
    }

    /* access modifiers changed from: private */
    public static final int t(Context context) {
        return b.getColor(context, R$color.white_50);
    }

    /* access modifiers changed from: private */
    public static final int u(Context context) {
        return b.getColor(context, R$color.white);
    }

    private final void v() {
        n0 b11;
        n0 b12;
        if (this.f60013c.a() != DadaTaskState.NORMAL) {
            I(this, (String) null, 1, (Object) null);
        }
        switch (a.f60022a[this.f60013c.a().ordinal()]) {
            case 1:
                z();
                this.f60013c.b(DadaTaskState.DOWNLOADING);
                O();
                return;
            case 2:
            case 5:
            case 7:
                return;
            case 3:
                wp.a aVar = this.f60012b;
                if (aVar != null && (b11 = aVar.b()) != null) {
                    t1 unused = k.d(b11, (CoroutineContext) null, (CoroutineStart) null, new DadaActivateView$handleActionClick$1(this, (Continuation<? super DadaActivateView$handleActionClick$1>) null), 3, (Object) null);
                    return;
                }
                return;
            case 4:
                E();
                this.f60013c.b(DadaTaskState.SETTING);
                O();
                return;
            case 6:
                wp.a aVar2 = this.f60012b;
                if (aVar2 != null && (b12 = aVar2.b()) != null) {
                    t1 unused2 = k.d(b12, (CoroutineContext) null, (CoroutineStart) null, new DadaActivateView$handleActionClick$2(this, (Continuation<? super DadaActivateView$handleActionClick$2>) null), 3, (Object) null);
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void w() {
        r rVar = this.f60013c;
        DadaTaskState c11 = q.f60040a.c(this.f60019i);
        if (c11 == null) {
            c11 = DadaTaskState.NORMAL;
        }
        rVar.b(c11);
        a.C0299a aVar = lg.a.f27369a;
        r rVar2 = this.f60013c;
        a.C0299a.f(aVar, "RewardsCenter", "check DaDa task state, taskState = " + rVar2, false, 4, (Object) null);
        this.f60020j = getInstalledDadaPkgName();
        if ((this.f60013c.a() == DadaTaskState.NORMAL || this.f60013c.a() == DadaTaskState.DOWNLOADING) && !StringsKt.q0(this.f60020j)) {
            setTaskState(DadaTaskState.INSTALLED);
        }
        J();
    }

    private final void x() {
        StageTaskProgressLayout stageTaskProgressLayout = this.f60021k.f63962d;
        String string = getResources().getString(R$string.dada_first_stage);
        Intrinsics.g(string, "getString(...)");
        stageTaskProgressLayout.setFirstStageText(string);
        StageTaskProgressLayout stageTaskProgressLayout2 = this.f60021k.f63962d;
        String string2 = getResources().getString(R$string.dada_second_stage);
        Intrinsics.g(string2, "getString(...)");
        stageTaskProgressLayout2.setSecondStageText(string2);
        AppCompatTextView appCompatTextView = this.f60021k.f63960b;
        Intrinsics.g(appCompatTextView, "btnAction");
        c.c(appCompatTextView, 0, new f(this), 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit y(DadaActivateView dadaActivateView, View view) {
        Intrinsics.h(view, "it");
        dadaActivateView.v();
        return Unit.f74408a;
    }

    private final void z() {
        M("palmplay://thirdlauncher.com/?entryType=AppDetail&packageName=com.dada.inputmethod&_source=CrossPro_MBPonit_dada&referrer=CrossPro_MBPoint_dada", MiniAppIpcConfig.PALM_STORE_PACKAGE_NAME, new g(this, "https://play.google.com/store/apps/details?id=com.dada.inputmethod&referrer=MBPoint"));
    }

    public final void destroy() {
        this.f60021k.f63962d.stopFirstStageAnimation();
        this.f60012b = null;
    }

    public final MemberTaskItem getStage1stTaskInfo() {
        return this.f60014d;
    }

    public final MemberTaskItem getStage2ndTaskInfo() {
        return this.f60015e;
    }

    public final boolean isCompleted() {
        if (this.f60013c.a() == DadaTaskState.COMPLETED) {
            return true;
        }
        return false;
    }

    public final void onPackageInstall(String str) {
        Intrinsics.h(str, "pkgName");
        if (this.f60019i.contains(str)) {
            this.f60020j = str;
            if (this.f60013c.a() == DadaTaskState.NORMAL || this.f60013c.a() == DadaTaskState.DOWNLOADING) {
                setTaskState(DadaTaskState.INSTALLED);
                G();
            }
        }
    }

    public final void onResume() {
        if (this.f60013c.a() == DadaTaskState.SETTING) {
            r(this, 0, new d(this), new e(this), 1, (Object) null);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setCtxConfig(wp.a r14, java.util.List<com.transsion.rewardscenterapi.MemberTaskItem> r15) {
        /*
            r13 = this;
            java.lang.String r0 = "tasks"
            kotlin.jvm.internal.Intrinsics.h(r15, r0)
            r13.f60012b = r14
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r14 = r15.iterator()
        L_0x000d:
            boolean r0 = r14.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x002f
            java.lang.Object r0 = r14.next()
            r2 = r0
            com.transsion.rewardscenterapi.MemberTaskItem r2 = (com.transsion.rewardscenterapi.MemberTaskItem) r2
            java.lang.Integer r2 = r2.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r3 = com.transsion.rewardscenterapi.TaskType.DADA_STAGE_1ST
            int r3 = r3.getValue()
            if (r2 != 0) goto L_0x0028
            goto L_0x000d
        L_0x0028:
            int r2 = r2.intValue()
            if (r2 != r3) goto L_0x000d
            goto L_0x0030
        L_0x002f:
            r0 = r1
        L_0x0030:
            com.transsion.rewardscenterapi.MemberTaskItem r0 = (com.transsion.rewardscenterapi.MemberTaskItem) r0
            r13.f60014d = r0
            java.util.Iterator r14 = r15.iterator()
        L_0x0038:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x0059
            java.lang.Object r15 = r14.next()
            r0 = r15
            com.transsion.rewardscenterapi.MemberTaskItem r0 = (com.transsion.rewardscenterapi.MemberTaskItem) r0
            java.lang.Integer r0 = r0.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r2 = com.transsion.rewardscenterapi.TaskType.DADA_STAGE_2ND
            int r2 = r2.getValue()
            if (r0 != 0) goto L_0x0052
            goto L_0x0038
        L_0x0052:
            int r0 = r0.intValue()
            if (r0 != r2) goto L_0x0038
            r1 = r15
        L_0x0059:
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            r13.f60015e = r1
            com.transsion.rewardscenter.task.dada.r r14 = r13.f60013c
            com.transsion.rewardscenter.task.dada.DadaTaskState r14 = r14.a()
            com.transsion.rewardscenter.task.dada.DadaTaskState r15 = com.transsion.rewardscenter.task.dada.DadaTaskState.CLAIMED_STAGE1
            if (r14 != r15) goto L_0x0071
            r5 = 6
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r0 = r13
            r(r0, r1, r3, r4, r5, r6)
        L_0x0071:
            lg.a$a r7 = lg.a.f27369a
            com.transsion.rewardscenter.task.dada.r r14 = r13.f60013c
            com.transsion.rewardscenter.task.dada.DadaTaskState r14 = r14.a()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "---> setCtxConfig state:"
            r15.append(r0)
            r15.append(r14)
            java.lang.String r9 = r15.toString()
            r11 = 4
            r12 = 0
            java.lang.String r8 = "RewardsCenter"
            r10 = 0
            lg.a.C0299a.f(r7, r8, r9, r10, r11, r12)
            r13.O()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.dada.DadaActivateView.setCtxConfig(wp.a, java.util.List):void");
    }

    public final void setStage1stTaskInfo(MemberTaskItem memberTaskItem) {
        this.f60014d = memberTaskItem;
    }

    public final void setStage2ndTaskInfo(MemberTaskItem memberTaskItem) {
        this.f60015e = memberTaskItem;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DadaActivateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DadaActivateView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DadaActivateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f60011a = "dada_keyboard";
        this.f60013c = new r((DadaTaskState) null, 1, (DefaultConstructorMarker) null);
        this.f60016f = LazyKt.b(new a(context));
        this.f60017g = LazyKt.b(new b(context));
        this.f60018h = LazyKt.b(new c(context));
        this.f60019i = CollectionsKt.o("com.dada.inputmethod", "com.dada.inputmethod.tecno", "com.dada.inputmethod.itel", "com.dada.inputmethod.infinix");
        this.f60020j = "";
        g c11 = g.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f60021k = c11;
        x();
        w();
    }
}
