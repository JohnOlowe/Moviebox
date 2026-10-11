/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.commercialization.task.MemberPageVideoTaskDialog$a;
import com.transsion.commercialization.task.MemberPageVideoTaskDialog$onViewCreated$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class MemberPageVideoTaskDialog
extends BaseMemberLoadingDialog {
    private Function1 c;
    private boolean d;
    private BiddingVideoManager e;
    private final MemberPageVideoTaskDialog$a f;

    public MemberPageVideoTaskDialog() {
        MemberPageVideoTaskDialog$a memberPageVideoTaskDialog$a;
        this.f = memberPageVideoTaskDialog$a = new MemberPageVideoTaskDialog$a(this);
    }

    public static final /* synthetic */ MemberPageVideoTaskDialog$a p0(MemberPageVideoTaskDialog memberPageVideoTaskDialog) {
        return memberPageVideoTaskDialog.f;
    }

    public static final /* synthetic */ BiddingVideoManager q0(MemberPageVideoTaskDialog memberPageVideoTaskDialog) {
        return memberPageVideoTaskDialog.e;
    }

    public static final /* synthetic */ void r0(MemberPageVideoTaskDialog memberPageVideoTaskDialog, boolean bl) {
        memberPageVideoTaskDialog.d = bl;
    }

    public static final /* synthetic */ void s0(MemberPageVideoTaskDialog memberPageVideoTaskDialog, BiddingVideoManager biddingVideoManager) {
        memberPageVideoTaskDialog.e = biddingVideoManager;
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.e;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
    }

    public void onDismiss(DialogInterface object) {
        Object object2 = "dialog";
        Intrinsics.h(object, (String)object2);
        super.onDismiss((DialogInterface)object);
        object = this.c;
        if (object != null) {
            boolean bl = this.d;
            object2 = bl;
            object.invoke(object2);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MemberPageVideoTaskDialog$onViewCreated$1 memberPageVideoTaskDialog$onViewCreated$1 = new MemberPageVideoTaskDialog$onViewCreated$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, memberPageVideoTaskDialog$onViewCreated$1, 3, null);
    }

    public final MemberPageVideoTaskDialog t0(Function1 function1) {
        this.c = function1;
        return this;
    }
}

