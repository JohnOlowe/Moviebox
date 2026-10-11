/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.ui.activity.LocalVideoDetailActivity$a;
import com.transsion.postdetail.ui.activity.a;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$a;
import com.transsion.room.api.IFloatingApi;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.videofloat.manager.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import ox.e;
import so.b;

public final class LocalVideoDetailActivity
extends BaseActivity
implements c {
    public static final LocalVideoDetailActivity$a p;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public Boolean h;
    public Boolean i;
    public String j;
    public Integer k;
    public Integer l;
    public Integer m;
    public Integer n;
    private LocalVideoDetailFragment o;

    static {
        LocalVideoDetailActivity$a localVideoDetailActivity$a;
        p = localVideoDetailActivity$a = new LocalVideoDetailActivity$a(null);
    }

    public LocalVideoDetailActivity() {
        Comparable<Boolean> comparable;
        this.h = comparable = Boolean.TRUE;
        this.i = comparable = Boolean.FALSE;
        comparable = 0;
        this.k = comparable;
        this.l = comparable;
        comparable = -1;
        this.m = comparable;
        this.n = comparable;
    }

    public static /* synthetic */ void e0() {
        LocalVideoDetailActivity.h0();
    }

    private final void g0() {
        String string2;
        boolean bl;
        boolean bl2;
        Object object = this.getIntent().getData();
        Object object2 = this.getIntent();
        if (object2 != null) {
            object2 = ((Intent)object2).getType();
        } else {
            bl2 = false;
            object2 = null;
        }
        boolean bl3 = true;
        int n8 = 2;
        if (object2 != null && (bl = StringsKt.W((String)object2, string2 = "video/", false, n8, null)) == bl3 || object2 != null && (bl2 = StringsKt.W((String)object2, string2 = "audio/", false, n8, null)) == bl3) {
            String string3;
            object2 = String.valueOf(object);
            bl2 = StringsKt.W((String)object2, string3 = "http", false, n8, null);
            if (bl2) {
                this.b = object = String.valueOf(object);
            } else {
                this.a = object = String.valueOf(object);
            }
        }
    }

    private static final void h0() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = null;
            object.x(0.0f);
        }
    }

    private final void i0() {
        LocalVideoDetailActivity localVideoDetailActivity = this;
        Object object = this.o;
        if (object != null) {
            ((LocalVideoDetailFragment)object).q3();
        }
        LocalVideoDetailFragment$a localVideoDetailFragment$a = LocalVideoDetailFragment.k0;
        Object object2 = localVideoDetailActivity.a;
        String string2 = localVideoDetailActivity.b;
        String string3 = localVideoDetailActivity.d;
        String string4 = localVideoDetailActivity.e;
        String string5 = localVideoDetailActivity.f;
        String string6 = localVideoDetailActivity.g;
        String string7 = localVideoDetailActivity.c;
        Boolean bl = localVideoDetailActivity.h;
        Boolean bl2 = localVideoDetailActivity.i;
        String string8 = localVideoDetailActivity.j;
        Integer n8 = localVideoDetailActivity.k;
        Integer n9 = localVideoDetailActivity.l;
        Integer n10 = localVideoDetailActivity.m;
        object = localVideoDetailActivity.n;
        localVideoDetailActivity.o = object = localVideoDetailFragment$a.a((String)object2, string2, string3, string4, string5, string6, string7, bl, bl2, string8, n8, n9, n10, (Integer)object);
        object = this.getSupportFragmentManager().p();
        int n11 = R$id.container;
        object2 = localVideoDetailActivity.o;
        Intrinsics.e(object2);
        ((w)object).s(n11, (Fragment)object2).j();
    }

    public b f0() {
        b b9 = so.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isMusicFloatingAttach() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return false;
    }

    public void j() {
        LocalVideoDetailFragment localVideoDetailFragment = this.o;
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.q3();
        }
    }

    public void onBackPressed() {
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.e();
        }
        super.onBackPressed();
    }

    protected void onCreate(Bundle object) {
        int n8;
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        Object[] objectArray = lg.a.a;
        int n9 = 4;
        Object object2 = "LocalVideoDetail";
        String string2 = "LocalVideoDetailActivity onCreate";
        Object object3 = objectArray;
        a$a.f((a$a)objectArray, (String)object2, string2, false, n9, null);
        int n10 = 1;
        if (object == null) {
            n8 = n10;
        } else {
            n8 = 0;
            object3 = null;
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("LocalVideoDetailActivity onCreate, ");
        ((StringBuilder)object2).append(n8 != 0);
        string2 = ((StringBuilder)object2).toString();
        n9 = 4;
        object3 = objectArray;
        a$a.f((a$a)objectArray, "VideoFloat", string2, false, n9, null);
        object3 = new Object[]{};
        object2 = IFloatingApi.class;
        object3 = (IFloatingApi)TheRouter.d((Class)object2, (Object[])object3);
        if (object3 != null) {
            object3.h();
        }
        object3 = new Object[]{};
        if ((object3 = (IFloatingApi)TheRouter.d((Class)object2, (Object[])object3)) != null) {
            object3.c();
        }
        this.g0();
        object3 = com.transsion.baselib.report.l.a;
        ((l)object3).x(n10, this);
        if (object == null) {
            this.i0();
        }
        object = ((b)this.getMViewBinding()).b();
        object3 = new a();
        ((View)object).post((Runnable)object3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onNewIntent(Intent object) {
        block8: {
            Throwable throwable2;
            Object object2;
            block7: {
                block6: {
                    Intrinsics.h(object, "intent");
                    super.onNewIntent((Intent)object);
                    object2 = this.g;
                    Object object3 = ((Intent)object).getStringExtra("extra_subject_id");
                    boolean bl = Intrinsics.c(object2, object3);
                    object3 = ((Intent)object).getStringExtra("extra_page_from");
                    this.setIntent((Intent)object);
                    TheRouter.l(this);
                    this.g0();
                    object = "media_notification";
                    boolean bl2 = Intrinsics.c(object3, object);
                    if (bl2) {
                        object = this.o;
                        if (object == null) return;
                        ((LocalVideoDetailFragment)object).i3();
                        return;
                    }
                    object3 = lg.a.a;
                    object = new StringBuilder();
                    ((StringBuilder)object).append("LocalVideoDetailActivity onNewIntent,isCurrentSubject = ");
                    ((StringBuilder)object).append(bl);
                    String string2 = ((StringBuilder)object).toString();
                    int n8 = 4;
                    String string3 = "LocalVideoDetail";
                    a$a.f((a$a)object3, string3, string2, false, n8, null);
                    if (bl) {
                        object = this.o;
                        if (object == null) return;
                        object2 = this.g;
                        object3 = this.e;
                        ((LocalVideoDetailFragment)object).Y1((String)object2, (String)object3);
                        return;
                    }
                    try {
                        object = Result.Companion;
                        object = this.getSupportFragmentManager();
                        object2 = "fragment_subtitle_main_dialog";
                        object = ((FragmentManager)object).k0((String)object2);
                        if (object == null) break block6;
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    bl = object instanceof SubtitleMainDialog2;
                    if (bl) {
                        object = (SubtitleMainDialog2)object;
                        ((DialogFragment)object).dismissAllowingStateLoss();
                    }
                }
                object = Unit.a;
                Result.constructor-impl(object);
                break block8;
            }
            object2 = Result.Companion;
            Object object4 = ResultKt.a(throwable2);
            Result.constructor-impl(object4);
        }
        this.i0();
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isFinishing();
        if (bl) {
            Object object = this.o;
            if (object != null) {
                ((LocalVideoDetailFragment)object).q3();
            }
            object = ox.e.a.b();
            object.i(this);
        }
    }

    public int statusColor() {
        return R$color.base_color_black;
    }
}

