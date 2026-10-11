package com.transsion.publish.ui;

import ak.x;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.view.CustomPublishHeader;
import com.transsion.room.api.IFloatingApi;
import hp.b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J#\u0010\f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J1\u0010\"\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/transsion/publish/ui/FilmReviewActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/b;", "Lnp/a;", "<init>", "()V", "", "initView", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "Lcom/transsion/publish/api/GroupBean;", "groupBean", "l0", "(Lcom/transsion/moviedetailapi/bean/Subject;Lcom/transsion/publish/api/GroupBean;)V", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "h0", "()Lhp/b;", "onBackPressed", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "", "p0", "", "p1", "p2", "p3", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onResume", "enable", "m0", "(Z)V", "Lcom/transsion/publish/ui/FilmReviewFragment;", "a", "Lcom/transsion/publish/ui/FilmReviewFragment;", "fragment", "b", "I", "sourceType", "c", "Lcom/transsion/moviedetailapi/bean/Subject;", "getSubject", "()Lcom/transsion/moviedetailapi/bean/Subject;", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FilmReviewActivity extends BaseActivity<b> implements a {

    /* renamed from: a  reason: collision with root package name */
    private FilmReviewFragment f59360a;

    /* renamed from: b  reason: collision with root package name */
    private int f59361b;

    /* renamed from: c  reason: collision with root package name */
    private Subject f59362c;

    /* access modifiers changed from: private */
    public static final void i0(FilmReviewActivity filmReviewActivity, View view) {
        FilmReviewFragment filmReviewFragment = filmReviewActivity.f59360a;
        if (filmReviewFragment != null) {
            filmReviewFragment.closeAffirm();
        }
    }

    private final void initView() {
        GroupBean groupBean;
        ((b) getMViewBinding()).f61894c.setOnBackClick(new f(this));
        ((b) getMViewBinding()).f61894c.setOnEditClick(new g(this));
        this.f59361b = getIntent().getIntExtra("sourceType", 1);
        int intExtra = getIntent().getIntExtra("sourceMode", 0);
        if (getIntent().hasExtra("subject")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("subject");
            Intrinsics.f(serializableExtra, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject");
            this.f59362c = (Subject) serializableExtra;
        }
        if (getIntent().hasExtra("group")) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra("group");
            Intrinsics.f(serializableExtra2, "null cannot be cast to non-null type com.transsion.publish.api.GroupBean");
            groupBean = (GroupBean) serializableExtra2;
        } else {
            groupBean = null;
        }
        if (this.f59361b == 2) {
            l0(this.f59362c, groupBean);
        } else {
            ((b) getMViewBinding()).f61894c.setTitle(getString(R$string.film_review_title));
        }
        this.f59360a = FilmReviewFragment.Companion.a(this.f59361b, this.f59362c, intExtra, groupBean);
        w p11 = getSupportFragmentManager().p();
        int i11 = R$id.fl_content;
        FilmReviewFragment filmReviewFragment = this.f59360a;
        Intrinsics.e(filmReviewFragment);
        p11.s(i11, filmReviewFragment).j();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(FilmReviewActivity filmReviewActivity, View view) {
        FilmReviewFragment filmReviewFragment = filmReviewActivity.f59360a;
        if (filmReviewFragment != null) {
            filmReviewFragment.checkPost();
        }
    }

    /* access modifiers changed from: private */
    public static final void k0() {
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.c();
        }
    }

    private final void l0(Subject subject, GroupBean groupBean) {
        String str;
        if (subject != null) {
            CustomPublishHeader customPublishHeader = ((b) getMViewBinding()).f61894c;
            String title = subject.getTitle();
            Cover cover = subject.getCover();
            if (cover != null) {
                str = cover.getUrl();
            } else {
                str = null;
            }
            customPublishHeader.setHeader(title, str);
        }
        if (groupBean != null) {
            ((b) getMViewBinding()).f61894c.setHeader(groupBean.getName(), groupBean.getAvatar());
        }
    }

    public void afterTextChanged(Editable editable) {
        a.C0717a.a(this, editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        a.C0717a.b(this, charSequence, i11, i12, i13);
    }

    public String getPageName() {
        if (this.f59361b == 2) {
            return "create_post";
        }
        return "create_review";
    }

    /* renamed from: h0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public final void m0(boolean z10) {
        CustomPublishHeader customPublishHeader = ((b) getMViewBinding()).f61894c;
        if (customPublishHeader != null) {
            customPublishHeader.setPostEnable(z10);
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onBackPressed() {
        FilmReviewFragment filmReviewFragment = this.f59360a;
        if (filmReviewFragment != null) {
            filmReviewFragment.closeAffirm();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        ((b) getMViewBinding()).f61893b.postDelayed(new e(), 100);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        IFloatingApi iFloatingApi = (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
        if (iFloatingApi != null) {
            iFloatingApi.e();
        }
    }

    public void onResume() {
        super.onResume();
    }

    private final void initData() {
    }

    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
