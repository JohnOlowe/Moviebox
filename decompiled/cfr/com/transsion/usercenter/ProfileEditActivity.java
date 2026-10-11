/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.os.Bundle;
import android.view.View;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.IPublishApi;
import com.transsion.usercenter.ProfileEditActivity$a;
import com.transsion.usercenter.h;
import com.transsion.usercenter.i;
import com.transsion.usercenter.k;
import fw.l;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEditActivity
extends BaseActivity {
    public static final ProfileEditActivity$a h;
    private final Lazy a;
    private final Lazy b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    static {
        ProfileEditActivity$a profileEditActivity$a;
        h = profileEditActivity$a = new ProfileEditActivity$a(null);
    }

    public ProfileEditActivity() {
        Object object = new h();
        this.a = object = LazyKt.b((Function0)object);
        object = new i();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = "";
        this.d = object;
        this.e = object;
        this.f = object;
        this.g = "2020-06-15";
    }

    public static /* synthetic */ IPublishApi e0() {
        return ProfileEditActivity.i0();
    }

    public static /* synthetic */ k f0() {
        return ProfileEditActivity.h0();
    }

    private static final k h0() {
        k k8 = new k();
        return k8;
    }

    private static final IPublishApi i0() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    public l g0() {
        l l8 = l.c(this.getLayoutInflater());
        Intrinsics.g(l8, "inflate(...)");
        return l8;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ((l)this.getMViewBinding()).b();
        Intrinsics.g(object, "getRoot(...)");
        jg.c.e((View)object);
    }
}

