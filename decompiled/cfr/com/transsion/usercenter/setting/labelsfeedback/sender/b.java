/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import androidx.lifecycle.LiveData;
import androidx.work.w;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$a;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$sendJson$1$1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.n0;

public final class b
implements Runnable {
    public final /* synthetic */ n0 a;
    public final /* synthetic */ w b;
    public final /* synthetic */ LiveData c;
    public final /* synthetic */ FBSender$a d;
    public final /* synthetic */ AtomicBoolean e;
    public final /* synthetic */ FBSender f;
    public final /* synthetic */ String g;

    public /* synthetic */ b(n0 n02, w w8, LiveData liveData, FBSender$a fBSender$a, AtomicBoolean atomicBoolean, FBSender fBSender, String string2) {
        this.a = n02;
        this.b = w8;
        this.c = liveData;
        this.d = fBSender$a;
        this.e = atomicBoolean;
        this.f = fBSender;
        this.g = string2;
    }

    public final void run() {
        n0 n02 = this.a;
        w w8 = this.b;
        LiveData liveData = this.c;
        FBSender$a fBSender$a = this.d;
        AtomicBoolean atomicBoolean = this.e;
        FBSender fBSender = this.f;
        String string2 = this.g;
        FBSender$sendJson$1$1.a(n02, w8, liveData, fBSender$a, atomicBoolean, fBSender, string2);
    }
}

