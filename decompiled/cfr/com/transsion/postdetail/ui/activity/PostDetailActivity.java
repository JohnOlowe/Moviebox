/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import ak.x;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import aq.h;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.activity.PostDetailActivity$a;
import com.transsion.postdetail.ui.activity.PostDetailActivity$b;
import com.transsion.postdetail.ui.activity.PostDetailActivity$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.activity.PostDetailActivity$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.activity.PostDetailActivity$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.activity.b;
import com.transsion.postdetail.ui.activity.c;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import com.transsion.postdetail.ui.fragment.PostDetailFragment;
import com.transsion.postdetail.ui.fragment.PostDetailFragment$a;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment$a;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IFloatingApi;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nh.m;
import so.d;

public final class PostDetailActivity
extends BaseNewActivity {
    public static final PostDetailActivity$a x;
    public String i;
    public String j;
    public String k;
    public boolean l;
    public String m;
    public int n;
    public boolean o = true;
    public String p;
    public PostSubjectItem q;
    public String r;
    public boolean s;
    private final Lazy t;
    private Fragment u;
    private Fragment v;
    private String w;

    static {
        PostDetailActivity$a postDetailActivity$a;
        x = postDetailActivity$a = new PostDetailActivity$a(null);
    }

    public PostDetailActivity() {
        PostDetailActivity$special$$inlined$viewModels$default$1 postDetailActivity$special$$inlined$viewModels$default$1 = new PostDetailActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        PostDetailActivity$special$$inlined$viewModels$default$2 postDetailActivity$special$$inlined$viewModels$default$2 = new PostDetailActivity$special$$inlined$viewModels$default$2(this);
        PostDetailActivity$special$$inlined$viewModels$default$3 postDetailActivity$special$$inlined$viewModels$default$3 = new PostDetailActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, postDetailActivity$special$$inlined$viewModels$default$2, postDetailActivity$special$$inlined$viewModels$default$1, postDetailActivity$special$$inlined$viewModels$default$3);
        this.t = viewModelLazy;
        this.w = "";
    }

    public static /* synthetic */ Unit F0(PostDetailActivity postDetailActivity, PostSubjectItem postSubjectItem) {
        return PostDetailActivity.J0(postDetailActivity, postSubjectItem);
    }

    public static /* synthetic */ Unit G0(PostDetailActivity postDetailActivity, String string2) {
        return PostDetailActivity.K0(postDetailActivity, string2);
    }

    private final PostDetailViewModel I0() {
        return (PostDetailViewModel)this.t.getValue();
    }

    private static final Unit J0(PostDetailActivity postDetailActivity, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            postDetailActivity.y0();
        } else {
            boolean bl;
            Object object = postSubjectItem.getMedia();
            if (object != null) {
                object = ((Media)object).getMediaType();
            } else {
                bl = false;
                object = null;
            }
            postDetailActivity.i = object;
            String string2 = MediaType.VIDEO.getValue();
            bl = Intrinsics.c(object, string2);
            if (bl) {
                object = ImmVideoHelper.h.a();
                ((ImmVideoHelper)object).s(postSubjectItem);
            }
            postDetailActivity.q = postSubjectItem;
            postDetailActivity.w0();
            postDetailActivity.N0();
        }
        return Unit.a;
    }

    private static final Unit K0(PostDetailActivity postDetailActivity, String string2) {
        String string3 = "404";
        int n8 = Intrinsics.c(string2, string3);
        if (n8 != 0) {
            n8 = R$string.post_delete_tips;
            string2 = postDetailActivity.getString(n8);
            string3 = "getString(...)";
            Intrinsics.g(string2, string3);
            postDetailActivity.w = string2;
        }
        return Unit.a;
    }

    private final boolean L0() {
        String string2;
        Object object = MediaType.VIDEO.getValue();
        String string3 = this.i;
        boolean bl = Intrinsics.c(object, string3);
        boolean bl2 = true;
        if (!bl && !(bl = Intrinsics.c(object = MediaType.AUDIO.getValue(), string2 = this.i))) {
            object = ak.x.a;
            bl = ((x)object).a();
            if (bl) {
                return bl2;
            }
            return false;
        }
        return bl2;
    }

    private final void M0() {
        this.z0();
        Object object = nh.m.a;
        boolean n8 = ((m)object).e();
        if (n8) {
            int n9;
            object = this.j;
            if (object != null && ((object = this.i) == null || (n9 = object.length()) == 0)) {
                object = this.I0();
                String string2 = this.j;
                if (string2 == null) {
                    string2 = "";
                }
                ((PostDetailViewModel)object).x(string2);
            } else {
                this.N0();
            }
        } else {
            this.B0();
        }
    }

    private final void N0() {
        this.P0();
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = this.i;
        object2 = this.Q0((String)object2);
        if (object2 != null) {
            int n8 = R$id.container;
            ((w)object).s(n8, (Fragment)object2);
        } else {
            object2 = null;
        }
        this.v = object2;
        ((w)object).j();
    }

    private final void O0() {
        Class<IFloatingApi> clazz;
        Object object = MediaType.VIDEO.getValue();
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)((Object)(clazz = this.i)));
        if (bl) {
            bl = false;
            object = new Object[]{};
            clazz = IFloatingApi.class;
            if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
                object.e();
            }
        }
    }

    private final void P0() {
        Class<IFloatingApi> clazz;
        Object object = MediaType.VIDEO.getValue();
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)((Object)(clazz = this.i)));
        if (bl) {
            bl = false;
            object = new Object[]{};
            clazz = IFloatingApi.class;
            if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
                object.c();
            }
        }
    }

    private final Fragment Q0(String string2) {
        PostDetailActivity postDetailActivity = this;
        Object object = MediaType.VIDEO.getValue();
        Object object2 = string2;
        int n8 = Intrinsics.c(string2, object) ? 1 : 0;
        if (n8 != 0) {
            this.x0();
            object = this.q;
            if (object != null) {
                object2 = ImmVideoHelper.h.a();
                ((ImmVideoHelper)object2).s((PostSubjectItem)object);
            }
            VideoFragment$a videoFragment$a = VideoFragment.Companion;
            String string3 = postDetailActivity.j;
            String string4 = postDetailActivity.k;
            n8 = postDetailActivity.n;
            Integer n9 = n8;
            boolean bl = postDetailActivity.o;
            boolean bl2 = postDetailActivity.l;
            String string5 = postDetailActivity.m;
            String string6 = postDetailActivity.r;
            String string7 = postDetailActivity.p;
            boolean bl3 = postDetailActivity.s;
            int n10 = 7232;
            object = VideoFragment$a.b(videoFragment$a, string3, string4, n9, bl, bl2, string5, false, string6, string7, bl3, null, false, false, n10, null);
        } else {
            n8 = 1;
            this.setRequestedOrientation(n8);
            object2 = PostDetailFragment.Companion;
            String string8 = this.j;
            boolean bl = this.l;
            String string9 = this.m;
            PostSubjectItem postSubjectItem = this.q;
            String string10 = this.r;
            String string11 = this.p;
            object = ((PostDetailFragment$a)object2).a(string8, bl, string9, postSubjectItem, string10, string11);
        }
        postDetailActivity.u = object;
        return object;
    }

    public d H0() {
        d d9 = d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String d0() {
        return this.w;
    }

    public String getPageName() {
        return "postdetail";
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return this.L0();
    }

    public boolean isStatusDark() {
        boolean bl = this.L0();
        if (bl) {
            return false;
        }
        return super.isStatusDark();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    public void onBackPressed() {
        boolean bl = this.s;
        if (bl) {
            h h9 = aq.h.a;
            int n8 = 15;
            aq.h.i(h9, null, null, null, false, n8, null);
            this.finish();
        } else {
            Fragment fragment = this.u;
            boolean bl2 = fragment instanceof PostAudioDetailFragment;
            if (bl2) {
                String string2 = "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.PostAudioDetailFragment";
                Intrinsics.f(fragment, string2);
                fragment = (PostAudioDetailFragment)fragment;
                ((PostAudioDetailFragment)fragment).p1();
            }
            super.onBackPressed();
        }
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        com.transsion.baselib.report.l.a.x(3, this);
    }

    public void onResume() {
        super.onResume();
        this.P0();
    }

    protected void onStop() {
        super.onStop();
        this.O0();
    }

    public void p0() {
        LiveData liveData = this.I0().A();
        Function1 function1 = new b(this);
        PostDetailActivity$b postDetailActivity$b = new PostDetailActivity$b(function1);
        liveData.j(this, postDetailActivity$b);
        liveData = this.I0().y();
        function1 = new c(this);
        postDetailActivity$b = new PostDetailActivity$b(function1);
        liveData.j(this, postDetailActivity$b);
    }

    public boolean r0() {
        String string2;
        String string3 = MediaType.VIDEO.getValue();
        boolean bl = Intrinsics.c(string3, string2 = this.i);
        if (bl) {
            return false;
        }
        return super.r0();
    }

    public void retryLoadData() {
        Fragment fragment = this.v;
        if (fragment == null) {
            this.M0();
        }
    }

    public void s0() {
        this.M0();
    }

    public int statusColor() {
        boolean bl = this.L0();
        if (bl) {
            return R$color.gray_0_1;
        }
        return super.statusColor();
    }
}

