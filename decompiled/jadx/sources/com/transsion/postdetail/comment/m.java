package com.transsion.postdetail.comment;

import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.util.Linkify;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.h;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.GalleryActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import uh.b;

/* compiled from: source */
public final class m implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    private final SocialStatus f57637a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f57638b;

    /* renamed from: c  reason: collision with root package name */
    private AppCompatEditText f57639c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f57640d;

    /* renamed from: e  reason: collision with root package name */
    private TextView f57641e;

    /* renamed from: f  reason: collision with root package name */
    private View f57642f;

    /* renamed from: g  reason: collision with root package name */
    private View f57643g;

    /* renamed from: h  reason: collision with root package name */
    private ProgressBar f57644h;

    /* renamed from: i  reason: collision with root package name */
    private LinearLayoutCompat f57645i;

    /* renamed from: j  reason: collision with root package name */
    private AppCompatTextView f57646j;

    /* renamed from: k  reason: collision with root package name */
    private AppCompatTextView f57647k;

    /* renamed from: l  reason: collision with root package name */
    private AppCompatTextView f57648l;

    /* renamed from: m  reason: collision with root package name */
    private AppCompatImageView f57649m;

    /* renamed from: n  reason: collision with root package name */
    private ShapeableImageView f57650n;

    /* renamed from: o  reason: collision with root package name */
    private ShapeableImageView f57651o;

    /* renamed from: p  reason: collision with root package name */
    private AppCompatImageView f57652p;

    /* renamed from: q  reason: collision with root package name */
    private ro.a f57653q;

    /* renamed from: r  reason: collision with root package name */
    private List f57654r;

    /* renamed from: s  reason: collision with root package name */
    private final InputFilter.LengthFilter f57655s;

    /* compiled from: source */
    public static final class a extends InputFilter.LengthFilter {
        a() {
            super(300);
        }

        public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
            if (charSequence != null) {
                try {
                    charSequence.length();
                } catch (Exception unused) {
                }
            }
            if (spanned != null) {
                spanned.length();
            }
            return charSequence;
        }
    }

    public m() {
        this((View) null, (Dialog) null, (SocialStatus) null, false, 15, (DefaultConstructorMarker) null);
    }

    private final void A(int i11) {
        D(i11);
        C(i11);
    }

    private final void C(int i11) {
        TextView textView = this.f57640d;
        if (textView != null) {
            if (!this.f57638b || i11 < 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                int q11 = q();
                textView.setText(new SpannableStringBuilder(i11 + "/" + q11));
            }
        }
        if (i11 > q()) {
            b.f35468a.d(R$string.comment_max_tips);
        }
    }

    private final void D(int i11) {
        View view = this.f57642f;
        if (view != null) {
            boolean z10 = true;
            if ((1 > i11 || i11 > q()) && this.f57654r.isEmpty()) {
                z10 = false;
            }
            if (view.isEnabled() != z10) {
                view.setEnabled(z10);
            }
        }
    }

    private final i0 e() {
        ro.a aVar = this.f57653q;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    private final void f() {
        int i11;
        Editable text;
        CharSequence n12;
        ShapeableImageView shapeableImageView = this.f57651o;
        if (shapeableImageView != null) {
            shapeableImageView.setVisibility(8);
        }
        this.f57654r.clear();
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText == null || (text = appCompatEditText.getText()) == null || (n12 = StringsKt.n1(text)) == null) {
            i11 = 0;
        } else {
            i11 = n12.length();
        }
        D(i11);
    }

    /* access modifiers changed from: private */
    public static final void l(m mVar, View view) {
        Editable editable;
        AppCompatEditText appCompatEditText = mVar.f57639c;
        if (appCompatEditText != null) {
            editable = appCompatEditText.getText();
        } else {
            editable = null;
        }
        mVar.r(editable);
    }

    /* access modifiers changed from: private */
    public static final void m(m mVar, View view) {
        mVar.s();
    }

    /* access modifiers changed from: private */
    public static final void n(m mVar, View view) {
        mVar.f();
    }

    /* access modifiers changed from: private */
    public static final void o(m mVar, View view) {
        n.f59343b.a().f(mVar.f57654r);
        GalleryActivity.a aVar = GalleryActivity.f59368f;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        aVar.a(a11, mVar.f57654r, 0, 4, 1);
    }

    private final void p(boolean z10) {
        if (z10) {
            LinearLayoutCompat linearLayoutCompat = this.f57645i;
            if (linearLayoutCompat != null) {
                c.g(linearLayoutCompat);
            }
            AppCompatTextView appCompatTextView = this.f57646j;
            if (appCompatTextView != null) {
                c.g(appCompatTextView);
            }
            AppCompatTextView appCompatTextView2 = this.f57648l;
            if (appCompatTextView2 != null) {
                c.g(appCompatTextView2);
            }
            AppCompatImageView appCompatImageView = this.f57649m;
            if (appCompatImageView != null) {
                c.g(appCompatImageView);
            }
            AppCompatEditText appCompatEditText = this.f57639c;
            if (appCompatEditText != null) {
                c.k(appCompatEditText);
                return;
            }
            return;
        }
        LinearLayoutCompat linearLayoutCompat2 = this.f57645i;
        if (linearLayoutCompat2 != null) {
            c.j(linearLayoutCompat2, this.f57637a.getShowTint());
        }
        AppCompatTextView appCompatTextView3 = this.f57646j;
        if (appCompatTextView3 != null) {
            c.j(appCompatTextView3, this.f57637a.getShowLike());
        }
        AppCompatTextView appCompatTextView4 = this.f57648l;
        if (appCompatTextView4 != null) {
            c.j(appCompatTextView4, this.f57637a.getShowShare());
        }
        AppCompatImageView appCompatImageView2 = this.f57649m;
        if (appCompatImageView2 != null) {
            c.j(appCompatImageView2, this.f57637a.getShowDownload());
        }
        AppCompatEditText appCompatEditText2 = this.f57639c;
        if (appCompatEditText2 != null) {
            c.g(appCompatEditText2);
        }
    }

    private final int q() {
        ro.a aVar = this.f57653q;
        if (aVar != null) {
            return aVar.c();
        }
        return 10;
    }

    private final void r(Editable editable) {
        CommentBean commentBean;
        i0 e11 = e();
        if (e11 != null) {
            ro.a aVar = this.f57653q;
            if (aVar != null) {
                commentBean = aVar.d();
            } else {
                commentBean = null;
            }
            e11.S(editable, commentBean);
        }
    }

    private final void s() {
        i0 e11 = e();
        if (e11 != null) {
            e11.E();
        }
    }

    public final void B() {
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            appCompatEditText.setMaxEms(q() * 2);
        }
    }

    public void afterTextChanged(Editable editable) {
        int i11;
        i0 e11 = e();
        if (e11 != null) {
            e11.afterTextChanged(editable);
        }
        TextView textView = this.f57641e;
        int i12 = 0;
        if (textView != null) {
            if (editable == null || editable.length() == 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
        }
        if (editable != null) {
            i12 = editable.length();
        }
        if (i12 >= 295) {
            TextView textView2 = this.f57640d;
            if (textView2 != null) {
                textView2.setTextColor(h.a(R$color.error_50));
                return;
            }
            return;
        }
        TextView textView3 = this.f57640d;
        if (textView3 != null) {
            textView3.setTextColor(h.a(R$color.text_02));
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        i0 e11 = e();
        if (e11 != null) {
            e11.beforeTextChanged(charSequence, i11, i12, i13);
        }
    }

    public final void g() {
        ProgressBar progressBar = this.f57644h;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View view = this.f57642f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final Editable h() {
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            return appCompatEditText.getText();
        }
        return null;
    }

    public final CommentBean i() {
        ro.a aVar = this.f57653q;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public final List j() {
        return this.f57654r;
    }

    public final void k(ro.a aVar) {
        CommentBean commentBean;
        Editable b11;
        CommentBean d11;
        this.f57653q = aVar;
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            appCompatEditText.addTextChangedListener(this);
            ro.a aVar2 = this.f57653q;
            if (aVar2 != null) {
                commentBean = aVar2.d();
            } else {
                commentBean = null;
            }
            if (commentBean == null) {
                appCompatEditText.setText("");
                appCompatEditText.setSelection(0);
                A(0);
                AppCompatEditText appCompatEditText2 = this.f57639c;
                if (appCompatEditText2 != null) {
                    appCompatEditText2.setHint(appCompatEditText.getContext().getString(R$string.comment_hint_add));
                }
            }
            ro.a aVar3 = this.f57653q;
            if (!(aVar3 == null || (d11 = aVar3.d()) == null)) {
                appCompatEditText.setText("");
                appCompatEditText.setSelection(0);
                A(0);
                AppCompatEditText appCompatEditText3 = this.f57639c;
                if (appCompatEditText3 != null) {
                    appCompatEditText3.setHint(appCompatEditText.getContext().getString(R$string.comment_reply_to, new Object[]{d11.getNickName()}));
                }
            }
            ro.a aVar4 = this.f57653q;
            if (!(aVar4 == null || (b11 = aVar4.b()) == null)) {
                appCompatEditText.setText(b11);
                appCompatEditText.setSelection(b11.length());
                A(b11.length());
            }
            appCompatEditText.setMaxEms(q() * 2);
            if (this.f57638b) {
                appCompatEditText.requestFocus();
                appCompatEditText.setCursorVisible(true);
                if (Build.VERSION.SDK_INT >= 29) {
                    appCompatEditText.setTextCursorDrawable(androidx.core.content.b.getDrawable(appCompatEditText.getContext(), R$drawable.comment_edit_cursor));
                }
            }
            InputFilter[] filters = appCompatEditText.getFilters();
            Intrinsics.g(filters, "getFilters(...)");
            List O0 = ArraysKt.O0(filters);
            O0.add(0, this.f57655s);
            appCompatEditText.setFilters((InputFilter[]) O0.toArray(new InputFilter[0]));
        }
        View view = this.f57642f;
        if (view != null) {
            view.setOnClickListener(new i(this));
        }
        ShapeableImageView shapeableImageView = this.f57650n;
        if (shapeableImageView != null) {
            shapeableImageView.setOnClickListener(new j(this));
        }
        AppCompatImageView appCompatImageView = this.f57652p;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new k(this));
        }
        ShapeableImageView shapeableImageView2 = this.f57651o;
        if (shapeableImageView2 != null) {
            shapeableImageView2.setOnClickListener(new l(this));
        }
    }

    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = 0;
        if (charSequence != null) {
            i14 = charSequence.length();
        } else {
            i14 = 0;
        }
        A(i14);
        if (this.f57638b) {
            i0 e11 = e();
            if (e11 != null) {
                e11.onTextChanged(charSequence, i11, i12, i13);
            }
        } else {
            View view = this.f57642f;
            if (view != null) {
                if (charSequence != null) {
                    i15 = charSequence.length();
                } else {
                    i15 = 0;
                }
                if (i15 <= 0) {
                    i16 = 8;
                }
                view.setVisibility(i16);
            }
        }
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            Linkify.addLinks(appCompatEditText, 1);
        }
    }

    public final void t() {
        x("");
        ro.a aVar = this.f57653q;
        if (aVar != null) {
            aVar.e();
        }
        p(false);
    }

    public final void u() {
        this.f57654r.clear();
        ShapeableImageView shapeableImageView = this.f57651o;
        if (shapeableImageView != null) {
            shapeableImageView.setVisibility(8);
        }
    }

    public final void v(CommentBean commentBean) {
        ro.a aVar = this.f57653q;
        if (aVar != null) {
            aVar.i(commentBean);
        }
    }

    public final void w(PhotoEntity photoEntity) {
        Editable text;
        CharSequence n12;
        Intrinsics.h(photoEntity, "photoEntity");
        ShapeableImageView shapeableImageView = this.f57651o;
        if (shapeableImageView != null) {
            int i11 = 0;
            shapeableImageView.setVisibility(0);
            this.f57654r.add(photoEntity);
            RequestManager with = Glide.with((View) shapeableImageView);
            String localPath = photoEntity.getLocalPath();
            if (localPath == null) {
                localPath = "";
            }
            RequestBuilder<Drawable> load = with.load(new File(localPath));
            ShapeableImageView shapeableImageView2 = this.f57651o;
            Intrinsics.e(shapeableImageView2);
            load.into((ImageView) shapeableImageView2);
            AppCompatEditText appCompatEditText = this.f57639c;
            if (!(appCompatEditText == null || (text = appCompatEditText.getText()) == null || (n12 = StringsKt.n1(text)) == null)) {
                i11 = n12.length();
            }
            D(i11);
        }
    }

    public final void x(CharSequence charSequence) {
        AppCompatEditText appCompatEditText;
        if (!this.f57638b && (appCompatEditText = this.f57639c) != null) {
            appCompatEditText.setText(charSequence);
        }
    }

    public final void y() {
        ProgressBar progressBar = this.f57644h;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        View view = this.f57642f;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public final void z() {
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            appCompatEditText.removeTextChangedListener(this);
        }
        View view = this.f57642f;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public m(View view, Dialog dialog, SocialStatus socialStatus, boolean z10) {
        View view2;
        Intrinsics.h(socialStatus, "socialStatus");
        this.f57637a = socialStatus;
        this.f57638b = z10;
        this.f57654r = new ArrayList();
        if (view != null) {
            this.f57639c = (AppCompatEditText) view.findViewById(R$id.comment_input_edit_text);
            this.f57640d = (TextView) view.findViewById(R$id.comment_input_edit_limit);
            this.f57642f = view.findViewById(R$id.comment_input_edit_post);
            this.f57643g = view.findViewById(R$id.comment_input_disable_click);
            this.f57641e = (TextView) view.findViewById(R$id.tv_hint);
            this.f57644h = (ProgressBar) view.findViewById(R$id.progress_bar);
            this.f57645i = (LinearLayoutCompat) view.findViewById(R$id.ll_tint);
            this.f57646j = (AppCompatTextView) view.findViewById(R$id.tv_like);
            this.f57647k = (AppCompatTextView) view.findViewById(R$id.tv_comment);
            this.f57648l = (AppCompatTextView) view.findViewById(R$id.tv_share);
            this.f57649m = (AppCompatImageView) view.findViewById(R$id.iv_download);
            this.f57650n = (ShapeableImageView) view.findViewById(R$id.iv_choose_image);
            this.f57651o = (ShapeableImageView) view.findViewById(R$id.iv_selected_image);
            this.f57652p = (AppCompatImageView) view.findViewById(R$id.icon_delete_image);
            p(z10);
        }
        if (dialog != null) {
            this.f57639c = (AppCompatEditText) dialog.findViewById(R$id.comment_input_edit_text);
            this.f57640d = (TextView) dialog.findViewById(R$id.comment_input_edit_limit);
            this.f57642f = dialog.findViewById(R$id.comment_input_edit_post);
            this.f57641e = (TextView) dialog.findViewById(R$id.tv_hint);
            this.f57644h = (ProgressBar) dialog.findViewById(R$id.progress_bar);
            this.f57645i = (LinearLayoutCompat) dialog.findViewById(R$id.ll_tint);
            this.f57646j = (AppCompatTextView) dialog.findViewById(R$id.tv_like);
            this.f57647k = (AppCompatTextView) dialog.findViewById(R$id.tv_comment);
            this.f57648l = (AppCompatTextView) dialog.findViewById(R$id.tv_share);
            this.f57649m = (AppCompatImageView) dialog.findViewById(R$id.iv_download);
            this.f57650n = (ShapeableImageView) dialog.findViewById(R$id.iv_choose_image);
            this.f57651o = (ShapeableImageView) dialog.findViewById(R$id.iv_selected_image);
            this.f57652p = (AppCompatImageView) dialog.findViewById(R$id.icon_delete_image);
            p(z10);
        }
        AppCompatEditText appCompatEditText = this.f57639c;
        if (appCompatEditText != null) {
            appCompatEditText.setEnabled(z10);
            appCompatEditText.setSingleLine(!z10);
            appCompatEditText.setClickable(!z10);
            if (appCompatEditText.isEnabled()) {
                appCompatEditText.setMaxLines(4);
            }
        }
        if (z10) {
            TextView textView = this.f57640d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = this.f57640d;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        if (z10 && (view2 = this.f57642f) != null) {
            view2.setVisibility(0);
        }
        this.f57655s = new a();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(View view, Dialog dialog, SocialStatus socialStatus, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : view, (i11 & 2) != 0 ? null : dialog, (i11 & 4) != 0 ? new SocialStatus(true, true, true, true) : socialStatus, (i11 & 8) != 0 ? false : z10);
    }
}
