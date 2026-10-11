package com.transsion.baselib.utils;

import ak.a;
import ak.b;
import ak.c;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.cloud.tmc.integration.event.EventConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class ActivityPermissionUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final ActivityPermissionUtil f52583a = new ActivityPermissionUtil();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static Function0 f52584b;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/transsion/baselib/utils/ActivityPermissionUtil$PermissionTransActivityImpl;", "Lcom/blankj/utilcode/util/UtilsTransActivity$TransActivityDelegate;", "<init>", "()V", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreated", "(Lcom/blankj/utilcode/util/UtilsTransActivity;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(Lcom/blankj/utilcode/util/UtilsTransActivity;IILandroid/content/Intent;)V", "onDestroy", "(Lcom/blankj/utilcode/util/UtilsTransActivity;)V", "Companion", "a", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class PermissionTransActivityImpl extends UtilsTransActivity.TransActivityDelegate {
        private static final String ACTION = "extra_action";
        private static final String ACTION_2 = "extra_action2";
        public static final a Companion = new a((DefaultConstructorMarker) null);
        private static final String REQUEST_CODE = "extra_request_code";
        /* access modifiers changed from: private */
        public static final Lazy<PermissionTransActivityImpl> instance$delegate = LazyKt.b(new b());

        /* compiled from: source */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* access modifiers changed from: private */
            public static final void d(String str, String str2, int i11, Intent intent) {
                intent.putExtra(PermissionTransActivityImpl.ACTION, str);
                intent.putExtra(PermissionTransActivityImpl.ACTION_2, str2);
                intent.putExtra(PermissionTransActivityImpl.REQUEST_CODE, i11);
            }

            public final PermissionTransActivityImpl b() {
                return (PermissionTransActivityImpl) PermissionTransActivityImpl.instance$delegate.getValue();
            }

            public final void c(String str, String str2, int i11) {
                Intrinsics.h(str, EventConstants.KEY_ACTION);
                UtilsTransActivity.T(new c(str, str2, i11), b());
            }

            private a() {
            }
        }

        /* access modifiers changed from: private */
        public static final PermissionTransActivityImpl instance_delegate$lambda$0() {
            return new PermissionTransActivityImpl();
        }

        public void onActivityResult(UtilsTransActivity utilsTransActivity, int i11, int i12, Intent intent) {
            Intrinsics.h(utilsTransActivity, "activity");
            utilsTransActivity.finish();
        }

        public void onCreated(UtilsTransActivity utilsTransActivity, Bundle bundle) {
            Intrinsics.h(utilsTransActivity, "activity");
            utilsTransActivity.getWindow().addFlags(262160);
            String stringExtra = utilsTransActivity.getIntent().getStringExtra(ACTION);
            String stringExtra2 = utilsTransActivity.getIntent().getStringExtra(ACTION_2);
            int intExtra = utilsTransActivity.getIntent().getIntExtra(REQUEST_CODE, 10000);
            if (stringExtra == null || stringExtra.length() == 0) {
                utilsTransActivity.finish();
            } else if (!utilsTransActivity.isFinishing() && !utilsTransActivity.isDestroyed()) {
                try {
                    String packageName = utilsTransActivity.getPackageName();
                    utilsTransActivity.startActivityForResult(new Intent(stringExtra, Uri.parse("package:" + packageName)), intExtra);
                } catch (Throwable unused) {
                    utilsTransActivity.finish();
                }
            }
        }

        public void onDestroy(UtilsTransActivity utilsTransActivity) {
            Intrinsics.h(utilsTransActivity, "activity");
            Function0 b11 = ActivityPermissionUtil.f52584b;
            if (b11 != null) {
                b11.invoke();
            }
        }
    }

    private ActivityPermissionUtil() {
    }

    /* access modifiers changed from: private */
    public static final Unit e(Function0 function0) {
        function0.invoke();
        f52584b = null;
        return Unit.f74408a;
    }

    public final void c(String str, int i11, Function0 function0) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        Intrinsics.h(function0, "callback");
        d(str, (String) null, i11, function0);
    }

    public final void d(String str, String str2, int i11, Function0 function0) {
        Intrinsics.h(str, EventConstants.KEY_ACTION);
        Intrinsics.h(function0, "callback");
        f52584b = new a(function0);
        PermissionTransActivityImpl.Companion.c(str, str2, i11);
    }
}
