package com.transsnet.login.interest;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class LoginInterestViewModel extends b {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f72321b = new b0();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LoginInterestViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    public final LiveData d() {
        return this.f72321b;
    }

    public final void e(List list) {
        if (list != null) {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LoginInterestViewModel$postInterest$1$1(this, list, (Continuation<? super LoginInterestViewModel$postInterest$1$1>) null), 2, (Object) null);
        }
    }
}
