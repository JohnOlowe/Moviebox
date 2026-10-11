package com.transsion.sunflower;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.s;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/transsion/sunflower/FSIWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/s$a;", "p", "()Landroidx/work/s$a;", "e", "Landroid/content/Context;", "f", "a", "Sunflower_psRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
public final class FSIWorker extends Worker {

    /* renamed from: f  reason: collision with root package name */
    public static final a f67185f = new a((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    private final Context f67186e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FSIWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "workerParams");
        this.f67186e = context;
    }

    public s.a p() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            FSNManager a11 = FSNManager.f67187f.a();
            if (a11 != null) {
                a11.r("fsi_worker");
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        s.a c11 = s.a.c();
        Intrinsics.g(c11, "success()");
        return c11;
    }
}
