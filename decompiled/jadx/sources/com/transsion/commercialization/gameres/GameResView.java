package com.transsion.commercialization.gameres;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLConstraintLayout;
import com.tn.lib.widget.R$color;
import com.transsion.commercialization.R$layout;
import ej.f;
import java.util.LinkedHashMap;
import java.util.Map;
import kk.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ok.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168\u0004X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010!\u001a\u00020\u00128\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0015R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/transsion/commercialization/gameres/GameResView;", "Lcom/noober/background/view/BLConstraintLayout;", "Lok/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lmk/a;", "info", "", "setContent", "(Lmk/a;)V", "", "style", "setPageStyle", "(Ljava/lang/String;)V", "Lkk/j;", "a", "Lkk/j;", "getViewBinding", "()Lkk/j;", "viewBinding", "b", "Ljava/lang/String;", "getGamePageStyle", "()Ljava/lang/String;", "setGamePageStyle", "gamePageStyle", "c", "Lmk/a;", "infoData", "", "d", "Ljava/util/Map;", "pageStyleBrowsedMap", "Commercialization_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class GameResView extends BLConstraintLayout implements a {

    /* renamed from: a  reason: collision with root package name */
    private final j f52962a;

    /* renamed from: b  reason: collision with root package name */
    private String f52963b = "detail";

    /* renamed from: c  reason: collision with root package name */
    private mk.a f52964c;

    /* renamed from: d  reason: collision with root package name */
    private final Map f52965d = new LinkedHashMap();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameResView(Context context) {
        super(context);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_game_resource, this);
        j a11 = j.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f52962a = a11;
        setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.module_04)).build());
    }

    /* access modifiers changed from: protected */
    public final String getGamePageStyle() {
        return this.f52963b;
    }

    /* access modifiers changed from: protected */
    public final j getViewBinding() {
        return this.f52962a;
    }

    public void setContent(mk.a aVar) {
        Intrinsics.h(aVar, "info");
        this.f52964c = aVar;
        f.a aVar2 = f.f61182a;
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        f.b m11 = aVar2.m(context).g(aVar.c()).m(a0.a(48.0f));
        ShapeableImageView shapeableImageView = this.f52962a.f62376b;
        Intrinsics.g(shapeableImageView, "ivCover");
        m11.d(shapeableImageView);
        this.f52962a.f62382h.setText(aVar.d());
        this.f52962a.f62381g.setText(aVar.f());
        this.f52962a.f62380f.setText(aVar.e());
        this.f52962a.f62378d.setText(aVar.b());
    }

    /* access modifiers changed from: protected */
    public final void setGamePageStyle(String str) {
        Intrinsics.h(str, "<set-?>");
        this.f52963b = str;
    }

    public void setPageStyle(String str) {
        Intrinsics.h(str, TtmlNode.TAG_STYLE);
        this.f52963b = str;
        if (Intrinsics.c(str, "fullscreen")) {
            setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.black_50)).build());
            this.f52962a.f62382h.setTextColor(getContext().getResources().getColor(R$color.white));
            int color = getContext().getResources().getColor(R$color.white_60);
            this.f52962a.f62381g.setTextColor(color);
            this.f52962a.f62380f.setTextColor(color);
            this.f52962a.f62378d.setTextColor(color);
            this.f52962a.f62383i.setBackgroundColor(color);
        } else if (Intrinsics.c(str, "detail")) {
            setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.module_04)).build());
            this.f52962a.f62382h.setTextColor(getContext().getResources().getColor(R$color.text_01));
            int color2 = getContext().getResources().getColor(R$color.text_01);
            this.f52962a.f62381g.setTextColor(color2);
            this.f52962a.f62380f.setTextColor(color2);
            this.f52962a.f62378d.setTextColor(color2);
            this.f52962a.f62383i.setBackgroundColor(color2);
        }
        if (!this.f52965d.containsKey(str)) {
            this.f52965d.put(str, "");
            mk.a aVar = this.f52964c;
            if (aVar != null) {
                nk.a.f62800a.c(aVar, str);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameResView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_game_resource, this);
        j a11 = j.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f52962a = a11;
        setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.module_04)).build());
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GameResView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(getContext(), R$layout.view_game_resource, this);
        j a11 = j.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f52962a = a11;
        setBackground(new DrawableCreator.Builder().setCornersRadius((float) a0.a(8.0f)).setSolidColor(getContext().getResources().getColor(R$color.module_04)).build());
    }
}
