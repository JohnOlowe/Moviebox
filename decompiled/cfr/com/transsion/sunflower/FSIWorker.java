/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sunflower;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.transsion.sunflower.FSIWorker$a;
import com.transsion.sunflower.FSNManager;
import com.transsion.sunflower.FSNManager$a;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class FSIWorker
extends Worker {
    public static final FSIWorker$a f;
    private final Context e;

    static {
        FSIWorker$a fSIWorker$a;
        f = fSIWorker$a = new FSIWorker$a(null);
    }

    public FSIWorker(Context context, WorkerParameters workerParameters) {
        Intrinsics.h(context, "context");
        Intrinsics.h(workerParameters, "workerParams");
        super(context, workerParameters);
        this.e = context;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public s$a p() {
        Object object;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    block2: {
                        try {
                            object = Result.Companion;
                            object = FSNManager.f;
                            object = ((FSNManager$a)object).a();
                            if (object == null) break block2;
                            String string2 = "fsi_worker";
                            ((FSNManager)object).r(string2);
                            object = Unit.a;
                            break block3;
                        }
                        catch (Throwable throwable2) {
                            break block4;
                        }
                    }
                    object = null;
                }
                Result.constructor-impl(object);
                break block5;
            }
            Result$Companion result$Companion = Result.Companion;
            object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        object = s$a.c();
        Intrinsics.g(object, "success()");
        return object;
    }
}

