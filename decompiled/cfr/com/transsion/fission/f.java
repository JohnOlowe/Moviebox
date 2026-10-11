/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.fission.e;
import com.transsion.fission.f$a;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import sg.d;
import xk.a;
import xk.a$a;
import zg.c;

public final class f
extends t0 {
    private final Lazy a;
    private final b0 b;

    public f() {
        Object object = new e();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
    }

    public static /* synthetic */ a b() {
        return f.f();
    }

    public static final /* synthetic */ b0 c(f f9) {
        return f9.b;
    }

    private final a d() {
        return (a)this.a.getValue();
    }

    private static final a f() {
        return (a)c.e.a().h(a.class);
    }

    public final LiveData e() {
        return this.b;
    }

    public final void g(String object) {
        Intrinsics.h(object, "code");
        Object object2 = new StringBuilder();
        Object object3 = "{\"inviteCode\": \"";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("\"}");
        object = ((StringBuilder)object2).toString();
        object2 = this.d();
        if (object2 != null) {
            object3 = RequestBody.Companion;
            Object object4 = MediaType.Companion;
            String string2 = "application/json";
            object4 = ((MediaType$Companion)object4).parse(string2);
            object = ((RequestBody$Companion)object3).create((String)object, (MediaType)object4);
            int n8 = 1;
            object4 = null;
            if ((object = a$a.a((a)object2, null, (RequestBody)object, n8, null)) != null && (object = ((j)object).f((n)(object2 = d.a.c()))) != null) {
                object2 = new f$a(this);
                ((j)object).subscribe((o)object2);
            }
        }
    }
}

