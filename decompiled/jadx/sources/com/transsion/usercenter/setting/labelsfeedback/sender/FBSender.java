package com.transsion.usercenter.setting.labelsfeedback.sender;

import ak.a0;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.f;
import androidx.work.v;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import uh.b;

/* compiled from: source */
public final class FBSender {

    /* renamed from: a  reason: collision with root package name */
    public static final FBSender f2150a = new FBSender();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f2151b = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a implements c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LiveData f69568a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FBSender f69569b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f69570c;

        /* renamed from: com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public /* synthetic */ class C0769a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f69571a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    androidx.work.WorkInfo$State[] r0 = androidx.work.WorkInfo.State.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.work.WorkInfo$State r1 = androidx.work.WorkInfo.State.SUCCEEDED     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    androidx.work.WorkInfo$State r1 = androidx.work.WorkInfo.State.FAILED     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    androidx.work.WorkInfo$State r1 = androidx.work.WorkInfo.State.CANCELLED     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f69571a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.labelsfeedback.sender.FBSender.a.C0769a.<clinit>():void");
            }
        }

        a(LiveData liveData, FBSender fBSender, String str) {
            this.f69568a = liveData;
            this.f69569b = fBSender;
            this.f69570c = str;
        }

        /* renamed from: a */
        public void onChanged(WorkInfo workInfo) {
            WorkInfo.State state;
            int i11;
            if (workInfo != null) {
                state = workInfo.a();
            } else {
                state = null;
            }
            if (state == null) {
                i11 = -1;
            } else {
                i11 = C0769a.f69571a[state.ordinal()];
            }
            if (i11 == 1) {
                b.f35468a.d(R$string.feedback_tips_suceess);
                this.f69568a.o(this);
                this.f69569b.n((String) null);
            } else if (i11 == 2 || i11 == 3) {
                b.f35468a.d(R$string.feedback_tips_failed);
                this.f69568a.o(this);
                this.f69569b.n(this.f69570c);
            }
        }
    }

    private FBSender() {
    }

    private final String e() {
        return g().k("key_failed_json");
    }

    private final MMKV g() {
        return (MMKV) f2151b.getValue();
    }

    /* access modifiers changed from: private */
    public final void h(String str, Throwable th2) {
        if (th2 != null) {
            a0.f50085a.g(th2);
            a.C0299a aVar = lg.a.f27369a;
            String message = th2.getMessage();
            aVar.x("FBSender", "Failed to schedule feedback work: " + message, false);
        }
        n(str);
        b.f35468a.d(R$string.upload_failed);
    }

    /* access modifiers changed from: private */
    public static final MMKV i() {
        MMKV I = MMKV.I("feedback_mmkv");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    /* access modifiers changed from: private */
    public final void l(String str, Application application) {
        Context context;
        Object obj;
        String str2 = str;
        Application application2 = application;
        if (!a0.f50085a.a(application2)) {
            h(str2, (Throwable) null);
            return;
        }
        v.a aVar = new v.a(FbSenderWorker.class);
        Pair[] pairArr = {TuplesKt.a("key_work_data", str2)};
        f.a aVar2 = new f.a();
        Pair pair = pairArr[0];
        aVar2.b((String) pair.getFirst(), pair.getSecond());
        aVar.l(aVar2.a());
        v vVar = (v) aVar.b();
        if (Build.VERSION.SDK_INT >= 24) {
            context = application.createDeviceProtectedStorageContext();
        } else {
            context = application2;
        }
        try {
            Result.Companion companion = Result.Companion;
            WorkManager.a aVar3 = WorkManager.f954a;
            Intrinsics.e(context);
            WorkManager a11 = aVar3.a(context);
            LiveData g11 = a11.g(vVar.a());
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            obj = Result.m1constructorimpl(k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new FBSender$sendJson$1$1(g11, new a(g11, this, str2), a11, vVar, application, atomicBoolean, this, str, (Continuation<? super FBSender$sendJson$1$1>) null), 3, (Object) null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            f2150a.h(str2, r02);
        }
    }

    private final void m(String str) {
        if (str == null) {
            g().remove("key_failed_json");
        } else {
            g().v("key_failed_json", str);
        }
    }

    /* access modifiers changed from: private */
    public final void n(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            m(str);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r42 = Result.m4exceptionOrNullimpl(obj);
        if (r42 != null) {
            a.C0299a aVar = lg.a.f27369a;
            String message = r42.getMessage();
            aVar.x("FBSender", "Failed to update feedback retry data: " + message, false);
        }
    }

    public final FbDataModel f() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(e());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            try {
                return (FbDataModel) o.d(str, FbDataModel.class);
            } catch (Exception e11) {
                String message = e11.getMessage();
                if (message == null) {
                    message = "unable to parse json";
                }
                Log.e(TmcConstants.MENU_KEY_FEEDBACK, message);
            }
        }
        return null;
    }

    public final void j(Application application) {
        Object obj;
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        if (m.f34545a.e()) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m1constructorimpl(e());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            if (Result.m7isFailureimpl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                f2150a.l(str, application);
            }
        }
    }

    public final void k(FbDataModel fbDataModel, Application application) {
        Intrinsics.h(fbDataModel, "model");
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new FBSender$send$1(fbDataModel, application, (Continuation<? super FBSender$send$1>) null), 3, (Object) null);
    }
}
