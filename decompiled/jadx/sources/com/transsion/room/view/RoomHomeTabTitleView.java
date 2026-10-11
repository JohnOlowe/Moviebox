package com.transsion.room.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import bq.e0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.noober.background.view.BLView;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.gslb.Utils;
import com.transsion.moviedetailapi.bean.RoomTabBadge;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.room.R$layout;
import j00.b;
import java.util.List;
import java.util.ListIterator;
import jg.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 42\u00020\u00012\u00020\u0002:\u0001+B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J/\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010.R\u0014\u00101\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/transsion/room/view/RoomHomeTabTitleView;", "Landroid/widget/FrameLayout;", "Lj00/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "()V", "index", "totalCount", "onSelected", "(II)V", "onDeselected", "", "leavePercent", "", "leftToRight", "onLeave", "(IIFZ)V", "enterPercent", "onEnter", "getContentLeft", "()I", "getContentTop", "getContentRight", "getContentBottom", "Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "tabItem", "setBadge", "(Lcom/transsion/moviedetailapi/bean/RoomTabItem;)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "Lbq/e0;", "a", "Lbq/e0;", "viewBinding", "I", "normalColor", "c", "selectedColor", "d", "Lcom/transsion/moviedetailapi/bean/RoomTabItem;", "Companion", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RoomHomeTabTitleView extends FrameLayout implements b {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String KEY_TAB_BADGE = "key_tab_badge_";

    /* renamed from: a  reason: collision with root package name */
    private final e0 f60663a;

    /* renamed from: b  reason: collision with root package name */
    private final int f60664b;

    /* renamed from: c  reason: collision with root package name */
    private final int f60665c;

    /* renamed from: d  reason: collision with root package name */
    private RoomTabItem f60666d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public RoomHomeTabTitleView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void b() {
        BLTextView bLTextView = this.f60663a.f50483b;
        Intrinsics.g(bLTextView, "tvBadge");
        c.g(bLTextView);
        BLView bLView = this.f60663a.f50485d;
        Intrinsics.g(bLView, "vBadge");
        c.g(bLView);
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f60663a.f50484c.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) + ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public int getContentLeft() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f60663a.f50484c.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f60663a.f50484c.getText().toString(), 0);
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
                Intrinsics.e(str2);
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = this.f60663a.f50484c.getText().toString();
        }
        this.f60663a.f50484c.getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    public int getContentRight() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(this.f60663a.f50484c.getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(this.f60663a.f50484c.getText().toString(), 0);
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
                Intrinsics.e(str2);
                if (str2.length() > str.length()) {
                    str = str2;
                }
            }
        } else {
            str = this.f60663a.f50484c.getText().toString();
        }
        this.f60663a.f50484c.getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f60663a.f50484c.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        return (int) (((float) (getHeight() / 2)) - ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public void onDeselected(int i11, int i12) {
        this.f60663a.f50484c.setTextColor(this.f60664b);
        this.f60663a.f50484c.setTextSize(16.0f);
        TnTextView tnTextView = this.f60663a.f50484c;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        tnTextView.setTypeface(jg.a.d(context));
    }

    public void onSelected(int i11, int i12) {
        this.f60663a.f50484c.setTextColor(this.f60665c);
        this.f60663a.f50484c.setTextSize(18.0f);
        TnTextView tnTextView = this.f60663a.f50484c;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        tnTextView.setTypeface(jg.a.a(context));
        b();
        RoomTabItem roomTabItem = this.f60666d;
        if (roomTabItem != null) {
            MMKV b11 = com.transsion.baselib.report.launch.b.f1681a.b();
            String tabId = roomTabItem.getTabId();
            int hashCode = roomTabItem.getBadgeJsonStr().hashCode();
            b11.putBoolean("key_tab_badge__" + tabId + "_" + hashCode, true);
        }
    }

    public final void setBadge(RoomTabItem roomTabItem) {
        String bgHue;
        String bgHue2;
        if (roomTabItem != null) {
            RoomTabBadge badge = roomTabItem.getBadge();
            if (badge != null) {
                MMKV b11 = com.transsion.baselib.report.launch.b.f1681a.b();
                String tabId = roomTabItem.getTabId();
                int hashCode = roomTabItem.getBadgeJsonStr().hashCode();
                if (!b11.getBoolean("key_tab_badge__" + tabId + "_" + hashCode, false)) {
                    this.f60666d = roomTabItem;
                    String text = badge.getText();
                    if (text == null || text.length() == 0) {
                        BLTextView bLTextView = this.f60663a.f50483b;
                        Intrinsics.g(bLTextView, "tvBadge");
                        c.g(bLTextView);
                        BLView bLView = this.f60663a.f50485d;
                        Intrinsics.g(bLView, "vBadge");
                        c.k(bLView);
                        String bgHue3 = badge.getBgHue();
                        if (bgHue3 != null && bgHue3.length() != 0 && (bgHue = badge.getBgHue()) != null && StringsKt.W(bgHue, Utils.SEPARATOR, false, 2, (Object) null)) {
                            this.f60663a.f50485d.setBackground(new DrawableCreator.Builder().setCornersRadius((float) dk.a.b(3)).setSolidColor(Color.parseColor(badge.getBgHue())).build());
                            return;
                        }
                        return;
                    }
                    BLTextView bLTextView2 = this.f60663a.f50483b;
                    Intrinsics.g(bLTextView2, "tvBadge");
                    c.k(bLTextView2);
                    BLView bLView2 = this.f60663a.f50485d;
                    Intrinsics.g(bLView2, "vBadge");
                    c.g(bLView2);
                    this.f60663a.f50483b.setText(badge.getText());
                    this.f60663a.f50483b.setText(badge.getText());
                    String bgHue4 = badge.getBgHue();
                    if (bgHue4 != null && bgHue4.length() != 0 && (bgHue2 = badge.getBgHue()) != null && StringsKt.W(bgHue2, Utils.SEPARATOR, false, 2, (Object) null)) {
                        this.f60663a.f50483b.setBackground(new DrawableCreator.Builder().setCornersRadius(0.0f, (float) dk.a.b(3), (float) dk.a.b(3), (float) dk.a.b(3)).setSolidColor(Color.parseColor(badge.getBgHue())).build());
                        return;
                    }
                    return;
                }
                return;
            }
            b();
        }
    }

    public final void setTitle(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        this.f60663a.f50484c.setTextAction(new b(str));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public RoomHomeTabTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomHomeTabTitleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.room_view_top_tab_item_view, this);
        e0 a11 = e0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f60663a = a11;
        this.f60664b = androidx.core.content.b.getColor(getContext(), R$color.white_80);
        this.f60665c = androidx.core.content.b.getColor(getContext(), R$color.text_01);
        a11.f50484c.setTextSize(18.0f);
        setPadding(0, 0, 0, 0);
        TnTextView tnTextView = a11.f50484c;
        Context context2 = getContext();
        Intrinsics.g(context2, "getContext(...)");
        tnTextView.setTypeface(jg.a.a(context2));
    }

    /* access modifiers changed from: private */
    public static final CharSequence c(String str) {
        return str;
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
    }
}
