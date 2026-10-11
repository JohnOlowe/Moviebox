package com.transsion.subtitle.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.b0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.widget.EditTextWithClear;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import fu.d;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J!\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/transsion/subtitle/fragment/NoSubtitleTipFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/d;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "h0", "(Landroid/view/LayoutInflater;)Lfu/d;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initView", "onDestroy", "", "g", "Z", "isSelect", "", "h", "Ljava/lang/String;", "searchName", "i", "isVideoStartCheck", "j", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NoSubtitleTipFragment extends SubtitleBaseFragment<d> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f66928j = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private boolean f66929g;

    /* renamed from: h  reason: collision with root package name */
    private String f66930h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f66931i = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NoSubtitleTipFragment a(boolean z10, String str, String str2) {
            Intrinsics.h(str, "name");
            NoSubtitleTipFragment noSubtitleTipFragment = new NoSubtitleTipFragment();
            noSubtitleTipFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("EXTRA_NAME", str), TuplesKt.a("KEY_VIDEO_START_CHECK", Boolean.valueOf(z10)), TuplesKt.a("KEY_PAGE_NAME", str2)));
            return noSubtitleTipFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TextView.OnEditorActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ NoSubtitleTipFragment f66932a;

        b(NoSubtitleTipFragment noSubtitleTipFragment) {
            this.f66932a = noSubtitleTipFragment;
        }

        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            CharSequence charSequence;
            b0 h11;
            b0 n11;
            EditTextWithClear editTextWithClear;
            Editable text;
            if (i11 != 0 && i11 != 3) {
                return false;
            }
            String str = null;
            if (textView != null) {
                charSequence = textView.getText();
            } else {
                charSequence = null;
            }
            if (charSequence == null || charSequence.length() == 0) {
                uh.b.f35468a.e(Utils.a().getString(R$string.subtitle_search_empty_tips));
                return true;
            }
            if (textView != null) {
                KeyboardUtils.e(textView);
            }
            SubtitleDownloadViewModel b02 = this.f66932a.b0();
            if (!(b02 == null || (n11 = b02.n()) == null)) {
                d dVar = (d) this.f66932a.getMViewBinding();
                if (!(dVar == null || (editTextWithClear = dVar.f73103b) == null || (text = editTextWithClear.getText()) == null)) {
                    str = text.toString();
                }
                n11.q(str);
            }
            SubtitleDownloadViewModel b03 = this.f66932a.b0();
            if (!(b03 == null || (h11 = b03.h()) == null)) {
                h11.q("DOWNLOAD_SUBTITLE");
            }
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(NoSubtitleTipFragment noSubtitleTipFragment, View view) {
        ImageView imageView;
        d dVar = (d) noSubtitleTipFragment.getMViewBinding();
        if (!(dVar == null || (imageView = dVar.f73105d) == null)) {
            imageView.setSelected(!noSubtitleTipFragment.f66929g);
        }
        noSubtitleTipFragment.f66929g = !noSubtitleTipFragment.f66929g;
    }

    /* access modifiers changed from: private */
    public static final void j0(NoSubtitleTipFragment noSubtitleTipFragment, View view) {
        Editable editable;
        b0 h11;
        b0 n11;
        EditTextWithClear editTextWithClear;
        Editable text;
        EditTextWithClear editTextWithClear2;
        d dVar = (d) noSubtitleTipFragment.getMViewBinding();
        String str = null;
        if (dVar == null || (editTextWithClear2 = dVar.f73103b) == null) {
            editable = null;
        } else {
            editable = editTextWithClear2.getText();
        }
        if (editable == null || editable.length() == 0) {
            uh.b.f35468a.e(Utils.a().getString(R$string.subtitle_search_empty_tips));
            return;
        }
        if (view != null) {
            KeyboardUtils.e(view);
        }
        SubtitleDownloadViewModel b02 = noSubtitleTipFragment.b0();
        if (!(b02 == null || (n11 = b02.n()) == null)) {
            d dVar2 = (d) noSubtitleTipFragment.getMViewBinding();
            if (!(dVar2 == null || (editTextWithClear = dVar2.f73103b) == null || (text = editTextWithClear.getText()) == null)) {
                str = text.toString();
            }
            n11.q(str);
        }
        SubtitleDownloadViewModel b03 = noSubtitleTipFragment.b0();
        if (b03 != null && (h11 = b03.h()) != null) {
            h11.q("DOWNLOAD_SUBTITLE");
        }
    }

    /* renamed from: h0 */
    public d getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        d c11 = d.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        EditTextWithClear editTextWithClear;
        TextView textView;
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        int i11;
        EditTextWithClear editTextWithClear2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f66930h = arguments.getString("EXTRA_NAME", "");
            this.f66931i = arguments.getBoolean("KEY_VIDEO_START_CHECK", true);
        }
        d dVar = (d) getMViewBinding();
        if (!(dVar == null || (editTextWithClear2 = dVar.f73103b) == null)) {
            editTextWithClear2.setText(this.f66930h);
        }
        d dVar2 = (d) getMViewBinding();
        if (!(dVar2 == null || (linearLayoutCompat2 = dVar2.f73106e) == null)) {
            if (this.f66931i) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            linearLayoutCompat2.setVisibility(i11);
        }
        d dVar3 = (d) getMViewBinding();
        if (!(dVar3 == null || (linearLayoutCompat = dVar3.f73106e) == null)) {
            linearLayoutCompat.setOnClickListener(new b(this));
        }
        d dVar4 = (d) getMViewBinding();
        if (!(dVar4 == null || (textView = dVar4.f73107f) == null)) {
            textView.setOnClickListener(new c(this));
        }
        d dVar5 = (d) getMViewBinding();
        if (dVar5 != null && (editTextWithClear = dVar5.f73103b) != null) {
            editTextWithClear.setOnEditorActionListener(new b(this));
        }
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.f66929g && this.f66931i) {
            com.transsion.baselib.report.launch.b.f1681a.b().putBoolean("no_subtitle_tip_again", false);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        e0("dialog_no_subtitle");
    }

    public void lazyLoadData() {
    }
}
