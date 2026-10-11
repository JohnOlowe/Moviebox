package com.transsion.wrapperad.view.cardpage;

import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.wrapperad.R$id;
import ey.c;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private List f70447a;

    /* renamed from: b  reason: collision with root package name */
    private final int f70448b;

    /* compiled from: source */
    public static final class a extends RecyclerView.b0 {

        /* renamed from: a  reason: collision with root package name */
        private final CardView f70449a;

        /* renamed from: b  reason: collision with root package name */
        private final FrameLayout f70450b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.h(view, "itemView");
            View findViewById = view.findViewById(R$id.cardView);
            Intrinsics.g(findViewById, "findViewById(...)");
            this.f70449a = (CardView) findViewById;
            View findViewById2 = view.findViewById(R$id.ad_container);
            Intrinsics.g(findViewById2, "findViewById(...)");
            this.f70450b = (FrameLayout) findViewById2;
        }

        public final Object f(f fVar) {
            Object obj;
            ViewGroup viewGroup;
            Intrinsics.h(fVar, "pageData");
            try {
                Result.Companion companion = Result.Companion;
                NativeCardPageAdHelper c11 = fVar.c();
                if (c11 != null) {
                    c11.w(fVar);
                }
                ViewParent parent = fVar.d().getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(fVar.d());
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                fVar.d().setAlpha(0.0f);
                fVar.d().setScaleX(1.05f);
                this.f70450b.addView(fVar.d(), layoutParams);
                fVar.d().animate().alpha(1.0f).scaleX(1.0f).setDuration(600).setListener((Animator.AnimatorListener) null).start();
                NativeCardPageAdHelper c12 = fVar.c();
                if (c12 != null) {
                    c12.s(fVar);
                }
                obj = Result.m1constructorimpl(Boolean.TRUE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m4exceptionOrNullimpl(obj);
            return obj;
        }

        public final FrameLayout g() {
            return this.f70450b;
        }

        public final CardView h() {
            return this.f70449a;
        }
    }

    public e(List list, int i11) {
        Intrinsics.h(list, "pageItemDataList");
        this.f70447a = list;
        this.f70448b = i11;
    }

    /* renamed from: g */
    public void onBindViewHolder(a aVar, int i11) {
        Intrinsics.h(aVar, "holder");
        aVar.h().getLayoutParams().width = this.f70448b;
    }

    public int getItemCount() {
        if (this.f70447a.isEmpty()) {
            return 0;
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: h */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        c c11 = c.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.g(c11, "inflate(...)");
        FrameLayout b11 = c11.getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return new a(b11);
    }
}
