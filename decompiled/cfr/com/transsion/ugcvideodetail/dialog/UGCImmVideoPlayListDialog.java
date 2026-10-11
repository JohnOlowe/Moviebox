/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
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
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog$a;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog$b;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog$bindingInflater$1;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.dialog.e;
import com.transsion.ugcvideodetail.dialog.f;
import com.transsion.ugcvideodetail.dialog.g;
import com.transsion.ugcvideodetail.dialog.h;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment$a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsnet.downloader.R$style;
import dk.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import lg.a$a;
import p6.d;
import qv.k;

public final class UGCImmVideoPlayListDialog
extends BaseViewBindingDialog {
    public static final UGCImmVideoPlayListDialog$a k;
    private final Lazy d;
    private com.transsion.ugcvideodetail.adapter.h e;
    private int f;
    private boolean g;
    private UGCImmVideo h;
    private int i;
    private boolean j;

    static {
        UGCImmVideoPlayListDialog$a uGCImmVideoPlayListDialog$a;
        k = uGCImmVideoPlayListDialog$a = new UGCImmVideoPlayListDialog$a(null);
    }

    public UGCImmVideoPlayListDialog() {
        Object object = Reflection.b(UGCImmVideoDetailViewModel.class);
        UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1 uGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1 = new UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1(this);
        UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2 uGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2 = new UGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$1, uGCImmVideoPlayListDialog$special$$inlined$activityViewModels$default$2);
        this.j = true;
    }

    private static final void A0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCImmVideoDialogPlayListFragment)ref$ObjectRef.element).r0();
        ((UGCImmVideoDialogPlayListFragment)ref$ObjectRef.element).G0();
    }

    private final void B0(int n8) {
        Object object;
        int n9 = 2;
        int n10 = 1;
        int n11 = 50;
        if (n8 <= 0) {
            return;
        }
        if (n8 <= n11) {
            Object object2;
            Object object3;
            Object object4 = (k)this.o0();
            if (object4 != null && (object4 = ((k)object4).e) != null) {
                c.g((View)object4);
            }
            object4 = new Ref$ObjectRef();
            Object object5 = this.getChildFragmentManager();
            String string2 = "UGCImmPlayListTabFragment_0";
            ((Ref$ObjectRef)object4).element = object5 = ((FragmentManager)object5).k0(string2);
            if (object5 == null) {
                object5 = UGCImmVideoDialogPlayListFragment.m;
                boolean bl = this.j;
                ((Ref$ObjectRef)object4).element = object3 = ((UGCImmVideoDialogPlayListFragment$a)object5).a(bl, 0, n10, n8);
            }
            if ((n8 = (int)(((Fragment)(object3 = (Fragment)((Ref$ObjectRef)object4).element)).isAdded() ? 1 : 0)) != 0) {
                object3 = this.getChildFragmentManager().p();
                object2 = (Fragment)((Ref$ObjectRef)object4).element;
                object3 = ((w)object3).y((Fragment)object2);
                ((w)object3).l();
            } else {
                object3 = this.getChildFragmentManager().p();
                n10 = R$id.fragmentContainer;
                object5 = (Fragment)((Ref$ObjectRef)object4).element;
                object3 = ((w)object3).c(n10, (Fragment)object5, string2);
                ((w)object3).l();
            }
            object3 = ((Ref$ObjectRef)object4).element;
            n8 = object3 instanceof UGCImmVideoDialogPlayListFragment;
            if (n8 != 0 && (object3 = this.getView()) != null) {
                object2 = new g((Ref$ObjectRef)object4);
                ((View)object3).post((Runnable)object2);
            }
            return;
        }
        Object object6 = (k)this.o0();
        if (object6 != null && (object6 = ((k)object6).e) != null) {
            c.k((View)object6);
        }
        int n12 = (n8 + 49) / n11;
        object6 = RangesKt.t(0, n12);
        int n13 = CollectionsKt.v((Iterable)object6, 10);
        ArrayList<Object[]> arrayList = new ArrayList<Object[]>(n13);
        object6 = object6.iterator();
        while ((n13 = (int)(object6.hasNext() ? 1 : 0)) != 0) {
            Object object7 = object6;
            n13 = ((IntIterator)object6).a();
            int n14 = n13 * 50 + n10;
            n13 = Math.min((n13 + n10) * n11, n8);
            Object object8 = StringCompanionObject.a;
            object8 = Locale.US;
            Object object9 = n14;
            object7 = n13;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object9;
            objectArray[n10] = object7;
            object7 = Arrays.copyOf(objectArray, n9);
            object7 = String.format((Locale)object8, "%d-%d", object7);
            object9 = "format(...)";
            Intrinsics.g(object7, (String)object9);
            arrayList.add((Object[])object7);
        }
        Object object10 = this.e;
        if (object10 != null) {
            object = CollectionsKt.U0(arrayList);
            ((BaseQuickAdapter)object10).n1((Collection)object);
        }
        if ((n8 = (int)(this.g ? 1 : 0)) != 0) {
            n8 = arrayList.size();
            n9 = this.f;
            if (n9 >= 0 && n9 < n8) {
                object10 = this.e;
                if (object10 != null) {
                    ((com.transsion.ugcvideodetail.adapter.h)object10).D1(n9);
                }
                return;
            }
        }
        if ((n8 = (object10 = this.h) != null && (object10 = ((UGCImmVideo)object10).getUgcVideo()) != null ? ((UGCVideo)object10).videoUGCPosition() : -1) > 0) {
            object = this.t0();
            n8 = ((UGCVideoDetailViewModel)object).S(n8);
        } else {
            n8 = arrayList.size();
            n9 = this.f;
            if (n9 >= 0 && n9 < n8) {
                n8 = n9;
            } else {
                n8 = 0;
                object10 = null;
            }
        }
        n9 = arrayList.size() - n10;
        this.f = n8 = RangesKt.m(n8, 0, n9);
        object = this.e;
        if (object != null) {
            ((com.transsion.ugcvideodetail.adapter.h)object).D1(n8);
        }
        this.g = n10;
        n8 = this.f;
        this.z0(n8);
    }

    private static final void C0(Ref$ObjectRef ref$ObjectRef) {
        ((UGCImmVideoDialogPlayListFragment)ref$ObjectRef.element).r0();
        ((UGCImmVideoDialogPlayListFragment)ref$ObjectRef.element).G0();
    }

    private final void initViewData() {
        int n8;
        Object object;
        Object object2 = (UGCImmVideo)this.t0().L0().f();
        this.h = object2;
        object2 = (Map)this.t0().N0().f();
        Integer n9 = null;
        if (object2 != null && (object2 = (Integer)object2.get(object = (object = this.h) != null && (object = ((UGCImmVideo)object).getUgcVideo()) != null && (object = ((UGCVideo)object).getBelongToCollection()) != null ? ((UGCVideoBelongToCollection)object).getCollectionId() : null)) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.i = n8;
        object = lg.a.a;
        object2 = this.h;
        if (object2 != null && (object2 = ((UGCImmVideo)object2).getUgcVideo()) != null) {
            n8 = ((UGCVideo)object2).videoUGCPosition();
            n9 = n8;
        }
        n8 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initViewData, ");
        stringBuilder.append(n9);
        stringBuilder.append(", totalCount:");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object, "UGCImmVideoPlayListDialog", string2, false, 4, null);
        n8 = this.i;
        this.B0(n8);
    }

    public static /* synthetic */ void p0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCImmVideoPlayListDialog.x0(uGCImmVideoPlayListDialog, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void q0(Ref$ObjectRef ref$ObjectRef) {
        UGCImmVideoPlayListDialog.C0(ref$ObjectRef);
    }

    public static /* synthetic */ void r0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, View view) {
        UGCImmVideoPlayListDialog.y0(uGCImmVideoPlayListDialog, view);
    }

    public static /* synthetic */ void s0(Ref$ObjectRef ref$ObjectRef) {
        UGCImmVideoPlayListDialog.A0(ref$ObjectRef);
    }

    private final UGCImmVideoDetailViewModel t0() {
        return (UGCImmVideoDetailViewModel)this.d.getValue();
    }

    private final int u0() {
        return y.c() * 7 / 10;
    }

    private final void v0() {
        boolean bl;
        Object object = this.getChildFragmentManager().y0();
        Object object2 = "getFragments(...)";
        Intrinsics.g(object, (String)object2);
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            object2 = (Fragment)object.next();
            boolean bl2 = object2 instanceof UGCImmVideoDialogPlayListFragment;
            if (!bl2) continue;
            w w8 = this.getChildFragmentManager().p();
            object2 = w8.p((Fragment)object2);
            ((w)object2).l();
        }
    }

    private final void w0() {
        int n8 = 0;
        int n9 = 1;
        Object object = new com.transsion.ugcvideodetail.adapter.h(null, n9, null);
        Object object2 = new f(this);
        ((BaseQuickAdapter)object).w1((d)object2);
        this.e = object;
        object = (k)this.o0();
        if (object != null && (object = ((k)object).e) != null) {
            Context context = ((View)object).getContext();
            object2 = new LinearLayoutManager(context, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = this.e;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            n8 = a.b(8);
            n9 = a.b(12);
            UGCImmVideoPlayListDialog$b uGCImmVideoPlayListDialog$b = new UGCImmVideoPlayListDialog$b(n9, n8);
            ((RecyclerView)object).addItemDecoration(uGCImmVideoPlayListDialog$b);
        }
    }

    private static final void x0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, BaseQuickAdapter object, View view, int n8) {
        String string2 = "adapter";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, "view");
        object = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 2000L;
        boolean bl = ((com.transsion.baseui.util.c)object).a(n9, l8);
        if (bl) {
            return;
        }
        uGCImmVideoPlayListDialog.f = n8;
        object = uGCImmVideoPlayListDialog.e;
        if (object != null) {
            ((com.transsion.ugcvideodetail.adapter.h)object).D1(n8);
        }
        uGCImmVideoPlayListDialog.z0(n8);
    }

    private static final void y0(UGCImmVideoPlayListDialog uGCImmVideoPlayListDialog, View view) {
        uGCImmVideoPlayListDialog.dismissAllowingStateLoss();
    }

    private final void z0(int n8) {
        Object object;
        int n9;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("UGCImmPlayListTabFragment_");
        ((StringBuilder)object2).append(n8);
        object2 = ((StringBuilder)object2).toString();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Fragment fragment = this.getChildFragmentManager().k0((String)object2);
        ref$ObjectRef.element = fragment;
        if (fragment == null) {
            n9 = n8 * 50 + 1;
            int n10 = (n8 + 1) * 50;
            int n11 = this.i;
            n10 = Math.min(n10, n11);
            UGCImmVideoDialogPlayListFragment$a uGCImmVideoDialogPlayListFragment$a = UGCImmVideoDialogPlayListFragment.m;
            boolean bl = this.j;
            ref$ObjectRef.element = object = uGCImmVideoDialogPlayListFragment$a.a(bl, n8, n9, n10);
        }
        this.v0();
        object = (Fragment)ref$ObjectRef.element;
        n8 = ((Fragment)object).isAdded() ? 1 : 0;
        if (n8 != 0) {
            object = this.getChildFragmentManager().p();
            object2 = (Fragment)ref$ObjectRef.element;
            object = ((w)object).y((Fragment)object2);
            ((w)object).l();
        } else {
            object = this.getChildFragmentManager().p();
            n9 = R$id.fragmentContainer;
            Fragment fragment2 = (Fragment)ref$ObjectRef.element;
            object = ((w)object).c(n9, fragment2, (String)object2);
            ((w)object).l();
        }
        object = ref$ObjectRef.element;
        n8 = object instanceof UGCImmVideoDialogPlayListFragment;
        if (n8 != 0 && (object = this.getView()) != null) {
            object2 = new h(ref$ObjectRef);
            ((View)object).post((Runnable)object2);
        }
    }

    public Function3 n0() {
        return UGCImmVideoPlayListDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        boolean bl;
        super.onCreate(bundle);
        int bl2 = R$style.DownloadBottomDialogTheme;
        this.setStyle(0, bl2);
        bundle = this.getArguments();
        boolean bl3 = true;
        if (bundle != null) {
            String string2 = "ISC_COLLECTION_LIST";
            bl = bundle.getBoolean(string2, bl3);
        }
        this.j = bl;
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = com.transsion.baseui.R$style.BaseBottomDialogAnimation;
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
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = (k)this.o0();
        if (object != null && (object = ((k)object).b) != null && (object = ((View)object).getLayoutParams()) != null) {
            int n8;
            ((ViewGroup.LayoutParams)object).height = n8 = this.u0();
        }
        if ((object = (k)this.o0()) != null && (object = ((k)object).d) != null) {
            object2 = new e(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.w0();
        this.initViewData();
    }
}

