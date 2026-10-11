/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.activity;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.LiveData;
import bq.a;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.api.IPublishApi;
import com.transsion.room.R$drawable;
import com.transsion.room.R$string;
import com.transsion.room.activity.CreateRoomActivity$a;
import com.transsion.room.activity.CreateRoomActivity$b;
import com.transsion.room.activity.CreateRoomActivity$c;
import com.transsion.room.activity.CreateRoomActivity$d;
import com.transsion.room.activity.CreateRoomActivity$e;
import com.transsion.room.bean.CheckNameBean;
import com.transsion.room.viewmodel.d;
import com.transsion.upload.bean.UploadFileType;
import ej.f;
import ej.f$b;
import f.j;
import hj.b;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import uh.b$a;
import zp.e;
import zp.g;

public final class CreateRoomActivity
extends BaseActivity {
    public static final CreateRoomActivity$a n;
    private static final String o;
    private final int a;
    private final int b;
    private boolean c;
    private androidx.activity.result.b d;
    private final Lazy e;
    private final Lazy f;
    private String g;
    private String h;
    private RoomItem i;
    private Boolean j;
    private String k;
    private String l;
    private String m;

    static {
        CreateRoomActivity$a createRoomActivity$a;
        n = createRoomActivity$a = new CreateRoomActivity$a(null);
        o = "field_from";
    }

    public CreateRoomActivity() {
        this.a = 50;
        this.b = 1000;
        Object object = new zp.a();
        this.e = object = LazyKt.b((Function0)object);
        object = new zp.b();
        this.f = object = LazyKt.b((Function0)object);
        this.g = object = "";
        this.h = object;
        this.j = object = Boolean.FALSE;
    }

    private static final void A0(CreateRoomActivity object, View object2) {
        Object object3 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object2).getId();
        long l8 = 2000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object3).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object2 = ((a)((BaseCommonActivity)object).getMViewBinding()).f;
        n8 = ((View)object2).isEnabled() ? 1 : 0;
        if (n8 != 0) {
            object2 = ((a)((BaseCommonActivity)object).getMViewBinding()).c.getText();
            int n9 = 0;
            object3 = null;
            if (object2 != null) {
                object2 = StringsKt.n1((CharSequence)object2);
            } else {
                n8 = 0;
                object2 = null;
            }
            ((CreateRoomActivity)object).l = object2 = String.valueOf(object2);
            object2 = ((a)((BaseCommonActivity)object).getMViewBinding()).b.getText();
            if (object2 != null) {
                object3 = StringsKt.n1((CharSequence)object2);
            }
            ((CreateRoomActivity)object).m = object2 = String.valueOf(object3);
            object2 = nh.m.a;
            n8 = ((m)object2).e() ? 1 : 0;
            if (n8 != 0) {
                object2 = ((CreateRoomActivity)object).l;
                if (object2 != null) {
                    object = ((CreateRoomActivity)object).u0();
                    ((d)object).e((String)object2);
                }
            } else {
                object2 = com.tn.lib.widget.toast.core.h.a;
                n9 = com.tn.lib.widget.R$string.no_network_toast;
                object = ((Context)object).getString(n9);
                ((h)object2).l((CharSequence)object);
            }
        }
    }

    private static final void B0(CreateRoomActivity createRoomActivity, ActivityResult object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            if ((object = ((ActivityResult)object).getData()) != null) {
                object2 = "clip_result";
                object = ((Intent)object).getStringExtra((String)object2);
            } else {
                object = null;
            }
            object2 = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("result:");
            charSequence.append((String)object);
            String string2 = charSequence.toString();
            int n10 = 4;
            charSequence = "photoLaunch";
            a$a.f((a$a)object2, (String)charSequence, string2, false, n10, null);
            if (object != null) {
                createRoomActivity.F0((String)object);
            }
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string3 = "photoLaunch";
            String string4 = "fail";
            a$a.f(a$a, string3, string4, false, n11, null);
        }
    }

    private static final void C0(CreateRoomActivity object, View object2) {
        object2 = ((CreateRoomActivity)object).t0();
        if (object2 != null && (object2 = object2.h((Context)object)) != null && (object = ((CreateRoomActivity)object).d) != null) {
            ((androidx.activity.result.b)object).a(object2);
        }
    }

    private static final IPublishApi D0() {
        Object[] objectArray = new Object[]{};
        return (IPublishApi)TheRouter.d(IPublishApi.class, objectArray);
    }

    private static final d E0() {
        d d9 = new d();
        return d9;
    }

    private final void F0(String string2) {
        Object object = ej.f.a.m(this).g(string2);
        int n8 = R$drawable.ic_avatar_default;
        object = ((f$b)object).i(n8);
        float f9 = 96.0f;
        int n9 = a0.a(f9);
        object = ((f$b)object).m(n9);
        n8 = a0.a(f9);
        object = ((f$b)object).c(n8);
        Object object2 = ((a)this.getMViewBinding()).d;
        Intrinsics.g(object2, "ivAvatar");
        ((f$b)object).d((ImageView)object2);
        object = cw.c.a;
        object2 = UploadFileType.OBJECT_NAME_IMAGE;
        CreateRoomActivity$e createRoomActivity$e = new CreateRoomActivity$e(this);
        ((cw.c)object).f(string2, (UploadFileType)((Object)object2), true, createRoomActivity$e);
    }

    public static /* synthetic */ void e0(CreateRoomActivity createRoomActivity, View view) {
        CreateRoomActivity.C0(createRoomActivity, view);
    }

    public static /* synthetic */ Unit f0(CreateRoomActivity createRoomActivity, CheckNameBean checkNameBean) {
        return CreateRoomActivity.z0(createRoomActivity, checkNameBean);
    }

    public static /* synthetic */ IPublishApi g0() {
        return CreateRoomActivity.D0();
    }

    public static /* synthetic */ void h0(CreateRoomActivity createRoomActivity, View view) {
        CreateRoomActivity.A0(createRoomActivity, view);
    }

    public static /* synthetic */ void i0(CreateRoomActivity createRoomActivity) {
        CreateRoomActivity.r0(createRoomActivity);
    }

    private final void initView() {
        int n8;
        Object object;
        TextView textView = null;
        int n9 = 1;
        Object object2 = this.getIntent().getExtras();
        Object object3 = null;
        if (object2 != null) {
            object = "field_key";
            object2 = (RoomItem)((Bundle)object2).getParcelable((String)object);
        } else {
            object2 = null;
        }
        this.i = object2;
        object2 = object2 != null ? ((RoomItem)object2).getGroupId() : null;
        this.k = object2;
        object2 = this.i;
        if (object2 != null && (object2 = ((RoomItem)object2).getAvatar()) != null) {
            object = ej.f.a.m(this).g((String)object2);
            int n10 = R$drawable.ic_avatar_default;
            object = object.i(n10);
            float f9 = 96.0f;
            int n11 = a0.a(f9);
            object = object.m(n11);
            n10 = a0.a(f9);
            object = object.c(n10);
            ShapeableImageView shapeableImageView = ((a)this.getMViewBinding()).d;
            String string2 = "ivAvatar";
            Intrinsics.g(shapeableImageView, string2);
            object.d(shapeableImageView);
            this.g = object2;
        }
        object2 = ((a)this.getMViewBinding()).c;
        object = this.i;
        if (object != null) {
            object = object.getName();
        } else {
            n8 = 0;
            object = null;
        }
        ((TextView)object2).setText((CharSequence)object);
        object2 = ((a)this.getMViewBinding()).b;
        object = this.i;
        if (object != null) {
            object3 = object.getDescription();
        }
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.i;
        if (object2 != null) {
            this.j = object2 = Boolean.TRUE;
            object2 = ((a)this.getMViewBinding()).f;
            ((View)object2).setEnabled(n9 != 0);
        }
        object2 = new j();
        object3 = new e(this);
        this.d = object2 = this.registerForActivityResult((f.a)object2, (androidx.activity.result.a)object3);
        object2 = ((a)this.getMViewBinding()).d;
        object3 = new zp.f(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((a)this.getMViewBinding()).c;
        n8 = this.a;
        object3 = new InputFilter.LengthFilter(n8);
        object = new InputFilter[n9];
        object[0] = object3;
        ((TextView)object2).setFilters((InputFilter[])object);
        object2 = ((a)this.getMViewBinding()).b;
        n8 = this.b;
        object3 = new InputFilter.LengthFilter(n8);
        Object object4 = new InputFilter[n9];
        object4[0] = object3;
        ((TextView)object2).setFilters((InputFilter[])object4);
        textView = ((a)this.getMViewBinding()).c;
        object4 = new CreateRoomActivity$b(this);
        textView.addTextChangedListener((TextWatcher)object4);
        textView = ((a)this.getMViewBinding()).b;
        object4 = new CreateRoomActivity$c(this);
        textView.addTextChangedListener((TextWatcher)object4);
        textView = ((a)this.getMViewBinding()).f;
        object4 = new g(this);
        textView.setOnClickListener((View.OnClickListener)object4);
    }

    public static /* synthetic */ Unit j0(CreateRoomActivity createRoomActivity, RoomNet roomNet) {
        return CreateRoomActivity.y0(createRoomActivity, roomNet);
    }

    public static /* synthetic */ void k0(CreateRoomActivity createRoomActivity, ActivityResult activityResult) {
        CreateRoomActivity.B0(createRoomActivity, activityResult);
    }

    public static /* synthetic */ d l0() {
        return CreateRoomActivity.E0();
    }

    public static final /* synthetic */ void m0(CreateRoomActivity createRoomActivity) {
        createRoomActivity.q0();
    }

    public static final /* synthetic */ int n0(CreateRoomActivity createRoomActivity) {
        return createRoomActivity.b;
    }

    public static final /* synthetic */ void o0(CreateRoomActivity createRoomActivity, String string2) {
        createRoomActivity.g = string2;
    }

    public static final /* synthetic */ void p0(CreateRoomActivity createRoomActivity, String string2) {
        createRoomActivity.h = string2;
    }

    private final void q0() {
        zp.h h9 = new zp.h(this);
        ThreadUtils.k(h9);
    }

    private static final void r0(CreateRoomActivity object) {
        Object object2;
        int n8;
        int n9;
        Object object3 = ((a)((BaseCommonActivity)object).getMViewBinding()).c.getText();
        if (object3 != null) {
            object3 = StringsKt.n1((CharSequence)object3);
        } else {
            n9 = 0;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        n9 = ((String)object3).length();
        if (n9 > 0 && (n8 = TextUtils.isEmpty((CharSequence)(object2 = ((CreateRoomActivity)object).g))) == 0) {
            object2 = ((a)((BaseCommonActivity)object).getMViewBinding()).f;
            boolean bl = true;
            ((View)object2).setEnabled(bl);
            n8 = ((CreateRoomActivity)object).a;
            if (n9 >= n8) {
                object3 = com.tn.lib.widget.toast.core.h.a;
                n8 = R$string.str_community_title_limit;
                object = ((Context)object).getString(n8);
                ((h)object3).l((CharSequence)object);
            }
            return;
        }
        ((View)((a)((BaseCommonActivity)object).getMViewBinding()).f).setEnabled(false);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void s0() {
        Object object = this.j;
        Object object2 = Boolean.TRUE;
        boolean bl = Intrinsics.c(object, object2);
        object2 = "";
        if (bl) {
            object = this.i;
            if (object != null) {
                object = ((RoomItem)object).getGroupId();
            } else {
                bl = false;
                object = null;
            }
            Object object3 = object;
            this.k = object;
            String string2 = this.l;
            if (string2 == null) return;
            if (object == null) return;
            d d9 = this.u0();
            String string3 = String.valueOf(this.g);
            object = this.m;
            Object object4 = object == null ? object2 : object;
            String string4 = this.h;
            d9.o((String)object3, string2, string3, (String)object4, string4);
            return;
        }
        object = this.l;
        if (object == null) return;
        d d10 = this.u0();
        String string5 = String.valueOf(this.g);
        String string6 = this.m;
        if (string6 != null) {
            object2 = string6;
        }
        string6 = this.h;
        d10.g((String)object, string5, (String)object2, string6);
    }

    private final IPublishApi t0() {
        return (IPublishApi)this.e.getValue();
    }

    private final d u0() {
        return (d)this.f.getValue();
    }

    private final void w0(String string2) {
        Navigator.x(TheRouter.c("/room/detail").K("id", string2), this, null, 2, null);
    }

    private final void x0() {
        LiveData liveData = this.u0().j();
        Function1 function1 = new zp.c(this);
        CreateRoomActivity$d createRoomActivity$d = new CreateRoomActivity$d(function1);
        liveData.j(this, createRoomActivity$d);
        liveData = this.u0().h();
        function1 = new zp.d(this);
        createRoomActivity$d = new CreateRoomActivity$d(function1);
        liveData.j(this, createRoomActivity$d);
    }

    private static final Unit y0(CreateRoomActivity createRoomActivity, RoomNet object) {
        if (object != null) {
            int n8;
            Object object2 = createRoomActivity.getLogViewConfig();
            if (object2 != null) {
                n8 = 1;
                ((b)object2).k(n8 != 0);
            }
            object2 = ((RoomNet)object).getGroupId();
            String string2 = "update";
            boolean bl = Intrinsics.c(object2, string2);
            n8 = -1;
            if (bl) {
                createRoomActivity.setResult(n8);
                createRoomActivity.finish();
            } else if ((object = ((RoomNet)object).getGroupId()) != null) {
                createRoomActivity.w0((String)object);
                createRoomActivity.setResult(n8);
                createRoomActivity.finish();
            }
        }
        return Unit.a;
    }

    private static final Unit z0(CreateRoomActivity object, CheckNameBean object2) {
        if (object2 != null) {
            String string2;
            boolean bl;
            int n8;
            ((CreateRoomActivity)object).c = n8 = ((CheckNameBean)object2).isExist();
            if (n8 != 0 && !(bl = TextUtils.equals((CharSequence)(object2 = ((CheckNameBean)object2).getGroupId()), string2 = ((CreateRoomActivity)object).k))) {
                object2 = uh.b.a;
                n8 = R$string.str_rooms_duplicate;
                object = ((Context)object).getString(n8);
                ((b$a)object2).e((CharSequence)object);
            } else {
                ((CreateRoomActivity)object).s0();
            }
        }
        return Unit.a;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public b newLogViewConfig() {
        b b9 = new b("createaroom", false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ((a)this.getMViewBinding()).b();
        Intrinsics.g(object, "getRoot(...)");
        jg.c.e((View)object);
        this.initView();
        this.x0();
    }

    public a v0() {
        a a9 = bq.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }
}

