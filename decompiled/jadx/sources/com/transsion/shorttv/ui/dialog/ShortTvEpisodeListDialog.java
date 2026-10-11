package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.R$id;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.r;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import js.e;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import ms.s;
import p6.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001D\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u001d\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/transsion/shorttv/ui/dialog/ShortTvEpisodeListDialog;", "Lcom/transsion/shorttv/base/dialog/BaseDialog;", "<init>", "()V", "", "Ljs/e;", "list", "", "P0", "(Ljava/util/List;)V", "", "E0", "()I", "F0", "C0", "N0", "O0", "item", "M0", "(Ljs/e;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lms/s;", "b", "Lms/s;", "dramaDialogEpisodeListBinding", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "c", "Lkotlin/Lazy;", "D0", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "shortTvPlayListViewModel", "Lcom/transsion/shorttv/bean/Subject;", "d", "Lcom/transsion/shorttv/bean/Subject;", "shortTvInfo", "Landroidx/recyclerview/widget/GridLayoutManager;", "e", "Landroidx/recyclerview/widget/GridLayoutManager;", "gridLayoutManager", "Lcom/transsion/shorttv/ui/adapter/r;", "f", "B0", "()Lcom/transsion/shorttv/ui/adapter/r;", "adapter", "", "g", "Z", "hasTrailer", "", "h", "J", "lastClickTime", "i", "I", "itemHeight", "Lp6/d;", "j", "Lp6/d;", "listener", "com/transsion/shorttv/ui/dialog/ShortTvEpisodeListDialog$a", "k", "Lcom/transsion/shorttv/ui/dialog/ShortTvEpisodeListDialog$a;", "onTabSelectedListener", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ShortTvEpisodeListDialog extends BaseDialog {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public s f65428b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f65429c = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1(this), new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: d  reason: collision with root package name */
    private Subject f65430d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public GridLayoutManager f65431e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f65432f = LazyKt.b(new e());

    /* renamed from: g  reason: collision with root package name */
    private boolean f65433g;

    /* renamed from: h  reason: collision with root package name */
    private long f65434h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final int f65435i = ((y.e() - i.e(24.0f)) / 5);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final d f65436j = new f(this);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final a f65437k = new a(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f65439a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f65439a = function1;
        }

        public final Function a() {
            return this.f65439a;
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
            this.f65439a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class c extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        private int f65440a;

        /* renamed from: b  reason: collision with root package name */
        private int f65441b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ShortTvEpisodeListDialog f65442c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ s f65443d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f65444e;

        c(ShortTvEpisodeListDialog shortTvEpisodeListDialog, s sVar, String str) {
            this.f65442c = shortTvEpisodeListDialog;
            this.f65443d = sVar;
            this.f65444e = str;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            Intrinsics.h(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i11);
            GridLayoutManager u02 = this.f65442c.f65431e;
            if (u02 != null) {
                s sVar = this.f65443d;
                ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.f65442c;
                String str = this.f65444e;
                int findFirstCompletelyVisibleItemPosition = u02.findFirstCompletelyVisibleItemPosition();
                if (findFirstCompletelyVisibleItemPosition != this.f65440a) {
                    this.f65440a = findFirstCompletelyVisibleItemPosition;
                    int i12 = findFirstCompletelyVisibleItemPosition / 25;
                    if (i12 != this.f65441b) {
                        sVar.f75922e.removeOnTabSelectedListener((TabLayout.OnTabSelectedListener) shortTvEpisodeListDialog.f65437k);
                        TabLayout.Tab tabAt = sVar.f75922e.getTabAt(i12);
                        if (tabAt != null) {
                            tabAt.select();
                        }
                        sVar.f75922e.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) shortTvEpisodeListDialog.f65437k);
                        this.f65441b = i12;
                    }
                }
                if (i11 == 0) {
                    int findFirstVisibleItemPosition = u02.findFirstVisibleItemPosition();
                    int findLastVisibleItemPosition = u02.findLastVisibleItemPosition();
                    e eVar = (e) CollectionsKt.l0(shortTvEpisodeListDialog.B0().getData(), findFirstVisibleItemPosition);
                    if (eVar != null && eVar.c() > 0) {
                        shortTvEpisodeListDialog.D0().w0(str, eVar.c());
                    }
                    e eVar2 = (e) CollectionsKt.l0(shortTvEpisodeListDialog.B0().getData(), findLastVisibleItemPosition);
                    if (eVar2 != null && eVar2.c() > 0) {
                        shortTvEpisodeListDialog.D0().w0(str, eVar2.c());
                    }
                }
            }
        }
    }

    public ShortTvEpisodeListDialog() {
        super(R$layout.short_tv_dialog_episode_list);
    }

    /* access modifiers changed from: private */
    public static final r A0() {
        return new r();
    }

    /* access modifiers changed from: private */
    public final r B0() {
        return (r) this.f65432f.getValue();
    }

    private final int C0() {
        return this.f65433g ^ true ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public final ShortTvViewModel D0() {
        return (ShortTvViewModel) this.f65429c.getValue();
    }

    private final int E0() {
        int i11 = 0;
        if (this.f65433g) {
            Subject subject = this.f65430d;
            if (subject != null) {
                i11 = subject.getTotalEpisode();
            }
            return i11 + 1;
        }
        Subject subject2 = this.f65430d;
        if (subject2 != null) {
            return subject2.getTotalEpisode();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final int F0() {
        Subject subject = this.f65430d;
        if (subject != null) {
            return subject.getTotalEpisode();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public static final void G0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        if (shortTvEpisodeListDialog.f65434h == 0 || System.currentTimeMillis() - shortTvEpisodeListDialog.f65434h > 1000) {
            shortTvEpisodeListDialog.f65434h = System.currentTimeMillis();
            List<Object> data = shortTvEpisodeListDialog.B0().getData();
            if (i11 < data.size()) {
                shortTvEpisodeListDialog.M0((e) data.get(i11));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        shortTvEpisodeListDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final Unit I0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, Subject subject) {
        AppCompatTextView appCompatTextView;
        String str;
        shortTvEpisodeListDialog.f65430d = subject;
        shortTvEpisodeListDialog.B0().F1(subject);
        s sVar = shortTvEpisodeListDialog.f65428b;
        if (!(sVar == null || (appCompatTextView = sVar.f75923f) == null)) {
            Subject subject2 = shortTvEpisodeListDialog.f65430d;
            if (subject2 != null) {
                str = subject2.getTitle();
            } else {
                str = null;
            }
            appCompatTextView.setText(str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, List list) {
        List list2;
        if (list != null) {
            list2 = new ArrayList();
            for (Object next : list) {
                if (next instanceof e) {
                    list2.add(next);
                }
            }
        } else {
            list2 = CollectionsKt.l();
        }
        shortTvEpisodeListDialog.P0(list2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit K0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, Integer num) {
        r B0 = shortTvEpisodeListDialog.B0();
        Intrinsics.e(num);
        B0.D1(num.intValue());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit L0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        if (shortTvInfoEpisodeList != null) {
            shortTvEpisodeListDialog.B0().notifyDataSetChanged();
        }
        return Unit.f74408a;
    }

    private final void N0() {
        String str;
        int i11;
        s sVar = this.f65428b;
        if (sVar != null) {
            int E0 = (E0() + 24) / 25;
            Subject subject = this.f65430d;
            if (subject == null || (str = subject.getSubjectId()) == null) {
                str = "";
            }
            Integer num = (Integer) D0().j0().f();
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 1;
            }
            for (int i12 = 0; i12 < E0; i12++) {
                int C0 = (i12 * 25) + C0();
                String str2 = C0 + "-" + RangesKt.i(C0 + 24, F0());
                sVar.f75922e.setTabTextColors(-1, Utils.a().getResources().getColor(R$color.short_tv_main));
                TabLayout tabLayout = sVar.f75922e;
                TabLayout.Tab text = tabLayout.newTab().setText((CharSequence) str2);
                text.view.setLongClickable(false);
                if (Build.VERSION.SDK_INT >= 26) {
                    text.view.setTooltipText((CharSequence) null);
                }
                tabLayout.addTab(text);
            }
            if (E0 <= 1) {
                sVar.f75922e.setVisibility(8);
                sVar.f75924g.setVisibility(8);
            } else {
                sVar.f75922e.setVisibility(0);
                sVar.f75924g.setVisibility(0);
            }
            RecyclerView recyclerView = sVar.f75921d;
            Intrinsics.g(recyclerView, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = this.f65435i * 5;
                recyclerView.setLayoutParams(bVar);
                sVar.f75922e.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this.f65437k);
                sVar.f75921d.addOnScrollListener(new c(this, sVar, str));
                int e11 = i.e(12.0f);
                sVar.f75921d.setPadding(e11, 0, e11, 0);
                RecyclerView recyclerView2 = sVar.f75921d;
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 5, 1, false);
                this.f65431e = gridLayoutManager;
                recyclerView2.setLayoutManager(gridLayoutManager);
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvEpisodeListDialog$showAllEpisodes$1$5(this, str, i11, (Continuation<? super ShortTvEpisodeListDialog$showAllEpisodes$1$5>) null), 3, (Object) null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    private final void O0(List list) {
        ProgressBar progressBar;
        int i11;
        RecyclerView recyclerView;
        s sVar = this.f65428b;
        if (sVar != null) {
            Integer num = (Integer) D0().j0().f();
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = 1;
            }
            TabLayout tabLayout = sVar.f75922e;
            Intrinsics.g(tabLayout, "tab");
            yr.b.b(tabLayout);
            View view = sVar.f75924g;
            Intrinsics.g(view, "viewLine");
            yr.b.b(view);
            RecyclerView recyclerView2 = sVar.f75921d;
            Intrinsics.g(recyclerView2, CampaignEx.JSON_KEY_REWARD_TEMPLATE);
            ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                bVar.height = this.f65435i * 5;
                recyclerView2.setLayoutParams(bVar);
                int e11 = i.e(12.0f);
                sVar.f75921d.setPadding(e11, 0, e11, 0);
                RecyclerView recyclerView3 = sVar.f75921d;
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 5, 1, false);
                this.f65431e = gridLayoutManager;
                recyclerView3.setLayoutManager(gridLayoutManager);
                s sVar2 = this.f65428b;
                if (!(sVar2 == null || (recyclerView = sVar2.f75921d) == null)) {
                    r B0 = B0();
                    B0.q1(CollectionsKt.U0(list));
                    B0.w1(this.f65436j);
                    B0.D1(i11);
                    recyclerView.setAdapter(B0);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        s sVar3 = this.f65428b;
        if (sVar3 != null && (progressBar = sVar3.f75920c) != null) {
            yr.b.b(progressBar);
        }
    }

    private final void P0(List list) {
        if (list.size() == E0()) {
            N0();
        } else {
            O0(list);
        }
    }

    public final void M0(e eVar) {
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        D0().d1(eVar.c());
        dismissAllowingStateLoss();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.g(onCreateDialog, "onCreateDialog(...)");
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R$style.ShortTvBottomDialogTheme);
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = -1;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return onCreateDialog;
    }

    public void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.getAttributes().gravity = 80;
            window.getAttributes().height = -2;
            View findViewById = window.findViewById(R$id.design_bottom_sheet);
            if (findViewById != null) {
                findViewById.setBackgroundResource(17170445);
            }
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        boolean z10;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("hasTrailer");
        } else {
            z10 = this.f65433g;
        }
        this.f65433g = z10;
        s a11 = s.a(view);
        a11.f75919b.setOnClickListener(new g(this));
        ProgressBar progressBar = a11.f75920c;
        Intrinsics.g(progressBar, "pbLoading");
        yr.b.e(progressBar);
        this.f65428b = a11;
        this.f65430d = (Subject) D0().H0().f();
        D0().H0().j(getViewLifecycleOwner(), new b(new h(this)));
        D0().F0().j(this, new b(new i(this)));
        D0().j0().j(this, new b(new j(this)));
        D0().t0().j(getViewLifecycleOwner(), new b(new k(this)));
    }

    /* compiled from: source */
    public static final class a implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTvEpisodeListDialog f65438a;

        a(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
            this.f65438a = shortTvEpisodeListDialog;
        }

        public void onTabSelected(TabLayout.Tab tab) {
            s t02 = this.f65438a.f65428b;
            if (t02 != null) {
                ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.f65438a;
                if (tab != null && tab.isSelected() && t02.f75921d.getScrollState() == 0) {
                    int selectedTabPosition = t02.f75922e.getSelectedTabPosition() * 25;
                    GridLayoutManager u02 = shortTvEpisodeListDialog.f65431e;
                    if (u02 != null) {
                        int findFirstCompletelyVisibleItemPosition = ((selectedTabPosition - u02.findFirstCompletelyVisibleItemPosition()) / 5) * shortTvEpisodeListDialog.f65435i;
                        if (t02.f75921d.canScrollVertically(findFirstCompletelyVisibleItemPosition)) {
                            t02.f75921d.scrollBy(0, findFirstCompletelyVisibleItemPosition);
                        }
                    }
                }
            }
        }

        public void onTabReselected(TabLayout.Tab tab) {
        }

        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
