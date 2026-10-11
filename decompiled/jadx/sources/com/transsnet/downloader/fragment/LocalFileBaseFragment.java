package com.transsnet.downloader.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.b;
import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.helper.e;
import com.transsion.baseui.activity.k;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.a;
import com.transsnet.downloader.viewmodel.a0;
import f.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R.\u0010\u0018\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0014 \u0015*\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\u00130\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsnet/downloader/fragment/LocalFileBaseFragment;", "Lcom/transsnet/downloader/fragment/AllHistoricalPlayRecordFragment;", "<init>", "()V", "", "l1", "initViewData", "onStart", "", "hidden", "onHiddenChanged", "(Z)V", "Landroid/view/View;", "getLoadingView", "()Landroid/view/View;", "i", "Z", "isRequestPermission", "Landroidx/activity/result/b;", "", "", "kotlin.jvm.PlatformType", "j", "Landroidx/activity/result/b;", "requestMultiplePermission", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class LocalFileBaseFragment extends AllHistoricalPlayRecordFragment {

    /* renamed from: i  reason: collision with root package name */
    private boolean f71134i;

    /* renamed from: j  reason: collision with root package name */
    private final b f71135j;

    public LocalFileBaseFragment() {
        b registerForActivityResult = registerForActivityResult(new h(), new u6(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f71135j = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void k1(LocalFileBaseFragment localFileBaseFragment, Map map) {
        Intrinsics.h(map, "result");
        if (e.f52519a.c(localFileBaseFragment.requireContext())) {
            localFileBaseFragment.showLoadingView();
            localFileBaseFragment.G0().N();
            return;
        }
        localFileBaseFragment.l1();
    }

    private final void l1() {
        View inflate = LayoutInflater.from(requireContext()).inflate(R$layout.fragment_no_permission_layout, (ViewGroup) null);
        ((TextView) inflate.findViewById(R$id.btn)).setOnClickListener(new v6(this));
        a F0 = F0();
        if (F0 != null) {
            Intrinsics.e(inflate);
            F0.Y0(inflate);
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(LocalFileBaseFragment localFileBaseFragment, View view) {
        FragmentActivity activity = localFileBaseFragment.getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            a0 a0Var = a0.f72043a;
            if (a0Var.p(activity)) {
                localFileBaseFragment.f71134i = true;
                a0Var.x();
                return;
            }
            localFileBaseFragment.f71135j.a(e.f52519a.a());
        }
    }

    public View getLoadingView() {
        return LayoutInflater.from(requireContext()).inflate(R$layout.adapter_empty_local_file_layout, (ViewGroup) null);
    }

    public void initViewData() {
        super.initViewData();
        if (!a0.f72043a.a()) {
            l1();
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onStart() {
        super.onStart();
        if (this.f71134i) {
            this.f71134i = false;
            G0().N();
        }
    }
}
