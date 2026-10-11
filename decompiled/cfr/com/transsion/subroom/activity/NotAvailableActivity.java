/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import ak.x;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.MovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.v;
import bh.a;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.subroom.R$string;
import com.transsion.subroom.activity.NotAvailableActivity$a;
import com.transsion.subroom.activity.NotAvailableActivity$welcomeMovieBox$1;
import com.transsion.subroom.activity.b0;
import com.transsion.subroom.activity.c0;
import com.transsion.usercenter.laboratory.LabPwdDialog;
import com.transsion.usercenter.message.detail.CustomURLSpan;
import hj.b;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import oh.f;

public final class NotAvailableActivity
extends BaseActivity {
    public static final NotAvailableActivity$a d;
    public String a;
    public String b;
    private final int c;

    static {
        NotAvailableActivity$a notAvailableActivity$a;
        d = notAvailableActivity$a = new NotAvailableActivity$a(null);
    }

    public NotAvailableActivity() {
        String string2;
        this.a = string2 = "";
        this.b = string2;
        this.c = 10;
    }

    public static /* synthetic */ Unit e0(NotAvailableActivity notAvailableActivity) {
        return NotAvailableActivity.i0(notAvailableActivity);
    }

    public static /* synthetic */ void f0(Ref$IntRef ref$IntRef, NotAvailableActivity notAvailableActivity, View view) {
        NotAvailableActivity.h0(ref$IntRef, notAvailableActivity, view);
    }

    private static final void h0(Ref$IntRef object, NotAvailableActivity notAvailableActivity, View object2) {
        int n8;
        ((Ref$IntRef)object).element = n8 = ((Ref$IntRef)object).element + 1;
        int n9 = notAvailableActivity.c;
        if (n8 == n9) {
            object = new LabPwdDialog();
            object2 = new c0(notAvailableActivity);
            object = ((LabPwdDialog)object).r0((Function0)object2);
            object2 = "labPwd";
            ((BaseDialog)object).k0(notAvailableActivity, (String)object2);
        }
    }

    private static final Unit i0(NotAvailableActivity notAvailableActivity) {
        notAvailableActivity.j0();
        return Unit.a;
    }

    private final void j0() {
        Object object;
        String string2;
        SharedPreferences.Editor editor = bh.a.a.c();
        if (editor != null && (editor = ((MMKV)editor).putString(string2 = "sp_code", (String)(object = "90101"))) != null) {
            editor.commit();
        }
        h.a.l("Please restart the App");
        object = v.a(this);
        NotAvailableActivity$welcomeMovieBox$1 notAvailableActivity$welcomeMovieBox$1 = new NotAvailableActivity$welcomeMovieBox$1(null);
        i.d((n0)object, null, null, notAvailableActivity$welcomeMovieBox$1, 3, null);
    }

    public au.b g0() {
        au.b b9 = au.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public void initView(Bundle object) {
        Object object2;
        super.initView((Bundle)object);
        object = this.a;
        int n8 = object.length();
        Object object3 = null;
        if (n8 > 0) {
            object = androidx.core.text.b.a(this.a, 0);
            Intrinsics.g(object, "fromHtml(...)");
            object2 = new SpannableString((CharSequence)object);
            n8 = ((SpannableString)object2).length();
            object = ((SpannableString)object2).getSpans(0, n8, URLSpan.class);
            String string2 = "getSpans(...)";
            Intrinsics.g(object, string2);
            for (Object object4 : object) {
                int n9 = ((SpannableString)object2).getSpanStart(object4);
                int n10 = ((SpannableString)object2).getSpanEnd(object4);
                ((SpannableString)object2).removeSpan(object4);
                int n11 = -1;
                if (n9 == n11 || n10 == n11) continue;
                object4 = ((URLSpan)object4).getURL();
                String string3 = "getURL(...)";
                Intrinsics.g(object4, string3);
                CustomURLSpan customURLSpan = new CustomURLSpan((String)object4);
                int n12 = 33;
                ((SpannableString)object2).setSpan(customURLSpan, n9, n10, n12);
            }
            ((au.b)this.getMViewBinding()).b.setText((CharSequence)object2);
            object = ((au.b)this.getMViewBinding()).b;
            boolean bl = false;
            object2 = null;
            object3 = new f(null);
            ((TextView)object).setMovementMethod((MovementMethod)object3);
        } else {
            object = this.getResources();
            int n13 = R$string.not_available;
            object = ((Resources)object).getString(n13);
            object2 = "getString(...)";
            Intrinsics.g(object, (String)object2);
            Object object5 = this.getResources();
            int n14 = R$string.in_current_region;
            object5 = ((Resources)object5).getString(n14);
            Intrinsics.g(object5, (String)object2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append((String)object5);
            object5 = stringBuilder.toString();
            object2 = new SpannableString((CharSequence)object5);
            n14 = R$color.error_red;
            n14 = androidx.core.content.b.getColor(this, n14);
            object5 = new ForegroundColorSpan(n14);
            n8 = ((String)object).length();
            n14 = 34;
            ((SpannableString)object2).setSpan(object5, 0, n8, n14);
            object = ((au.b)this.getMViewBinding()).b;
            ((TextView)object).setText((CharSequence)object2);
        }
        object = this.getLogViewConfig();
        if (object != null && (object = ((b)object).g()) != null) {
            object3 = "reason";
            object2 = this.b;
            object = (String)((HashMap)object).put(object3, object2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object3 = "message";
            object2 = this.a;
            object = (String)((HashMap)object).put(object3, object2);
        }
        object = new Ref$IntRef();
        object3 = ((au.b)this.getMViewBinding()).b;
        object2 = new b0((Ref$IntRef)object, this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public b newLogViewConfig() {
        b b9 = new b("not_available", false, 2, null);
        return b9;
    }

    public void onBackPressed() {
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }
}

