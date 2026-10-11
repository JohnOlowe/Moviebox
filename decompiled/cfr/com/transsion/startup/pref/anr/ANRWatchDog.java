/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.transsion.startup.pref.anr.ANRError;
import com.transsion.startup.pref.anr.ANRWatchDog$4;
import com.transsion.startup.pref.anr.ANRWatchDog$a;
import com.transsion.startup.pref.anr.ANRWatchDog$b;
import com.transsion.startup.pref.anr.ANRWatchDog$c;
import com.transsion.startup.pref.anr.ANRWatchDog$d;
import com.transsion.startup.pref.anr.ANRWatchDog$e;
import com.transsion.startup.pref.anr.ANRWatchDog$f;
import lg.a;

public class ANRWatchDog
extends Thread {
    private static final ANRWatchDog$d DEFAULT_ANR_INTERCEPTOR;
    private static final ANRWatchDog$e DEFAULT_ANR_LISTENER;
    private static final int DEFAULT_ANR_TIMEOUT = 5000;
    private static final ANRWatchDog$f DEFAULT_INTERRUPTION_LISTENER;
    private ANRWatchDog$d _anrInterceptor;
    private ANRWatchDog$e _anrListener;
    private boolean _ignoreDebugger;
    private ANRWatchDog$f _interruptionListener;
    private boolean _logThreadsWithoutStackTrace;
    private String _namePrefix;
    private volatile boolean _reported;
    private volatile long _tick;
    private final Runnable _ticker;
    private final int _timeoutInterval;
    private final Handler _uiHandler;

    static {
        Object object = new ANRWatchDog$a();
        DEFAULT_ANR_LISTENER = object;
        DEFAULT_ANR_INTERCEPTOR = object = new ANRWatchDog$b();
        DEFAULT_INTERRUPTION_LISTENER = object = new ANRWatchDog$c();
    }

    public ANRWatchDog() {
        this(5000);
    }

    public ANRWatchDog(int n8) {
        Object object = DEFAULT_ANR_LISTENER;
        this._anrListener = object;
        this._anrInterceptor = object = DEFAULT_ANR_INTERCEPTOR;
        this._interruptionListener = object = DEFAULT_INTERRUPTION_LISTENER;
        Looper looper = Looper.getMainLooper();
        this._uiHandler = object = new Handler(looper);
        this._namePrefix = "";
        this._logThreadsWithoutStackTrace = false;
        this._ignoreDebugger = false;
        this._tick = 0L;
        this._reported = false;
        this._ticker = object = new ANRWatchDog$4(this);
        this._timeoutInterval = n8;
    }

    static /* bridge */ /* synthetic */ void a(ANRWatchDog aNRWatchDog, boolean bl) {
        aNRWatchDog._reported = bl;
    }

    static /* bridge */ /* synthetic */ void b(ANRWatchDog aNRWatchDog, long l8) {
        aNRWatchDog._tick = l8;
    }

    public int getTimeoutInterval() {
        return this._timeoutInterval;
    }

    public void run() {
        int n8;
        Object object = "|ANR-WatchDog|";
        this.setName((String)object);
        int n9 = this._timeoutInterval;
        long l8 = n9;
        while ((n8 = this.isInterrupted()) == 0) {
            Object object2;
            long l9;
            Object object3;
            long l10 = this._tick;
            long l11 = 0L;
            n8 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            int n10 = 1;
            if (n8 == 0) {
                n8 = n10;
            } else {
                n8 = 0;
                object3 = null;
            }
            this._tick = l9 = this._tick + l8;
            if (n8 != 0) {
                object3 = this._uiHandler;
                Runnable runnable2 = this._ticker;
                ((Handler)object3).post(runnable2);
            }
            try {
                Thread.sleep(l8);
                l9 = this._tick;
                long l12 = l9 - l11;
                n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (n8 == 0 || (n8 = this._reported) != 0) continue;
            }
            catch (Exception exception) {
                return;
            }
            catch (InterruptedException interruptedException) {
                object2 = this._interruptionListener;
                object2.a(interruptedException);
                break;
            }
            n8 = this._ignoreDebugger;
            if (n8 == 0 && ((n8 = Debug.isDebuggerConnected()) != 0 || (n8 = Debug.waitingForDebugger()) != 0)) {
                object3 = "ANRWatchdog";
                String string2 = "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))";
                a.c((String)object3, string2, false);
                this._reported = n10;
                continue;
            }
            object = this._anrInterceptor;
            long l13 = this._tick;
            l8 = object.a(l13);
            long l14 = l8 - l11;
            n8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
            if (n8 > 0) continue;
            object = ANRError.NewMainOnly(this._tick);
            object2 = this._anrListener;
            object2.a((ANRError)object);
            n9 = this._timeoutInterval;
            l8 = n9;
            this._reported = n10;
        }
    }

    public ANRWatchDog setANRInterceptor(ANRWatchDog$d aNRWatchDog$d) {
        this._anrInterceptor = aNRWatchDog$d == null ? (aNRWatchDog$d = DEFAULT_ANR_INTERCEPTOR) : aNRWatchDog$d;
        return this;
    }

    public ANRWatchDog setANRListener(ANRWatchDog$e aNRWatchDog$e) {
        this._anrListener = aNRWatchDog$e == null ? (aNRWatchDog$e = DEFAULT_ANR_LISTENER) : aNRWatchDog$e;
        return this;
    }

    public ANRWatchDog setIgnoreDebugger(boolean bl) {
        this._ignoreDebugger = bl;
        return this;
    }

    public ANRWatchDog setInterruptionListener(ANRWatchDog$f aNRWatchDog$f) {
        this._interruptionListener = aNRWatchDog$f == null ? (aNRWatchDog$f = DEFAULT_INTERRUPTION_LISTENER) : aNRWatchDog$f;
        return this;
    }

    public ANRWatchDog setLogThreadsWithoutStackTrace(boolean bl) {
        this._logThreadsWithoutStackTrace = bl;
        return this;
    }

    public ANRWatchDog setReportAllThreads() {
        this._namePrefix = "";
        return this;
    }

    public ANRWatchDog setReportMainThreadOnly() {
        this._namePrefix = null;
        return this;
    }

    public ANRWatchDog setReportThreadNamePrefix(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        this._namePrefix = string2;
        return this;
    }
}

