package com.transsion.member.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import bg.c;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.MemberActivity;
import com.transsion.memberapi.MemberSource;
import f.j;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import zm.b;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010,\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/transsion/member/dialog/MemberMiddleStateDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "o0", "()Z", "Lcom/transsion/memberapi/MemberSource;", "memberSource", "q0", "(Lcom/transsion/memberapi/MemberSource;)V", "", "sceneId", "r0", "(Ljava/lang/String;)V", "Lzm/b;", "callback", "p0", "(Lzm/b;)V", "c", "Z", "isPayMemberSuccess", "d", "Lcom/transsion/memberapi/MemberSource;", "source", "e", "Ljava/lang/String;", "f", "Lzm/b;", "mCallback", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "g", "Landroidx/activity/result/b;", "startActivity", "h", "a", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MemberMiddleStateDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f55378h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f55379i = 8;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55380c;

    /* renamed from: d  reason: collision with root package name */
    private MemberSource f55381d;

    /* renamed from: e  reason: collision with root package name */
    private String f55382e = "";

    /* renamed from: f  reason: collision with root package name */
    private b f55383f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.activity.result.b f55384g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MemberMiddleStateDialog a(boolean z10) {
            MemberMiddleStateDialog memberMiddleStateDialog = new MemberMiddleStateDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_scrolltotask", z10);
            memberMiddleStateDialog.setArguments(bundle);
            return memberMiddleStateDialog;
        }

        private a() {
        }
    }

    public MemberMiddleStateDialog() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new m(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f55384g = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void s0(MemberMiddleStateDialog memberMiddleStateDialog, ActivityResult activityResult) {
        boolean z10;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        memberMiddleStateDialog.f55380c = z10;
        com.transsion.member.a aVar = com.transsion.member.a.f55325a;
        String classTag = memberMiddleStateDialog.getClassTag();
        boolean z11 = memberMiddleStateDialog.f55380c;
        aVar.a(classTag + " --> startActivity --> registerForActivityResult() --> isPayMemberSuccess = " + z11);
        if (memberMiddleStateDialog.isAdded()) {
            memberMiddleStateDialog.dismissAllowingStateLoss();
        }
    }

    public final boolean o0() {
        return false;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        Boolean bool = null;
        if (o0()) {
            Navigator c11 = TheRouter.c("/rewards/center");
            MemberSource memberSource = this.f55381d;
            if (memberSource != null) {
                str2 = memberSource.getValue();
            } else {
                str2 = null;
            }
            Navigator.x(c11.K(EventConstants.KEY_SOURCE, str2).K("scene_id", this.f55382e), (Context) null, (c) null, 3, (Object) null);
            return;
        }
        Intent intent = new Intent(requireContext(), MemberActivity.class);
        MemberSource memberSource2 = this.f55381d;
        if (memberSource2 != null) {
            str = memberSource2.getValue();
        } else {
            str = null;
        }
        intent.putExtra(EventConstants.KEY_SOURCE, str);
        intent.putExtra("scene_id", this.f55382e);
        Bundle arguments = getArguments();
        if (arguments != null) {
            bool = Boolean.valueOf(arguments.getBoolean("key_scrolltotask"));
        }
        intent.putExtra("extra_member_scroll_bottom", bool);
        this.f55384g.a(intent);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.f55380c) {
            b bVar = this.f55383f;
            if (bVar != null) {
                bVar.onSuccess();
                return;
            }
            return;
        }
        b bVar2 = this.f55383f;
        if (bVar2 != null) {
            bVar2.a();
        }
    }

    public final void p0(b bVar) {
        this.f55383f = bVar;
    }

    public final void q0(MemberSource memberSource) {
        this.f55381d = memberSource;
    }

    public final void r0(String str) {
        Intrinsics.h(str, "sceneId");
        this.f55382e = str;
    }
}
