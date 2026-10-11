/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.LabCountryDialog$handleMcc$1;
import com.transsion.usercenter.laboratory.g;
import com.transsion.usercenter.laboratory.h;
import com.transsion.usercenter.laboratory.i;
import com.transsion.usercenter.laboratory.j;
import com.transsion.usercenter.laboratory.k;
import com.transsion.usercenter.laboratory.l;
import fw.u;
import ki.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import uh.b;

public final class LabCountryDialog
extends BaseDialog
implements View.OnClickListener {
    private final Lazy c;
    private u d;

    public LabCountryDialog() {
        int n8 = R$layout.dialog_lab_country;
        super(n8);
        Object object = new l();
        this.c = object = LazyKt.b((Function0)object);
    }

    private static final void A0(LabCountryDialog labCountryDialog, View object) {
        object = labCountryDialog.d;
        object = object != null && (object = ((u)object).g) != null && (object = ((AppCompatTextView)object).getText()) != null ? object.toString() : null;
        labCountryDialog.w0((String)object);
    }

    private static final void B0(LabCountryDialog labCountryDialog, View object) {
        object = labCountryDialog.d;
        object = object != null && (object = ((u)object).f) != null && (object = ((AppCompatTextView)object).getText()) != null ? object.toString() : null;
        labCountryDialog.w0((String)object);
    }

    private static final void C0(LabCountryDialog labCountryDialog, View object) {
        object = labCountryDialog.getContext();
        String string2 = "reset success";
        int n8 = 1;
        Toast.makeText((Context)object, string2, n8).show();
        object = bh.a.a.c();
        if (object != null) {
            string2 = "sp_code";
            String string3 = "";
            ((MMKV)object).putString(string2, string3);
        }
        labCountryDialog.dismiss();
    }

    private final void D0(String object, String string2) {
        Object object2 = this.getContext();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "set value:";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        stringBuilder.append(" mcc: \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" success");
        object = stringBuilder.toString();
        int n8 = 1;
        Toast.makeText((Context)object2, (CharSequence)object, n8).show();
        object = bh.a.a.c();
        if (object != null) {
            object2 = "sp_code";
            ((MMKV)object).putString((String)object2, string2);
        }
    }

    public static /* synthetic */ void n0(LabCountryDialog labCountryDialog, View view) {
        LabCountryDialog.A0(labCountryDialog, view);
    }

    public static /* synthetic */ void o0(LabCountryDialog labCountryDialog, View view) {
        LabCountryDialog.y0(labCountryDialog, view);
    }

    public static /* synthetic */ void p0(LabCountryDialog labCountryDialog, View view) {
        LabCountryDialog.z0(labCountryDialog, view);
    }

    public static /* synthetic */ void q0(LabCountryDialog labCountryDialog, View view) {
        LabCountryDialog.C0(labCountryDialog, view);
    }

    public static /* synthetic */ void r0(LabCountryDialog labCountryDialog, View view) {
        LabCountryDialog.B0(labCountryDialog, view);
    }

    public static /* synthetic */ a s0() {
        return LabCountryDialog.x0();
    }

    public static final /* synthetic */ a t0(LabCountryDialog labCountryDialog) {
        return labCountryDialog.v0();
    }

    public static final /* synthetic */ void u0(LabCountryDialog labCountryDialog, String string2, String string3) {
        labCountryDialog.D0(string2, string3);
    }

    private final a v0() {
        return (a)this.c.getValue();
    }

    private final void w0(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            n0 n02 = o0.a(y0.c());
            LabCountryDialog$handleMcc$1 labCountryDialog$handleMcc$1 = new LabCountryDialog$handleMcc$1(this, string2, null);
            kotlinx.coroutines.i.d(n02, null, null, labCountryDialog$handleMcc$1, 3, null);
            return;
        }
        b.a.e("text is null~");
    }

    private static final a x0() {
        MbAdDatabase$n mbAdDatabase$n = MbAdDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return mbAdDatabase$n.b(application).y0();
    }

    private static final void y0(LabCountryDialog labCountryDialog, View view) {
        labCountryDialog.dismiss();
    }

    private static final void z0(LabCountryDialog labCountryDialog, View object) {
        object = labCountryDialog.d;
        object = object != null && (object = ((u)object).d) != null ? ((AppCompatEditText)object).getText() : null;
        object = String.valueOf(object);
        labCountryDialog.w0((String)object);
    }

    public void onClick(View object) {
        boolean bl = object instanceof AppCompatTextView;
        if (bl) {
            object = ((Object)((AppCompatTextView)object).getText()).toString();
        } else {
            object = this.d;
            object = object != null && (object = ((u)object).d) != null ? ((AppCompatEditText)object).getText() : null;
            object = String.valueOf(object);
        }
        this.w0((String)object);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.d = object = u.a((View)object);
        object = bh.a.a.c();
        if (object != null) {
            object2 = "sp_code";
            string2 = "";
            object = ((MMKV)object).getString((String)object2, string2);
        } else {
            object = null;
        }
        object2 = this.d;
        if (object2 != null && (object2 = ((u)object2).e) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = this.d) != null && (object = ((u)object).b) != null) {
            object2 = new g(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((u)object).c) != null) {
            object2 = new h(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((u)object).g) != null) {
            object2 = new i(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((u)object).f) != null) {
            object2 = new j(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.d) != null && (object = ((u)object).h) != null) {
            object2 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }
}

