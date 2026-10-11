/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.t;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.cache.a$c;
import androidx.media3.datasource.cache.i;
import androidx.media3.datasource.cache.i$a;
import androidx.media3.exoplayer.offline.o;
import androidx.media3.exoplayer.offline.o$a;
import com.transsion.player.shorttv.preload.r;
import java.util.concurrent.Executor;
import w1.h;
import w1.h$b;

public final class VideoProgressiveDownloader
implements o {
    private final Executor a;
    private final h b;
    private final a c;
    private final i d;
    private final PriorityTaskManager e;
    private o$a f;
    private volatile RunnableFutureTask g;
    private volatile boolean h;

    public VideoProgressiveDownloader(t object, a$c a$c, Executor object2) {
        i i8;
        object2 = (Executor)androidx.media3.common.util.a.e(object2);
        this.a = object2;
        androidx.media3.common.util.a.e(((t)object).b);
        object2 = new h$b();
        Object object3 = ((t)object).b.a;
        object2 = ((h$b)object2).i((Uri)object3);
        object = ((t)object).b.e;
        this.b = object = ((h$b)object2).f((String)object).b(4).a();
        this.c = object2 = a$c.c();
        object3 = new r(this);
        this.d = i8 = new i((a)object2, (h)object, null, (i$a)object3);
        this.e = object = a$c.h();
    }

    public static /* synthetic */ void b(VideoProgressiveDownloader videoProgressiveDownloader, long l8, long l9, long l10) {
        videoProgressiveDownloader.d(l8, l9, l10);
    }

    static /* bridge */ /* synthetic */ i c(VideoProgressiveDownloader videoProgressiveDownloader) {
        return videoProgressiveDownloader.d;
    }

    private void d(long l8, long l9, long l10) {
        float f9;
        long l11;
        o$a o$a = this.f;
        if (o$a == null) {
            return;
        }
        l10 = -1;
        long l12 = l8 - l10;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 != false && (l13 = (l11 = l8 - (l10 = 0L)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) != false) {
            f9 = (float)l9 * 100.0f;
            float f10 = l8;
            f9 /= f10;
        } else {
            l13 = -1082130432;
            f9 = -1.0f;
        }
        o$a.onProgress(l8, l9, f9);
    }

    /*
     * Exception decompiling
     */
    public void a(o$a var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 5[TRYBLOCK] [6 : 83->87)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void cancel() {
        boolean bl;
        this.h = bl = true;
        RunnableFutureTask runnableFutureTask = this.g;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(bl);
        }
    }

    public void remove() {
    }
}

