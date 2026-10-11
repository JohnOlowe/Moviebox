/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.therouter.TheRouter;
import com.transsion.usercenter.profile.ProfileViewModel$a;
import com.transsion.usercenter.profile.ProfileViewModel$b;
import com.transsion.usercenter.profile.ProfileViewModel$c;
import com.transsion.usercenter.profile.ProfileViewModel$d;
import com.transsion.usercenter.profile.ProfileViewModel$fetchLatestDownloadList$1;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.b$a;
import com.transsion.usercenter.profile.m0;
import com.transsion.usercenter.profile.n0;
import com.transsnet.loginapi.ILoginApi;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lz.f;
import lz.h;
import qz.a;
import sg.d;

public final class ProfileViewModel
extends androidx.lifecycle.b {
    private final Lazy b;
    private final Lazy c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private c g;

    public ProfileViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new m0();
        this.b = object = LazyKt.b((Function0)object);
        object = new n0();
        this.c = object = LazyKt.b((Function0)object);
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
    }

    public static /* synthetic */ b c() {
        return ProfileViewModel.r();
    }

    public static /* synthetic */ ILoginApi d() {
        return ProfileViewModel.q();
    }

    public static final /* synthetic */ b0 e(ProfileViewModel profileViewModel) {
        return profileViewModel.e;
    }

    public static final /* synthetic */ ILoginApi f(ProfileViewModel profileViewModel) {
        return profileViewModel.n();
    }

    public static final /* synthetic */ b0 g(ProfileViewModel profileViewModel) {
        return profileViewModel.d;
    }

    public static final /* synthetic */ void h(ProfileViewModel profileViewModel, c c9) {
        profileViewModel.g = c9;
    }

    private final ILoginApi n() {
        return (ILoginApi)this.b.getValue();
    }

    private final b o() {
        return (b)this.c.getValue();
    }

    private static final ILoginApi q() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final b r() {
        return (b)zg.c.e.a().h(b.class);
    }

    public final void i() {
        j j8 = b$a.g(this.o(), null, 1, null);
        Object object = a.c();
        j8 = j8.v((Scheduler)object);
        object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new ProfileViewModel$a(this);
        j8.subscribe((o)object);
    }

    public final void j() {
        kotlinx.coroutines.n0 n02 = u0.a(this);
        ProfileViewModel$fetchLatestDownloadList$1 profileViewModel$fetchLatestDownloadList$1 = new ProfileViewModel$fetchLatestDownloadList$1(this, null);
        i.d(n02, null, null, profileViewModel$fetchLatestDownloadList$1, 3, null);
    }

    public final void k(String object) {
        boolean bl;
        Object object2 = this.g;
        if (object2 != null && !(bl = object2.isDisposed()) && (object2 = this.g) != null) {
            object2.dispose();
        }
        object2 = this.o();
        Object object3 = object == null ? "" : object;
        object2 = b$a.h((b)object2, (String)object3, null, 2, null);
        object3 = a.c();
        object2 = ((j)object2).v((Scheduler)object3);
        object3 = new ProfileViewModel$b((String)object, this);
        object = ((j)object2).x((h)object3);
        object2 = ProfileViewModel$c.a;
        object = ((j)object).h((f)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new ProfileViewModel$d(this);
        ((j)object).subscribe((o)object2);
    }

    public final b0 l() {
        return this.f;
    }

    public final LiveData m() {
        return this.e;
    }

    public final LiveData p() {
        return this.d;
    }
}

