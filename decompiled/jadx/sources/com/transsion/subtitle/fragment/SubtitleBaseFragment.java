package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import g4.a;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0005J\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0005R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u00110\u00118\u0004X\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010)R$\u00100\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"\"\u0004\b/\u0010\u0014¨\u00061"}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lg4/a;", "T", "Lcom/transsion/baseui/fragment/BaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "a0", "", "c0", "()Z", "", "dialogName", "e0", "(Ljava/lang/String;)V", "d0", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "a", "Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "b0", "()Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;", "setViewModel", "(Lcom/transsion/subtitle/viewmodel/SubtitleDownloadViewModel;)V", "viewModel", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "c", "Z", "isSmallScreen", "", "d", "I", "screenWidth", "e", "screenHeight", "f", "getPageName", "setPageName", "pageName", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class SubtitleBaseFragment<T extends a> extends BaseFragment<T> {

    /* renamed from: a  reason: collision with root package name */
    private SubtitleDownloadViewModel f66933a;

    /* renamed from: b  reason: collision with root package name */
    private final String f66934b = getClass().getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    private final boolean f66935c = h.f34729a.f();

    /* renamed from: d  reason: collision with root package name */
    private final int f66936d = y.e();

    /* renamed from: e  reason: collision with root package name */
    private final int f66937e = y.c();

    /* renamed from: f  reason: collision with root package name */
    private String f66938f;

    public void a0() {
        SubtitleMainDialog2 subtitleMainDialog2;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SubtitleMainDialog2) {
            subtitleMainDialog2 = (SubtitleMainDialog2) parentFragment;
        } else {
            subtitleMainDialog2 = null;
        }
        if (subtitleMainDialog2 != null) {
            subtitleMainDialog2.dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: protected */
    public final SubtitleDownloadViewModel b0() {
        return this.f66933a;
    }

    public final boolean c0() {
        if (!this.f66935c && ((double) (((float) (((this.f66936d * 9) / 16) + a0.a(40.0f))) / ((float) this.f66937e))) <= 0.35d) {
            return false;
        }
        return true;
    }

    public final void e0(String str) {
        Intrinsics.h(str, "dialogName");
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", str);
        String str2 = this.f66938f;
        if (str2 != null) {
            i.f61672a.r(str2, hashMap);
        }
    }

    /* access modifiers changed from: protected */
    public final String getPageName() {
        return this.f66938f;
    }

    /* access modifiers changed from: protected */
    public final String getTAG() {
        return this.f66934b;
    }

    public void onViewCreated(View view, Bundle bundle) {
        SubtitleMainDialog2 subtitleMainDialog2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SubtitleMainDialog2) {
            subtitleMainDialog2 = (SubtitleMainDialog2) parentFragment;
        } else {
            subtitleMainDialog2 = null;
        }
        if (subtitleMainDialog2 != null) {
            this.f66933a = (SubtitleDownloadViewModel) new v0((y0) subtitleMainDialog2).a(SubtitleDownloadViewModel.class);
        }
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f66938f = arguments.getString("KEY_PAGE_NAME", "");
        }
    }

    public void d0() {
    }
}
