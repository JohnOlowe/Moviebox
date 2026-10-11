package com.transsion.push.feature.seek;

import android.content.Context;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ln.b;

/* compiled from: source */
public final class SeekPushFeature implements IPushFeature {

    /* renamed from: d  reason: collision with root package name */
    public static final a f59697d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Context f59698a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f59699b = o0.a(l2.b((t1) null, 1, (Object) null).plus(y0.b()));

    /* renamed from: c  reason: collision with root package name */
    private INotificationRenderer f59700c = new b();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context) {
            Intrinsics.h(context, "context");
            long j11 = context.getSharedPreferences("seek_push_prefs", 0).getLong("key_seek_show_time", 0);
            if (j11 == 0) {
                return false;
            }
            Calendar instance = Calendar.getInstance();
            instance.setTimeInMillis(j11);
            Calendar instance2 = Calendar.getInstance();
            if (instance.get(1) == instance2.get(1) && instance.get(6) == instance2.get(6)) {
                return true;
            }
            return false;
        }

        public final void b(Context context) {
            Intrinsics.h(context, "context");
            context.getSharedPreferences("seek_push_prefs", 0).edit().putLong("key_seek_show_time", System.currentTimeMillis()).apply();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final void b(int i11) {
        Object obj;
        a aVar = f59697d;
        Context context = this.f59698a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        if (aVar.a(context)) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【求片推送】当天已展示，跳过", false, 4, (Object) null);
            return;
        }
        PushPreference pushPreference = PushPreference.f56497a;
        Context context3 = this.f59698a;
        if (context3 == null) {
            Intrinsics.z("context");
            context3 = null;
        }
        List h11 = pushPreference.h(context3);
        Collection collection = h11;
        if (collection == null || collection.isEmpty()) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【求片推送】seekingItems 缓存为空", false, 4, (Object) null);
            return;
        }
        Iterator it = h11.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LocalPushMessage localPushMessage = (LocalPushMessage) obj;
            if (!(localPushMessage == null || localPushMessage.getDeeplink() == null)) {
                String title = localPushMessage.getTitle();
                if (title != null) {
                    if (title.length() != 0) {
                        break;
                    }
                }
                String desc = localPushMessage.getDesc();
                if (!(desc == null || desc.length() == 0)) {
                    break;
                }
            }
        }
        LocalPushMessage localPushMessage2 = (LocalPushMessage) obj;
        if (localPushMessage2 == null) {
            a.C0299a.f(lg.a.f27369a, "PushRegisterManager", "【求片推送】无有效消息", false, 4, (Object) null);
            return;
        }
        localPushMessage2.setType(PushMsgType.SUBJECT_SEEKING.getType());
        a.C0299a.r(lg.a.f27369a, "PushRegisterManager", new String[]{"【求片推送】准备展示，消息ID：" + localPushMessage2.getMessageId() + "，标题：" + localPushMessage2.getTitle()}, false, 4, (Object) null);
        b bVar = b.f62645a;
        Context context4 = this.f59698a;
        if (context4 == null) {
            Intrinsics.z("context");
            context4 = null;
        }
        bVar.j(context4, localPushMessage2);
        INotificationRenderer iNotificationRenderer = this.f59700c;
        Context context5 = this.f59698a;
        if (context5 == null) {
            Intrinsics.z("context");
        } else {
            context2 = context5;
        }
        iNotificationRenderer.show(context2, localPushMessage2);
    }

    private final void c() {
        b bVar;
        Object obj;
        INotificationRenderer iNotificationRenderer = this.f59700c;
        Context context = null;
        if (iNotificationRenderer instanceof b) {
            bVar = (b) iNotificationRenderer;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            try {
                Result.Companion companion = Result.Companion;
                Context context2 = this.f59698a;
                if (context2 == null) {
                    Intrinsics.z("context");
                } else {
                    context = context2;
                }
                bVar.l(context);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 != null) {
                a.C0299a.l(lg.a.f27369a, "PushRegisterManager", "【求片推送】预创建通知渠道失败：" + r02, false, 4, (Object) null);
            }
        }
    }

    public void destroy() {
        o0.d(this.f59699b, (CancellationException) null, 1, (Object) null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.f59698a = context;
        c();
    }

    public void onMessageReceive(String str, Object obj) {
        IPushFeature.DefaultImpls.onMessageReceive(this, str, obj);
    }

    public void onTrigger(int i11) {
        if (i11 == 4 || i11 == 1 || i11 == 2) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "PushRegisterManager", "【求片推送】收到触发事件，触发源：" + i11, false, 4, (Object) null);
            t1 unused = k.d(this.f59699b, (CoroutineContext) null, (CoroutineStart) null, new SeekPushFeature$onTrigger$1(this, i11, (Continuation<? super SeekPushFeature$onTrigger$1>) null), 3, (Object) null);
        }
    }

    public boolean refreshMessage(Object obj) {
        Intrinsics.h(obj, "message");
        if (!(obj instanceof LocalPushMessage)) {
            return false;
        }
        LocalPushMessage localPushMessage = (LocalPushMessage) obj;
        if (!Intrinsics.c(localPushMessage.getType(), PushMsgType.SUBJECT_SEEKING.getType())) {
            return false;
        }
        INotificationRenderer iNotificationRenderer = this.f59700c;
        Context context = this.f59698a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        iNotificationRenderer.show(context, localPushMessage);
        return true;
    }
}
