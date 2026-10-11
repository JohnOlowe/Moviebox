package com.transsion.postdetail.comment;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.w;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g extends w {

    /* renamed from: a  reason: collision with root package name */
    private m f57629a;

    /* renamed from: b  reason: collision with root package name */
    private ro.a f57630b;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Context f57631a;

        /* renamed from: b  reason: collision with root package name */
        private ro.a f57632b = new ro.a();

        public a(Context context) {
            Intrinsics.h(context, "context");
            this.f57631a = context;
        }

        public final g a() {
            g gVar = new g(this.f57631a, (DefaultConstructorMarker) null);
            gVar.k(this.f57632b);
            return gVar;
        }

        public final a b(Editable editable) {
            ro.a aVar = this.f57632b;
            if (aVar != null) {
                aVar.g(editable);
            }
            return this;
        }

        public final a c(i0 i0Var) {
            ro.a aVar = this.f57632b;
            if (aVar != null) {
                aVar.f(i0Var);
            }
            return this;
        }

        public final a d(int i11) {
            ro.a aVar = this.f57632b;
            if (aVar != null) {
                aVar.h(i11);
            }
            return this;
        }

        public final a e(CommentBean commentBean) {
            ro.a aVar = this.f57632b;
            if (aVar != null) {
                aVar.i(commentBean);
            }
            return this;
        }
    }

    public /* synthetic */ g(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void i() {
        m mVar = this.f57629a;
        if (mVar != null) {
            mVar.k(this.f57630b);
        }
        m mVar2 = this.f57629a;
        if (mVar2 != null) {
            mVar2.B();
        }
    }

    private final void m() {
        m mVar = this.f57629a;
        if (mVar != null) {
            mVar.z();
        }
    }

    public final void f() {
        m mVar = this.f57629a;
        if (mVar != null) {
            mVar.g();
        }
    }

    public final ro.a g() {
        return this.f57630b;
    }

    public final m h() {
        return this.f57629a;
    }

    public final void j(Editable editable) {
        ro.a aVar = this.f57630b;
        if (aVar != null) {
            aVar.g(editable);
        }
    }

    public final void k(ro.a aVar) {
        this.f57630b = aVar;
    }

    public final void l() {
        m mVar = this.f57629a;
        if (mVar != null) {
            mVar.y();
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        i();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        m();
    }

    private g(Context context) {
        super(context, R$style.CommentEditInputDialogTheme);
        setContentView(R$layout.dialog_comment_input_edit);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                if (attributes.width != -1) {
                    attributes.width = -1;
                }
                if (attributes.height != -2) {
                    attributes.height = -2;
                }
                window.setAttributes(attributes);
                window.setSoftInputMode(4);
            }
        }
        this.f57629a = new m((View) null, this, (SocialStatus) null, true, 5, (DefaultConstructorMarker) null);
    }
}
