/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.member.R$string;
import com.transsion.member.a;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog$analysis$1;
import com.transsion.member.dialog.CheckMemberRightsLoadingDialog$checkMember$1;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.OpType;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import uh.b;
import uh.b$a;

public final class CheckMemberRightsLoadingDialog
extends BaseMemberLoadingDialog {
    private zm.a c;
    private MemberSceneType d;
    private Integer e;

    public static final /* synthetic */ void p0(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog, MemberCheckResult memberCheckResult) {
        checkMemberRightsLoadingDialog.s0(memberCheckResult);
    }

    public static final /* synthetic */ Integer q0(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog) {
        return checkMemberRightsLoadingDialog.e;
    }

    public static final /* synthetic */ MemberSceneType r0(CheckMemberRightsLoadingDialog checkMemberRightsLoadingDialog) {
        return checkMemberRightsLoadingDialog.d;
    }

    private final void s0(MemberCheckResult object) {
        Object object2 = a.a;
        Object object3 = this.getClassTag();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append(" --> checkMember() --> it = ");
        ((StringBuilder)object4).append(object);
        object3 = ((StringBuilder)object4).toString();
        ((a)object2).a((String)object3);
        int n8 = 0;
        object2 = null;
        if (object == null) {
            boolean bl;
            object = b.a;
            object3 = this.getContext();
            if (object3 != null && (object3 = ((Context)object3).getResources()) != null) {
                n8 = R$string.co_network_error;
                object2 = ((Resources)object3).getString(n8);
            }
            ((b$a)object).e((CharSequence)object2);
            object = this.c;
            if (object != null) {
                object2 = "\u6743\u76ca\u6821\u9a8c\u63a5\u53e3\u8bf7\u6c42\u5931\u8d25";
                object.onFail((String)object2);
            }
            if ((bl = this.isAdded()) && !(bl = this.isDetached())) {
                this.dismissAllowingStateLoss();
            }
            return;
        }
        object3 = ((MemberCheckResult)object).isPassed();
        boolean bl = Intrinsics.c(object3, object4 = Boolean.TRUE);
        if (bl) {
            object = this.c;
            if (object != null) {
                object.e();
            }
        } else {
            object3 = ((MemberCheckResult)object).getInterceptType();
            boolean bl2 = Intrinsics.c(object3, object4 = OpType.OP_INSTALL.getValue());
            if (bl2) {
                object3 = this.c;
                if (object3 != null) {
                    object3.d((MemberCheckResult)object);
                }
            } else {
                object4 = OpType.OP_AD.getValue();
                bl2 = Intrinsics.c(object3, object4);
                if (bl2) {
                    object3 = this.c;
                    if (object3 != null) {
                        object3.b((MemberCheckResult)object);
                    }
                } else {
                    object4 = OpType.OP_VIP.getValue();
                    bl2 = Intrinsics.c(object3, object4);
                    if (bl2) {
                        object3 = this.c;
                        if (object3 != null) {
                            object3.a((MemberCheckResult)object);
                        }
                    } else {
                        object4 = OpType.LOTTERY_DRAW.getValue();
                        bl = Intrinsics.c(object3, object4);
                        if (bl) {
                            object3 = this.c;
                            if (object3 != null) {
                                object3.c((MemberCheckResult)object);
                            }
                        } else {
                            object3 = this.c;
                            if (object3 != null) {
                                object3.f((MemberCheckResult)object);
                            }
                        }
                    }
                }
            }
        }
        object4 = v.a(this);
        CheckMemberRightsLoadingDialog$analysis$1 checkMemberRightsLoadingDialog$analysis$1 = new CheckMemberRightsLoadingDialog$analysis$1(this, null);
        i.d((n0)object4, null, null, checkMemberRightsLoadingDialog$analysis$1, 3, null);
    }

    private final void t0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        CheckMemberRightsLoadingDialog$checkMember$1 checkMemberRightsLoadingDialog$checkMember$1 = new CheckMemberRightsLoadingDialog$checkMember$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, checkMemberRightsLoadingDialog$checkMember$1, 3, null);
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u4f1a\u5458\u6743\u76ca\u6821\u9a8c --> \u4e2d\u95f4\u8fc7\u5ea6\u5f39\u7a97 --> \u8bf7\u6c42\u63a5\u53e3\u5224\u65ad\u662f\u5426\u9700\u8981\u62e6\u622a");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.t0();
    }

    public final void u0(zm.a a9) {
        this.c = a9;
    }

    public final void v0(MemberSceneType memberSceneType, Integer n8) {
        this.d = memberSceneType;
        this.e = n8;
    }
}

