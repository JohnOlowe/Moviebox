package com.transsion.spwaitkiller.test;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.spwaitkiller.R;
import com.transsion.spwaitkiller.SpWaitKiller;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.lsposed.hiddenapibypass.l;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/transsion/spwaitkiller/test/TestSpWaitActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "mockInsertHeavyWorkToQueuedWork", "blockSeconds", "", "Companion", "SpWaitKiller_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestSpWaitActivity extends AppCompatActivity {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String TAG = "SpWaitKillerTest";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/transsion/spwaitkiller/test/TestSpWaitActivity$Companion;", "", "<init>", "()V", "TAG", "", "SpWaitKiller_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final void init() {
        findViewById(R.id.btn_mode_case1).setOnClickListener(new a(this));
        findViewById(R.id.mock).setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void init$lambda$0(TestSpWaitActivity testSpWaitActivity, View view) {
        SpWaitKiller.Companion companion = SpWaitKiller.Companion;
        Application application = testSpWaitActivity.getApplication();
        Intrinsics.g(application, "getApplication(...)");
        companion.builder(application).build().work();
    }

    /* access modifiers changed from: private */
    public static final void init$lambda$1(TestSpWaitActivity testSpWaitActivity, View view) {
        testSpWaitActivity.mockInsertHeavyWorkToQueuedWork(10);
        testSpWaitActivity.startActivity(new Intent(testSpWaitActivity, TestSpWait2Activity.class));
    }

    private final void mockInsertHeavyWorkToQueuedWork(int i11) {
        try {
            Class<?> cls = Class.forName("android.app.QueuedWork");
            Method declaredMethod = cls.getDeclaredMethod("getHandler", (Class[]) null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke((Object) null, (Object[]) null);
            Intrinsics.f(invoke, "null cannot be cast to non-null type android.os.Handler");
            Intrinsics.g(((Handler) invoke).getLooper(), "getLooper(...)");
            Field declaredField = cls.getDeclaredField("sWork");
            declaredField.setAccessible(true);
            Object obj = declaredField.get((Object) null);
            Intrinsics.f(obj, "null cannot be cast to non-null type java.util.LinkedList<java.lang.Runnable>");
            Field declaredField2 = cls.getDeclaredField("sFinishers");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get((Object) null);
            Intrinsics.f(obj2, "null cannot be cast to non-null type java.util.LinkedList<java.lang.Runnable>");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ((LinkedList) obj2).add(new c(countDownLatch));
            ((LinkedList) obj).add(new TestSpWaitActivity$mockInsertHeavyWorkToQueuedWork$1(i11, countDownLatch));
            getSharedPreferences(OfflineConstantsKt.OFFLINE_DOWNLOAD_MODE_TEST, 0).edit().putString(CampaignEx.JSON_KEY_AD_K, "v").apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final void mockInsertHeavyWorkToQueuedWork$lambda$2(CountDownLatch countDownLatch) {
        String str;
        long id2 = Thread.currentThread().getId();
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            str = " true";
        } else {
            str = " false";
        }
        Log.e(TAG, "wait runnable run on thread " + id2 + ", is MainThread ? " + str);
        try {
            countDownLatch.await();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
        Log.e(TAG, "wait runnable end");
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test_sp_wait);
        if (Build.VERSION.SDK_INT >= 28) {
            l.b("");
        }
        init();
    }
}
