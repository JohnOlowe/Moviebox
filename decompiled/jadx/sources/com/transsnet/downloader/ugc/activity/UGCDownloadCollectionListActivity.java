package com.transsnet.downloader.ugc.activity;

import ak.x;
import android.os.Bundle;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.ugc.fragment.UGCCollectionDownloadedListFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import py.c;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001e\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/transsnet/downloader/ugc/activity/UGCDownloadCollectionListActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lpy/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "e0", "()Lpy/c;", "", "isTranslucent", "()Z", "isChangeStatusBar", "isStatusDark", "", "statusColor", "()I", "", "a", "Ljava/lang/String;", "name", "b", "collectionId", "c", "subjectId", "d", "I", "parentPosition", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCDownloadCollectionListActivity extends BaseActivity<c> {

    /* renamed from: a  reason: collision with root package name */
    public String f71589a;

    /* renamed from: b  reason: collision with root package name */
    public String f71590b;

    /* renamed from: c  reason: collision with root package name */
    public String f71591c;

    /* renamed from: d  reason: collision with root package name */
    public int f71592d = -1;

    /* renamed from: e0 */
    public c getViewBinding() {
        c c11 = c.c(getLayoutInflater());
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
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
        if (bundle == null) {
            getSupportFragmentManager().p().s(R$id.container, UGCCollectionDownloadedListFragment.f71657o.a(this.f71590b, this.f71591c, this.f71592d)).k();
        }
        TitleLayout titleLayout = ((c) getMViewBinding()).f76346c;
        String str = this.f71589a;
        if (str == null) {
            str = "";
        }
        titleLayout.setTitleText(str);
    }

    public int statusColor() {
        return R$color.text_01;
    }
}
