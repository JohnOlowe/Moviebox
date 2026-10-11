/*
 * Decompiled with CFR 0.152.
 */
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
import com.transsion.subroom.deeplink.DeepLinkHandler$special$$inlined$viewModels$default$1;
import com.transsion.subroom.deeplink.DeepLinkHandler$special$$inlined$viewModels$default$2;
import com.transsion.subroom.deeplink.DeepLinkHandler$special$$inlined$viewModels$default$3;
import com.transsion.subroom.deeplink.a;
import com.transsion.subroom.deeplink.d;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public final class DeepLinkHandler
extends AppCompatActivity
implements f {
    private final String a;
    private final Lazy b;

    public DeepLinkHandler() {
        this.a = "deeplink_Handler";
        DeepLinkHandler$special$$inlined$viewModels$default$1 deepLinkHandler$special$$inlined$viewModels$default$1 = new DeepLinkHandler$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(d.class);
        DeepLinkHandler$special$$inlined$viewModels$default$2 deepLinkHandler$special$$inlined$viewModels$default$2 = new DeepLinkHandler$special$$inlined$viewModels$default$2(this);
        DeepLinkHandler$special$$inlined$viewModels$default$3 deepLinkHandler$special$$inlined$viewModels$default$3 = new DeepLinkHandler$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, deepLinkHandler$special$$inlined$viewModels$default$2, deepLinkHandler$special$$inlined$viewModels$default$1, deepLinkHandler$special$$inlined$viewModels$default$3);
        this.b = viewModelLazy;
    }

    public static /* synthetic */ Unit R(DeepLinkHandler deepLinkHandler) {
        return DeepLinkHandler.W(deepLinkHandler);
    }

    private final void T() {
        Object object = new Object[]{};
        Class<IPushClickHandler> clazz = IPushClickHandler.class;
        if ((object = (IPushClickHandler)TheRouter.d(clazz, (Object[])object)) != null) {
            clazz = this.getIntent();
            String string2 = "getIntent(...)";
            Intrinsics.g(clazz, string2);
            object.a(this, (Intent)((Object)clazz));
        }
    }

    private final d U() {
        return (d)this.b.getValue();
    }

    private final void V(Intent object) {
        block9: {
            Object object2 = ((Intent)object).getData();
            if (object2 == null) {
                return;
            }
            Object object3 = lg.a.a;
            String string2 = this.a;
            CharSequence charSequence = ((Intent)object).getType();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("appLinkData ");
            stringBuilder.append(object2);
            String string3 = " type=";
            stringBuilder.append(string3);
            stringBuilder.append((String)charSequence);
            charSequence = stringBuilder.toString();
            int n8 = 4;
            stringBuilder = null;
            a$a.f((a$a)object3, string2, (String)charSequence, false, n8, null);
            this.T();
            object3 = ToolbarNotificationUtils.a;
            ((ToolbarNotificationUtils)object3).v((Intent)object);
            object = this.U();
            object3 = new a(this);
            ((d)object).i(this, (Uri)object2, (Function0)object3);
            object = "withoutAd";
            object3 = null;
            boolean bl = ((Uri)object2).getBooleanQueryParameter((String)object, false);
            if (bl) break block9;
            try {
                this.overridePendingTransition(0, 0);
                this.finish();
            }
            catch (Exception exception) {
                object3 = lg.a.a;
                string2 = this.a;
                String string4 = exception.getMessage();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("\u5904\u7406 appLinkData ");
                ((StringBuilder)charSequence).append(object2);
                object2 = " \u5f02\u5e38:";
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(string4);
                charSequence = ((StringBuilder)charSequence).toString();
                n8 = 4;
                stringBuilder = null;
                a$a.f((a$a)object3, string2, (String)charSequence, false, n8, null);
                this.finish();
            }
        }
    }

    private static final Unit W(DeepLinkHandler deepLinkHandler) {
        deepLinkHandler.overridePendingTransition(0, 0);
        deepLinkHandler.finish();
        return Unit.a;
    }

    protected void onCreate(Bundle parcelable) {
        super.onCreate((Bundle)parcelable);
        parcelable = this.getIntent();
        Intrinsics.g(parcelable, "getIntent(...)");
        this.V((Intent)parcelable);
        k.d(null, this, 1, null);
    }

    protected void onDestroy() {
        super.onDestroy();
        k.f(null, this, 1, null);
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        this.V(intent);
    }

    protected void onPause() {
        super.onPause();
        k.k(null, this, 1, null);
    }

    protected void onResume() {
        super.onResume();
        k.o(null, this, 1, null);
    }
}

