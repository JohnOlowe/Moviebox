package com.transsion.usercenter;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.IPublishApi;
import fw.l;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010#\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0016\u0010%\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001c¨\u0006'"}, d2 = {"Lcom/transsion/usercenter/ProfileEditActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "g0", "()Lfw/l;", "", "isTranslucent", "()Z", "Lcom/transsion/publish/api/IPublishApi;", "a", "Lkotlin/Lazy;", "getPublishApi", "()Lcom/transsion/publish/api/IPublishApi;", "publishApi", "Lcom/transsion/usercenter/k;", "b", "getModel", "()Lcom/transsion/usercenter/k;", "model", "", "c", "Ljava/lang/String;", "avatarPath", "d", "avatarUrl", "e", "avatarUploadKey", "f", "nickName", "g", "birth", "h", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEditActivity extends BaseActivity<l> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f68781h = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68782a = LazyKt.b(new h());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f68783b = LazyKt.b(new i());

    /* renamed from: c  reason: collision with root package name */
    private String f68784c = "";

    /* renamed from: d  reason: collision with root package name */
    private String f68785d = "";

    /* renamed from: e  reason: collision with root package name */
    private String f68786e = "";

    /* renamed from: f  reason: collision with root package name */
    private String f68787f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f68788g = "2020-06-15";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final k h0() {
        return new k();
    }

    /* access modifiers changed from: private */
    public static final IPublishApi i0() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    /* renamed from: g0 */
    public l getViewBinding() {
        l c11 = l.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ConstraintLayout b11 = ((l) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.e(b11);
    }
}
