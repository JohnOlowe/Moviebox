/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import ak.o;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$string;
import com.transsion.play.detail.fragment.BaseBottomDialogFragment;
import com.transsion.ugcvideodetail.R$drawable;
import com.transsion.ugcvideodetail.adapter.i;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.a1;
import com.transsion.ugcvideodetail.fragment.b1;
import com.transsion.ugcvideodetail.fragment.c1;
import com.transsion.ugcvideodetail.fragment.d1;
import com.transsion.ugcvideodetail.fragment.e1;
import com.transsion.ugcvideodetail.fragment.f1;
import com.transsion.ugcvideodetail.fragment.z0;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.wrapperad.R$color;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import ig.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p6.d;
import qv.j;

public final class UGCVideoDialogInfoDialogFragment
extends BaseBottomDialogFragment {
    public static final UGCVideoDialogInfoDialogFragment$a c;
    private final Lazy b;

    static {
        UGCVideoDialogInfoDialogFragment$a uGCVideoDialogInfoDialogFragment$a;
        c = uGCVideoDialogInfoDialogFragment$a = new UGCVideoDialogInfoDialogFragment$a(null);
    }

    public UGCVideoDialogInfoDialogFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1 uGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1 = new UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1(this);
        UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2 uGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2 = new UGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2(this);
        this.b = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$1, uGCVideoDialogInfoDialogFragment$special$$inlined$activityViewModels$default$2);
    }

    private static final void A0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.E0();
    }

    private static final Unit B0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, UGCVideo uGCVideo) {
        if (uGCVideo == null) {
            return Unit.a;
        }
        uGCVideoDialogInfoDialogFragment.F0(uGCVideo);
        return Unit.a;
    }

    private static final Unit C0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, Pair serializable) {
        if (serializable != null) {
            serializable = (Boolean)((Pair)serializable).getSecond();
            boolean bl = (Boolean)serializable;
            uGCVideoDialogInfoDialogFragment.I0(bl);
        } else {
            serializable = (UGCVideo)uGCVideoDialogInfoDialogFragment.v0().G().f();
            if (serializable != null && (serializable = ((UGCVideo)serializable).getCreator()) != null && (serializable = ((UGCVideoCreator)serializable).getHasSubscribe()) != null) {
                boolean bl = (Boolean)serializable;
                uGCVideoDialogInfoDialogFragment.I0(bl);
            }
        }
        return Unit.a;
    }

    private final void D0() {
        Serializable serializable = (UGCVideo)this.v0().G().f();
        if (serializable == null) {
            return;
        }
        if ((serializable = ((UGCVideo)serializable).getCreator()) == null) {
            return;
        }
        String string2 = ((UGCVideoCreator)serializable).getUid();
        if (string2 == null) {
            return;
        }
        serializable = ((UGCVideoCreator)serializable).getHasSubscribe();
        Boolean bl = Boolean.TRUE;
        boolean bl2 = Intrinsics.c(serializable, bl) ^ true;
        this.I0(bl2);
        this.v0().n0(string2, bl2);
    }

    private final void E0() {
        int n8;
        boolean bl;
        Object object = this.getContext();
        boolean bl2 = object instanceof FragmentActivity;
        if (bl2) {
            object = (FragmentActivity)object;
        } else {
            bl = false;
            object = null;
        }
        Object object2 = (UGCVideo)this.v0().G().f();
        if (object2 == null) {
            return;
        }
        if (object != null && (n8 = ((Activity)object).isFinishing()) == 0 && !(bl = ((Activity)object).isDestroyed()) && (object = ((UGCVideo)object2).getCreator()) != null && (object = ((UGCVideoCreator)object).getUid()) != null) {
            object2 = TheRouter.c("/profile/user_profile");
            String string2 = "userId";
            object = ((Navigator)object2).K(string2, (String)object);
            object2 = this.requireContext();
            n8 = 2;
            Navigator.x((Navigator)object, (Context)object2, null, n8, null);
        }
    }

    private final void F0(UGCVideo object) {
        boolean bl;
        Object object2;
        Object object3;
        Object object4 = (j)this.getMViewBinding();
        if (object4 != null && (object4 = ((j)object4).i) != null) {
            object3 = ((UGCVideo)object).getTitle();
            ((TextView)object4).setText((CharSequence)object3);
        }
        if ((object4 = ((UGCVideo)object).getCreator()) != null) {
            object3 = (j)this.getMViewBinding();
            if (object3 != null && (object3 = ((j)object3).c) != null) {
                object2 = f.a;
                Object object5 = ((View)object3).getContext();
                String string2 = "getContext(...)";
                Intrinsics.g(object5, string2);
                object2 = ((f$a)object2).m((Context)object5);
                int n8 = R$color.white_20;
                object2 = ((f$b)object2).i(n8);
                object5 = ((UGCVideoCreator)object4).getAvatar();
                if (object5 == null) {
                    object5 = "";
                }
                object2 = ((f$b)object2).g((String)object5);
                ((f$b)object2).d((ImageView)object3);
            }
            if ((object3 = (j)this.getMViewBinding()) != null && (object3 = ((j)object3).j) != null) {
                object2 = ((UGCVideoCreator)object4).getNickname();
                ((TextView)object3).setText((CharSequence)object2);
            }
            object4 = ((UGCVideoCreator)object4).getHasSubscribe();
            object3 = Boolean.TRUE;
            bl = Intrinsics.c(object4, object3);
            this.I0(bl);
        }
        object4 = ((UGCVideo)object).getDescription();
        int n9 = 8;
        if (object4 != null && (bl = object4.length())) {
            object4 = (j)this.getMViewBinding();
            if (object4 != null && (object4 = ((j)object4).e) != null) {
                object2 = ((UGCVideo)object).getDescription();
                ((TextView)object4).setText((CharSequence)object2);
            }
            if ((object4 = (j)this.getMViewBinding()) != null && (object4 = ((j)object4).e) != null) {
                object2 = null;
                ((View)object4).setVisibility(0);
            }
        } else {
            object4 = (j)this.getMViewBinding();
            if (object4 != null && (object4 = ((j)object4).e) != null) {
                ((View)object4).setVisibility(n9);
            }
        }
        this.G0((UGCVideo)object);
        object = o.a;
        boolean bl2 = ((o)object).i();
        if (bl2) {
            object = (j)this.getMViewBinding();
            if (object != null && (object = ((j)object).g) != null) {
                ((View)object).setVisibility(n9);
            }
            if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).d) != null) {
                ((View)object).setVisibility(n9);
            }
        }
    }

    private final void G0(UGCVideo object) {
        int n8;
        Object object2 = ((UGCVideo)object).getFilteredHashTags();
        if (object2 != null && (n8 = object2.isEmpty()) == 0) {
            object2 = (j)this.getMViewBinding();
            Object object3 = null;
            if (object2 != null && (object2 = ((j)object2).d) != null) {
                ((View)object2).setVisibility(0);
            }
            List list2 = ((UGCVideo)object).getFilteredHashTags();
            Intrinsics.e(list2);
            int n9 = 2;
            object2 = new i(list2, false, n9, null);
            object3 = (j)this.getMViewBinding();
            if (object3 != null && (object3 = ((j)object3).d) != null) {
                ((RecyclerView)object3).setAdapter((RecyclerView$Adapter)object2);
            }
            object3 = new f1((UGCVideo)object, this);
            ((BaseQuickAdapter)object2).w1((d)object3);
            return;
        }
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).d) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    private static final void H0(UGCVideo uGCVideo, UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ArrayList arrayList;
        String string2;
        Object object = "<unused var>";
        Intrinsics.h(baseQuickAdapter, (String)object);
        Intrinsics.h(view, (String)object);
        object = uGCVideo.getFilteredHashTags();
        object = object != null ? (UGCVideoHashTag)CollectionsKt.l0((List)object, n8) : null;
        Object object2 = uGCVideoDialogInfoDialogFragment.getParentFragment();
        boolean bl = object2 instanceof UGCVideoDetailBaseFragment;
        object2 = bl ? (UGCVideoDetailBaseFragment)object2 : null;
        Object object3 = h.a;
        String string3 = object != null ? (string2 = ((UGCVideoHashTag)object).getTag()) : null;
        String string4 = object2 != null ? (string2 = ((UGCVideoDetailBaseFragment)object2).C0()) : null;
        String string5 = object2 != null ? (string2 = ((UGCVideoDetailBaseFragment)object2).A0()) : null;
        if (object2 != null) {
            object2 = ((UGCVideoDetailBaseFragment)object2).z0();
            arrayList = object2;
        } else {
            arrayList = null;
        }
        int n9 = 384;
        string2 = "/ugc_video/detail";
        String string6 = "hash_tag";
        h.b((h)object3, string2, string6, uGCVideo, string3, string4, string5, (String)((Object)arrayList), null, null, n9, null);
        object2 = uGCVideo.getFilteredHashTags();
        if (object2 != null) {
            object2 = (Collection)object2;
            object3 = new ArrayList(object2);
        } else {
            object2 = new ArrayList();
        }
        object = TheRouter.c("/home/hashtag").I("titleHashTag", (Parcelable)object);
        object3 = uGCVideo.getUgcVideoId();
        object = ((Navigator)object).K("UGCVideoId", (String)object3);
        object2 = uGCVideoDialogInfoDialogFragment.requireContext();
        Navigator.x((Navigator)object, (Context)object2, null, 2, null);
    }

    private final void I0(boolean bl) {
        Object object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).g) != null) {
            int n8 = 0x40800000;
            float f9 = 4.0f;
            if (bl) {
                Object object2 = new DrawableCreator$Builder();
                Context context = ((View)object).getContext();
                int n9 = com.tn.lib.widget.R$color.white_10;
                int n10 = androidx.core.content.b.getColor(context, n9);
                object2 = ((DrawableCreator$Builder)object2).setSolidColor(n10);
                f9 = a0.a(f9);
                object2 = ((DrawableCreator$Builder)object2).setCornersRadius(f9).build();
                ((View)object).setBackground((Drawable)object2);
                object2 = ((View)object).getContext();
                n8 = com.tn.lib.widget.R$color.white;
                int n11 = androidx.core.content.b.getColor((Context)object2, n8);
                ((TextView)object).setTextColor(n11);
                int n12 = R$drawable.ugc_video_detail_ic_subscribed_hook;
                ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(n12, 0, 0, 0);
                object2 = ((View)object).getContext();
                n8 = R$string.str_Subscribed;
                object2 = ((Context)object2).getString(n8);
                ((TextView)object).setText((CharSequence)object2);
            } else {
                Object object3 = new DrawableCreator$Builder();
                Context context = ((View)object).getContext();
                int n13 = com.tn.lib.widget.R$color.white;
                int n14 = androidx.core.content.b.getColor(context, n13);
                object3 = ((DrawableCreator$Builder)object3).setSolidColor(n14);
                f9 = a0.a(f9);
                object3 = ((DrawableCreator$Builder)object3).setCornersRadius(f9).build();
                ((View)object).setBackground((Drawable)object3);
                object3 = ((View)object).getContext();
                n8 = com.tn.lib.widget.R$color.gray_dark_00;
                int n15 = androidx.core.content.b.getColor((Context)object3, n8);
                ((TextView)object).setTextColor(n15);
                int n16 = R$drawable.ugc_video_detail_ic_subscribe_add;
                ((AppCompatTextView)object).setCompoundDrawablesWithIntrinsicBounds(n16, 0, 0, 0);
                object3 = ((View)object).getContext();
                n8 = R$string.str_Subscribe;
                object3 = ((Context)object3).getString(n8);
                ((TextView)object).setText((CharSequence)object3);
            }
        }
    }

    public static /* synthetic */ Unit o0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, UGCVideo uGCVideo) {
        return UGCVideoDialogInfoDialogFragment.B0(uGCVideoDialogInfoDialogFragment, uGCVideo);
    }

    public static /* synthetic */ void p0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        UGCVideoDialogInfoDialogFragment.z0(uGCVideoDialogInfoDialogFragment, view);
    }

    public static /* synthetic */ void q0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        UGCVideoDialogInfoDialogFragment.y0(uGCVideoDialogInfoDialogFragment, view);
    }

    public static /* synthetic */ void r0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        UGCVideoDialogInfoDialogFragment.A0(uGCVideoDialogInfoDialogFragment, view);
    }

    public static /* synthetic */ Unit s0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, Pair pair) {
        return UGCVideoDialogInfoDialogFragment.C0(uGCVideoDialogInfoDialogFragment, pair);
    }

    public static /* synthetic */ void t0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        UGCVideoDialogInfoDialogFragment.x0(uGCVideoDialogInfoDialogFragment, view);
    }

    public static /* synthetic */ void u0(UGCVideo uGCVideo, UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCVideoDialogInfoDialogFragment.H0(uGCVideo, uGCVideoDialogInfoDialogFragment, baseQuickAdapter, view, n8);
    }

    private final UGCVideoDetailViewModel v0() {
        return (UGCVideoDetailViewModel)this.b.getValue();
    }

    private static final void x0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        BaseBottomDialogFragment.m0(uGCVideoDialogInfoDialogFragment, false, 1, null);
    }

    private static final void y0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.D0();
    }

    private static final void z0(UGCVideoDialogInfoDialogFragment uGCVideoDialogInfoDialogFragment, View view) {
        uGCVideoDialogInfoDialogFragment.E0();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        View.OnClickListener onClickListener;
        Object object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            onClickListener = new b1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).g) != null) {
            onClickListener = new c1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).c) != null) {
            onClickListener = new d1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).j) != null) {
            onClickListener = new e1(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public void initViewData() {
        Object object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).d) != null) {
            Context context = ((View)object).getContext();
            Object object2 = new LinearLayoutManager(context, 0, false);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            int n8 = a.b(12);
            int n9 = a.b(8);
            object2 = new c(n8, n9);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
    }

    public void initViewModel() {
        LiveData liveData = this.v0().G();
        Function1 function1 = new z0(this);
        UGCVideoDialogInfoDialogFragment$b uGCVideoDialogInfoDialogFragment$b = new UGCVideoDialogInfoDialogFragment$b(function1);
        liveData.j(this, uGCVideoDialogInfoDialogFragment$b);
        liveData = this.v0().R();
        function1 = new a1(this);
        uGCVideoDialogInfoDialogFragment$b = new UGCVideoDialogInfoDialogFragment$b(function1);
        liveData.j(this, uGCVideoDialogInfoDialogFragment$b);
    }

    public void retryLoadData() {
    }

    public j w0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

