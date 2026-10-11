/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.b;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.MemberActivity;
import com.transsion.member.a;
import com.transsion.member.dialog.MemberMiddleStateDialog$a;
import com.transsion.member.dialog.m;
import com.transsion.memberapi.MemberSource;
import f.j;
import kotlin.jvm.internal.Intrinsics;

public final class MemberMiddleStateDialog
extends BaseDialog {
    public static final MemberMiddleStateDialog$a h;
    public static final int i;
    private boolean c;
    private MemberSource d;
    private String e = "";
    private zm.b f;
    private final b g;

    static {
        MemberMiddleStateDialog$a memberMiddleStateDialog$a;
        h = memberMiddleStateDialog$a = new MemberMiddleStateDialog$a(null);
        i = 8;
    }

    public MemberMiddleStateDialog() {
        Object object = new j();
        m m8 = new m(this);
        object = this.registerForActivityResult((f.a)object, m8);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.g = object;
    }

    public static /* synthetic */ void n0(MemberMiddleStateDialog memberMiddleStateDialog, ActivityResult activityResult) {
        MemberMiddleStateDialog.s0(memberMiddleStateDialog, activityResult);
    }

    private static final void s0(MemberMiddleStateDialog memberMiddleStateDialog, ActivityResult object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        memberMiddleStateDialog.c = n8;
        object = a.a;
        string2 = memberMiddleStateDialog.getClassTag();
        boolean bl = memberMiddleStateDialog.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startActivity --> registerForActivityResult() --> isPayMemberSuccess = ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        n8 = memberMiddleStateDialog.isAdded() ? 1 : 0;
        if (n8 != 0) {
            memberMiddleStateDialog.dismissAllowingStateLoss();
        }
    }

    public final boolean o0() {
        return false;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = null;
        int bl = R$style.center_DialogStyle;
        this.setStyle(0, bl);
        boolean bl2 = this.o0();
        Object object2 = "scene_id";
        String string2 = "source";
        Boolean bl3 = null;
        if (bl2) {
            object = TheRouter.c("/rewards/center");
            Object object3 = this.d;
            object3 = object3 != null ? ((MemberSource)object3).getValue() : null;
            object = ((Navigator)object).K(string2, (String)object3);
            string2 = this.e;
            object = ((Navigator)object).K((String)object2, string2);
            int n8 = 3;
            Navigator.x((Navigator)object, null, null, n8, null);
        } else {
            Object object4 = this.requireContext();
            Class<MemberActivity> clazz = MemberActivity.class;
            object = new Intent((Context)object4, clazz);
            object4 = this.d;
            object4 = object4 != null ? ((MemberSource)object4).getValue() : null;
            ((Intent)object).putExtra(string2, (String)object4);
            string2 = this.e;
            ((Intent)object).putExtra((String)object2, string2);
            object2 = this.getArguments();
            if (object2 != null) {
                string2 = "key_scrolltotask";
                boolean bl4 = ((BaseBundle)object2).getBoolean(string2);
                bl3 = bl4;
            }
            ((Intent)object).putExtra("extra_member_scroll_bottom", bl3);
            object2 = this.g;
            ((b)object2).a(object);
        }
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        boolean bl = this.c;
        if (bl) {
            object = this.f;
            if (object != null) {
                object.onSuccess();
            }
        } else {
            object = this.f;
            if (object != null) {
                object.a();
            }
        }
    }

    public final void p0(zm.b b9) {
        this.f = b9;
    }

    public final void q0(MemberSource memberSource) {
        this.d = memberSource;
    }

    public final void r0(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.e = string2;
    }
}

