package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.view.BLView;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import j00.b;
import java.util.List;
import java.util.ListIterator;
import jg.a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import py.g1;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J%\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n¢\u0006\u0004\b%\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00104\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00106\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u0010/¨\u00067"}, d2 = {"Lcom/transsnet/downloader/widget/UGCSecondTabTitleView;", "Landroid/widget/FrameLayout;", "Lj00/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", "totalCount", "", "onSelected", "(II)V", "onDeselected", "", "leavePercent", "", "leftToRight", "onLeave", "(IIFZ)V", "enterPercent", "onEnter", "getContentLeft", "()I", "getContentTop", "getContentRight", "getContentBottom", "show", "setDotVisibility", "(Z)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "count", "position", "(Ljava/lang/String;II)V", "Lpy/g1;", "a", "Lpy/g1;", "viewBinding", "b", "I", "normalColor", "c", "selectedStartColor", "d", "selectedCenterColor", "e", "selectedEndColor", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCSecondTabTitleView extends FrameLayout implements b {

    /* renamed from: a  reason: collision with root package name */
    private final g1 f72131a;

    /* renamed from: b  reason: collision with root package name */
    private final int f72132b;

    /* renamed from: c  reason: collision with root package name */
    private final int f72133c;

    /* renamed from: d  reason: collision with root package name */
    private final int f72134d;

    /* renamed from: e  reason: collision with root package name */
    private final int f72135e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCSecondTabTitleView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final CharSequence f(UGCSecondTabTitleView uGCSecondTabTitleView, String str) {
        String string = uGCSecondTabTitleView.getContext().getString(R$string.downloading_Local_files);
        return string + str;
    }

    /* access modifiers changed from: private */
    public static final CharSequence g(UGCSecondTabTitleView uGCSecondTabTitleView, String str) {
        String string = uGCSecondTabTitleView.getContext().getString(R$string.download_transfer_tab_received);
        return string + str;
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f72131a.f76452b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) + ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public int getContentLeft() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f72131a.f76452b.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f72131a.f76452b.getText().toString(), 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            list = CollectionsKt.K0(split, listIterator.nextIndex() + 1);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            list = CollectionsKt.l();
            str = "";
            for (String str2 : (String[]) list.toArray(new String[0])) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = this.f72131a.f76452b.getText().toString();
        }
        this.f72131a.f76452b.getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    public int getContentRight() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f72131a.f76452b.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f72131a.f76452b.getText().toString(), 0);
            if (!split.isEmpty()) {
                ListIterator<String> listIterator = split.listIterator(split.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            list = CollectionsKt.K0(split, listIterator.nextIndex() + 1);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            list = CollectionsKt.l();
            str = "";
            for (String str2 : (String[]) list.toArray(new String[0])) {
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = this.f72131a.f76452b.getText().toString();
        }
        this.f72131a.f76452b.getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f72131a.f76452b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) - ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public void onDeselected(int i11, int i12) {
        GradientTextView gradientTextView = this.f72131a.f76452b;
        int i13 = this.f72132b;
        gradientTextView.setGradientColors(i13, i13, i13);
        gradientTextView.setBackgroundResource(R$color.transparent);
        Context context = gradientTextView.getContext();
        Intrinsics.g(context, "getContext(...)");
        gradientTextView.setTypeface(a.d(context));
    }

    public void onSelected(int i11, int i12) {
        GradientTextView gradientTextView = this.f72131a.f76452b;
        gradientTextView.setGradientColors(this.f72133c, this.f72134d, this.f72135e);
        gradientTextView.setBackgroundResource(R$drawable.bg_shape_download_tab_second_selected);
        Context context = gradientTextView.getContext();
        Intrinsics.g(context, "getContext(...)");
        gradientTextView.setTypeface(a.a(context));
    }

    public final void setDotVisibility(boolean z10) {
        int i11;
        BLView bLView = this.f72131a.f76453c;
        Intrinsics.g(bLView, "vDot");
        if (z10) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        bLView.setVisibility(i11);
    }

    public final void setTitle(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        this.f72131a.f76452b.setTextAction(new v0(str));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public UGCSecondTabTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    public final void setTitle(String str, int i11, int i12) {
        String str2;
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        if (i11 > 0) {
            str2 = " " + i11;
        } else {
            str2 = "";
        }
        if (i12 == 1) {
            this.f72131a.f76452b.setTextAction(new w0(this, str2));
        } else if (i12 != 2) {
            this.f72131a.f76452b.setTextAction(new y0(str));
        } else {
            this.f72131a.f76452b.setTextAction(new x0(this, str2));
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCSecondTabTitleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_download_top_second_tab, this);
        g1 a11 = g1.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72131a = a11;
        this.f72132b = androidx.core.content.b.getColor(getContext(), R$color.white_80);
        this.f72133c = androidx.core.content.b.getColor(getContext(), R$color.brand_new_gradient_start);
        this.f72134d = androidx.core.content.b.getColor(getContext(), R$color.brand_new_gradient_center);
        this.f72135e = androidx.core.content.b.getColor(getContext(), R$color.brand_new_gradient_end);
    }

    /* access modifiers changed from: private */
    public static final CharSequence e(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public static final CharSequence h(String str) {
        return str;
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
    }
}
