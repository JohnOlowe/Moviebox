package com.transsion.postdetail.ui.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.memberapi.IMemberApi;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.room.api.IFloatingApi;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.videofloat.manager.c;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import ox.e;
import so.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u000fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b&\u0010\"R\u0018\u0010)\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0018\u0010+\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010\"R\u0018\u0010-\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010\"R\u0018\u0010/\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010\"R\u0018\u00102\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00105\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0018\u00108\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010<\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b;\u00107R\u0018\u0010>\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/transsion/postdetail/ui/activity/LocalVideoDetailActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lso/b;", "Lcom/transsion/videofloat/manager/c;", "<init>", "()V", "", "g0", "i0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isAttach", "()Z", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "f0", "()Lso/b;", "isTranslucent", "isStatusDark", "", "statusColor", "()I", "onBackPressed", "onPause", "j", "isMusicFloatingAttach", "isShowMemberPushViewTip", "", "a", "Ljava/lang/String;", "path", "b", "url", "c", "proxyUrl", "d", "name", "e", "resourceId", "f", "postId", "g", "subjectId", "h", "Ljava/lang/Boolean;", "completed", "i", "isSeries", "pageFrom", "k", "Ljava/lang/Integer;", "videoHeight", "l", "videoWidth", "m", "parentPosition", "n", "position", "Lcom/transsion/postdetail/ui/fragment/LocalVideoDetailFragment;", "o", "Lcom/transsion/postdetail/ui/fragment/LocalVideoDetailFragment;", "fragment", "p", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalVideoDetailActivity extends BaseActivity<b> implements c {

    /* renamed from: p  reason: collision with root package name */
    public static final a f58205p = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    public String f58206a;

    /* renamed from: b  reason: collision with root package name */
    public String f58207b;

    /* renamed from: c  reason: collision with root package name */
    public String f58208c;

    /* renamed from: d  reason: collision with root package name */
    public String f58209d;

    /* renamed from: e  reason: collision with root package name */
    public String f58210e;

    /* renamed from: f  reason: collision with root package name */
    public String f58211f;

    /* renamed from: g  reason: collision with root package name */
    public String f58212g;

    /* renamed from: h  reason: collision with root package name */
    public Boolean f58213h = Boolean.TRUE;

    /* renamed from: i  reason: collision with root package name */
    public Boolean f58214i = Boolean.FALSE;

    /* renamed from: j  reason: collision with root package name */
    public String f58215j;

    /* renamed from: k  reason: collision with root package name */
    public Integer f58216k = 0;

    /* renamed from: l  reason: collision with root package name */
    public Integer f58217l = 0;

    /* renamed from: m  reason: collision with root package name */
    public Integer f58218m = -1;

    /* renamed from: n  reason: collision with root package name */
    public Integer f58219n = -1;

    /* renamed from: o  reason: collision with root package name */
    private LocalVideoDetailFragment f58220o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void g0() {
        String str;
        Uri data = getIntent().getData();
        Intent intent = getIntent();
        if (intent != null) {
            str = intent.getType();
        } else {
            str = null;
        }
        if ((str != null && StringsKt.W(str, "video/", false, 2, (Object) null)) || (str != null && StringsKt.W(str, "audio/", false, 2, (Object) null))) {
            if (StringsKt.W(String.valueOf(data), "http", false, 2, (Object) null)) {
                this.f58207b = String.valueOf(data);
            } else {
                this.f58206a = String.valueOf(data);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void h0() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.x(0.0f);
        }
    }

    private final void i0() {
        LocalVideoDetailFragment localVideoDetailFragment = this.f58220o;
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.q3();
        }
        this.f58220o = LocalVideoDetailFragment.f58382k0.a(this.f58206a, this.f58207b, this.f58209d, this.f58210e, this.f58211f, this.f58212g, this.f58208c, this.f58213h, this.f58214i, this.f58215j, this.f58216k, this.f58217l, this.f58218m, this.f58219n);
        w p11 = getSupportFragmentManager().p();
        int i11 = R$id.container;
        LocalVideoDetailFragment localVideoDetailFragment2 = this.f58220o;
        Intrinsics.e(localVideoDetailFragment2);
        p11.s(i11, localVideoDetailFragment2).j();
    }

    /* renamed from: f0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isAttach() {
        return false;
    }

    public boolean isMusicFloatingAttach() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return false;
    }

    public void j() {
        LocalVideoDetailFragment localVideoDetailFragment = this.f58220o;
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.q3();
        }
    }

    public void onBackPressed() {
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.e();
        }
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        boolean z10;
        TheRouter.l(this);
        super.onCreate(bundle);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocalVideoDetail", "LocalVideoDetailActivity onCreate", false, 4, (Object) null);
        if (bundle == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, "VideoFloat", "LocalVideoDetailActivity onCreate, " + z10, false, 4, (Object) null);
        Class<IFloatingApi> cls = IFloatingApi.class;
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(cls, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.h();
        }
        IFloatingApi iFloatingApi2 = (IFloatingApi) TheRouter.d(cls, new Object[0]);
        if (iFloatingApi2 != null) {
            iFloatingApi2.c();
        }
        g0();
        l.f1671a.x(1, this);
        if (bundle == null) {
            i0();
        }
        ((b) getMViewBinding()).getRoot().post(new a());
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        boolean c11 = Intrinsics.c(this.f58212g, intent.getStringExtra("extra_subject_id"));
        String stringExtra = intent.getStringExtra("extra_page_from");
        setIntent(intent);
        TheRouter.l(this);
        g0();
        if (Intrinsics.c(stringExtra, "media_notification")) {
            LocalVideoDetailFragment localVideoDetailFragment = this.f58220o;
            if (localVideoDetailFragment != null) {
                localVideoDetailFragment.i3();
                return;
            }
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocalVideoDetail", "LocalVideoDetailActivity onNewIntent,isCurrentSubject = " + c11, false, 4, (Object) null);
        if (c11) {
            LocalVideoDetailFragment localVideoDetailFragment2 = this.f58220o;
            if (localVideoDetailFragment2 != null) {
                localVideoDetailFragment2.Y1(this.f58212g, this.f58210e);
                return;
            }
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            Fragment k02 = getSupportFragmentManager().k0("fragment_subtitle_main_dialog");
            if (k02 != null && (k02 instanceof SubtitleMainDialog2)) {
                ((SubtitleMainDialog2) k02).dismissAllowingStateLoss();
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        i0();
    }

    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            LocalVideoDetailFragment localVideoDetailFragment = this.f58220o;
            if (localVideoDetailFragment != null) {
                localVideoDetailFragment.q3();
            }
            e.f76209a.b().i(this);
        }
    }

    public int statusColor() {
        return R$color.base_color_black;
    }
}
