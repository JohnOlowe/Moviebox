package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$drawable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import ph.c;
import tj.a;
import tj.c;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ!\u0010#\u001a\u00020\r2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsnet/downloader/widget/AudioTracksTabTitleView;", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/titles/SimplePagerTitleView;", "Ltj/a;", "Landroid/content/Context;", "context", "", "title", "subTitle", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "index", "totalCount", "", "onSelected", "(II)V", "", "isSelected", "Lph/c;", "getContent", "(Z)Lph/c;", "onDeselected", "changeLocal", "()V", "resId", "setTextById", "(I)V", "setHintById", "", "srt", "setHintWithString", "(Ljava/lang/CharSequence;)V", "setTextWithString", "Lkotlin/Function0;", "action", "setTextAction", "(Lkotlin/jvm/functions/Function0;)V", "c", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "d", "getSubTitle", "Ltj/c;", "e", "Ltj/c;", "textDelegate", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AudioTracksTabTitleView extends SimplePagerTitleView implements a {

    /* renamed from: c  reason: collision with root package name */
    private final String f72060c;

    /* renamed from: d  reason: collision with root package name */
    private final String f72061d;

    /* renamed from: e  reason: collision with root package name */
    private final c f72062e = new c(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AudioTracksTabTitleView(Context context, String str, String str2) {
        super(context);
        Intrinsics.h(context, "context");
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.h(str2, "subTitle");
        this.f72060c = str;
        this.f72061d = str2;
        int a11 = a0.a(8.0f);
        setSelectedColor(b.getColor(context, R$color.main));
        setNormalColor(b.getColor(context, R$color.text_02));
        setTextSize(16.0f);
        setGravity(17);
        setTypeface(jg.a.c(context));
        setPadding(a11, 0, a11, 0);
    }

    public void changeLocal() {
        this.f72062e.changeLocal();
    }

    public final ph.c getContent(boolean z10) {
        int i11;
        int i12;
        int i13;
        if (this.f72061d.length() == 0) {
            c.a e11 = ph.c.e().e(this.f72060c);
            if (z10) {
                i13 = getSelectedColor();
            } else {
                i13 = getNormalColor();
            }
            ph.c b11 = e11.c(i13).b();
            Intrinsics.g(b11, "build(...)");
            return b11;
        }
        c.a e12 = ph.c.e().e(this.f72060c);
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        c.a f11 = e12.f(jg.a.c(context));
        if (z10) {
            i11 = getSelectedColor();
        } else {
            i11 = getNormalColor();
        }
        c.a c11 = f11.c(i11);
        String str = this.f72061d;
        c.a f12 = c11.e(" " + str).d(14).f(Typeface.create(Typeface.DEFAULT, 0));
        if (z10) {
            i12 = getSelectedColor();
        } else {
            i12 = b.getColor(Utils.a(), R$color.text_03);
        }
        ph.c b12 = f12.c(i12).b();
        Intrinsics.g(b12, "build(...)");
        return b12;
    }

    public final String getSubTitle() {
        return this.f72061d;
    }

    public final String getTitle() {
        return this.f72060c;
    }

    public void onDeselected(int i11, int i12) {
        super.onDeselected(i11, i12);
        setText(getContent(false));
        setBackgroundColor(0);
    }

    public void onSelected(int i11, int i12) {
        super.onSelected(i11, i12);
        setText(getContent(true));
        setBackgroundResource(R$drawable.bg_res_ep_tab);
    }

    public void setHintById(int i11) {
        this.f72062e.b(i11);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.f72062e.c(charSequence);
    }

    public void setLocalChangeListener(Function0<Unit> function0) {
        a.C0724a.a(this, function0);
    }

    public void setTextAction(Function0<? extends CharSequence> function0) {
        this.f72062e.e(function0);
    }

    public void setTextById(int i11) {
        this.f72062e.f(i11);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.f72062e.g(charSequence);
    }
}
