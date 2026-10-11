package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.d;
import androidx.lifecycle.b0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle.view.SubtitleOptionsView;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.e;
import fu.i;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JK\u0010\u0011\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleOptionsFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/e;", "<init>", "()V", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "layerType", "", "playerContainerHeight", "Lcom/avery/subtitle/widget/SimpleSubtitleView;", "subtitleViewTop", "subtitleViewBottom", "Landroid/view/ViewGroup;", "subtitleViewGroup", "Lcom/transsion/subtitle/helper/f;", "optionsHelper", "", "j0", "(Lcom/transsion/subtitle/helper/LocalVideoUiType;Ljava/lang/Integer;Lcom/avery/subtitle/widget/SimpleSubtitleView;Lcom/avery/subtitle/widget/SimpleSubtitleView;Landroid/view/ViewGroup;Lcom/transsion/subtitle/helper/f;)V", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lfu/e;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initView", "d0", "g", "Lcom/transsion/subtitle/helper/LocalVideoUiType;", "h", "Ljava/lang/Integer;", "i", "Lcom/transsion/subtitle/helper/f;", "j", "Lcom/avery/subtitle/widget/SimpleSubtitleView;", "k", "l", "Landroid/view/ViewGroup;", "m", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleOptionsFragment extends SubtitleBaseFragment<e> {

    /* renamed from: m  reason: collision with root package name */
    public static final a f66939m = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private LocalVideoUiType f66940g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f66941h;

    /* renamed from: i  reason: collision with root package name */
    private f f66942i;

    /* renamed from: j  reason: collision with root package name */
    private SimpleSubtitleView f66943j;

    /* renamed from: k  reason: collision with root package name */
    private SimpleSubtitleView f66944k;

    /* renamed from: l  reason: collision with root package name */
    private ViewGroup f66945l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleOptionsFragment a(LocalVideoUiType localVideoUiType, Integer num, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, f fVar, String str) {
            SubtitleOptionsFragment subtitleOptionsFragment = new SubtitleOptionsFragment();
            subtitleOptionsFragment.j0(localVideoUiType, num, simpleSubtitleView, simpleSubtitleView2, viewGroup, fVar);
            subtitleOptionsFragment.setArguments(d.b(TuplesKt.a("KEY_PAGE_NAME", str)));
            return subtitleOptionsFragment;
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(SubtitleOptionsFragment subtitleOptionsFragment, View view) {
        b0 h11;
        SubtitleDownloadViewModel b02 = subtitleOptionsFragment.b0();
        if (b02 != null && (h11 = b02.h()) != null) {
            h11.q("SELECT_SUBTITLE");
        }
    }

    /* access modifiers changed from: private */
    public final void j0(LocalVideoUiType localVideoUiType, Integer num, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, f fVar) {
        this.f66940g = localVideoUiType;
        this.f66941h = num;
        this.f66943j = simpleSubtitleView;
        this.f66944k = simpleSubtitleView2;
        this.f66945l = viewGroup;
        this.f66942i = fVar;
    }

    public void d0() {
        SubtitleOptionsView subtitleOptionsView;
        e eVar = (e) getMViewBinding();
        if (eVar != null && (subtitleOptionsView = eVar.f73111b) != null) {
            subtitleOptionsView.removeSubtitleOptions();
        }
    }

    /* renamed from: h0 */
    public e getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        e c11 = e.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        SubtitleOptionsView subtitleOptionsView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        e eVar = (e) getMViewBinding();
        if (eVar != null && (subtitleOptionsView = eVar.f73111b) != null) {
            subtitleOptionsView.initOptions(this.f66940g, this.f66941h, this.f66943j, this.f66944k, this.f66945l, getPageName(), this.f66942i);
            i.a(subtitleOptionsView).f73143c.setOnClickListener(new d(this));
            subtitleOptionsView.addSubtitleOptions();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        e0("dialog_subtitle_options");
    }

    public void lazyLoadData() {
    }
}
