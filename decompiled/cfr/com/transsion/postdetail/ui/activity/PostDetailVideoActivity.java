/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.helper.ImmVideoHelper;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity$a;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity$b;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.ui.activity.PostDetailVideoActivity$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.ui.activity.d;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment;
import com.transsion.postdetail.ui.fragment.PostAudioDetailFragment$a;
import com.transsion.postdetail.ui.fragment.PostImageTextDetailFragment;
import com.transsion.postdetail.ui.fragment.PostImageTextDetailFragment$a;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment$a;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import com.transsion.room.api.IFloatingApi;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nh.m;

public final class PostDetailVideoActivity
extends BaseNewActivity {
    public static final PostDetailVideoActivity$a y;
    public String i;
    public String j;
    public String k;
    public boolean l;
    public String m;
    public int n;
    public boolean o = true;
    public String p;
    public ArrayList q;
    public boolean r;
    public boolean s;
    public PostSubjectItem t;
    public boolean u;
    private final Lazy v;
    private Fragment w;
    private Fragment x;

    static {
        PostDetailVideoActivity$a postDetailVideoActivity$a;
        y = postDetailVideoActivity$a = new PostDetailVideoActivity$a(null);
    }

    public PostDetailVideoActivity() {
        PostDetailVideoActivity$special$$inlined$viewModels$default$1 postDetailVideoActivity$special$$inlined$viewModels$default$1 = new PostDetailVideoActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        PostDetailVideoActivity$special$$inlined$viewModels$default$2 postDetailVideoActivity$special$$inlined$viewModels$default$2 = new PostDetailVideoActivity$special$$inlined$viewModels$default$2(this);
        PostDetailVideoActivity$special$$inlined$viewModels$default$3 postDetailVideoActivity$special$$inlined$viewModels$default$3 = new PostDetailVideoActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, postDetailVideoActivity$special$$inlined$viewModels$default$2, postDetailVideoActivity$special$$inlined$viewModels$default$1, postDetailVideoActivity$special$$inlined$viewModels$default$3);
        this.v = viewModelLazy;
    }

    public static /* synthetic */ Unit F0(PostDetailVideoActivity postDetailVideoActivity, PostSubjectItem postSubjectItem) {
        return PostDetailVideoActivity.I0(postDetailVideoActivity, postSubjectItem);
    }

    private final PostDetailViewModel H0() {
        return (PostDetailViewModel)this.v.getValue();
    }

    private static final Unit I0(PostDetailVideoActivity postDetailVideoActivity, PostSubjectItem postSubjectItem) {
        if (postSubjectItem == null) {
            postDetailVideoActivity.y0();
        } else {
            boolean bl;
            Object object = postSubjectItem.getMedia();
            if (object != null) {
                object = ((Media)object).getMediaType();
            } else {
                bl = false;
                object = null;
            }
            postDetailVideoActivity.i = object;
            String string2 = MediaType.VIDEO.getValue();
            bl = Intrinsics.c(object, string2);
            if (bl) {
                object = ImmVideoHelper.h.a();
                ((ImmVideoHelper)object).s(postSubjectItem);
            }
            postDetailVideoActivity.t = postSubjectItem;
            postDetailVideoActivity.K0();
        }
        return Unit.a;
    }

    private final void J0() {
        Object object;
        this.z0();
        boolean bl = this.u;
        if (!(bl || (bl = this.s) || (bl = ((m)(object = nh.m.a)).e()))) {
            this.B0();
        } else {
            String string2;
            bl = this.s;
            if (bl && (bl = TextUtils.isEmpty((CharSequence)(object = this.i)))) {
                object = this.t;
                string2 = null;
                if (object != null && (object = ((PostSubjectItem)object).getMedia()) != null) {
                    object = ((Media)object).getMediaType();
                } else {
                    bl = false;
                    object = null;
                }
                bl = TextUtils.isEmpty((CharSequence)object);
                if (bl) {
                    object = MediaType.VIDEO;
                    string2 = ((MediaType)((Object)object)).getValue();
                } else {
                    object = this.t;
                    if (object != null && (object = ((PostSubjectItem)object).getMedia()) != null) {
                        string2 = ((Media)object).getMediaType();
                    }
                }
                this.i = string2;
            }
            if ((object = this.j) != null && (bl = TextUtils.isEmpty((CharSequence)(object = this.i)))) {
                object = this.H0();
                string2 = this.j;
                if (string2 == null) {
                    string2 = "";
                }
                ((PostDetailViewModel)object).x(string2);
            } else {
                this.K0();
            }
        }
    }

    private final void K0() {
        this.x0();
        this.M0();
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = this.i;
        object2 = this.N0((String)object2);
        if (object2 != null) {
            int n8 = R$id.container;
            ((w)object).s(n8, (Fragment)object2);
        } else {
            object2 = null;
        }
        this.x = object2;
        ((w)object).j();
    }

    private final void L0() {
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

    private final void M0() {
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

    private final Fragment N0(String string2) {
        PostDetailVideoActivity postDetailVideoActivity = this;
        Object object = string2;
        Object object2 = MediaType.AUDIO.getValue();
        boolean bl = Intrinsics.c(string2, object2);
        boolean bl2 = true;
        if (bl) {
            this.setRequestedOrientation(bl2 ? 1 : 0);
            object = PostAudioDetailFragment.q;
            object2 = this.j;
            bl2 = this.l;
            String string3 = this.m;
            PostSubjectItem postSubjectItem = this.t;
            object = ((PostAudioDetailFragment$a)object).a((String)object2, bl2, string3, postSubjectItem);
        } else {
            object2 = MediaType.VIDEO.getValue();
            boolean bl3 = Intrinsics.c(string2, object2);
            if (bl3) {
                object = this.t;
                if (object != null) {
                    object2 = ImmVideoHelper.h.a();
                    ((ImmVideoHelper)object2).s((PostSubjectItem)object);
                }
                VideoFragment$a videoFragment$a = VideoFragment.Companion;
                String string4 = postDetailVideoActivity.j;
                String string5 = postDetailVideoActivity.k;
                Integer n8 = postDetailVideoActivity.n;
                boolean bl4 = postDetailVideoActivity.o;
                boolean bl5 = postDetailVideoActivity.l;
                String string6 = postDetailVideoActivity.m;
                String string7 = postDetailVideoActivity.p;
                ArrayList arrayList = postDetailVideoActivity.q;
                boolean bl6 = postDetailVideoActivity.r;
                bl3 = postDetailVideoActivity.s;
                int n9 = 704;
                object = VideoFragment$a.b(videoFragment$a, string4, string5, n8, bl4, bl5, string6, false, null, string7, false, arrayList, bl6, bl3, n9, null);
            } else {
                this.setRequestedOrientation(bl2 ? 1 : 0);
                object2 = PostImageTextDetailFragment.k;
                String string8 = this.j;
                boolean bl7 = this.l;
                String string9 = this.m;
                PostSubjectItem postSubjectItem = this.t;
                String string10 = this.p;
                object = ((PostImageTextDetailFragment$a)object2).a(string8, bl7, string9, postSubjectItem, string10);
            }
        }
        postDetailVideoActivity.w = object;
        return object;
    }

    public boolean D0() {
        return true;
    }

    public so.d G0() {
        so.d d9 = so.d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public String getPageName() {
        return "postdetail";
    }

    public String i0() {
        return "";
    }

    public boolean isMonitorNetworkState() {
        boolean bl = this.u;
        bl = !bl && !(bl = this.s);
        return bl;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
        this.v0();
    }

    public void onBackPressed() {
        Fragment fragment = this.w;
        boolean bl = fragment instanceof PostAudioDetailFragment;
        if (bl) {
            String string2 = "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.PostAudioDetailFragment";
            Intrinsics.f(fragment, string2);
            fragment = (PostAudioDetailFragment)fragment;
            ((PostAudioDetailFragment)fragment).p1();
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle object) {
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        object = com.transsion.baselib.report.l.a;
        int n8 = 3;
        ((l)object).x(n8, this);
        boolean bl = this.u;
        if ((bl || (bl = this.s)) && !(bl = ((m)(object = nh.m.a)).e())) {
            this.s0();
        }
    }

    public void onResume() {
        super.onResume();
        this.M0();
    }

    protected void onStop() {
        super.onStop();
        this.L0();
    }

    public void p0() {
        LiveData liveData = this.H0().A();
        d d9 = new d(this);
        PostDetailVideoActivity$b postDetailVideoActivity$b = new PostDetailVideoActivity$b(d9);
        liveData.j(this, postDetailVideoActivity$b);
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        Fragment fragment = this.x;
        if (fragment == null) {
            this.J0();
        }
    }

    public void s0() {
        this.J0();
    }

    public int statusColor() {
        return R$color.base_color_black;
    }
}

