/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.download;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.s$a;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.api.DownloadPolicy;
import com.transsion.tinker.lib.custom.api.PatchState;
import com.transsion.tinker.lib.custom.download.DownloadManager$NetworkPolicyException;
import com.transsion.tinker.lib.custom.download.PatchDownloadWorker$a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import nu.h;
import ou.d;
import ou.d$b;
import yu.a;

public class PatchDownloadWorker
extends Worker {
    public PatchDownloadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public s$a p() {
        boolean bl;
        int n8 = 1;
        Object object = this.e();
        Object object2 = object.g("url");
        Object object3 = object.g("patch_id");
        String string2 = "Tinker.DownloadWorker";
        if (object2 != null && !(bl = ((String)object2).isEmpty()) && object3 != null && !(bl = object3.isEmpty())) {
            long l8;
            Object object4;
            Context context;
            block16: {
                long l9;
                long l10;
                long l11;
                long l12;
                long l13;
                context = this.a();
                Object object5 = a.e(context);
                object4 = a.d(context);
                int n9 = object3.equals(object4);
                if (n9 != 0) {
                    object4 = PatchState.INSTALLED;
                    if (object5 == object4) {
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = object3;
                        ShareTinkerLog.i(string2, "patch %s already installed, skip worker", objectArray);
                        return s$a.c();
                    }
                    object4 = PatchState.READY;
                    if (object5 == object4) {
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = object3;
                        ShareTinkerLog.i(string2, "patch %s in READY state, retry after TinkerPatchService", objectArray);
                        return s$a.b();
                    }
                }
                object5 = new d$b((String)object2, (String)object3);
                object2 = object.g("md5");
                if (object2 != null) {
                    ((d$b)object5).u((String)object2);
                }
                if ((l8 = (l13 = (l12 = object.f((String)(object2 = "size"), l11 = 0L)) - l11) == 0L ? 0 : (l13 < 0L ? -1 : 1)) > 0) {
                    ((d$b)object5).x(l12);
                }
                l8 = (long)object.c("mandatory", false);
                ((d$b)object5).t((boolean)l8);
                l12 = object.f("expires_at", l11);
                ((d$b)object5).s(l12);
                object2 = object.g("download_policy");
                if (object2 != null) {
                    Object object6 = DownloadPolicy.valueOf((String)object2);
                    try {
                        ((d$b)object5).r((DownloadPolicy)((Object)object6));
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        object6 = "unknown DownloadPolicy='%s', fallback to default";
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = object2;
                        ShareTinkerLog.w(string2, (String)object6, objectArray);
                    }
                }
                if ((l8 = (long)object.d((String)(object2 = "retry_count"), 0)) > 0) {
                    ((d$b)object5).v((int)l8);
                }
                if ((n9 = (l10 = (l9 = object.f((String)(object2 = "retry_delay_ms"), l11)) - l11) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                    ((d$b)object5).w(l9);
                }
                object = ((d$b)object5).q();
                object2 = new CountDownLatch(n8);
                object5 = new AtomicBoolean(false);
                object4 = new AtomicReference();
                PatchDownloadWorker$a patchDownloadWorker$a = new PatchDownloadWorker$a(this, (AtomicBoolean)object5, (CountDownLatch)object2, (AtomicReference)object4);
                h.q(context, (d)object, patchDownloadWorker$a);
                try {
                    ((CountDownLatch)object2).await();
                    boolean bl2 = ((AtomicBoolean)object5).get();
                    if (!bl2) break block16;
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    return s$a.b();
                }
                Object[] objectArray = new Object[n8];
                objectArray[0] = object3;
                ShareTinkerLog.i(string2, "background download succeeded, patchId=%s", objectArray);
                return s$a.c();
            }
            object = (Exception)((AtomicReference)object4).get();
            l8 = object instanceof DownloadManager$NetworkPolicyException;
            if (l8 != false) {
                object = new Object[]{};
                ShareTinkerLog.w(string2, "network policy rejected, will retry when wifi available", object);
                return s$a.b();
            }
            object2 = a.e(context);
            if (object2 == (object3 = PatchState.DOWNLOADING)) {
                object = new Object[]{};
                ShareTinkerLog.w(string2, "another download in progress, retry later", object);
                return s$a.b();
            }
            object = object != null ? object.getMessage() : "unknown";
            Object[] objectArray = new Object[n8];
            objectArray[0] = object;
            ShareTinkerLog.w(string2, "background download failed: %s", objectArray);
            return s$a.a();
        }
        object = new Object[]{};
        ShareTinkerLog.e(string2, "invalid input: url or patchId is empty", object);
        return s$a.a();
    }
}

