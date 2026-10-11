package com.transsion.publish.ui;

import ak.x;
import com.transsion.baseui.activity.BaseNewActivity;
import hp.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lcom/transsion/publish/ui/SelectLocationActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lhp/e;", "<init>", "()V", "F0", "()Lhp/e;", "", "isTranslucent", "()Z", "isStatusDark", "q0", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "retryLoadData", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SelectLocationActivity extends BaseNewActivity<e> {
    /* renamed from: F0 */
    public e getViewBinding() {
        e c11 = e.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* JADX WARNING: type inference failed for: r3v7, types: [java.io.Serializable] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            com.therouter.TheRouter.l(r2)
            super.onCreate(r3)
            if (r3 != 0) goto L_0x003b
            android.content.Intent r3 = r2.getIntent()
            java.lang.String r0 = "location_data"
            boolean r3 = r3.hasExtra(r0)
            r1 = 0
            if (r3 == 0) goto L_0x0024
            android.content.Intent r3 = r2.getIntent()
            java.io.Serializable r3 = r3.getSerializableExtra(r0)
            boolean r0 = r3 instanceof com.transsion.room.api.bean.LocationPlace
            if (r0 == 0) goto L_0x0024
            r1 = r3
            com.transsion.room.api.bean.LocationPlace r1 = (com.transsion.room.api.bean.LocationPlace) r1
        L_0x0024:
            com.transsion.publish.ui.SelectLocationFragment$a r3 = com.transsion.publish.ui.SelectLocationFragment.f59401k
            com.transsion.publish.ui.SelectLocationFragment r3 = r3.a(r1)
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            androidx.fragment.app.w r0 = r0.p()
            int r1 = com.transsion.publish.R$id.fl_container
            androidx.fragment.app.w r3 = r0.s(r1, r3)
            r3.l()
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.publish.ui.SelectLocationActivity.onCreate(android.os.Bundle):void");
    }

    public boolean q0() {
        return false;
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
