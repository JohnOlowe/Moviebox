/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.postdetailapi.CommentTopicType;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment$a;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment$b;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2;
import com.transsion.ugcvideodetail.fragment.k0;
import com.transsion.ugcvideodetail.fragment.l0;
import com.transsion.ugcvideodetail.fragment.m0;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import ep.a;
import hj.b;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import qv.d;

public final class UGCVideoDetailCommentFragment
extends PageStatusFragment {
    public static final UGCVideoDetailCommentFragment$a h;
    private final Lazy a;
    private UGCVideoDetailParams b;
    private String c;
    private String d;
    private String e;
    private Fragment f;
    private long g;

    static {
        UGCVideoDetailCommentFragment$a uGCVideoDetailCommentFragment$a;
        h = uGCVideoDetailCommentFragment$a = new UGCVideoDetailCommentFragment$a(null);
    }

    public UGCVideoDetailCommentFragment() {
        Object object = Reflection.b(UGCVideoDetailViewModel.class);
        UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1 uGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1 = new UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1(this);
        UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2 uGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2 = new UGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2(this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object, uGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$1, uGCVideoDetailCommentFragment$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit j0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, boolean bl) {
        return UGCVideoDetailCommentFragment.s0(uGCVideoDetailCommentFragment, bl);
    }

    public static /* synthetic */ void k0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, View view) {
        UGCVideoDetailCommentFragment.q0(uGCVideoDetailCommentFragment, view);
    }

    public static /* synthetic */ Unit l0(UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment, Long l8) {
        return UGCVideoDetailCommentFragment.r0(uGCVideoDetailCommentFragment, l8);
    }

    private final void m0() {
        long l8 = this.g;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            l9 = this.g;
            l8 -= l9;
            Object object = this.getLogViewConfig();
            if (object != null && (object = ((b)object).g()) != null) {
                String string2 = "load_duration";
                String string3 = String.valueOf(l8);
                string3 = ((HashMap)object).put(string2, string3);
            }
        }
    }

    private final UGCVideoDetailViewModel n0() {
        return (UGCVideoDetailViewModel)this.a.getValue();
    }

    private final String o0() {
        Object object = this.b;
        object = object != null ? ((UGCVideoDetailParams)object).getUgcVideoId() : null;
        return object;
    }

    private static final void q0(UGCVideoDetailCommentFragment object, View view) {
        object = ((UGCVideoDetailCommentFragment)object).f;
        boolean bl = object instanceof a;
        object = bl ? (a)object : null;
        if (object != null) {
            object.s(view);
            object.q();
        }
    }

    private static final Unit r0(UGCVideoDetailCommentFragment object, Long l8) {
        object = ((UGCVideoDetailCommentFragment)object).f;
        boolean bl = object instanceof a;
        object = bl ? (a)object : null;
        if (object != null) {
            Intrinsics.e(l8);
            long l9 = l8;
            object.updateCommentCount(l9);
        }
        return Unit.a;
    }

    private static final Unit s0(UGCVideoDetailCommentFragment object, boolean bl) {
        if (bl) {
            ((UGCVideoDetailCommentFragment)object).m0();
            object = ((PageStatusFragment)object).getLogViewConfig();
            if (object != null) {
                bl = true;
                ((b)object).k(bl);
            }
        }
        return Unit.a;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
    }

    public void initViewData() {
        Object object;
        UGCVideoDetailCommentFragment uGCVideoDetailCommentFragment = this;
        Object object2 = this.o0();
        if (object2 == null) {
            object2 = (String)this.n0().D().f();
        }
        String string2 = object2;
        object2 = this.getParentFragment();
        boolean bl = object2 instanceof UGCVideoDetailBaseFragment;
        Object object3 = null;
        object2 = bl ? (UGCVideoDetailBaseFragment)object2 : null;
        bl = false;
        Object object4 = new Object[]{};
        Object object5 = IPostDetailApi.class;
        if ((object4 = (IPostDetailApi)TheRouter.d(object5, (Object[])object4)) != null) {
            object = CommentTopicType.UGC_VIDEO.getValue();
            object5 = (Long)this.n0().A().f();
            long l8 = object5 != null ? (Long)object5 : 0L;
            Class<IPostDetailApi> clazz = object2 != null ? (object5 = ((UGCVideoDetailBaseFragment)object2).C0()) : null;
            Class<IPostDetailApi> clazz2 = object2 != null ? (object5 = ((UGCVideoDetailBaseFragment)object2).A0()) : null;
            Class<IPostDetailApi> clazz3 = object2 != null ? (object5 = ((UGCVideoDetailBaseFragment)object2).z0()) : null;
            String string3 = uGCVideoDetailCommentFragment.c;
            object5 = uGCVideoDetailCommentFragment.b;
            Class<IPostDetailApi> clazz4 = object5 != null ? (object5 = ((UGCVideoDetailParams)object5).getCollectionId()) : null;
            boolean bl2 = true;
            boolean bl3 = true;
            String string4 = "";
            object5 = string2;
            object4 = object4.f(string2, (String)object, l8, bl2, bl3, string4, null, (String)((Object)clazz), (String)((Object)clazz2), (String)((Object)clazz3), string2, string3, (String)((Object)clazz4));
        } else {
            bl = false;
            object4 = null;
        }
        uGCVideoDetailCommentFragment.f = object4;
        if (object4 != null) {
            object5 = this.getChildFragmentManager();
            Intrinsics.g(object5, "getChildFragmentManager(...)");
            object5 = ((FragmentManager)object5).p();
            object = "beginTransaction()";
            Intrinsics.g(object5, (String)object);
            int n8 = R$id.fl_comment_container;
            ((w)object5).s(n8, (Fragment)object4);
            ((w)object5).i();
        }
        if ((object4 = (d)this.getMViewBinding()) != null && (object4 = ((d)object4).c) != null) {
            object5 = new k0(uGCVideoDetailCommentFragment);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
        }
        object4 = this.n0().A();
        object5 = this.getViewLifecycleOwner();
        object = new l0(uGCVideoDetailCommentFragment);
        Object object6 = new UGCVideoDetailCommentFragment$b((Function1)object);
        ((LiveData)object4).j((u)object5, (c0)object6);
        object4 = uGCVideoDetailCommentFragment.f;
        boolean bl4 = object4 instanceof a;
        if (bl4) {
            object4 = (a)object4;
        } else {
            bl = false;
            object4 = null;
        }
        if (object4 != null) {
            object5 = new m0(uGCVideoDetailCommentFragment);
            object4.f((Function1)object5);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
            object5 = "page_tab_name";
            object = "comments";
            object4 = (String)((HashMap)object4).put(object5, object);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
            object5 = uGCVideoDetailCommentFragment.b;
            if (object5 != null) {
                object5 = ((UGCVideoDetailParams)object5).getOps();
            } else {
                bl4 = false;
                object5 = null;
            }
            object = "ops";
            object4 = (String)((HashMap)object4).put(object, object5);
        }
        object4 = this.getLogViewConfig();
        object5 = "";
        if (object4 != null && (object4 = ((b)object4).g()) != null) {
            object = this.o0();
            if (object == null) {
                object = object5;
            }
            object6 = "content_id";
            object4 = (String)((HashMap)object4).put(object6, object);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
            object = uGCVideoDetailCommentFragment.b;
            if (object == null || (object = ((UGCVideoDetailParams)object).getCollectionId()) == null) {
                object = object5;
            }
            object6 = "belong_to_collection_id";
            object4 = (String)((HashMap)object4).put(object6, object);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
            object = uGCVideoDetailCommentFragment.b;
            if (object != null && (object = ((UGCVideoDetailParams)object).getSubjectId()) != null) {
                object5 = object;
            }
            object = "refer_subject_id";
            object4 = (String)((HashMap)object4).put(object, object5);
        }
        if ((object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
            object5 = "content_type";
            object = "ugc_video";
            object4 = (String)((HashMap)object4).put(object5, object);
        }
        if ((object4 = uGCVideoDetailCommentFragment.e) != null && (object5 = this.getLogViewConfig()) != null && (object5 = ((b)object5).g()) != null) {
            object = "from_opt_id";
            object4 = (String)((HashMap)object5).put(object, object4);
        }
        if (object2 != null) {
            object3 = object2;
        }
        if (object3 != null) {
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((b)object2).g()) != null) {
                object4 = "track_id";
                object5 = ((UGCVideoDetailBaseFragment)object3).C0();
                object2 = (String)((HashMap)object2).put(object4, object5);
            }
            if ((object2 = ((UGCVideoDetailBaseFragment)object3).A0()) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
                object5 = "parent_track_id";
                object2 = (String)((HashMap)object4).put(object5, object2);
            }
            if ((object2 = ((UGCVideoDetailBaseFragment)object3).z0()) != null && (object4 = this.getLogViewConfig()) != null && (object4 = ((b)object4).g()) != null) {
                object5 = "parent_content_id";
                object2 = (String)((HashMap)object4).put(object5, object2);
            }
        }
    }

    public void initViewModel() {
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public b newLogViewConfig() {
        String string2 = this.c;
        if (string2 == null) {
            string2 = "/ugc_video/detail";
        }
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f = null;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public d p0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = qv.d.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void receiveArguments() {
        String string2;
        long l8;
        this.g = l8 = System.currentTimeMillis();
        Object object = this.getArguments();
        String string3 = null;
        if (object != null) {
            string2 = "video_params";
            object = ((Bundle)object).getSerializable(string2);
        } else {
            object = null;
        }
        boolean bl = object instanceof UGCVideoDetailParams;
        object = bl ? (UGCVideoDetailParams)object : null;
        this.b = object;
        object = this.getArguments();
        if (object != null) {
            string2 = "page_name";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.c = (String)object;
        object = this.getArguments();
        if (object != null) {
            string2 = "page_from";
            object = ((BaseBundle)object).getString(string2);
        } else {
            object = null;
        }
        this.d = (String)object;
        object = this.getArguments();
        if (object != null) {
            string3 = ((BaseBundle)object).getString("from_opt_id");
        }
        this.e = string3;
    }

    public void retryLoadData() {
    }
}

