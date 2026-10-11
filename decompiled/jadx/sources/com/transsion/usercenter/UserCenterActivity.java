package com.transsion.usercenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.transsion.baseui.activity.BaseActivity;
import fw.o;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/transsion/usercenter/UserCenterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/o;", "<init>", "()V", "", "i0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "h0", "()Lfw/o;", "", "isTranslucent", "()Z", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserCenterActivity extends BaseActivity<o> {
    private final void i0() {
        ((o) getMViewBinding()).f73452b.setOnClickListener(new u(this));
        ((o) getMViewBinding()).f73454d.setOnClickListener(new v(this));
        ((o) getMViewBinding()).f73453c.setOnClickListener(new w(this));
    }

    /* access modifiers changed from: private */
    public static final void j0(UserCenterActivity userCenterActivity, View view) {
        userCenterActivity.startActivity(new Intent(userCenterActivity, ProfileEditActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void k0(UserCenterActivity userCenterActivity, View view) {
        Intent intent = new Intent(userCenterActivity, FollowActivity.class);
        intent.putExtra("follow_type_key", 1);
        userCenterActivity.startActivity(intent);
    }

    /* access modifiers changed from: private */
    public static final void l0(UserCenterActivity userCenterActivity, View view) {
        Intent intent = new Intent(userCenterActivity, FollowActivity.class);
        intent.putExtra("follow_type_key", 2);
        userCenterActivity.startActivity(intent);
    }

    /* renamed from: h0 */
    public o getViewBinding() {
        o c11 = o.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayoutCompat b11 = ((o) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.e(b11);
        i0();
    }
}
