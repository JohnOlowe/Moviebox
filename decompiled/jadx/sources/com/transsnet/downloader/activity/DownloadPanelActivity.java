package com.transsnet.downloader.activity;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.lifecycle.ViewModelLazy;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import py.b;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002XD¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070#0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010 ¨\u0006.²\u0006\f\u0010-\u001a\u00020,8\nX\u0002"}, d2 = {"Lcom/transsnet/downloader/activity/DownloadPanelActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lpy/b;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "e0", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "f0", "()Lpy/b;", "", "isTranslucent", "()Z", "isChangeStatusBar", "isStatusDark", "", "statusColor", "()I", "onDestroy", "Landroid/view/MotionEvent;", "event", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "a", "Ljava/lang/String;", "PAGE_NAME", "", "Lkotlin/Function0;", "b", "Ljava/util/List;", "touchListeners", "c", "I", "index", "d", "focusResourceId", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "downloadViewModel", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadPanelActivity extends BaseActivity<b> {

    /* renamed from: a  reason: collision with root package name */
    private final String f70511a = "download_panel_activity";

    /* renamed from: b  reason: collision with root package name */
    private final List f70512b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public int f70513c;

    /* renamed from: d  reason: collision with root package name */
    public String f70514d;

    private final void e0(Intent intent) {
        int intExtra = intent.getIntExtra("from_page", 0);
        int intExtra2 = intent.getIntExtra(OfflineConstantsKt.TRACK_KEY_PRE_DOWNLOAD_STATUS, 0);
        if (intExtra > 0) {
            HashMap hashMap = new HashMap();
            hashMap.put("from_page", String.valueOf(intExtra));
            hashMap.put(OfflineConstantsKt.TRACK_KEY_PRE_DOWNLOAD_STATUS, String.valueOf(intExtra2));
            i.f61672a.p(this.f70511a, hashMap);
        }
    }

    private static final DownloadViewModel g0(Lazy lazy) {
        return (DownloadViewModel) lazy.getValue();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            for (Function0 invoke : this.f70512b) {
                invoke.invoke();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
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
            g0(new ViewModelLazy(Reflection.b(DownloadViewModel.class), new DownloadPanelActivity$onCreate$$inlined$viewModels$default$2(this), new DownloadPanelActivity$onCreate$$inlined$viewModels$default$1(this), new DownloadPanelActivity$onCreate$$inlined$viewModels$default$3((Function0) null, this))).R().q(this.f70514d);
            getSupportFragmentManager().p().s(R$id.container, DownloadMainFragment.f70884h.a(this.f70513c)).k();
        }
        DownloadStatusIconManager.f2235h.a().w(true);
        l.f1671a.x(1, this);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.f70512b.clear();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        e0(intent);
    }

    public int statusColor() {
        return R$color.text_01;
    }
}
