package com.transsion.player.longvideo.view;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.player.longvideo.R$drawable;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import jo.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sm.f;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 )2\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\fR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/transsion/player/longvideo/view/LongVodTvProPanelView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "n", "()V", "m", "", "url", "pageName", "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lkotlin/Function0;", "onClose", "bind", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "destroyWebFragment", "onDetachedFromWindow", "Landroid/view/View;", "a", "Landroid/view/View;", "webContainer", "b", "scanPrompt", "c", "Landroidx/fragment/app/FragmentManager;", "d", "Ljava/lang/String;", "webFragmentTag", "e", "Lkotlin/jvm/functions/Function0;", "closeCallback", "Companion", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LongVodTvProPanelView extends ConstraintLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final View f57265a;

    /* renamed from: b  reason: collision with root package name */
    private final View f57266b;

    /* renamed from: c  reason: collision with root package name */
    private FragmentManager f57267c;

    /* renamed from: d  reason: collision with root package name */
    private String f57268d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f57269e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String c() {
            String str;
            ConfigBean c11 = f.f2508c.a().c("sa_me_tv_download_url", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            return StringsKt.n1(str).toString();
        }

        /* access modifiers changed from: private */
        public final boolean d() {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi == null || !iPremiumApi.u()) {
                return false;
            }
            return true;
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodTvProPanelView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void j(LongVodTvProPanelView longVodTvProPanelView, View view) {
        Function0 function0 = longVodTvProPanelView.f57269e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void k(LongVodTvProPanelView longVodTvProPanelView, View view) {
        longVodTvProPanelView.m();
    }

    private final String l(String str, String str2) {
        String obj = StringsKt.n1(str).toString();
        if (StringsKt.q0(obj)) {
            return "";
        }
        if (str2 == null || StringsKt.q0(str2)) {
            return obj;
        }
        String uri = Uri.parse(obj).buildUpon().appendQueryParameter("pageFrom", str2).build().toString();
        Intrinsics.g(uri, "toString(...)");
        return uri;
    }

    private final void m() {
        Navigator.x(TheRouter.c("/profile/qr_code"), getContext(), (c) null, 2, (Object) null);
    }

    private final void n() {
        int i11;
        View view = this.f57266b;
        if (Companion.d()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
    }

    public final void bind(FragmentManager fragmentManager, String str, Function0<Unit> function0) {
        Intrinsics.h(fragmentManager, "fragmentManager");
        Intrinsics.h(function0, "onClose");
        destroyWebFragment();
        this.f57267c = fragmentManager;
        this.f57269e = function0;
        n();
        this.f57265a.setId(View.generateViewId());
        String str2 = "LongVodTvProWeb_" + hashCode();
        this.f57268d = str2;
        WebFragmentV2 b11 = WebFragmentV2.A.b();
        Bundle bundle = new Bundle();
        bundle.putString("url", l(Companion.c(), str));
        bundle.putBoolean(WebConstants.FIELD_TOOL_BAR_HIDDEN, true);
        bundle.putBoolean(WebConstants.FIELD_STATUS_BAR_HIDDEN, true);
        bundle.putBoolean(WebConstants.FIELD_LOAD_URL_ONLY, true);
        bundle.putBoolean(WebConstants.FIELD_EMBEDDED_FULL_WIDTH_WEB, true);
        bundle.putString(WebConstants.PAGE_FROM, str);
        b11.setArguments(bundle);
        fragmentManager.p().t(this.f57265a.getId(), b11, str2).j();
    }

    public final void destroyWebFragment() {
        Fragment k02;
        FragmentManager fragmentManager = this.f57267c;
        String str = this.f57268d;
        if (!(fragmentManager == null || str == null || (k02 = fragmentManager.k0(str)) == null)) {
            fragmentManager.p().r(k02).j();
        }
        this.f57268d = null;
        this.f57267c = null;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        destroyWebFragment();
        this.f57269e = null;
        super.onDetachedFromWindow();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodTvProPanelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodTvProPanelView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodTvProPanelView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        setBackgroundResource(R$drawable.long_vod_tv_pro_panel_bg);
        LayoutInflater.from(context).inflate(R$layout.long_vod_tv_pro_panel_content, this, true);
        View findViewById = findViewById(R$id.tvProWebContainer);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f57265a = findViewById;
        View findViewById2 = findViewById(R$id.tvProScanPrompt);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f57266b = findViewById2;
        findViewById(R$id.ivTvProClose).setOnClickListener(new jo.a(this));
        b bVar = new b(this);
        findViewById(R$id.tvProScanButtonBackground).setOnClickListener(bVar);
        findViewById(R$id.tvProScanButton).setOnClickListener(bVar);
    }
}
