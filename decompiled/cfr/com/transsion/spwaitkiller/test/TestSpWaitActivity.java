/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller.test;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.spwaitkiller.R$id;
import com.transsion.spwaitkiller.R$layout;
import com.transsion.spwaitkiller.SpWaitKiller;
import com.transsion.spwaitkiller.SpWaitKiller$Companion;
import com.transsion.spwaitkiller.test.TestSpWait2Activity;
import com.transsion.spwaitkiller.test.TestSpWaitActivity$Companion;
import com.transsion.spwaitkiller.test.TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1;
import com.transsion.spwaitkiller.test.a;
import com.transsion.spwaitkiller.test.b;
import com.transsion.spwaitkiller.test.c;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.lsposed.hiddenapibypass.l;

public final class TestSpWaitActivity
extends AppCompatActivity {
    public static final TestSpWaitActivity$Companion Companion;
    public static final String TAG = "SpWaitKillerTest";

    static {
        TestSpWaitActivity$Companion testSpWaitActivity$Companion;
        Companion = testSpWaitActivity$Companion = new TestSpWaitActivity$Companion(null);
    }

    public static /* synthetic */ void R(CountDownLatch countDownLatch) {
        TestSpWaitActivity.mockInsertHeavyWorkToQueuedWork$lambda$2(countDownLatch);
    }

    public static /* synthetic */ void T(TestSpWaitActivity testSpWaitActivity, View view) {
        TestSpWaitActivity.init$lambda$0(testSpWaitActivity, view);
    }

    public static /* synthetic */ void U(TestSpWaitActivity testSpWaitActivity, View view) {
        TestSpWaitActivity.init$lambda$1(testSpWaitActivity, view);
    }

    private final void init() {
        int n8 = R$id.btn_mode_case1;
        View view = this.findViewById(n8);
        View.OnClickListener onClickListener = new a(this);
        view.setOnClickListener(onClickListener);
        n8 = R$id.mock;
        view = this.findViewById(n8);
        onClickListener = new b(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void init$lambda$0(TestSpWaitActivity contextWrapper, View object) {
        object = SpWaitKiller.Companion;
        contextWrapper = contextWrapper.getApplication();
        Intrinsics.g(contextWrapper, "getApplication(...)");
        ((SpWaitKiller$Companion)object).builder(contextWrapper).build().work();
    }

    private static final void init$lambda$1(TestSpWaitActivity testSpWaitActivity, View object) {
        testSpWaitActivity.mockInsertHeavyWorkToQueuedWork(10);
        object = new Intent(testSpWaitActivity, TestSpWait2Activity.class);
        ((Context)testSpWaitActivity).startActivity((Intent)object);
    }

    private final void mockInsertHeavyWorkToQueuedWork(int n8) {
        Object object = "null cannot be cast to non-null type java.util.LinkedList<java.lang.Runnable>";
        Object object2 = "android.app.QueuedWork";
        object2 = Class.forName((String)object2);
        Object object3 = "getHandler";
        c c9 = null;
        object3 = ((Class)object2).getDeclaredMethod((String)object3, null);
        int n9 = 1;
        ((AccessibleObject)object3).setAccessible(n9 != 0);
        object3 = ((Method)object3).invoke(null, null);
        String string2 = "null cannot be cast to non-null type android.os.Handler";
        Intrinsics.f(object3, string2);
        object3 = (Handler)object3;
        object3 = ((Handler)object3).getLooper();
        string2 = "getLooper(...)";
        Intrinsics.g(object3, string2);
        object3 = "sWork";
        object3 = ((Class)object2).getDeclaredField((String)object3);
        ((AccessibleObject)object3).setAccessible(n9 != 0);
        object3 = ((Field)object3).get(null);
        Intrinsics.f(object3, (String)object);
        object3 = (LinkedList)object3;
        string2 = "sFinishers";
        object2 = ((Class)object2).getDeclaredField(string2);
        ((AccessibleObject)object2).setAccessible(n9 != 0);
        object2 = ((Field)object2).get(null);
        Intrinsics.f(object2, (String)object);
        object2 = (LinkedList)object2;
        object = new CountDownLatch(n9);
        c9 = new c((CountDownLatch)object);
        ((LinkedList)object2).add(c9);
        object2 = new TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1(n8, (CountDownLatch)object);
        ((LinkedList)object3).add(object2);
        Object object4 = "test";
        object = null;
        object4 = ((Context)this).getSharedPreferences((String)object4, 0);
        object4 = object4.edit();
        object = "k";
        object2 = "v";
        object4 = object4.putString((String)object, (String)object2);
        try {
            object4.apply();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static final void mockInsertHeavyWorkToQueuedWork$lambda$2(CountDownLatch countDownLatch) {
        Object object;
        long l8;
        Object object2 = Thread.currentThread();
        long l9 = ((Thread)object2).getId();
        Object object3 = Thread.currentThread();
        long l10 = ((Thread)object3).getId();
        long l11 = l10 - (l8 = ((Thread)(object = Looper.getMainLooper().getThread())).getId());
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        object3 = l12 == false ? " true" : " false";
        StringBuilder stringBuilder = new StringBuilder();
        object = "wait runnable run on thread ";
        stringBuilder.append((String)object);
        stringBuilder.append(l9);
        stringBuilder.append(", is MainThread ? ");
        stringBuilder.append((String)object3);
        object2 = stringBuilder.toString();
        String string2 = TAG;
        Log.e(string2, (String)object2);
        try {
            countDownLatch.await();
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        Log.e(string2, "wait runnable end");
    }

    protected void onCreate(Bundle stringArray) {
        super.onCreate((Bundle)stringArray);
        int n8 = R$layout.activity_test_sp_wait;
        this.setContentView(n8);
        n8 = Build.VERSION.SDK_INT;
        int n9 = 28;
        if (n8 >= n9) {
            stringArray = new String[]{""};
            l.b(stringArray);
        }
        this.init();
    }
}

