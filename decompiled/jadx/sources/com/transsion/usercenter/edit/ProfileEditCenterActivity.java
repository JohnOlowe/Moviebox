package com.transsion.usercenter.edit;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.core.content.b;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$string;
import com.transsion.usercenter.R$id;
import com.transsnet.loginapi.bean.UserInfo;
import fw.k;
import java.io.Serializable;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/transsion/usercenter/edit/ProfileEditCenterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/k;", "<init>", "()V", "", "initView", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "g0", "()Lfw/k;", "Lcom/transsion/usercenter/edit/ProfileEditCenterFragment;", "a", "Lcom/transsion/usercenter/edit/ProfileEditCenterFragment;", "profileEditFragment", "b", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileEditCenterActivity extends BaseActivity<k> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f68823b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private ProfileEditCenterFragment f68824a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Context context, UserInfo userInfo) {
            Intrinsics.h(context, "context");
            Intent intent = new Intent(context, ProfileEditCenterActivity.class);
            if (userInfo != null) {
                intent.putExtra("user", userInfo);
            }
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
        }

        public final void b(Context context, KidsProfile kidsProfile) {
            Intrinsics.h(context, "context");
            Intrinsics.h(kidsProfile, "kidsProfile");
            Intent intent = new Intent(context, ProfileEditCenterActivity.class);
            intent.putExtra("kidsProfile", kidsProfile);
            intent.setFlags(ASTNode.DEOP);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void h0(ProfileEditCenterActivity profileEditCenterActivity, View view) {
        ProfileEditCenterFragment profileEditCenterFragment = profileEditCenterActivity.f68824a;
        if (profileEditCenterFragment == null) {
            Intrinsics.z("profileEditFragment");
            profileEditCenterFragment = null;
        }
        profileEditCenterFragment.checkBack();
    }

    /* access modifiers changed from: private */
    public static final void i0(ProfileEditCenterActivity profileEditCenterActivity, View view) {
        ProfileEditCenterFragment profileEditCenterFragment = profileEditCenterActivity.f68824a;
        if (profileEditCenterFragment == null) {
            Intrinsics.z("profileEditFragment");
            profileEditCenterFragment = null;
        }
        profileEditCenterFragment.confirmSubmit();
    }

    private final void initData() {
        UserInfo userInfo;
        Serializable serializableExtra = getIntent().getSerializableExtra("user");
        ProfileEditCenterFragment profileEditCenterFragment = null;
        if (serializableExtra == null || !(serializableExtra instanceof UserInfo)) {
            userInfo = null;
        } else {
            userInfo = (UserInfo) serializableExtra;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction(...)");
        ProfileEditCenterFragment a11 = ProfileEditCenterFragment.Companion.a(userInfo, (KidsProfile) getIntent().getParcelableExtra("kidsProfile"));
        this.f68824a = a11;
        if (a11 == null) {
            Intrinsics.z("profileEditFragment");
        }
        int i11 = R$id.fl_content;
        ProfileEditCenterFragment profileEditCenterFragment2 = this.f68824a;
        if (profileEditCenterFragment2 == null) {
            Intrinsics.z("profileEditFragment");
        } else {
            profileEditCenterFragment = profileEditCenterFragment2;
        }
        p11.b(i11, profileEditCenterFragment);
        p11.j();
        TitleLayout titleLayout = ((k) getMViewBinding()).f73350d;
        titleLayout.setLeftOnclick(new c(this));
        String string = getString(R$string.profile_empty_done);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setRightView(string, b.getColor(titleLayout.getContext(), R$color.main), new d(this));
        String string2 = getString(com.transsion.usercenter.R$string.profile_edit_profile);
        Intrinsics.g(string2, "getString(...)");
        titleLayout.setTitleText(string2);
        ProgressBar progressBar = ((k) getMViewBinding()).f73349c;
        Intrinsics.g(progressBar, "loadView");
        c.g(progressBar);
    }

    /* renamed from: g0 */
    public k getViewBinding() {
        k c11 = k.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
    }

    public void onBackPressed() {
        ProfileEditCenterFragment profileEditCenterFragment = this.f68824a;
        if (profileEditCenterFragment == null) {
            Intrinsics.z("profileEditFragment");
            profileEditCenterFragment = null;
        }
        profileEditCenterFragment.checkEditSubmit(true);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
    }

    private final void initView() {
    }
}
