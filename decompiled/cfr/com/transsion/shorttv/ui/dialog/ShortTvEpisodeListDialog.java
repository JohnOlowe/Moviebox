/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.R$id;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayout$TabView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.r;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$a;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$b;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$c;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$showAllEpisodes$1$5;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv.ui.dialog.d;
import com.transsion.shorttv.ui.dialog.e;
import com.transsion.shorttv.ui.dialog.f;
import com.transsion.shorttv.ui.dialog.g;
import com.transsion.shorttv.ui.dialog.h;
import com.transsion.shorttv.ui.dialog.i;
import com.transsion.shorttv.ui.dialog.j;
import com.transsion.shorttv.ui.dialog.k;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.n0;
import ms.s;
import yr.b;

public final class ShortTvEpisodeListDialog
extends BaseDialog {
    private s b;
    private final Lazy c;
    private Subject d;
    private GridLayoutManager e;
    private final Lazy f;
    private boolean g;
    private long h;
    private final int i;
    private final p6.d j;
    private final ShortTvEpisodeListDialog$a k;

    public ShortTvEpisodeListDialog() {
        int n8 = R$layout.short_tv_dialog_episode_list;
        super(n8);
        Object object = Reflection.b(ShortTvViewModel.class);
        ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1 shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1 = new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1(this);
        ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2 shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2 = new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2(this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object, shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1, shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2);
        object = new e();
        this.f = object = LazyKt.b((Function0)object);
        n8 = y.e();
        int n9 = com.blankj.utilcode.util.i.e(24.0f);
        this.i = n8 = (n8 - n9) / 5;
        this.j = object = new f(this);
        this.k = object = new ShortTvEpisodeListDialog$a(this);
    }

    private static final r A0() {
        r r8 = new r();
        return r8;
    }

    private final r B0() {
        return (r)this.f.getValue();
    }

    private final int C0() {
        return this.g ^ 1;
    }

    private final ShortTvViewModel D0() {
        return (ShortTvViewModel)this.c.getValue();
    }

    private final int E0() {
        boolean bl = this.g;
        int n8 = 0;
        if (bl) {
            Subject subject = this.d;
            if (subject != null) {
                n8 = subject.getTotalEpisode();
            }
            ++n8;
        } else {
            Subject subject = this.d;
            if (subject != null) {
                n8 = subject.getTotalEpisode();
            }
        }
        return n8;
    }

    private final int F0() {
        int n8;
        Subject subject = this.d;
        if (subject != null) {
            n8 = subject.getTotalEpisode();
        } else {
            n8 = 0;
            subject = null;
        }
        return n8;
    }

    private static final void G0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, BaseQuickAdapter object, View view, int n8) {
        block5: {
            long l8;
            block4: {
                String string2 = "<unused var>";
                Intrinsics.h(object, string2);
                Intrinsics.h(view, string2);
                l8 = shortTvEpisodeListDialog.h;
                long l9 = 0L;
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (l10 == false) break block4;
                l8 = System.currentTimeMillis();
                l9 = shortTvEpisodeListDialog.h;
                long l11 = (l8 -= l9) - (l9 = 1000L);
                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l10 <= 0) break block5;
            }
            shortTvEpisodeListDialog.h = l8 = System.currentTimeMillis();
            object = shortTvEpisodeListDialog.B0().getData();
            int n9 = object.size();
            if (n8 < n9) {
                object = (js.e)object.get(n8);
                shortTvEpisodeListDialog.M0((js.e)object);
            }
        }
    }

    private static final void H0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        shortTvEpisodeListDialog.dismiss();
    }

    private static final Unit I0(ShortTvEpisodeListDialog object, Subject object2) {
        ((ShortTvEpisodeListDialog)object).d = object2;
        r r8 = ((ShortTvEpisodeListDialog)object).B0();
        r8.F1((Subject)object2);
        object2 = ((ShortTvEpisodeListDialog)object).b;
        if (object2 != null && (object2 = ((s)object2).f) != null) {
            object = ((ShortTvEpisodeListDialog)object).d;
            object = object != null ? ((Subject)object).getTitle() : null;
            ((TextView)object2).setText((CharSequence)object);
        }
        return Unit.a;
    }

    private static final Unit J0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, List object) {
        ArrayList arrayList;
        if (object != null) {
            boolean bl;
            object = (Iterable)object;
            arrayList = new ArrayList();
            object = object.iterator();
            while (bl = object.hasNext()) {
                Object e9 = object.next();
                boolean bl2 = e9 instanceof js.e;
                if (!bl2) continue;
                arrayList.add(e9);
            }
        } else {
            arrayList = CollectionsKt.l();
        }
        shortTvEpisodeListDialog.P0(arrayList);
        return Unit.a;
    }

    private static final Unit K0(ShortTvEpisodeListDialog object, Integer n8) {
        object = ((ShortTvEpisodeListDialog)object).B0();
        Intrinsics.e(n8);
        int n9 = n8;
        ((r)object).D1(n9);
        return Unit.a;
    }

    private static final Unit L0(ShortTvEpisodeListDialog object, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        if (shortTvInfoEpisodeList != null) {
            object = ((ShortTvEpisodeListDialog)object).B0();
            ((RecyclerView$Adapter)object).notifyDataSetChanged();
        }
        return Unit.a;
    }

    private final void N0() {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this;
        Object object = this.b;
        if (object != null) {
            Object object2;
            int n8;
            Object object3;
            int n9;
            int n10;
            int n11;
            int n12 = (this.E0() + 24) / 25;
            Object object4 = this.d;
            if (object4 == null || (object4 = ((Subject)object4).getSubjectId()) == null) {
                object4 = "";
            }
            Integer n13 = (Integer)this.D0().j0().f();
            int n14 = 1;
            int n15 = n13 != null ? n13 : n14;
            Object object5 = null;
            for (n11 = 0; n11 < n12; ++n11) {
                n10 = n11 * 25;
                n9 = this.C0();
                n10 += n9;
                n9 = n10 + 24;
                int n16 = this.F0();
                n9 = RangesKt.i(n9, n16);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append(n10);
                ((StringBuilder)object3).append("-");
                ((StringBuilder)object3).append(n9);
                Object object6 = ((StringBuilder)object3).toString();
                TabLayout tabLayout = ((s)object).e;
                object3 = ((Context)Utils.a()).getResources();
                n8 = R$color.short_tv_main;
                n16 = ((Resources)object3).getColor(n8);
                tabLayout.setTabTextColors(-1, n16);
                tabLayout = ((s)object).e;
                object6 = tabLayout.newTab().setText((CharSequence)object6);
                object3 = ((TabLayout$Tab)object6).view;
                ((View)object3).setLongClickable(false);
                n16 = Build.VERSION.SDK_INT;
                n8 = 26;
                if (n16 >= n8) {
                    object3 = ((TabLayout$Tab)object6).view;
                    com.transsion.shorttv.ui.dialog.d.a((TabLayout$TabView)object3, null);
                }
                tabLayout.addTab((TabLayout$Tab)object6);
            }
            if (n12 <= n14) {
                object2 = ((s)object).e;
                n11 = 8;
                ((View)object2).setVisibility(n11);
                object2 = ((s)object).g;
                ((View)object2).setVisibility(n11);
            } else {
                ((s)object).e.setVisibility(0);
                object2 = ((s)object).g;
                ((View)object2).setVisibility(0);
            }
            object2 = ((s)object).d;
            Intrinsics.g(object2, "rv");
            object5 = ((View)object2).getLayoutParams();
            if (object5 != null) {
                object5 = (ConstraintLayout$b)object5;
                n10 = shortTvEpisodeListDialog.i;
                n9 = 5;
                ((ViewGroup.MarginLayoutParams)object5).height = n10 *= n9;
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object5);
                object2 = ((s)object).e;
                object5 = shortTvEpisodeListDialog.k;
                ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object5);
                object2 = ((s)object).d;
                object5 = new ShortTvEpisodeListDialog$c(shortTvEpisodeListDialog, (s)object, (String)object4);
                ((RecyclerView)object2).addOnScrollListener((RecyclerView$r)object5);
                float f9 = 12.0f;
                n12 = com.blankj.utilcode.util.i.e(f9);
                ((s)object).d.setPadding(n12, 0, n12, 0);
                object = ((s)object).d;
                object5 = this.getContext();
                shortTvEpisodeListDialog.e = object2 = new GridLayoutManager((Context)object5, n9, n14, false);
                ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
                object3 = v.a(this);
                ShortTvEpisodeListDialog$showAllEpisodes$1$5 shortTvEpisodeListDialog$showAllEpisodes$1$5 = new ShortTvEpisodeListDialog$showAllEpisodes$1$5(shortTvEpisodeListDialog, (String)object4, n15, null);
                int n17 = 3;
                n8 = 0;
                kotlinx.coroutines.i.d((n0)object3, null, null, shortTvEpisodeListDialog$showAllEpisodes$1$5, n17, null);
            } else {
                object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object;
            }
        }
    }

    private final void O0(List object) {
        Object object2 = this.b;
        if (object2 != null) {
            Integer n8 = (Integer)this.D0().j0().f();
            int n9 = 1;
            int n10 = n8 != null ? n8 : n9;
            Object object3 = ((s)object2).e;
            Intrinsics.g(object3, "tab");
            yr.b.b((View)object3);
            object3 = ((s)object2).g;
            Intrinsics.g(object3, "viewLine");
            yr.b.b((View)object3);
            object3 = ((s)object2).d;
            Intrinsics.g(object3, "rv");
            Object object4 = ((View)object3).getLayoutParams();
            if (object4 != null) {
                object4 = (ConstraintLayout$b)object4;
                int n11 = this.i;
                int n12 = 5;
                ((ViewGroup.MarginLayoutParams)object4).height = n11 *= n12;
                ((View)object3).setLayoutParams((ViewGroup.LayoutParams)object4);
                float f9 = 12.0f;
                int n13 = com.blankj.utilcode.util.i.e(f9);
                object4 = ((s)object2).d;
                n11 = 0;
                ((View)object4).setPadding(n13, 0, n13, 0);
                object2 = ((s)object2).d;
                object4 = this.getContext();
                this.e = object3 = new GridLayoutManager((Context)object4, n12, n9, false);
                ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
                object2 = this.b;
                if (object2 != null && (object2 = ((s)object2).d) != null) {
                    r r8 = this.B0();
                    object = CollectionsKt.U0((Collection)object);
                    r8.q1((List)object);
                    object = this.j;
                    r8.w1((p6.d)object);
                    r8.D1(n10);
                    ((RecyclerView)object2).setAdapter(r8);
                }
            } else {
                object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object;
            }
        }
        if ((object = this.b) != null && (object = ((s)object).c) != null) {
            yr.b.b((View)object);
        }
    }

    private final void P0(List list2) {
        int n8;
        int n9 = list2.size();
        if (n9 == (n8 = this.E0())) {
            this.N0();
        } else {
            this.O0(list2);
        }
    }

    public static /* synthetic */ r l0() {
        return ShortTvEpisodeListDialog.A0();
    }

    public static /* synthetic */ void m0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvEpisodeListDialog.G0(shortTvEpisodeListDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit n0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, List list2) {
        return ShortTvEpisodeListDialog.J0(shortTvEpisodeListDialog, list2);
    }

    public static /* synthetic */ void o0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        ShortTvEpisodeListDialog.H0(shortTvEpisodeListDialog, view);
    }

    public static /* synthetic */ Unit p0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, Subject subject) {
        return ShortTvEpisodeListDialog.I0(shortTvEpisodeListDialog, subject);
    }

    public static /* synthetic */ Unit q0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, ShortTvInfoEpisodeList shortTvInfoEpisodeList) {
        return ShortTvEpisodeListDialog.L0(shortTvEpisodeListDialog, shortTvInfoEpisodeList);
    }

    public static /* synthetic */ Unit r0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, Integer n8) {
        return ShortTvEpisodeListDialog.K0(shortTvEpisodeListDialog, n8);
    }

    public static final /* synthetic */ r s0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.B0();
    }

    public static final /* synthetic */ s t0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.b;
    }

    public static final /* synthetic */ GridLayoutManager u0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.e;
    }

    public static final /* synthetic */ int v0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.i;
    }

    public static final /* synthetic */ p6.d w0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.j;
    }

    public static final /* synthetic */ ShortTvEpisodeListDialog$a x0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.k;
    }

    public static final /* synthetic */ ShortTvViewModel y0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.D0();
    }

    public static final /* synthetic */ int z0(ShortTvEpisodeListDialog shortTvEpisodeListDialog) {
        return shortTvEpisodeListDialog.F0();
    }

    public final void M0(js.e e9) {
        Intrinsics.h(e9, "item");
        ShortTvViewModel shortTvViewModel = this.D0();
        int n8 = e9.c();
        shortTvViewModel.d1(n8);
        this.dismissAllowingStateLoss();
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.ShortTvBottomDialogTheme;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return object;
    }

    public void onResume() {
        super.onResume();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            ((Window)object).getAttributes().gravity = 80;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.height = n8 = -2;
            int n9 = R$id.design_bottom_sheet;
            if ((object = ((Window)object).findViewById(n9)) != null) {
                n9 = 17170445;
                ((View)object).setBackgroundResource(n9);
            }
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        boolean bl;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getArguments();
        if (object2 != null) {
            object3 = "hasTrailer";
            bl = ((BaseBundle)object2).getBoolean((String)object3);
        } else {
            bl = this.g;
        }
        this.g = bl;
        object = s.a((View)object);
        object2 = ((s)object).b;
        object3 = new g(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((s)object).c;
        Intrinsics.g(object2, "pbLoading");
        yr.b.e((View)object2);
        this.b = object;
        this.d = object = (Subject)this.D0().H0().f();
        object = this.D0().H0();
        object2 = this.getViewLifecycleOwner();
        object3 = new h(this);
        ShortTvEpisodeListDialog$b shortTvEpisodeListDialog$b = new ShortTvEpisodeListDialog$b((Function1)object3);
        ((LiveData)object).j((u)object2, shortTvEpisodeListDialog$b);
        object = this.D0().F0();
        object2 = new i(this);
        object3 = new ShortTvEpisodeListDialog$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.D0().j0();
        object2 = new j(this);
        object3 = new ShortTvEpisodeListDialog$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.D0().t0();
        object2 = this.getViewLifecycleOwner();
        object3 = new k(this);
        shortTvEpisodeListDialog$b = new ShortTvEpisodeListDialog$b((Function1)object3);
        ((LiveData)object).j((u)object2, shortTvEpisodeListDialog$b);
    }
}

