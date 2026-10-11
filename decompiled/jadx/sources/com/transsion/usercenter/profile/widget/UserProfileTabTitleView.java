package com.transsion.usercenter.profile.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import com.tn.lib.widget.R$color;
import j00.b;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import tj.a;
import tj.c;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ/\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010%J!\u0010)\u001a\u00020\u000b2\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/transsion/usercenter/profile/widget/UserProfileTabTitleView;", "Lcom/noober/background/view/BLTextView;", "Lj00/b;", "Ltj/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "index", "totalCount", "", "onSelected", "(II)V", "onDeselected", "", "leavePercent", "", "leftToRight", "onLeave", "(IIFZ)V", "enterPercent", "onEnter", "getContentLeft", "()I", "getContentTop", "getContentRight", "getContentBottom", "changeLocal", "()V", "resId", "setTextById", "(I)V", "setHintById", "", "srt", "setHintWithString", "(Ljava/lang/CharSequence;)V", "setTextWithString", "Lkotlin/Function0;", "action", "setTextAction", "(Lkotlin/jvm/functions/Function0;)V", "a", "I", "selectedColor", "Ltj/c;", "b", "Ltj/c;", "textDelegate", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UserProfileTabTitleView extends BLTextView implements b, a {

    /* renamed from: a  reason: collision with root package name */
    private final int f69432a;

    /* renamed from: b  reason: collision with root package name */
    private final c f69433b = new c(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UserProfileTabTitleView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        this.f69432a = androidx.core.content.b.getColor(context, R$color.white_100);
        setTextSize(12.0f);
        setGravity(17);
        int a11 = a0.a(12.0f);
        int a12 = a0.a(6.0f);
        setPadding(a11, a12, a11, a12);
    }

    public void changeLocal() {
        this.f69433b.changeLocal();
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) (((float) (getHeight() / 2)) + ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public int getContentLeft() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(getText().toString(), 0);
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
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    public int getContentRight() {
        String str;
        List list;
        Rect rect = new Rect();
        if (StringsKt.c0(getText().toString(), "\n", false, 2, (Object) null)) {
            List<String> split = new Regex("\\n").split(getText().toString(), 0);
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
            str = getText().toString();
        }
        getPaint().getTextBounds(str, 0, str.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) (((float) (getHeight() / 2)) - ((fontMetrics.bottom - fontMetrics.top) / ((float) 2)));
    }

    public void onDeselected(int i11, int i12) {
        getPaint().setFakeBoldText(false);
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        setTypeface(jg.a.d(context));
        setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.transparent)).build());
        setTextColor(androidx.core.content.b.getColor(getContext(), R$color.white_80));
    }

    public void onSelected(int i11, int i12) {
        getPaint().setFakeBoldText(true);
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        setTypeface(jg.a.a(context));
        setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(100.0f)).setSolidColor(getContext().getResources().getColor(R$color.white_10)).build());
        setTextColor(this.f69432a);
    }

    public void setHintById(int i11) {
        this.f69433b.b(i11);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.f69433b.c(charSequence);
    }

    public void setLocalChangeListener(Function0<Unit> function0) {
        a.C0724a.a(this, function0);
    }

    public void setTextAction(Function0<? extends CharSequence> function0) {
        this.f69433b.e(function0);
    }

    public void setTextById(int i11) {
        this.f69433b.f(i11);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.f69433b.g(charSequence);
    }

    public void onEnter(int i11, int i12, float f11, boolean z10) {
    }

    public void onLeave(int i11, int i12, float f11, boolean z10) {
    }
}
