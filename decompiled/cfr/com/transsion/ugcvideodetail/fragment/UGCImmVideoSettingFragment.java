/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.content.b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.tencent.mmkv.MMKV;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.SwitchButton$d;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.ugcvideodetail.adapter.d;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.a0;
import com.transsion.ugcvideodetail.fragment.b0;
import com.transsion.ugcvideodetail.fragment.c0;
import com.transsion.ugcvideodetail.fragment.d0;
import com.transsion.ugcvideodetail.fragment.u;
import com.transsion.ugcvideodetail.fragment.v;
import com.transsion.ugcvideodetail.fragment.w;
import com.transsion.ugcvideodetail.fragment.x;
import com.transsion.ugcvideodetail.fragment.y;
import com.transsion.ugcvideodetail.fragment.z;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import hj.i;
import ig.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import qv.g;

public final class UGCImmVideoSettingFragment
extends BaseFragment {
    private final Lazy a;
    private final Lazy b;
    private final List c;
    private List d;
    private List e;
    private int f;
    private d g;
    private Function1 h;
    private Function1 i;
    private Function0 j;
    private Function0 k;
    private Function1 l;

    public UGCImmVideoSettingFragment() {
        ArrayList arrayList = Reflection.b(UGCImmVideoDetailViewModel.class);
        Serializable serializable = new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$1(this);
        Serializable serializable2 = new UGCImmVideoSettingFragment$special$$inlined$activityViewModels$default$2(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), serializable, serializable2);
        this.a = arrayList;
        arrayList = Reflection.b(a.class);
        super(this);
        super(this);
        arrayList = FragmentViewModelLazyKt.a(this, (KClass)((Object)arrayList), serializable, serializable2);
        this.b = arrayList;
        arrayList = Float.valueOf(0.5f);
        serializable = Float.valueOf(0.75f);
        serializable2 = Float.valueOf(1.0f);
        Float f9 = Float.valueOf(1.25f);
        Float f10 = Float.valueOf(1.5f);
        Float f11 = Float.valueOf(2.0f);
        Object[] objectArray = new Float[]{arrayList, serializable, serializable2, f9, f10, f11};
        arrayList = CollectionsKt.o(objectArray);
        this.c = arrayList;
        this.d = arrayList = new ArrayList();
        this.e = arrayList = new ArrayList();
    }

    private static final void A0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(5);
    }

    private final void B0() {
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).f) != null) {
            d0 d02 = new d0(this);
            ((View)object).setOnClickListener(d02);
        }
    }

    private static final void C0(UGCImmVideoSettingFragment object, View object2) {
        object2 = hj.i.a;
        Object object3 = TuplesKt.a("dialog_name", "half_screen");
        Object object4 = TuplesKt.a("module_name", "subtitle");
        int n8 = 2;
        Pair[] pairArray = new Pair[n8];
        pairArray[0] = object3;
        pairArray[1] = object4;
        object3 = MapsKt.l(pairArray);
        object4 = "/ugc_video/immersive_detail";
        ((i)object2).p((String)object4, (Map)object3);
        object2 = ((Fragment)object).getParentFragment();
        boolean bl = object2 instanceof UGCImmVideoSettingDialog;
        object2 = bl ? (UGCImmVideoSettingDialog)object2 : null;
        if (object2 != null) {
            ((UGCImmVideoSettingDialog)object2).x0();
        }
        if ((object = ((UGCImmVideoSettingFragment)object).j) != null) {
            object.invoke();
        }
    }

    private final void D0(int n8) {
        this.J0(n8);
        float f9 = ((Number)this.c.get(n8)).floatValue();
        Object object = hj.i.a;
        Object object2 = TuplesKt.a("dialog_name", "half_screen");
        Object object3 = TuplesKt.a("module_name", "speed");
        Pair[] pairArray = String.valueOf(f9);
        Pair pair = TuplesKt.a("type", pairArray);
        int n9 = 3;
        pairArray = new Pair[n9];
        pairArray[0] = object2;
        pairArray[1] = object3;
        int n10 = 2;
        pairArray[n10] = pair;
        object2 = MapsKt.l(pairArray);
        object3 = "/ugc_video/immersive_detail";
        ((i)object).p((String)object3, (Map)object2);
        object = com.transsion.baselib.report.launch.b.a.b();
        object2 = "KEY_UGC_IMM_VIDEO_SPEED";
        ((MMKV)object).putFloat((String)object2, f9);
        Function1 function1 = this.h;
        if (function1 != null) {
            object = this.c;
            Object e9 = object.get(n8);
            function1.invoke(e9);
        }
        this.k0();
    }

    private final void J0(int n8) {
        Iterator iterator;
        int n9;
        int n10 = 1;
        int n11 = 0;
        if (n8 >= 0 && n8 < (n9 = (iterator = this.c).size())) {
            int n12;
            int n13;
            int n14;
            int n15;
            iterator = (g)this.getMViewBinding();
            int n16 = 0;
            Object object = null;
            if (iterator != null) {
                iterator = ((g)((Object)iterator)).s;
            } else {
                n9 = 0;
                iterator = null;
            }
            Object object2 = (g)this.getMViewBinding();
            if (object2 != null) {
                object2 = ((g)object2).t;
            } else {
                n15 = 0;
                object2 = null;
            }
            Object object3 = (g)this.getMViewBinding();
            if (object3 != null) {
                object3 = ((g)object3).u;
            } else {
                n14 = 0;
                object3 = null;
            }
            Object object4 = (g)this.getMViewBinding();
            if (object4 != null) {
                object4 = ((g)object4).v;
            } else {
                n13 = 0;
                object4 = null;
            }
            Object object5 = (g)this.getMViewBinding();
            if (object5 != null) {
                object5 = ((g)object5).w;
            } else {
                n12 = 0;
                object5 = null;
            }
            Object[] objectArray = (Object[])this.getMViewBinding();
            if (objectArray != null) {
                object = objectArray.x;
            }
            int n17 = 6;
            objectArray = new GradientTextView[n17];
            objectArray[0] = iterator;
            objectArray[n10] = object2;
            objectArray[2] = object3;
            objectArray[3] = object4;
            objectArray[4] = object5;
            n9 = 5;
            objectArray[n9] = object;
            iterator = CollectionsKt.o(objectArray);
            object = this.requireContext();
            object2 = "requireContext(...)";
            Intrinsics.g(object, (String)object2);
            n15 = R$color.brand_new_gradient_start;
            n15 = androidx.core.content.b.getColor((Context)object, n15);
            n14 = R$color.brand_new_gradient_center;
            n14 = androidx.core.content.b.getColor((Context)object, n14);
            n13 = R$color.brand_new_gradient_end;
            n13 = androidx.core.content.b.getColor((Context)object, n13);
            n12 = R$color.text_03;
            n16 = androidx.core.content.b.getColor((Context)object, n12);
            iterator = ((Iterable)((Object)iterator)).iterator();
            while ((n12 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object5 = iterator.next();
                n17 = n11 + 1;
                if (n11 < 0) {
                    CollectionsKt.u();
                }
                object5 = (GradientTextView)object5;
                if (n11 == n8) {
                    if (object5 != null) {
                        ((GradientTextView)object5).setGradientColors(n15, n14, n13);
                    }
                } else if (object5 != null) {
                    ((GradientTextView)object5).setGradientColors(n16, n16, n16);
                }
                n11 = n17;
            }
        }
    }

    public static /* synthetic */ void a0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, SwitchButton switchButton, boolean bl) {
        UGCImmVideoSettingFragment.p0(uGCImmVideoSettingFragment, switchButton, bl);
    }

    public static /* synthetic */ void b0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.v0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void c0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.x0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void d0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.w0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void e0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.r0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void f0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.y0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void g0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.z0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void h0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCImmVideoSettingFragment.t0(uGCImmVideoSettingFragment, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void i0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.A0(uGCImmVideoSettingFragment, view);
    }

    public static /* synthetic */ void j0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        UGCImmVideoSettingFragment.C0(uGCImmVideoSettingFragment, view);
    }

    private final void k0() {
        Fragment fragment = this.getParentFragment();
        boolean bl = fragment instanceof UGCImmVideoSettingDialog;
        fragment = bl ? (UGCImmVideoSettingDialog)fragment : null;
        if (fragment != null) {
            ((DialogFragment)fragment).dismissAllowingStateLoss();
        }
    }

    private final a l0() {
        return (a)this.b.getValue();
    }

    private final UGCImmVideoDetailViewModel n0() {
        return (UGCImmVideoDetailViewModel)this.a.getValue();
    }

    private final void o0() {
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).o) != null) {
            Object object2 = com.transsion.baselib.report.launch.b.a.b();
            String string2 = "KEY_UGC_IMM_VIDEO_AUTO_PLAY";
            boolean bl = ((MMKV)object2).getBoolean(string2, false);
            ((SwitchButton)object).setChecked(bl);
            object2 = new w(this);
            ((SwitchButton)object).setOnCheckedChangeListener((SwitchButton$d)object2);
        }
    }

    private static final void p0(UGCImmVideoSettingFragment object, SwitchButton object2, boolean bl) {
        object2 = hj.i.a;
        Object object3 = TuplesKt.a("dialog_name", "half_screen");
        Object object4 = TuplesKt.a("module_name", "auto_play");
        int n8 = 2;
        Pair[] pairArray = new Pair[n8];
        pairArray[0] = object3;
        int n9 = 1;
        pairArray[n9] = object4;
        object3 = MapsKt.l(pairArray);
        object4 = "/ugc_video/immersive_detail";
        ((i)object2).p((String)object4, (Map)object3);
        object2 = com.transsion.baselib.report.launch.b.a.b();
        object3 = "KEY_UGC_IMM_VIDEO_AUTO_PLAY";
        ((MMKV)object2).putBoolean((String)object3, bl);
        object = ((UGCImmVideoSettingFragment)object).l;
        if (object != null) {
            object2 = bl;
            object.invoke(object2);
        }
    }

    private final void q0() {
        Object object = (g)this.getMViewBinding();
        if (object != null && (object = ((g)object).c) != null) {
            v v8 = new v(this);
            ((View)object).setOnClickListener(v8);
        }
    }

    private static final void r0(UGCImmVideoSettingFragment object, View object2) {
        object2 = hj.i.a;
        Object object3 = TuplesKt.a("dialog_name", "half_screen");
        Object object4 = TuplesKt.a("module_name", "clean_mode");
        int n8 = 2;
        Pair[] pairArray = new Pair[n8];
        pairArray[0] = object3;
        int n9 = 1;
        pairArray[n9] = object4;
        object3 = MapsKt.l(pairArray);
        object4 = "/ugc_video/immersive_detail";
        ((i)object2).p((String)object4, (Map)object3);
        ((UGCImmVideoSettingFragment)object).k0();
        object = ((UGCImmVideoSettingFragment)object).k;
        if (object != null) {
            object.invoke();
        }
    }

    private final void s0() {
        int n8;
        Object object;
        Object object2;
        Object object3 = (g)this.getMViewBinding();
        int n9 = 0;
        Object object4 = null;
        if (object3 != null && (object3 = ((g)object3).n) != null) {
            object2 = ((View)object3).getContext();
            object = new LinearLayoutManager((Context)object2, 0, false);
            ((RecyclerView)object3).setLayoutManager((RecyclerView$m)object);
            n8 = dk.a.b(28);
            object = new c(n8, 0);
            ((RecyclerView)object3).addItemDecoration((RecyclerView$l)object);
        }
        if ((object3 = (UGCImmVideo)this.n0().L0().f()) != null && (object3 = ((UGCImmVideo)object3).getPlayInfo()) != null && (object3 = ((UGCVideoPlayInfo)object3).getResources()) != null) {
            Object object5;
            object3 = (Iterable)object3;
            object = new ArrayList();
            object3 = object3.iterator();
            while (true) {
                int n10;
                n8 = object3.hasNext() ? 1 : 0;
                object5 = null;
                if (n8 == 0) break;
                object2 = StringsKt.v(((UGCVideoPlayStream)object3.next()).getResolutions());
                if (object2 != null && (n10 = ((Number)object2).intValue()) > 0) {
                    object5 = object2;
                }
                if (object5 == null) continue;
                object.add(object5);
            }
            object3 = CollectionsKt.H0(CollectionsKt.c0(object));
            int n11 = object3.isEmpty();
            if (n11 != 0) {
                object3 = (g)this.getMViewBinding();
                if (object3 != null && (object3 = ((g)object3).d) != null) {
                    jg.c.g((View)object3);
                }
            } else {
                this.d.clear();
                this.e.clear();
                object = this.d;
                object2 = object3;
                object2 = (Iterable)object3;
                int n12 = CollectionsKt.v((Iterable)object2, 10);
                ArrayList<String> arrayList = new ArrayList<String>(n12);
                object2 = object2.iterator();
                while ((n12 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                    n12 = ((Number)object2.next()).intValue();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n12);
                    stringBuilder.append("P");
                    String string2 = stringBuilder.toString();
                    arrayList.add(string2);
                }
                object.addAll(arrayList);
                object = this.e;
                object2 = object3;
                object2 = (Collection)object3;
                object.addAll(object2);
                object = (String)this.n0().M0().f();
                if (object != null) {
                    object = StringsKt.v((String)object);
                } else {
                    n11 = 0;
                    object = null;
                }
                if (object != null) {
                    int n13 = object3.indexOf(object);
                    n11 = ((Number)(object3 = Integer.valueOf(n13))).intValue();
                    if (n11 >= 0) {
                        n11 = 1;
                    } else {
                        n11 = 0;
                        object = null;
                    }
                    if (n11 != 0) {
                        object5 = object3;
                    }
                    if (object5 != null) {
                        n9 = (Integer)object5;
                    }
                }
                this.f = n9;
                object4 = CollectionsKt.U0(this.d);
                object3 = new d((List)object4);
                n9 = this.f;
                ((d)object3).D1(n9);
                object4 = new u(this);
                ((BaseQuickAdapter)object3).w1((p6.d)object4);
                this.g = object3;
                object3 = (g)this.getMViewBinding();
                if (object3 != null && (object3 = ((g)object3).n) != null) {
                    object4 = this.g;
                    ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object4);
                }
            }
        }
    }

    private static final void t0(UGCImmVideoSettingFragment object, BaseQuickAdapter object2, View object3, int n8) {
        int n9;
        Intrinsics.h(object2, "adapter");
        Object object4 = "view";
        Intrinsics.h(object3, (String)object4);
        boolean bl = object2 instanceof d;
        if (bl) {
            object2 = (d)object2;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            ((d)object2).D1(n8);
        }
        ((UGCImmVideoSettingFragment)object).f = n8;
        object2 = (Number)((UGCImmVideoSettingFragment)object).e.get(n8);
        n9 = ((Number)object2).intValue();
        object3 = ((UGCImmVideoSettingFragment)object).n0().M0();
        Object object5 = String.valueOf(((Number)((UGCImmVideoSettingFragment)object).e.get(n8)).intValue());
        ((androidx.lifecycle.b0)object3).q(object5);
        object3 = hj.i.a;
        object5 = TuplesKt.a("dialog_name", "half_screen");
        object4 = TuplesKt.a("module_name", "quality");
        Pair[] pairArray = String.valueOf(n9);
        Pair pair = TuplesKt.a("type", pairArray);
        int n10 = 3;
        pairArray = new Pair[n10];
        pairArray[0] = object5;
        pairArray[1] = object4;
        n8 = 2;
        pairArray[n8] = pair;
        object5 = MapsKt.l(pairArray);
        object4 = "/ugc_video/immersive_detail";
        ((i)object3).p((String)object4, (Map)object5);
        object = ((UGCImmVideoSettingFragment)object).i;
        if (object != null) {
            object2 = n9;
            object.invoke(object2);
        }
    }

    private final void u0() {
        int n8;
        block8: {
            int n9;
            Object object;
            Object object2 = (g)this.getMViewBinding();
            if (object2 != null && (object2 = ((g)object2).s) != null) {
                object = new x(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).t) != null) {
                object = new y(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).u) != null) {
                object = new z(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).v) != null) {
                object = new a0(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).w) != null) {
                object = new b0(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            if ((object2 = (g)this.getMViewBinding()) != null && (object2 = ((g)object2).x) != null) {
                object = new c0(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
            }
            object2 = com.transsion.baselib.report.launch.b.a.b();
            float f9 = ((MMKV)object2).getFloat("KEY_UGC_IMM_VIDEO_SPEED", 1.0f);
            object = this.c.iterator();
            n8 = 0;
            while (n9 = object.hasNext()) {
                Number number = (Number)object.next();
                float f10 = number.floatValue();
                float f11 = f10 - f9;
                n9 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                if (n9) {
                    ++n8;
                    continue;
                }
                break block8;
            }
            n8 = -1;
        }
        this.J0(n8);
    }

    private static final void v0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(0);
    }

    private static final void w0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(1);
    }

    private static final void x0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(2);
    }

    private static final void y0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(3);
    }

    private static final void z0(UGCImmVideoSettingFragment uGCImmVideoSettingFragment, View view) {
        uGCImmVideoSettingFragment.D0(4);
    }

    public final void E0(Function1 function1) {
        this.l = function1;
    }

    public final void F0(Function0 function0) {
        this.k = function0;
    }

    public final void G0(Function1 function1) {
        this.i = function1;
    }

    public final void H0(Function1 function1) {
        this.h = function1;
    }

    public final void I0(Function0 function0) {
        this.j = function0;
    }

    public void initData(View object, Bundle object2) {
        boolean bl;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (Collection)this.l0().d().f();
        if (object != null && !(bl = object.isEmpty())) {
            object = (g)this.getMViewBinding();
            if (object != null && (object = ((g)object).f) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = (g)this.getMViewBinding();
            if (object != null && (object = ((g)object).f) != null) {
                jg.c.g((View)object);
            }
        }
    }

    public void initListener() {
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        this.u0();
        this.s0();
        this.B0();
        this.q0();
        this.o0();
    }

    public void lazyLoadData() {
    }

    public g m0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.g.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

