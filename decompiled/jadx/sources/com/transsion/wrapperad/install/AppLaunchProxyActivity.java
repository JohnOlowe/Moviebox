package com.transsion.wrapperad.install;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.wrapperad.install.appinfo.AppChangeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/transsion/wrapperad/install/AppLaunchProxyActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "", "packageName", "R", "(Landroid/content/Context;Ljava/lang/String;)V", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AppLaunchProxyActivity extends AppCompatActivity {
    public final void R(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "packageName");
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(ASTNode.DEOP);
                context.startActivity(launchIntentForPackage);
                return;
            }
            a aVar = a.f70280a;
            aVar.a("AppLaunchProxyActivity --> 应用未安装 --> packageName = " + str);
        } catch (Exception e11) {
            a aVar2 = a.f70280a;
            aVar2.a("AppLaunchProxyActivity --> e = " + e11);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        AppChangeInfo appChangeInfo;
        String str;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            appChangeInfo = (AppChangeInfo) getIntent().getParcelableExtra(TmcConstants.EXTRA_APPINFO, AppChangeInfo.class);
        } else {
            appChangeInfo = (AppChangeInfo) getIntent().getParcelableExtra(TmcConstants.EXTRA_APPINFO);
        }
        a aVar = a.f70280a;
        aVar.a("AppLaunchProxyActivity --> onCreate() --> appInfo = " + appChangeInfo);
        if (appChangeInfo == null || (str = appChangeInfo.getPackageName()) == null) {
            str = "";
        }
        R(this, str);
        finish();
    }
}
