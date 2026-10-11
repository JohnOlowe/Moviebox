package com.transsion.play.detail.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.view.BLView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.play.detail.R$layout;
import j00.b;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import un.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010,¨\u00060"}, d2 = {"Lcom/transsion/play/detail/widget/PlayDetailResTabTitleView;", "Landroid/widget/FrameLayout;", "Lj00/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "index", "totalCount", "", "onSelected", "(II)V", "onDeselected", "", "leavePercent", "", "leftToRight", "onLeave", "(IIFZ)V", "enterPercent", "onEnter", "getContentLeft", "()I", "getContentTop", "getContentRight", "getContentBottom", "show", "setDotVisibility", "(Z)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "Lun/a;", "a", "Lun/a;", "viewBinding", "b", "I", "normalColor", "c", "selectedColor", "PlayDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PlayDetailResTabTitleView extends FrameLayout implements b {

    /* renamed from: a  reason: collision with root package name */
    private final a f56808a;

    /* renamed from: b  reason: collision with root package name */
    private final int f56809b;

    /* renamed from: c  reason: collision with root package name */
    private final int f56810c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PlayDetailResTabTitleView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f56808a.f63860b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) + ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public int getContentLeft() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f56808a.f63860b.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f56808a.f63860b.getText().toString(), 0);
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
            str = this.f56808a.f63860b.getText().toString();
        }
        this.f56808a.f63860b.getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    public int getContentRight() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f56808a.f63860b.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f56808a.f63860b.getText().toString(), 0);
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
            str = this.f56808a.f63860b.getText().toString();
        }
        this.f56808a.f63860b.getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f56808a.f63860b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) - ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public void onDeselected(int i11, int i12) {
        this.f56808a.f63860b.setTextColor(this.f56809b);
        this.f56808a.f63860b.setTextSize(14.0f);
        TnTextView tnTextView = this.f56808a.f63860b;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        tnTextView.setTypeface(jg.a.d(context));
    }

    public void onSelected(int i11, int i12) {
        this.f56808a.f63860b.setTextColor(this.f56810c);
        this.f56808a.f63860b.setTextSize(16.0f);
        TnTextView tnTextView = this.f56808a.f63860b;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        tnTextView.setTypeface(jg.a.a(context));
    }

    public final void setDotVisibility(boolean z10) {
        int i11;
        BLView bLView = this.f56808a.f63861c;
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
        this.f56808a.f63860b.setTextAction(new zn.a(str));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PlayDetailResTabTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PlayDetailResTabTitleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_play_detail_tab, this);
        a a11 = a.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f56808a = a11;
        a11.f63860b.setTextSize(16.0f);
        this.f56809b = androidx.core.content.b.getColor(getContext(), R$color.white_80);
        this.f56810c = androidx.core.content.b.getColor(getContext(), R$color.white);
    }

    /* access modifiers changed from: private */
    public static final CharSequence b(String str) {
        return str;
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
    }
}
