/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.app.Application;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.therouter.TheRouter;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import com.transsion.moviedetailapi.enum.PostListSource;
import com.transsion.moviedetailapi.enum.ProfileSubSource;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel$a;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel$b;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel$loadNewSubject$1;
import com.transsion.usercenter.profile.ProfileSubjectListViewModel$onCreate$$inlined$observeEvent$1;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.j0;
import com.transsion.usercenter.profile.k0;
import com.transsion.usercenter.profile.l0;
import com.transsnet.flow.event.sync.event.PublishEvent;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import sg.d;
import zg.c;

public final class ProfileSubjectListViewModel
extends AbsSubjectListViewModel {
    private int k;
    private String l;
    private final Lazy m;
    private final Lazy n;
    private int o;
    private String p;

    public ProfileSubjectListViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new j0();
        this.m = object = LazyKt.b((Function0)object);
        object = new k0();
        this.n = object = LazyKt.b((Function0)object);
        this.o = 10;
        this.p = "";
    }

    public static /* synthetic */ ILoginApi O() {
        return ProfileSubjectListViewModel.e0();
    }

    public static /* synthetic */ Unit P(ProfileSubjectListViewModel profileSubjectListViewModel, PublishEvent publishEvent) {
        return ProfileSubjectListViewModel.g0(profileSubjectListViewModel, publishEvent);
    }

    public static /* synthetic */ b Q() {
        return ProfileSubjectListViewModel.f0();
    }

    public static final /* synthetic */ b0 R(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.o();
    }

    public static final /* synthetic */ String S(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.p;
    }

    public static final /* synthetic */ b T(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.a0();
    }

    public static final /* synthetic */ int U(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.k;
    }

    public static final /* synthetic */ b0 V(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.y();
    }

    public static final /* synthetic */ boolean W(ProfileSubjectListViewModel profileSubjectListViewModel) {
        return profileSubjectListViewModel.b0();
    }

    public static final /* synthetic */ void X(ProfileSubjectListViewModel profileSubjectListViewModel, String string2) {
        profileSubjectListViewModel.p = string2;
    }

    private final ILoginApi Y() {
        return (ILoginApi)this.m.getValue();
    }

    private final b a0() {
        return (b)this.n.getValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean b0() {
        String string2 = this.l;
        if (string2 == null) return 1 != 0;
        int n8 = string2.length();
        if (!n8) return 1 != 0;
        string2 = this.l;
        Object object = this.Y();
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        n8 = Intrinsics.c(string2, object);
        if (n8 == 0) return 0 != 0;
        return 1 != 0;
    }

    private final boolean c0() {
        boolean bl;
        Object object = this.l;
        String string2 = null;
        if (object == null) {
            object = this.Y();
            if (object != null && (object = object.i()) != null) {
                object = ((UserInfo)object).getUserId();
            } else {
                bl = false;
                object = null;
            }
            if (object == null) {
                object = "";
            }
        }
        int n8 = object.length();
        boolean bl2 = true;
        if (n8 != 0) {
            Object object2 = this.Y();
            if (object2 != null && (object2 = object2.i()) != null) {
                string2 = ((UserInfo)object2).getUserId();
            }
            if (!(bl = Intrinsics.c(object, string2)) || (object = this.Y()) != null && (bl = object.a()) == bl2) {
                bl2 = false;
            }
        }
        return bl2;
    }

    private final void d0(String string2) {
        n0 n02 = u0.a(this);
        ProfileSubjectListViewModel$loadNewSubject$1 profileSubjectListViewModel$loadNewSubject$1 = new ProfileSubjectListViewModel$loadNewSubject$1(this, string2, null);
        i.d(n02, null, null, profileSubjectListViewModel$loadNewSubject$1, 3, null);
    }

    private static final ILoginApi e0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final b f0() {
        return (b)c.e.a().h(b.class);
    }

    private static final Unit g0(ProfileSubjectListViewModel profileSubjectListViewModel, PublishEvent object) {
        Intrinsics.h(object, "it");
        object = ((PublishEvent)object).getPostId();
        profileSubjectListViewModel.d0((String)object);
        return Unit.a;
    }

    public PostListSource A() {
        return PostListSource.PROFILE;
    }

    public ProfileSubSource B() {
        int n8 = this.k;
        ProfileSubSource profileSubSource = n8 == 0 ? ProfileSubSource.POSTS : ProfileSubSource.LIKES;
        return profileSubSource;
    }

    public void E(boolean bl) {
        int n8;
        Object object = this.l;
        Object object2 = null;
        if (object == null && (object = (object = this.Y()) != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null) == null) {
            object = "";
        }
        if ((n8 = this.c0()) != 0 && (n8 = this.k) == 0) {
            this.y().q(null);
            return;
        }
        object2 = io.reactivex.rxjava3.core.j.t(this.k);
        ProfileSubjectListViewModel$a profileSubjectListViewModel$a = new ProfileSubjectListViewModel$a(this, (String)object);
        object = ((j)object2).n(profileSubjectListViewModel$a);
        object2 = d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new ProfileSubjectListViewModel$b(this);
        ((j)object).subscribe((o)object2);
    }

    public void F(Bundle object) {
        int n8;
        Object object2;
        int n9;
        String string2;
        if (object != null) {
            string2 = "source";
            n9 = ((BaseBundle)object).getInt(string2);
        } else {
            n9 = 0;
            string2 = null;
        }
        this.k = n9;
        n9 = 0;
        string2 = null;
        if (object != null) {
            object2 = "userId";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.l = object;
        n8 = this.k;
        if (n8 == 0 && (n8 = (int)(this.b0() ? 1 : 0)) != 0 && (n8 = (int)(this.c0() ? 1 : 0)) == 0) {
            object2 = u0.a(this);
            object = new l0(this);
            ProfileSubjectListViewModel$onCreate$$inlined$observeEvent$1 profileSubjectListViewModel$onCreate$$inlined$observeEvent$1 = new ProfileSubjectListViewModel$onCreate$$inlined$observeEvent$1(false, (Function1)object, null);
            int n10 = 3;
            i.d((n0)object2, null, null, profileSubjectListViewModel$onCreate$$inlined$observeEvent$1, n10, null);
        }
        this.p = "0";
    }

    public int Z() {
        return this.o;
    }

    public void h0(int n8) {
        this.o = n8;
    }

    public String w(int n8) {
        n8 = this.k;
        String string2 = n8 == 0 ? "profiledetail_posts" : "profiledetail_likes";
        return string2;
    }
}

