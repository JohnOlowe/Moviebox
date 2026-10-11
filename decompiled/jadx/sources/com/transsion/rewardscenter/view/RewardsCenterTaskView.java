package com.transsion.rewardscenter.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.cloud.config.utils.XLogUtil;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdView;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.member.MemberTaskView;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.Task;
import com.transsion.rewardscenterapi.TaskGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import vp.i;
import xp.d;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001;\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0018\u0010.\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/transsion/rewardscenter/view/RewardsCenterTaskView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lwp/a;", "config", "", "setCtxConfig", "(Lwp/a;)V", "Lcom/transsion/rewardscenterapi/Task;", "data", "setTaskData", "(Lcom/transsion/rewardscenterapi/Task;)V", "scrollToSelf", "()V", "onResume", "onPause", "destroy", "", "pkgName", "onPackageInstall", "(Ljava/lang/String;)V", "Lvp/i;", "a", "Lvp/i;", "binding", "b", "Lcom/transsion/rewardscenterapi/Task;", "taskData", "", "Lcom/transsion/rewardscenterapi/MemberTaskItem;", "c", "Ljava/util/List;", "dadaTask", "d", "adTask", "e", "memberTask", "f", "Lwp/a;", "ctxConfig", "Lcom/transsion/rewardscenter/task/dada/DadaActivateView;", "g", "Lcom/transsion/rewardscenter/task/dada/DadaActivateView;", "dadaView", "Lcom/transsion/rewardscenter/task/ad/MemberTaskAdView;", "h", "Lcom/transsion/rewardscenter/task/ad/MemberTaskAdView;", "adTaskView", "Lcom/transsion/rewardscenter/task/member/MemberTaskView;", "i", "Lcom/transsion/rewardscenter/task/member/MemberTaskView;", "memberTaskView", "com/transsion/rewardscenter/view/RewardsCenterTaskView$a", "j", "Lcom/transsion/rewardscenter/view/RewardsCenterTaskView$a;", "claimListener", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RewardsCenterTaskView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private i f60180a;

    /* renamed from: b  reason: collision with root package name */
    private Task f60181b;

    /* renamed from: c  reason: collision with root package name */
    private List f60182c;

    /* renamed from: d  reason: collision with root package name */
    private List f60183d;

    /* renamed from: e  reason: collision with root package name */
    private List f60184e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public wp.a f60185f;

    /* renamed from: g  reason: collision with root package name */
    private DadaActivateView f60186g;

    /* renamed from: h  reason: collision with root package name */
    private MemberTaskAdView f60187h;

    /* renamed from: i  reason: collision with root package name */
    private MemberTaskView f60188i;

    /* renamed from: j  reason: collision with root package name */
    private final a f60189j;

    /* compiled from: source */
    public static final class a implements BaseStageTaskAdHelper.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RewardsCenterTaskView f60190a;

        a(RewardsCenterTaskView rewardsCenterTaskView) {
            this.f60190a = rewardsCenterTaskView;
        }

        public void a(Integer num) {
            WeakReference a11;
            RewardsCenterFragment rewardsCenterFragment;
            RewardsCenterModel c11;
            if (num != null) {
                RewardsCenterTaskView rewardsCenterTaskView = this.f60190a;
                int intValue = num.intValue();
                wp.a access$getCtxConfig$p = rewardsCenterTaskView.f60185f;
                if (!(access$getCtxConfig$p == null || (c11 = access$getCtxConfig$p.c()) == null)) {
                    c11.C(intValue);
                }
            }
            wp.a access$getCtxConfig$p2 = this.f60190a.f60185f;
            if (access$getCtxConfig$p2 != null && (a11 = access$getCtxConfig$p2.a()) != null && (rewardsCenterFragment = (RewardsCenterFragment) a11.get()) != null) {
                rewardsCenterFragment.V0();
            }
        }

        public void b() {
            WeakReference a11;
            RewardsCenterFragment rewardsCenterFragment;
            wp.a access$getCtxConfig$p = this.f60190a.f60185f;
            if (access$getCtxConfig$p != null && (a11 = access$getCtxConfig$p.a()) != null && (rewardsCenterFragment = (RewardsCenterFragment) a11.get()) != null) {
                rewardsCenterFragment.V0();
            }
        }

        public void start() {
            WeakReference a11;
            RewardsCenterFragment rewardsCenterFragment;
            wp.a access$getCtxConfig$p = this.f60190a.f60185f;
            if (access$getCtxConfig$p != null && (a11 = access$getCtxConfig$p.a()) != null && (rewardsCenterFragment = (RewardsCenterFragment) a11.get()) != null) {
                rewardsCenterFragment.showLoading();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RewardsCenterTaskView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void i(RewardsCenterTaskView rewardsCenterTaskView) {
        View view;
        ViewParent parent = rewardsCenterTaskView.getParent();
        while (parent != null) {
            if (parent instanceof NestedScrollView) {
                Rect rect = new Rect();
                rewardsCenterTaskView.getDrawingRect(rect);
                NestedScrollView nestedScrollView = (NestedScrollView) parent;
                nestedScrollView.offsetDescendantRectToMyCoords(rewardsCenterTaskView, rect);
                nestedScrollView.smoothScrollTo(0, Math.max(0, rect.top - ((int) (((float) 8) * rewardsCenterTaskView.getResources().getDisplayMetrics().density))));
                return;
            }
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
        }
    }

    public final void destroy() {
        DadaActivateView dadaActivateView = this.f60186g;
        if (dadaActivateView != null) {
            dadaActivateView.destroy();
        }
        MemberTaskAdView memberTaskAdView = this.f60187h;
        if (memberTaskAdView != null) {
            memberTaskAdView.setClaimListener((BaseStageTaskAdHelper.a) null);
        }
        MemberTaskAdView memberTaskAdView2 = this.f60187h;
        if (memberTaskAdView2 != null) {
            memberTaskAdView2.destroy();
        }
        MemberTaskView memberTaskView = this.f60188i;
        if (memberTaskView != null) {
            memberTaskView.destroy();
        }
        this.f60185f = null;
    }

    public final void onPackageInstall(String str) {
        if (str != null) {
            DadaActivateView dadaActivateView = this.f60186g;
            if (dadaActivateView != null) {
                dadaActivateView.onPackageInstall(str);
            }
            MemberTaskAdView memberTaskAdView = this.f60187h;
            if (memberTaskAdView != null) {
                memberTaskAdView.onPackageInstall(str);
            }
        }
    }

    public final void onPause() {
        MemberTaskAdView memberTaskAdView = this.f60187h;
        if (memberTaskAdView != null) {
            memberTaskAdView.onPause();
        }
    }

    public final void onResume() {
        DadaActivateView dadaActivateView = this.f60186g;
        if (dadaActivateView != null) {
            dadaActivateView.onResume();
        }
        MemberTaskAdView memberTaskAdView = this.f60187h;
        if (memberTaskAdView != null) {
            memberTaskAdView.onResume();
        }
        MemberTaskView memberTaskView = this.f60188i;
        if (memberTaskView != null) {
            memberTaskView.onResume();
        }
    }

    public final void scrollToSelf() {
        post(new d(this));
    }

    public final void setCtxConfig(wp.a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        this.f60185f = aVar;
        if (aVar != null) {
            MemberTaskAdView memberTaskAdView = this.f60187h;
            if (memberTaskAdView != null) {
                memberTaskAdView.setCtxConfig(aVar);
            }
            MemberTaskView memberTaskView = this.f60188i;
            if (memberTaskView != null) {
                memberTaskView.setCtxConfig(aVar);
            }
        }
    }

    public final void setTaskData(Task task) {
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        List<TaskGroup> taskGroups;
        LinearLayoutCompat linearLayoutCompat3;
        this.f60181b = task;
        i iVar = this.f60180a;
        if (!(iVar == null || (linearLayoutCompat3 = iVar.f63973c) == null)) {
            linearLayoutCompat3.removeAllViews();
        }
        this.f60186g = null;
        ArrayList arrayList = new ArrayList();
        if (!(task == null || (taskGroups = task.getTaskGroups()) == null)) {
            for (TaskGroup taskGroup : taskGroups) {
                String groupType = taskGroup.getGroupType();
                if (groupType != null) {
                    int hashCode = groupType.hashCode();
                    if (hashCode != 116765) {
                        if (hashCode != 3075514) {
                            if (hashCode == 106845584 && groupType.equals("point")) {
                                List<MemberTaskItem> tasks = taskGroup.getTasks();
                                this.f60183d = tasks;
                                if (tasks != null) {
                                    u.f59977a.r(tasks);
                                    MemberTaskAdView memberTaskAdView = this.f60187h;
                                    if (memberTaskAdView != null) {
                                        memberTaskAdView.setClaimListener(this.f60189j);
                                    }
                                    MemberTaskAdView memberTaskAdView2 = this.f60187h;
                                    if (memberTaskAdView2 != null) {
                                        arrayList.add(memberTaskAdView2);
                                    }
                                }
                            }
                        } else if (groupType.equals("dada")) {
                            List<MemberTaskItem> tasks2 = taskGroup.getTasks();
                            this.f60182c = tasks2;
                            if (tasks2 != null && !tasks2.isEmpty()) {
                                Context context = getContext();
                                Intrinsics.g(context, "getContext(...)");
                                DadaActivateView dadaActivateView = new DadaActivateView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
                                dadaActivateView.setCtxConfig(this.f60185f, tasks2);
                                this.f60186g = dadaActivateView;
                                if (!dadaActivateView.isCompleted()) {
                                    DadaActivateView dadaActivateView2 = this.f60186g;
                                    if (dadaActivateView2 != null) {
                                        arrayList.add(dadaActivateView2);
                                    }
                                } else {
                                    a.C0299a.f(lg.a.f27369a, "RewardsCenter", "---> dada task completed", false, 4, (Object) null);
                                }
                            }
                        }
                    } else if (groupType.equals("vip")) {
                        List<MemberTaskItem> tasks3 = taskGroup.getTasks();
                        this.f60184e = tasks3;
                        if (tasks3 != null) {
                            MemberTaskView memberTaskView = this.f60188i;
                            if (memberTaskView != null) {
                                memberTaskView.setTaskData(tasks3);
                            }
                            MemberTaskView memberTaskView2 = this.f60188i;
                            if (memberTaskView2 != null) {
                                arrayList.add(memberTaskView2);
                            }
                        }
                    }
                }
            }
        }
        int i11 = 0;
        for (Object next : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            View view = (View) next;
            i iVar2 = this.f60180a;
            if (!(iVar2 == null || (linearLayoutCompat2 = iVar2.f63973c) == null)) {
                linearLayoutCompat2.addView(view);
            }
            if (i11 < arrayList.size() - 1) {
                View view2 = new View(getContext());
                view2.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
                view2.setBackgroundColor(Color.parseColor("#0F000000"));
                i iVar3 = this.f60180a;
                if (!(iVar3 == null || (linearLayoutCompat = iVar3.f63973c) == null)) {
                    linearLayoutCompat.addView(view2);
                }
            }
            i11 = i12;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RewardsCenterTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RewardsCenterTaskView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RewardsCenterTaskView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f60180a = i.c(LayoutInflater.from(context), this, true);
        this.f60187h = new MemberTaskAdView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        this.f60188i = new MemberTaskView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        this.f60189j = new a(this);
    }
}
