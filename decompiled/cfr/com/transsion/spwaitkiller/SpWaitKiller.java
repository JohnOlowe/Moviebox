/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.transsion.spwaitkiller.HiddenApiExempter;
import com.transsion.spwaitkiller.ProxyFinishersLinkedList;
import com.transsion.spwaitkiller.ProxyFinishersList;
import com.transsion.spwaitkiller.SpWaitKiller$1;
import com.transsion.spwaitkiller.SpWaitKiller$Builder;
import com.transsion.spwaitkiller.SpWaitKiller$Companion;
import com.transsion.spwaitkiller.SpWaitKiller$QueueWorksWorkFieldHooker;
import com.transsion.spwaitkiller.UnExpectExceptionCatcher;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

public final class SpWaitKiller {
    public static final SpWaitKiller$Companion Companion;
    private HiddenApiExempter hiddenApiExempter;
    private Context mContext;
    private boolean neverProcessWorkOnMainThread;
    private boolean neverWaitingFinishQueue;
    private int targetSdkVersion;
    private UnExpectExceptionCatcher unExpectExceptionCatcher;
    private boolean working;

    static {
        SpWaitKiller$Companion spWaitKiller$Companion;
        Companion = spWaitKiller$Companion = new SpWaitKiller$Companion(null);
    }

    public SpWaitKiller(SpWaitKiller$Builder object) {
        int n8;
        boolean bl;
        Intrinsics.h(object, "builder");
        Object object2 = ((SpWaitKiller$Builder)object).getHiddenApiExempter();
        if (object2 == null) {
            ((SpWaitKiller$Builder)object).setHiddenApiExempter((HiddenApiExempter)object2);
        }
        if ((object2 = ((SpWaitKiller$Builder)object).getUnExpectExceptionCatcher()) == null) {
            object2 = new SpWaitKiller$1();
            ((SpWaitKiller$Builder)object).setUnExpectExceptionCatcher((UnExpectExceptionCatcher)object2);
        }
        this.hiddenApiExempter = object2 = ((SpWaitKiller$Builder)object).getHiddenApiExempter();
        this.neverProcessWorkOnMainThread = bl = ((SpWaitKiller$Builder)object).getNeverProcessWorkOnMainThread();
        this.neverWaitingFinishQueue = bl = ((SpWaitKiller$Builder)object).getNeverWaitingFinishQueue();
        this.mContext = object2 = ((SpWaitKiller$Builder)object).getContext();
        this.unExpectExceptionCatcher = object = ((SpWaitKiller$Builder)object).getUnExpectExceptionCatcher();
        object = this.mContext;
        if (object != null && (object = ((Context)object).getApplicationInfo()) != null) {
            n8 = ((ApplicationInfo)object).targetSdkVersion;
        } else {
            n8 = 0;
            object = null;
        }
        this.targetSdkVersion = n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void realWork() {
        Object object = "android.app.QueuedWork";
        try {
            int n8;
            Object object2;
            object = Class.forName((String)object);
            int n9 = this.neverWaitingFinishQueue;
            int n10 = 26;
            if (n9 != 0) {
                n9 = Build.VERSION.SDK_INT;
                boolean bl = true;
                if (n9 < n10) {
                    object2 = "sPendingWorkFinishers";
                    object = ((Class)object).getDeclaredField((String)object2);
                    ((AccessibleObject)object).setAccessible(bl);
                    object2 = ((Field)object).get(null);
                    Object object3 = "null cannot be cast to non-null type java.util.concurrent.ConcurrentLinkedQueue<*>";
                    Intrinsics.f(object2, (String)object3);
                    object2 = (ConcurrentLinkedQueue)object2;
                    object3 = new ProxyFinishersLinkedList((ConcurrentLinkedQueue)object2);
                    ((Field)object).set(null, object3);
                } else {
                    object2 = "sFinishers";
                    object = ((Class)object).getDeclaredField((String)object2);
                    ((AccessibleObject)object).setAccessible(bl);
                    object2 = ((Field)object).get(null);
                    Object object4 = "null cannot be cast to non-null type java.util.LinkedList<*>";
                    Intrinsics.f(object2, (String)object4);
                    object2 = (LinkedList)object2;
                    object4 = new ProxyFinishersList((LinkedList)object2);
                    ((Field)object).set(null, object4);
                }
            }
            if ((n8 = this.neverProcessWorkOnMainThread) == 0) return;
            n8 = Build.VERSION.SDK_INT;
            if (n8 < n10) {
                return;
            }
            n8 = this.targetSdkVersion;
            n9 = 30;
            if (n8 >= n9 && (object = this.hiddenApiExempter) != null) {
                object2 = this.mContext;
                object.exempt((Context)object2);
            }
            object = new SpWaitKiller$QueueWorksWorkFieldHooker();
            ((SpWaitKiller$QueueWorksWorkFieldHooker)object).proxyWork();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void work() {
        block5: {
            boolean bl;
            block4: {
                bl = this.working;
                if (!bl) break block4;
                return;
            }
            this.realWork();
            bl = true;
            try {
                this.working = bl;
            }
            catch (Exception exception) {
                UnExpectExceptionCatcher unExpectExceptionCatcher = this.unExpectExceptionCatcher;
                if (unExpectExceptionCatcher == null) break block5;
                unExpectExceptionCatcher.onException(exception);
            }
        }
    }
}

