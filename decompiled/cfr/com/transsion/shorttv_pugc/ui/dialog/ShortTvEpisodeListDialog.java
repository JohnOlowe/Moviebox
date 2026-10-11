/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$style;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.base.dialog.BaseDialog;
import com.transsion.shorttv_pugc.ui.adapter.r;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog$a;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.shorttv_pugc.ui.dialog.c;
import com.transsion.shorttv_pugc.ui.dialog.d;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment$a;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import yr.b;

public final class ShortTvEpisodeListDialog
extends BaseDialog {
    public static final ShortTvEpisodeListDialog$a e;
    private final String b;
    private ms.c c;
    private final Lazy d;

    static {
        ShortTvEpisodeListDialog$a shortTvEpisodeListDialog$a;
        e = shortTvEpisodeListDialog$a = new ShortTvEpisodeListDialog$a(null);
    }

    public ShortTvEpisodeListDialog(String object) {
        int n8 = R$layout.pugc_short_tv_dialog_episode_list;
        super(n8);
        this.b = object;
        object = Reflection.b(ShortTvViewModel.class);
        ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1 shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1 = new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1(this);
        ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2 shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2 = new ShortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$1, shortTvEpisodeListDialog$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ void i0(List list2, Ref$ObjectRef ref$ObjectRef, r r8, ShortTvEpisodeListDialog shortTvEpisodeListDialog, Ref$ObjectRef ref$ObjectRef2, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvEpisodeListDialog.m0(list2, ref$ObjectRef, r8, shortTvEpisodeListDialog, ref$ObjectRef2, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void j0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        ShortTvEpisodeListDialog.l0(shortTvEpisodeListDialog, view);
    }

    private final ShortTvViewModel k0() {
        return (ShortTvViewModel)this.d.getValue();
    }

    private static final void l0(ShortTvEpisodeListDialog shortTvEpisodeListDialog, View view) {
        shortTvEpisodeListDialog.dismiss();
    }

    private static final void m0(List iterable, Ref$ObjectRef ref$ObjectRef, r object, ShortTvEpisodeListDialog object2, Ref$ObjectRef ref$ObjectRef2, BaseQuickAdapter object3, View object4, int n8) {
        int n9;
        String string2 = "<unused var>";
        Intrinsics.h(object3, string2);
        Intrinsics.h(object4, string2);
        iterable = (IntRange)CollectionsKt.l0((List)iterable, n8);
        if (iterable == null) {
            return;
        }
        object3 = (IntRange)ref$ObjectRef.element;
        int n10 = ((IntProgression)object3).f();
        if (n10 == (n9 = ((IntProgression)iterable).f())) {
            return;
        }
        ((r)object).E1((IntRange)iterable);
        object = ((Fragment)object2).getChildFragmentManager();
        n10 = ((IntProgression)iterable).f();
        object3 = String.valueOf(n10);
        object = ((FragmentManager)object).k0((String)object3);
        if (object != null) {
            object2 = ((Fragment)object2).getChildFragmentManager().p();
            object3 = (Fragment)ref$ObjectRef2.element;
            object2 = ((w)object2).p((Fragment)object3).y((Fragment)object);
            ((w)object2).l();
        } else {
            object = ShotTvDialogListFragment.p.a((IntRange)iterable);
            object2 = ((Fragment)object2).getChildFragmentManager().p();
            object3 = (Fragment)ref$ObjectRef2.element;
            object2 = ((w)object2).p((Fragment)object3);
            n10 = R$id.content_container;
            n9 = ((IntProgression)iterable).f();
            object4 = String.valueOf(n9);
            object2 = ((w)object2).c(n10, (Fragment)object, (String)object4);
            ((w)object2).l();
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment");
        ref$ObjectRef2.element = object = (ShotTvDialogListFragment)object;
        ref$ObjectRef.element = iterable;
    }

    public final void n0(ShorttvModel$UGCVideo shorttvModel$UGCVideo) {
        Intrinsics.h(shorttvModel$UGCVideo, "item");
        ShortTvViewModel shortTvViewModel = this.k0();
        int n8 = shorttvModel$UGCVideo.getEp();
        shortTvViewModel.c0(n8);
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

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = ms.c.a((View)object);
        object2 = ((ms.c)object).c;
        Object object3 = new c(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = this.k0().p();
        int n8 = object2.size();
        int n9 = 1;
        int n10 = 50;
        if (n8 > n10) {
            object2 = ((ms.c)object).e;
            Intrinsics.e(object2);
            yr.b.e((View)object2);
            Object object4 = ((View)object2).getContext();
            boolean bl = false;
            Object object5 = null;
            Object object6 = new LinearLayoutManager((Context)object4, 0, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object6);
            object6 = (Integer)this.k0().s().f();
            if (object6 != null) {
                n10 = (Integer)object6;
            } else {
                n10 = 0;
                object6 = null;
            }
            object4 = this.k0().p();
            int n11 = object4.size();
            Object var12_15 = null;
            List list2 = ShortTvExtKt.s(n11, 0, n9, null);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = object3 = CollectionsKt.i0(list2);
            object3 = list2;
            object3 = ((Iterable)list2).iterator();
            while ((n11 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                object4 = (IntRange)object3.next();
                bl = ((IntRange)object4).o(n10);
                if (!bl) continue;
                ref$ObjectRef.element = object4;
            }
            object3 = new Ref$ObjectRef();
            object4 = ShotTvDialogListFragment.p;
            object5 = (IntRange)ref$ObjectRef.element;
            ((Ref$ObjectRef)object3).element = object4 = ((ShotTvDialogListFragment$a)object4).a((IntRange)object5);
            object5 = (IntRange)ref$ObjectRef.element;
            object4 = new r((IntRange)object5);
            object5 = list2;
            object5 = list2;
            ((BaseQuickAdapter)object4).n1((Collection)object5);
            object5 = new d(list2, ref$ObjectRef, (r)object4, this, (Ref$ObjectRef)object3);
            ((BaseQuickAdapter)object4).w1((p6.d)object5);
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object4);
            object2 = this.getChildFragmentManager().p();
            n11 = R$id.content_container;
            object3 = (Fragment)((Ref$ObjectRef)object3).element;
            object6 = String.valueOf(n10);
            object2 = ((w)object2).c(n11, (Fragment)object3, (String)object6);
            ((w)object2).l();
        } else {
            object2 = ((ms.c)object).e;
            String string2 = "tabsRv";
            Intrinsics.g(object2, string2);
            yr.b.b((View)object2);
            object2 = this.getChildFragmentManager().p();
            int n12 = R$id.content_container;
            ShotTvDialogListFragment$a shotTvDialogListFragment$a = ShotTvDialogListFragment.p;
            IntRange intRange = new IntRange(n9, n10);
            object3 = shotTvDialogListFragment$a.a(intRange);
            object2 = ((w)object2).s(n12, (Fragment)object3);
            ((w)object2).l();
        }
        this.c = object;
    }
}

