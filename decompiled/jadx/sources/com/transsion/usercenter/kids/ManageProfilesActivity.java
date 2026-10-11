package com.transsion.usercenter.kids;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import fw.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pw.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/transsion/usercenter/kids/ManageProfilesActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/g;", "<init>", "()V", "f0", "()Lfw/g;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isStatusDark", "()Z", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ManageProfilesActivity extends BaseActivity<g> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f68891a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String str, String str2) {
            Navigator c11 = TheRouter.c("/kids/manage_profiles");
            if (str == null) {
                str = "";
            }
            Navigator K = c11.K("arg_adult_nickname", str);
            if (str2 == null) {
                str2 = "";
            }
            Navigator.x(K.K("arg_adult_avatar_url", str2), (Context) null, (c) null, 3, (Object) null);
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(ManageProfilesActivity manageProfilesActivity, View view) {
        manageProfilesActivity.finish();
    }

    /* renamed from: f0 */
    public g getViewBinding() {
        g c11 = g.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isStatusDark() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((g) getMViewBinding()).f73278d.setOnClickListener(new s(this));
        if (bundle == null) {
            getSupportFragmentManager().p().s(R$id.flContainer, ManageProfilesFragment.f68892a.a()).i();
        }
    }
}
