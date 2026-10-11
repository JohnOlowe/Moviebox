package com.transsion.publish;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.transsion.publish.api.bean.RequestPostEntity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010\"\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001d¨\u0006$"}, d2 = {"Lcom/transsion/publish/PublishService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "c", "(Landroid/content/Intent;)V", "d", "Ljava/lang/Runnable;", "runnable", "b", "(Ljava/lang/Runnable;)V", "onCreate", "p0", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "I", "NOTIFICATION_ID", "Lcom/transsion/publish/api/bean/RequestPostEntity;", "Lcom/transsion/publish/api/bean/RequestPostEntity;", "entity", "sourceType", "e", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PublishService extends Service {

    /* renamed from: e  reason: collision with root package name */
    public static final a f59190e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    private static boolean f59191f;

    /* renamed from: g  reason: collision with root package name */
    private static String f59192g = "PublishService";

    /* renamed from: a  reason: collision with root package name */
    private Context f59193a;

    /* renamed from: b  reason: collision with root package name */
    private int f59194b = 100012;

    /* renamed from: c  reason: collision with root package name */
    private RequestPostEntity f59195c;

    /* renamed from: d  reason: collision with root package name */
    private int f59196d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, RequestPostEntity requestPostEntity, int i11) {
            Intrinsics.h(context, "context");
            Intrinsics.h(requestPostEntity, "entity");
            Intent intent = new Intent(context, PublishService.class);
            intent.putExtra("entity", requestPostEntity);
            intent.putExtra("sourceType", i11);
            context.startService(intent);
        }

        private a() {
        }
    }

    private final void b(Runnable runnable) {
        p.f59346b.a().d(runnable);
    }

    private final void c(Intent intent) {
        f59191f = true;
        Intrinsics.e(intent);
        Serializable serializableExtra = intent.getSerializableExtra("entity");
        this.f59196d = intent.getIntExtra("sourceType", 0);
        if (serializableExtra != null && (serializableExtra instanceof RequestPostEntity)) {
            this.f59195c = (RequestPostEntity) serializableExtra;
        }
        d();
    }

    private final void d() {
        if (this.f59195c != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, f59192g, "disposePost", false, 4, (Object) null);
            a.C0299a.f(aVar, f59192g, String.valueOf(this.f59195c), false, 4, (Object) null);
            PublishManager a11 = PublishManager.Companion.a();
            RequestPostEntity requestPostEntity = this.f59195c;
            Intrinsics.e(requestPostEntity);
            a11.publish(requestPostEntity, this.f59196d);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(PublishService publishService, Intent intent) {
        publishService.c(intent);
    }

    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
        super.onCreate();
        this.f59193a = getApplicationContext();
    }

    public void onDestroy() {
        a.C0299a.f(lg.a.f27369a, f59192g, "onDestroy", false, 4, (Object) null);
        f59191f = false;
        stopForeground(true);
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int i11, int i12) {
        a.C0299a.f(lg.a.f27369a, f59192g, "onStartCommand", false, 4, (Object) null);
        b(new l(this, intent));
        return super.onStartCommand(intent, i11, i12);
    }
}
