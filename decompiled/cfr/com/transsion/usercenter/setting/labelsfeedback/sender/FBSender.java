/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import ak.a0;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.work.WorkManager;
import androidx.work.WorkManager$a;
import androidx.work.f;
import androidx.work.f$a;
import androidx.work.i0;
import androidx.work.i0$a;
import androidx.work.v;
import androidx.work.v$a;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.integration.b;
import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$a;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$send$1;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$sendJson$1$1;
import com.transsion.usercenter.setting.labelsfeedback.sender.FbSenderWorker;
import com.transsion.usercenter.setting.labelsfeedback.sender.a;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import nh.m;
import uh.b$a;

public final class FBSender {
    public static final FBSender a;
    private static final Lazy b;

    static {
        Object object = new FBSender();
        a = object;
        object = new a();
        b = LazyKt.b((Function0)object);
    }

    private FBSender() {
    }

    public static /* synthetic */ MMKV a() {
        return FBSender.i();
    }

    public static final /* synthetic */ void b(FBSender fBSender, String string2, Throwable throwable) {
        fBSender.h(string2, throwable);
    }

    public static final /* synthetic */ void c(FBSender fBSender, String string2, Application application) {
        fBSender.l(string2, application);
    }

    public static final /* synthetic */ void d(FBSender fBSender, String string2) {
        fBSender.n(string2);
    }

    private final String e() {
        return this.g().k("key_failed_json");
    }

    private final MMKV g() {
        return (MMKV)b.getValue();
    }

    private final void h(String object, Throwable object2) {
        if (object2 != null) {
            a0.a.g((Throwable)object2);
            a$a a$a = lg.a.a;
            object2 = ((Throwable)object2).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to schedule feedback work: ");
            stringBuilder.append((String)object2);
            object2 = stringBuilder.toString();
            stringBuilder = null;
            String string2 = "FBSender";
            a$a.x(string2, (String)object2, false);
        }
        this.n((String)object);
        object = uh.b.a;
        int n8 = R$string.upload_failed;
        ((b$a)object).d(n8);
    }

    private static final MMKV i() {
        MMKV mMKV = MMKV.I("feedback_mmkv");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    private final void l(String string2, Application application) {
        FBSender$sendJson$1$1 fBSender$sendJson$1$1;
        FBSender fBSender = this;
        String string3 = string2;
        Object object = null;
        Object object2 = a0.a;
        boolean n8 = ((a0)object2).a(application);
        if (!n8) {
            this.h(string2, null);
            return;
        }
        object2 = new v$a(FbSenderWorker.class);
        Object object3 = TuplesKt.a("key_work_data", string2);
        int n9 = 1;
        Object object4 = new Pair[n9];
        object4[0] = object3;
        object3 = new f$a();
        object4 = object4[0];
        Object object5 = (String)((Pair)object4).getFirst();
        object4 = ((Pair)object4).getSecond();
        ((f$a)object3).b((String)object5, object4);
        object3 = ((f$a)object3).a();
        ((i0$a)object2).l((f)object3);
        Object object6 = object2 = ((i0$a)object2).b();
        object6 = (v)object2;
        int n10 = Build.VERSION.SDK_INT;
        int n11 = 24;
        object2 = n10 >= n11 ? com.cloud.tmc.integration.b.a(application) : application;
        object3 = Result.Companion;
        object3 = WorkManager.a;
        Intrinsics.e(object2);
        object5 = ((WorkManager$a)object3).a((Context)object2);
        object2 = ((i0)object6).a();
        object3 = ((WorkManager)object5).g((UUID)object2);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        object4 = new FBSender$a((LiveData)object3, fBSender, string3);
        object = y0.c();
        n0 n02 = o0.a((CoroutineContext)object);
        object2 = fBSender$sendJson$1$1;
        fBSender$sendJson$1$1 = new FBSender$sendJson$1$1((LiveData)object3, (FBSender$a)object4, (WorkManager)object5, (v)object6, application, atomicBoolean, this, string2, null);
        int n12 = 3;
        object = i.d(n02, null, null, fBSender$sendJson$1$1, n12, null);
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = a;
            super.h(string3, (Throwable)object);
        }
    }

    private final void m(String object) {
        String string2 = "key_failed_json";
        if (object == null) {
            object = this.g();
            ((MMKV)object).remove(string2);
        } else {
            MMKV mMKV = this.g();
            mMKV.v(string2, (String)object);
        }
    }

    private final void n(String object) {
        Object object2 = Result.Companion;
        this.m((String)object);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object = ((Throwable)object).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to update feedback retry data: ");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            stringBuilder = null;
            String string2 = "FBSender";
            ((a$a)object2).x(string2, (String)object, false);
        }
    }

    public final FbDataModel f() {
        Object object;
        Object object2 = Result.Companion;
        object2 = this.e();
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl = Result.isFailure-impl(object2);
        if (bl) {
            object2 = null;
        }
        if ((object2 = (String)object2) != null) {
            object = FbDataModel.class;
            object2 = o.d((String)object2, (Class)object);
            try {
                return (FbDataModel)object2;
            }
            catch (Exception exception) {
                object2 = exception.getMessage();
                if (object2 == null) {
                    object2 = "unable to parse json";
                }
                object = "feedback";
                Log.e((String)object, (String)object2);
            }
        }
        return null;
    }

    public final void j(Application application) {
        Object object;
        Intrinsics.h(application, "application");
        Object object2 = m.a;
        boolean bl = ((m)object2).e();
        if (!bl) {
            return;
        }
        object2 = Result.Companion;
        object2 = this.e();
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl2 = Result.isFailure-impl(object2);
        if (bl2) {
            bl = false;
            object2 = null;
        }
        if ((object2 = (String)object2) != null) {
            object = a;
            super.l((String)object2, application);
        }
    }

    public final void k(FbDataModel fbDataModel, Application application) {
        Intrinsics.h(fbDataModel, "model");
        Intrinsics.h(application, "application");
        n0 n02 = o0.a(y0.b());
        FBSender$send$1 fBSender$send$1 = new FBSender$send$1(fbDataModel, application, null);
        i.d(n02, null, null, fBSender$send$1, 3, null);
    }
}

