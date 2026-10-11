/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import android.os.Looper;
import com.transsion.startup.pref.anr.ANRError$$;
import com.transsion.startup.pref.anr.ANRError$$$_Thread;
import com.transsion.startup.pref.anr.ANRError$1;
import java.util.Map;
import java.util.TreeMap;

public class ANRError
extends Error {
    private static final long serialVersionUID = 1L;
    public final long duration;

    private ANRError(ANRError$$$_Thread aNRError$$$_Thread, long l8) {
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Application Not Responding for at least ");
        charSequence.append(l8);
        charSequence.append(" ms.");
        charSequence = charSequence.toString();
        super((String)charSequence, aNRError$$$_Thread);
        this.duration = l8;
    }

    static ANRError New(long l8, String object, boolean bl) {
        boolean bl2;
        Object object2;
        Object object3;
        boolean bl3;
        Object object4 = Looper.getMainLooper().getThread();
        Object object5 = new ANRError$1((Thread)object4);
        StackTraceElement[] stackTraceElementArray = new TreeMap(object5);
        object5 = Thread.getAllStackTraces().entrySet().iterator();
        while (bl3 = object5.hasNext()) {
            int n8;
            object3 = (StackTraceElement[])object5.next();
            object2 = object3.getKey();
            if (object2 != object4 && ((n8 = ((String)(object2 = ((Thread)object3.getKey()).getName())).startsWith((String)object)) == 0 || !bl && (n8 = ((Object)(object2 = (StackTraceElement[])object3.getValue())).length) <= 0)) continue;
            object2 = (Thread)object3.getKey();
            object3 = (StackTraceElement[])object3.getValue();
            stackTraceElementArray.put(object2, object3);
        }
        boolean bl4 = stackTraceElementArray.containsKey(object4);
        if (!bl4) {
            object = ((Thread)object4).getStackTrace();
            stackTraceElementArray.put(object4, object);
        }
        object = stackTraceElementArray.entrySet().iterator();
        bl = false;
        object4 = null;
        while (bl2 = object.hasNext()) {
            stackTraceElementArray = (Map.Entry)object.next();
            object2 = ANRError.getThreadTitle((Thread)stackTraceElementArray.getKey());
            stackTraceElementArray = (StackTraceElement[])stackTraceElementArray.getValue();
            object3 = new ANRError$$((String)object2, stackTraceElementArray, null);
            object4 = object5 = new ANRError$$$_Thread((ANRError$$)object3, (ANRError$$$_Thread)object4, null);
        }
        object = new ANRError((ANRError$$$_Thread)object4, l8);
        return object;
    }

    static ANRError NewMainOnly(long l8) {
        Object object = Looper.getMainLooper().getThread();
        StackTraceElement[] stackTraceElementArray = ((Thread)object).getStackTrace();
        object = ANRError.getThreadTitle((Thread)object);
        ANRError$$ aNRError$$ = new ANRError$$((String)object, stackTraceElementArray, null);
        ANRError$$$_Thread aNRError$$$_Thread = new ANRError$$$_Thread(aNRError$$, null, null);
        ANRError aNRError = new ANRError(aNRError$$$_Thread, l8);
        return aNRError;
    }

    private static String getThreadTitle(Thread object) {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = object.getName();
        stringBuilder.append(string2);
        stringBuilder.append(" (state = ");
        object = object.getState();
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public Throwable fillInStackTrace() {
        StackTraceElement[] stackTraceElementArray = new StackTraceElement[]{};
        this.setStackTrace(stackTraceElementArray);
        return this;
    }
}

