package com.transsion.shorttv_pugc.ui.fragment.download;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import com.transsion.shorttv_pugc.ui.dialog.ShortTvDownloadResDialog;
import com.transsion.shorttv_pugc.viewmodel.ShortTvDownloadViewModel;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import g4.a;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0005R\"\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0004X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8DX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006%"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/download/ShortTvDownloadReBaseFragment;", "Lg4/a;", "T", "Lcom/transsion/shorttv_pugc/base/fragment/PageStatusFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "f0", "", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;", "j", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;", "h0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;", "setViewModel", "(Lcom/transsion/shorttv_pugc/viewmodel/ShortTvDownloadViewModel;)V", "viewModel", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "k", "Lkotlin/Lazy;", "g0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "shortTvViewModel", "l", "curSDRootPath", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class ShortTvDownloadReBaseFragment<T extends a> extends PageStatusFragment<T> {

    /* renamed from: i  reason: collision with root package name */
    private final String f66438i = getClass().getSimpleName();

    /* renamed from: j  reason: collision with root package name */
    private ShortTvDownloadViewModel f66439j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f66440k = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$1(this), new ShortTvDownloadReBaseFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: l  reason: collision with root package name */
    private String f66441l = "";

    public void f0() {
        ShortTvDownloadResDialog shortTvDownloadResDialog;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof ShortTvDownloadResDialog) {
            shortTvDownloadResDialog = (ShortTvDownloadResDialog) parentFragment;
        } else {
            shortTvDownloadResDialog = null;
        }
        if (shortTvDownloadResDialog != null) {
            shortTvDownloadResDialog.dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: protected */
    public final ShortTvViewModel g0() {
        return (ShortTvViewModel) this.f66440k.getValue();
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f66438i;
    }

    /* access modifiers changed from: protected */
    public final ShortTvDownloadViewModel h0() {
        return this.f66439j;
    }

    public void onViewCreated(View view, Bundle bundle) {
        ShortTvDownloadResDialog shortTvDownloadResDialog;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof ShortTvDownloadResDialog) {
            shortTvDownloadResDialog = (ShortTvDownloadResDialog) parentFragment;
        } else {
            shortTvDownloadResDialog = null;
        }
        if (shortTvDownloadResDialog != null) {
            this.f66439j = (ShortTvDownloadViewModel) new v0((y0) shortTvDownloadResDialog).a(ShortTvDownloadViewModel.class);
        }
        super.onViewCreated(view, bundle);
    }
}
