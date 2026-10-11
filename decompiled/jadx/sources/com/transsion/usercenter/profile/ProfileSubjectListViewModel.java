package com.transsion.usercenter.profile;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.u0;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.TheRouter;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.p007enum.PostListSource;
import com.transsion.moviedetailapi.p007enum.ProfileSubSource;
import com.transsion.usercenter.profile.b;
import com.transsnet.flow.event.sync.event.PublishEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lz.h;
import sg.d;
import zg.c;

/* compiled from: source */
public final class ProfileSubjectListViewModel extends AbsSubjectListViewModel {
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f69201k;

    /* renamed from: l  reason: collision with root package name */
    private String f69202l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f69203m = LazyKt.b(new j0());

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f69204n = LazyKt.b(new k0());

    /* renamed from: o  reason: collision with root package name */
    private int f69205o = 10;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public String f69206p = "";

    /* compiled from: source */
    static final class a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileSubjectListViewModel f69207a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f69208b;

        a(ProfileSubjectListViewModel profileSubjectListViewModel, String str) {
            this.f69207a = profileSubjectListViewModel;
            this.f69208b = str;
        }

        /* renamed from: a */
        public final m apply(Integer num) {
            Intrinsics.h(num, "it");
            if (this.f69207a.f69201k != 0) {
                return b.a.b(this.f69207a.a0(), this.f69208b, this.f69207a.f69206p, this.f69207a.Z(), (String) null, 8, (Object) null);
            }
            if (this.f69207a.b0()) {
                return b.a.d(this.f69207a.a0(), this.f69208b, this.f69207a.f69206p, this.f69207a.Z(), (String) null, (String) null, 24, (Object) null);
            }
            return b.a.f(this.f69207a.a0(), this.f69208b, this.f69207a.f69206p, this.f69207a.Z(), (String) null, (String) null, 24, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ProfileSubjectListViewModel f69209d;

        b(ProfileSubjectListViewModel profileSubjectListViewModel) {
            this.f69209d = profileSubjectListViewModel;
        }

        public void a(String str, String str2) {
            this.f69209d.y().q((Object) null);
        }

        /* renamed from: e */
        public void c(PostSubjectBean postSubjectBean) {
            int i11;
            String str;
            Integer perPage;
            super.c(postSubjectBean);
            if (postSubjectBean != null) {
                ProfileSubjectListViewModel profileSubjectListViewModel = this.f69209d;
                try {
                    Pager pager = postSubjectBean.getPager();
                    if (pager == null || (perPage = pager.getPerPage()) == null) {
                        i11 = 10;
                    } else {
                        i11 = perPage.intValue();
                    }
                    profileSubjectListViewModel.h0(i11);
                    Pager pager2 = postSubjectBean.getPager();
                    if (pager2 == null || (str = pager2.getNextPage()) == null) {
                        str = "";
                    }
                    profileSubjectListViewModel.f69206p = str;
                } catch (Exception unused) {
                }
            }
            this.f69209d.y().q(postSubjectBean);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ProfileSubjectListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final ILoginApi Y() {
        return (ILoginApi) this.f69203m.getValue();
    }

    /* access modifiers changed from: private */
    public final b a0() {
        return (b) this.f69204n.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean b0() {
        String str;
        UserInfo i11;
        String str2 = this.f69202l;
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = this.f69202l;
            ILoginApi Y = Y();
            if (Y == null || (i11 = Y.i()) == null) {
                str = null;
            } else {
                str = i11.getUserId();
            }
            if (Intrinsics.c(str3, str)) {
                return true;
            }
            return false;
        }
        return true;
    }

    private final boolean c0() {
        ILoginApi Y;
        UserInfo i11;
        UserInfo i12;
        String str = this.f69202l;
        String str2 = null;
        if (str == null) {
            ILoginApi Y2 = Y();
            if (Y2 == null || (i12 = Y2.i()) == null) {
                str = null;
            } else {
                str = i12.getUserId();
            }
            if (str == null) {
                str = "";
            }
        }
        if (str.length() == 0) {
            return true;
        }
        ILoginApi Y3 = Y();
        if (!(Y3 == null || (i11 = Y3.i()) == null)) {
            str2 = i11.getUserId();
        }
        if (!Intrinsics.c(str, str2) || ((Y = Y()) != null && Y.a())) {
            return false;
        }
        return true;
    }

    private final void d0(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ProfileSubjectListViewModel$loadNewSubject$1(this, str, (Continuation<? super ProfileSubjectListViewModel$loadNewSubject$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi e0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final b f0() {
        return (b) c.f2522e.a().h(b.class);
    }

    /* access modifiers changed from: private */
    public static final Unit g0(ProfileSubjectListViewModel profileSubjectListViewModel, PublishEvent publishEvent) {
        Intrinsics.h(publishEvent, "it");
        profileSubjectListViewModel.d0(publishEvent.getPostId());
        return Unit.f74408a;
    }

    public PostListSource A() {
        return PostListSource.PROFILE;
    }

    public ProfileSubSource B() {
        if (this.f69201k == 0) {
            return ProfileSubSource.POSTS;
        }
        return ProfileSubSource.LIKES;
    }

    public void E(boolean z10) {
        UserInfo i11;
        String str = this.f69202l;
        if (str == null) {
            ILoginApi Y = Y();
            if (Y == null || (i11 = Y.i()) == null) {
                str = null;
            } else {
                str = i11.getUserId();
            }
            if (str == null) {
                str = "";
            }
        }
        if (!c0() || this.f69201k != 0) {
            j.t(Integer.valueOf(this.f69201k)).n(new a(this, str)).f(d.f27513a.c()).subscribe(new b(this));
        } else {
            y().q((Object) null);
        }
    }

    public void F(Bundle bundle) {
        int i11;
        String str;
        if (bundle != null) {
            i11 = bundle.getInt(EventConstants.KEY_SOURCE);
        } else {
            i11 = 0;
        }
        this.f69201k = i11;
        if (bundle != null) {
            str = bundle.getString("userId");
        } else {
            str = null;
        }
        this.f69202l = str;
        if (this.f69201k == 0 && b0() && !c0()) {
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ProfileSubjectListViewModel$onCreate$$inlined$observeEvent$1(false, new l0(this), (Continuation) null), 3, (Object) null);
        }
        this.f69206p = "0";
    }

    public int Z() {
        return this.f69205o;
    }

    public void h0(int i11) {
        this.f69205o = i11;
    }

    public String w(int i11) {
        if (this.f69201k == 0) {
            return "profiledetail_posts";
        }
        return "profiledetail_likes";
    }
}
