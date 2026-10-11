package com.transsion.ad.test.ad_config;

import com.transsion.ad.test.TestBaseActivity;
import ji.w;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/transsion/ad/test/ad_config/TestAdPlanDetailActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lji/w;", "a", "Lji/w;", "binding", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdPlanDetailActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private w f51616a;

    public String getLogTag() {
        return "ad_";
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            super.onCreate(r5)
            android.view.LayoutInflater r5 = r4.getLayoutInflater()
            ji.w r5 = ji.w.c(r5)
            r4.f51616a = r5
            java.lang.String r0 = "binding"
            r1 = 0
            if (r5 != 0) goto L_0x0016
            kotlin.jvm.internal.Intrinsics.z(r0)
            r5 = r1
        L_0x0016:
            android.widget.LinearLayout r5 = r5.getRoot()
            r4.setContentView((android.view.View) r5)
            int r5 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            java.lang.String r3 = "MbAdDbPlans"
            if (r5 < r2) goto L_0x0034
            android.content.Intent r5 = r4.getIntent()
            if (r5 == 0) goto L_0x003f
            java.lang.Class<com.transsion.ad.db.plan.MbAdDbPlans> r2 = com.transsion.ad.db.plan.MbAdDbPlans.class
            java.io.Serializable r5 = r5.getSerializableExtra(r3, r2)
            com.transsion.ad.db.plan.MbAdDbPlans r5 = (com.transsion.ad.db.plan.MbAdDbPlans) r5
            goto L_0x0040
        L_0x0034:
            android.content.Intent r5 = r4.getIntent()
            if (r5 == 0) goto L_0x003f
            java.io.Serializable r5 = r5.getSerializableExtra(r3)
            goto L_0x0040
        L_0x003f:
            r5 = r1
        L_0x0040:
            ji.w r2 = r4.f51616a
            if (r2 != 0) goto L_0x0048
            kotlin.jvm.internal.Intrinsics.z(r0)
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            com.transsion.ad.view.JsonViewer r0 = r1.f62210b
            com.google.gson.Gson r1 = com.blankj.utilcode.util.o.f()
            java.lang.String r5 = r1.toJson((java.lang.Object) r5)
            java.lang.String r1 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r1)
            r1 = 4
            r0.setJson(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.test.ad_config.TestAdPlanDetailActivity.onCreate(android.os.Bundle):void");
    }
}
