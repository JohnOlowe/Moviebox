/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.dialog.HomePreferencesDialog;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.g;
import com.transsion.home.fragment.tab.h;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import rl.c;

public final class HomePreferencesUiHelperKt$a
extends RecyclerView$r {
    final /* synthetic */ Ref$BooleanRef a;
    final /* synthetic */ RecyclerView$m b;
    final /* synthetic */ Ref$ObjectRef c;
    final /* synthetic */ BaseHomeSubFragment d;
    final /* synthetic */ HomePreferencesViewModel e;
    final /* synthetic */ Ref$IntRef f;

    HomePreferencesUiHelperKt$a(Ref$BooleanRef ref$BooleanRef, RecyclerView$m recyclerView$m, Ref$ObjectRef ref$ObjectRef, BaseHomeSubFragment baseHomeSubFragment, HomePreferencesViewModel homePreferencesViewModel, Ref$IntRef ref$IntRef) {
        this.a = ref$BooleanRef;
        this.b = recyclerView$m;
        this.c = ref$ObjectRef;
        this.d = baseHomeSubFragment;
        this.e = homePreferencesViewModel;
        this.f = ref$IntRef;
    }

    public static /* synthetic */ Unit d(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
        return HomePreferencesUiHelperKt$a.g(homePreferencesViewModel, homePreferencesConfig, baseHomeSubFragment);
    }

    public static /* synthetic */ Unit e(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment, List list2) {
        return HomePreferencesUiHelperKt$a.f(homePreferencesViewModel, homePreferencesConfig, baseHomeSubFragment, list2);
    }

    private static final Unit f(HomePreferencesViewModel object, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment object2, List list2) {
        String string2 = "selected";
        Intrinsics.h(list2, string2);
        ((HomePreferencesViewModel)object).B(homePreferencesConfig);
        ((HomePreferencesViewModel)object).L(homePreferencesConfig, list2);
        object = rl.c.a;
        int n8 = ((BaseHomeSubFragment)object2).e0();
        object2 = ((BaseHomeSubFragment)object2).d0();
        if (object2 == null) {
            object2 = "";
        }
        ((c)object).k(n8, (String)object2, homePreferencesConfig, list2);
        return Unit.a;
    }

    private static final Unit g(HomePreferencesViewModel object, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment object2) {
        ((HomePreferencesViewModel)object).C(homePreferencesConfig);
        object = rl.c.a;
        int n8 = ((BaseHomeSubFragment)object2).e0();
        object2 = ((BaseHomeSubFragment)object2).d0();
        if (object2 == null) {
            object2 = "";
        }
        ((c)object).j(n8, (String)object2, homePreferencesConfig);
        return Unit.a;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        Object object2 = "rv";
        Intrinsics.h(object, (String)object2);
        super.onScrolled((RecyclerView)object, n8, n9);
        object = this.a;
        int n10 = ((Ref$BooleanRef)object).element;
        if (n10 == 0 && n9 > 0) {
            Object object3;
            Object object4;
            object = this.b;
            n8 = object instanceof LinearLayoutManager;
            if (n8 != 0) {
                object = (LinearLayoutManager)object;
                n10 = ((LinearLayoutManager)object).findFirstVisibleItemPosition();
            } else {
                n8 = object instanceof StaggeredGridLayoutManager;
                if (n8 != 0) {
                    object = (StaggeredGridLayoutManager)object;
                    n8 = 0;
                    object = ((StaggeredGridLayoutManager)object).D(null);
                    object4 = "findFirstVisibleItemPositions(...)";
                    Intrinsics.g(object, (String)object4);
                    n10 = ArraysKt.U((int[])object);
                } else {
                    n10 = 0;
                    object = null;
                }
            }
            object4 = this.c.element;
            if (object4 == null) {
                object4 = this.d.d0();
                if (object4 == null) {
                    return;
                }
                object3 = this.e;
                ((HomePreferencesViewModel)object3).J((String)object4);
            }
            if ((object4 = (HomePreferencesConfig)this.c.element) == null) {
                return;
            }
            object3 = this.f;
            n9 = ((Ref$IntRef)object3).element;
            if (n10 > n9) {
                object = this.a;
                n9 = 1;
                ((Ref$BooleanRef)object).element = n9;
                object = HomePreferencesDialog.p.a();
                ((HomePreferencesDialog)object).z0((HomePreferencesConfig)object4);
                object3 = rl.c.a;
                object2 = this.d;
                int n11 = ((BaseHomeSubFragment)object2).e0();
                Object object5 = this.d.d0();
                if (object5 == null) {
                    object5 = "";
                }
                ((c)object3).l(n11, (String)object5, (HomePreferencesConfig)object4);
                object3 = this.e;
                object2 = this.d;
                object5 = new g((HomePreferencesViewModel)object3, (HomePreferencesConfig)object4, (BaseHomeSubFragment)object2);
                ((HomePreferencesDialog)object).B0((Function1)object5);
                object3 = this.e;
                object2 = this.d;
                object5 = new h((HomePreferencesViewModel)object3, (HomePreferencesConfig)object4, (BaseHomeSubFragment)object2);
                ((HomePreferencesDialog)object).A0((Function0)object5);
                this.e.D((HomePreferencesConfig)object4);
                object4 = this.d;
                object3 = "HomePreferencesDialog";
                ((BaseDialog)object).l0((Fragment)object4, (String)object3);
            }
        }
    }
}

