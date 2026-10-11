package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.text.TextPaint;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import tj.a;
import tj.c;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001b\u001a\u00020\n2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTVTabTitleView;", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/titles/SimplePagerTitleView;", "Ltj/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "index", "totalCount", "", "onSelected", "(II)V", "onDeselected", "changeLocal", "()V", "resId", "setTextById", "(I)V", "setHintById", "", "srt", "setHintWithString", "(Ljava/lang/CharSequence;)V", "setTextWithString", "Lkotlin/Function0;", "action", "setTextAction", "(Lkotlin/jvm/functions/Function0;)V", "c", "I", "mPadding", "Ltj/c;", "d", "Ltj/c;", "textDelegate", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVTabTitleView extends SimplePagerTitleView implements a {

    /* renamed from: c  reason: collision with root package name */
    private int f58167c = a0.a(12.0f);

    /* renamed from: d  reason: collision with root package name */
    private final c f58168d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVTabTitleView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        setNormalColor(b.getColor(context, R$color.text_02));
        setSelectedColor(b.getColor(context, R$color.text_01));
        setTextSize(16.0f);
        setGravity(17);
        int i11 = this.f58167c;
        setPadding(i11, 0, i11, 0);
        this.f58168d = new c(this);
    }

    public void changeLocal() {
        this.f58168d.changeLocal();
    }

    public void onDeselected(int i11, int i12) {
        super.onDeselected(i11, i12);
        getPaint().setFakeBoldText(true);
        TextPaint paint = getPaint();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        paint.setTypeface(jg.a.d(context));
        int i13 = this.f58167c;
        setPadding(i13, 0, i13, 0);
    }

    public void onSelected(int i11, int i12) {
        super.onSelected(i11, i12);
        getPaint().setFakeBoldText(true);
        TextPaint paint = getPaint();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        paint.setTypeface(jg.a.a(context));
        int i13 = this.f58167c;
        setPadding(i13 - 1, 0, i13 - 1, 0);
    }

    public void setHintById(int i11) {
        this.f58168d.b(i11);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.f58168d.c(charSequence);
    }

    public void setLocalChangeListener(Function0<Unit> function0) {
        a.C0724a.a(this, function0);
    }

    public void setTextAction(Function0<? extends CharSequence> function0) {
        this.f58168d.e(function0);
    }

    public void setTextById(int i11) {
        this.f58168d.f(i11);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.f58168d.g(charSequence);
    }
}
