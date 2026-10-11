package com.transsnet.downloader.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.noober.background.view.BLConstraintLayout;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.util.DownloadUtil;
import java.io.File;
import jg.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lj.b;
import py.x0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eJ0\u0010\u001e\u001a\u00020\f2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ0\u0010 \u001a\u00020\f2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b \u0010\u001fR\u0014\u0010#\u001a\u00020\u000f8\u0002XD¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010,\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R3\u0010/\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R3\u00101\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.¨\u00062"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadPathEntranceView;", "Lcom/noober/background/view/BLConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "j", "()V", "", "pathName", "", "size", "updatePathName", "(Ljava/lang/String;J)V", "onPermissionGranted", "onPermissionDenied", "onPermissionRefresh", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "v", "callback", "setChangeClickCallback", "(Lkotlin/jvm/functions/Function1;)V", "setPermissionClickCallback", "a", "Ljava/lang/String;", "TAG", "Lpy/x0;", "b", "Lpy/x0;", "viewBinding", "c", "availableStr", "d", "I", "dp16", "e", "Lkotlin/jvm/functions/Function1;", "changeClickCallback", "f", "permissionClickCallback", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadPathEntranceView extends BLConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f72082a;

    /* renamed from: b  reason: collision with root package name */
    private final x0 f72083b;

    /* renamed from: c  reason: collision with root package name */
    private final String f72084c;

    /* renamed from: d  reason: collision with root package name */
    private final int f72085d;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f72086e;

    /* renamed from: f  reason: collision with root package name */
    private Function1 f72087f;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadPathEntranceView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0011, code lost:
        if (r0 == null) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j() {
        /*
            r4 = this;
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            if (r0 == 0) goto L_0x0013
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            if (r0 != 0) goto L_0x001a
        L_0x0013:
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r1 = -1
            r2 = -2
            r0.<init>((int) r1, (int) r2)
        L_0x001a:
            int r1 = r4.f72085d
            r0.setMarginStart(r1)
            int r1 = r4.f72085d
            r0.setMarginEnd(r1)
            r4.setLayoutParams(r0)
            com.noober.background.drawable.DrawableCreator$Builder r0 = new com.noober.background.drawable.DrawableCreator$Builder
            r0.<init>()
            r1 = 1090519040(0x41000000, float:8.0)
            int r2 = com.blankj.utilcode.util.a0.a(r1)
            float r2 = (float) r2
            com.noober.background.drawable.DrawableCreator$Builder r0 = r0.setCornersRadius(r2)
            android.content.Context r2 = r4.getContext()
            android.content.res.Resources r2 = r2.getResources()
            int r3 = com.transsnet.downloader.R$color.download_module_1
            int r2 = r2.getColor(r3)
            com.noober.background.drawable.DrawableCreator$Builder r0 = r0.setSolidColor(r2)
            android.graphics.drawable.Drawable r0 = r0.build()
            r4.setBackground(r0)
            r4.onPermissionRefresh()
            py.x0 r0 = r4.f72083b
            android.widget.TextView r0 = r0.f76692i
            com.transsnet.downloader.widget.q r2 = new com.transsnet.downloader.widget.q
            r2.<init>(r4)
            r0.setOnClickListener(r2)
            py.x0 r0 = r4.f72083b
            android.widget.TextView r0 = r0.f76690g
            com.transsnet.downloader.widget.r r2 = new com.transsnet.downloader.widget.r
            r2.<init>(r4)
            r0.setOnClickListener(r2)
            py.x0 r0 = r4.f72083b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f76685b
            java.lang.String r2 = "clPermission"
            kotlin.jvm.internal.Intrinsics.g(r0, r2)
            int r1 = com.blankj.utilcode.util.i.e(r1)
            float r1 = (float) r1
            com.transsion.baseui.util.q.c(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.widget.DownloadPathEntranceView.j():void");
    }

    /* access modifiers changed from: private */
    public static final void k(DownloadPathEntranceView downloadPathEntranceView, View view) {
        Function1 function1 = downloadPathEntranceView.f72087f;
        if (function1 != null) {
            Intrinsics.e(view);
            function1.invoke(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void l(DownloadPathEntranceView downloadPathEntranceView, View view) {
        Function1 function1;
        if (downloadPathEntranceView.f72083b.f76690g.getAlpha() == 1.0f && (function1 = downloadPathEntranceView.f72086e) != null) {
            Intrinsics.e(view);
            function1.invoke(view);
        }
    }

    public final void onPermissionDenied() {
        this.f72083b.f76690g.setAlpha(0.4f);
        Group group = this.f72083b.f76686c;
        Intrinsics.g(group, "groupPermission");
        c.k(group);
    }

    public final void onPermissionGranted() {
        a.C0299a.f(a.f27369a, this.f72082a, "onPermissionGranted", false, 4, (Object) null);
        Group group = this.f72083b.f76686c;
        Intrinsics.g(group, "groupPermission");
        c.g(group);
        this.f72083b.f76690g.setAlpha(1.0f);
    }

    public final void onPermissionRefresh() {
        if (!DownloadUtil.f2283a.D()) {
            onPermissionDenied();
        } else {
            onPermissionGranted();
        }
    }

    public final void setChangeClickCallback(Function1<? super View, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f72086e = function1;
    }

    public final void setPermissionClickCallback(Function1<? super View, Unit> function1) {
        Intrinsics.h(function1, "callback");
        this.f72087f = function1;
    }

    public final void updatePathName(String str, long j11) {
        String str2;
        int i11;
        Intrinsics.h(str, "pathName");
        String string = Utils.a().getString(R$string.sdcard_name);
        Intrinsics.g(string, "getString(...)");
        if (StringsKt.c0(str, string, false, 2, (Object) null)) {
            str = str + File.separator + b.f62524a.f();
        }
        this.f72083b.f76691h.setText(getContext().getString(R$string.download_path_title_prefix) + " " + str);
        TextView textView = this.f72083b.f76689f;
        StringBuilder sb2 = new StringBuilder();
        int i12 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
        if (i12 <= 0) {
            str2 = "0Mb";
        } else {
            str2 = oh.b.a(j11, 2);
        }
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(this.f72084c);
        textView.setText(sb2.toString());
        Resources resources = Utils.a().getResources();
        if (i12 <= 0) {
            i11 = R$color.error_50;
        } else {
            i11 = R$color.text_02;
        }
        this.f72083b.f76689f.setTextColor(resources.getColor(i11));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadPathEntranceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadPathEntranceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f72082a = "DownloadPathEntranceView";
        String string = Utils.a().getString(R$string.available);
        Intrinsics.g(string, "getString(...)");
        this.f72084c = string;
        this.f72085d = a0.a(16.0f);
        View.inflate(context, R$layout.layout_download_re_path_entrance, this);
        x0 a11 = x0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72083b = a11;
        j();
    }
}
