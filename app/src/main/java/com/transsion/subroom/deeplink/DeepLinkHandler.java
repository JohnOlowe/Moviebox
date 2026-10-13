package com.transsion.subroom.deeplink;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelLazy;
import com.therouter.TheRouter;
import com.transsion.baselib.report.f;
import com.transsion.baseui.activity.k;
import com.transsion.push.api.IPushClickHandler;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00138\u0002XD¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/transsion/subroom/deeplink/DeepLinkHandler;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/transsion/baselib/report/f;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "V", "(Landroid/content/Intent;)V", "T", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "onResume", "onPause", "onDestroy", "", "a", "Ljava/lang/String;", "TAG", "Lcom/transsion/subroom/deeplink/d;", "b", "Lkotlin/Lazy;", "U", "()Lcom/transsion/subroom/deeplink/d;", "mLaunchViewModel", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DeepLinkHandler extends AppCompatActivity implements f {

    /* renamed from: a  reason: collision with root package name */
    private final String a = "deeplink_Handler";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy b = new ViewModelLazy(Reflection.b(d.class), (Function0) new DeepLinkHandler$special$$inlined$viewModels$default$2(this), (Function0) new DeepLinkHandler$special$$inlined$viewModels$default$1(this), (Function0) new DeepLinkHandler$special$$inlined$viewModels$default$3((Function0) null, this));

    private final void T() {
        IPushClickHandler iPushClickHandler = (IPushClickHandler) TheRouter.d(IPushClickHandler.class, new Object[0]);
        if (iPushClickHandler != null) {
            Intent intent = getIntent();
            Intrinsics.g(intent, "getIntent(...)");
            iPushClickHandler.a(this, intent);
        }
    }

    private final d U() {
        return (d) this.b.getValue();
    }

    private final void V(Intent intent) {
        Uri data = intent.getData();
        if (data != null) {
            lg.a.a aVar = lg.a.a;
            String str = this.a;
            String type = intent.getType();
            lg.a.a.f(aVar, str, "appLinkData " + data + " type=" + type, false, 4, (Object) null);
            try {
                T();
                ToolbarNotificationUtils.a.v(intent);
                U().i(this, data, new com.transsion.subroom.deeplink.a(this));
                if (!data.getBooleanQueryParameter("withoutAd", false)) {
                    overridePendingTransition(0, 0);
                    finish();
                }
            } catch (Exception e11) {
                lg.a.a aVar2 = lg.a.a;
                String str2 = this.a;
                String message = e11.getMessage();
                lg.a.a.f(aVar2, str2, "处理 appLinkData " + data + " 异常:" + message, false, 4, (Object) null);
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit W(DeepLinkHandler deepLinkHandler) {
        deepLinkHandler.overridePendingTransition(0, 0);
        deepLinkHandler.finish();
        return Unit.a;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        Intrinsics.g(intent, "getIntent(...)");
        V(intent);
        k.d((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        k.f((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        V(intent);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        k.k((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        k.o((String) null, this, 1, (Object) null);
    }
}
