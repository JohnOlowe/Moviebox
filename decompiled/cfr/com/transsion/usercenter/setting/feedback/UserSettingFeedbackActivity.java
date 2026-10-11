/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.feedback.UserSettingFeedbackActivity$a;
import com.transsion.usercenter.setting.feedback.UserSettingFeedbackActivity$b;
import com.transsion.usercenter.setting.feedback.UserSettingFeedbackActivity$c;
import com.transsion.usercenter.setting.feedback.UserSettingFeedbackActivity$d;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.bean.Country;
import fp.a;
import fw.i1;
import java.io.File;
import java.util.Collection;
import jg.c;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import uh.b;
import uh.b$a;
import xw.d;
import xw.e;
import xw.f;
import xw.g;
import xw.h;
import xw.i;

public final class UserSettingFeedbackActivity
extends BaseActivity {
    public static final UserSettingFeedbackActivity$a h;
    private i1 a;
    private xw.c b;
    private PhotoEntity c;
    private String d = "SETTINGS";
    private String e;
    private Country f;
    private final InputFilter.LengthFilter g;

    static {
        UserSettingFeedbackActivity$a userSettingFeedbackActivity$a;
        h = userSettingFeedbackActivity$a = new UserSettingFeedbackActivity$a(null);
    }

    public UserSettingFeedbackActivity() {
        UserSettingFeedbackActivity$c userSettingFeedbackActivity$c = new UserSettingFeedbackActivity$c();
        this.g = userSettingFeedbackActivity$c;
    }

    public static /* synthetic */ Unit e0(UserSettingFeedbackActivity userSettingFeedbackActivity, a a9) {
        return UserSettingFeedbackActivity.o0(userSettingFeedbackActivity, a9);
    }

    public static /* synthetic */ void f0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        UserSettingFeedbackActivity.q0(userSettingFeedbackActivity, view);
    }

    public static /* synthetic */ Unit g0(UserSettingFeedbackActivity userSettingFeedbackActivity, String string2) {
        return UserSettingFeedbackActivity.u0(userSettingFeedbackActivity, string2);
    }

    public static /* synthetic */ void h0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        UserSettingFeedbackActivity.s0(userSettingFeedbackActivity, view);
    }

    public static /* synthetic */ void i0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        UserSettingFeedbackActivity.r0(userSettingFeedbackActivity, view);
    }

    private final void initView() {
        Object object = (i1)this.getMViewBinding();
        this.a = object;
        if (object != null) {
            Object object2 = ((i1)object).c;
            Intrinsics.g(object2, "etDesc");
            Object object3 = new UserSettingFeedbackActivity$b(this);
            ((TextView)object2).addTextChangedListener((TextWatcher)object3);
            object2 = ((i1)object).c.getFilters();
            Intrinsics.g(object2, "getFilters(...)");
            object2 = ArraysKt.O0((Object[])object2);
            object3 = this.g;
            object2.add(0, object3);
            object3 = ((i1)object).c;
            object2 = (Collection)object2;
            Object object4 = new InputFilter[]{};
            object2 = object2.toArray((T[])object4);
            ((TextView)object3).setFilters((InputFilter[])object2);
            object2 = ((i1)object).h;
            int n8 = R$string.user_setting_feedback;
            object3 = this.getString(n8);
            object4 = "getString(...)";
            Intrinsics.g(object3, (String)object4);
            ((TitleLayout)object2).setTitleText((String)object3);
            object2 = ((i1)object).b;
            object3 = new f(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((i1)object).b();
            object3 = new g(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((i1)object).e;
            object3 = new h(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object = ((i1)object).j;
            object2 = new i(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public static /* synthetic */ void j0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        UserSettingFeedbackActivity.p0(userSettingFeedbackActivity, view);
    }

    public static final /* synthetic */ i1 k0(UserSettingFeedbackActivity userSettingFeedbackActivity) {
        return userSettingFeedbackActivity.a;
    }

    private final void l0() {
    }

    private final void n0() {
        e e9 = new e(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = a.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, e9);
    }

    private static final Unit o0(UserSettingFeedbackActivity userSettingFeedbackActivity, a a9) {
        int n8;
        Intrinsics.h(a9, "it");
        Integer n9 = a9.e();
        if (n9 != null && (n8 = n9.intValue()) == 0) {
            userSettingFeedbackActivity.v0(a9);
        }
        return Unit.a;
    }

    private static final void p0(UserSettingFeedbackActivity userSettingFeedbackActivity, View object) {
        object = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SETTINGS");
        int n8 = 1;
        FbTvData fbTvData = new FbTvData("1", n8, n8);
        Navigator.x(((Navigator)object).I("TV_DATA", fbTvData), userSettingFeedbackActivity, null, 2, null);
    }

    private static final void q0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        KeyboardUtils.d(userSettingFeedbackActivity);
    }

    private static final void r0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        SelectImageActivity.q.a(userSettingFeedbackActivity, 0, 1, null);
    }

    private static final void s0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        Navigator.w(TheRouter.c("/loginapi/select_country"), userSettingFeedbackActivity, 100, null, 4, null);
    }

    private final void t0() {
        Object object = new v0(this);
        object = (xw.c)((v0)object).a(xw.c.class);
        LiveData liveData = ((xw.c)object).f();
        d d9 = new d(this);
        UserSettingFeedbackActivity$d userSettingFeedbackActivity$d = new UserSettingFeedbackActivity$d(d9);
        liveData.j(this, userSettingFeedbackActivity$d);
        this.b = object;
    }

    private static final Unit u0(UserSettingFeedbackActivity userSettingFeedbackActivity, String object) {
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (bl) {
            userSettingFeedbackActivity.w0();
            return Unit.a;
        }
        userSettingFeedbackActivity.getClass();
        object = uh.b.a;
        int n8 = R$string.upload_success;
        ((b$a)object).d(n8);
        userSettingFeedbackActivity.l0();
        userSettingFeedbackActivity.finish();
        return Unit.a;
    }

    private final void v0(a object) {
        if ((object = ((a)object).h()) != null) {
            Object object2 = object;
            object2 = (Collection)object;
            boolean bl = object2.isEmpty();
            if (!bl) {
                bl = false;
                this.c = object = (PhotoEntity)object.get(0);
                object = (i1)this.getMViewBinding();
                object2 = ((i1)object).f;
                Object object3 = "ivAddImage";
                Intrinsics.g(object2, (String)object3);
                jg.c.g((View)object2);
                object2 = this.c;
                if (object2 != null && (object2 = ((PhotoEntity)object2).getLocalPath()) != null) {
                    object3 = Glide.with(this);
                    File file = new File((String)object2);
                    object2 = ((RequestManager)object3).load(file);
                    object = ((i1)object).e;
                    ((RequestBuilder)object2).into((ImageView)object);
                }
            }
        }
    }

    private final void w0() {
        this.l0();
        b$a b$a = uh.b.a;
        int n8 = R$string.upload_failed;
        b$a.d(n8);
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public i1 m0() {
        i1 i12 = i1.c(this.getLayoutInflater());
        Intrinsics.g(i12, "inflate(...)");
        return i12;
    }

    protected void onActivityResult(int n8, int n9, Intent object) {
        Object object2;
        super.onActivityResult(n8, n9, (Intent)object);
        int n10 = 100;
        if (n8 == n10 && n9 == (n8 = -1) && object != null && (object2 = ((Intent)object).getSerializableExtra("countryCode")) != null && (n9 = object2 instanceof Country) != 0) {
            object2 = (Country)object2;
            this.f = object2;
            Object object3 = ((Country)object2).getCountry_s();
            object2 = ((Country)object2).getCode();
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object3);
            ((StringBuilder)object).append(" + ");
            ((StringBuilder)object).append((String)object2);
            object2 = ((StringBuilder)object).toString();
            object3 = ((i1)this.getMViewBinding()).j;
            ((TextView)object3).setText((CharSequence)object2);
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getIntent();
        String string2 = "feedback_from_page";
        object = ((Intent)object).getStringExtra(string2);
        if (object == null) {
            object = "SETTINGS";
        }
        this.d = object;
        this.e = object = this.getIntent().getStringExtra("subject_id");
        this.initView();
        this.t0();
        this.n0();
    }
}

