/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.util.Linkify;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.comment.SocialStatus;
import com.transsion.postdetail.comment.h;
import com.transsion.postdetail.comment.i;
import com.transsion.postdetail.comment.i0;
import com.transsion.postdetail.comment.j;
import com.transsion.postdetail.comment.k;
import com.transsion.postdetail.comment.l;
import com.transsion.postdetail.comment.m$a;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.n;
import com.transsion.publish.ui.GalleryActivity;
import com.transsion.publish.ui.GalleryActivity$a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ro.a;
import uh.b$a;

public final class m
implements TextWatcher {
    private final SocialStatus a;
    private final boolean b;
    private AppCompatEditText c;
    private TextView d;
    private TextView e;
    private View f;
    private View g;
    private ProgressBar h;
    private LinearLayoutCompat i;
    private AppCompatTextView j;
    private AppCompatTextView k;
    private AppCompatTextView l;
    private AppCompatImageView m;
    private ShapeableImageView n;
    private ShapeableImageView o;
    private AppCompatImageView p;
    private a q;
    private List r;
    private final InputFilter.LengthFilter s;

    public m() {
        this(null, null, null, false, 15, null);
    }

    public m(View object, Dialog callback, SocialStatus object2, boolean bl) {
        int n8;
        int n9;
        String string2 = "socialStatus";
        Intrinsics.h(object2, string2);
        this.a = object2;
        this.b = bl;
        object2 = new ArrayList();
        this.r = object2;
        if (object != null) {
            n9 = R$id.comment_input_edit_text;
            this.c = object2 = (AppCompatEditText)((View)object).findViewById(n9);
            n9 = R$id.comment_input_edit_limit;
            this.d = object2 = (TextView)((View)object).findViewById(n9);
            n9 = R$id.comment_input_edit_post;
            this.f = object2 = ((View)object).findViewById(n9);
            n9 = R$id.comment_input_disable_click;
            this.g = object2 = ((View)object).findViewById(n9);
            n9 = R$id.tv_hint;
            this.e = object2 = (TextView)((View)object).findViewById(n9);
            n9 = R$id.progress_bar;
            this.h = object2 = (ProgressBar)((View)object).findViewById(n9);
            n9 = R$id.ll_tint;
            this.i = object2 = (LinearLayoutCompat)((View)object).findViewById(n9);
            n9 = R$id.tv_like;
            this.j = object2 = (AppCompatTextView)((View)object).findViewById(n9);
            n9 = R$id.tv_comment;
            this.k = object2 = (AppCompatTextView)((View)object).findViewById(n9);
            n9 = R$id.tv_share;
            this.l = object2 = (AppCompatTextView)((View)object).findViewById(n9);
            n9 = R$id.iv_download;
            this.m = object2 = (AppCompatImageView)((View)object).findViewById(n9);
            n9 = R$id.iv_choose_image;
            this.n = object2 = (ShapeableImageView)((View)object).findViewById(n9);
            n9 = R$id.iv_selected_image;
            this.o = object2 = (ShapeableImageView)((View)object).findViewById(n9);
            n9 = R$id.icon_delete_image;
            this.p = object = (AppCompatImageView)((View)object).findViewById(n9);
            this.p(bl);
        }
        if (callback != null) {
            n8 = R$id.comment_input_edit_text;
            this.c = object = (AppCompatEditText)((Dialog)callback).findViewById(n8);
            n8 = R$id.comment_input_edit_limit;
            this.d = object = (TextView)((Dialog)callback).findViewById(n8);
            n8 = R$id.comment_input_edit_post;
            this.f = object = ((Dialog)callback).findViewById(n8);
            n8 = R$id.tv_hint;
            this.e = object = (TextView)((Dialog)callback).findViewById(n8);
            n8 = R$id.progress_bar;
            this.h = object = (ProgressBar)((Dialog)callback).findViewById(n8);
            n8 = R$id.ll_tint;
            this.i = object = (LinearLayoutCompat)((Dialog)callback).findViewById(n8);
            n8 = R$id.tv_like;
            this.j = object = (AppCompatTextView)((Dialog)callback).findViewById(n8);
            n8 = R$id.tv_comment;
            this.k = object = (AppCompatTextView)((Dialog)callback).findViewById(n8);
            n8 = R$id.tv_share;
            this.l = object = (AppCompatTextView)((Dialog)callback).findViewById(n8);
            n8 = R$id.iv_download;
            this.m = object = (AppCompatImageView)((Dialog)callback).findViewById(n8);
            n8 = R$id.iv_choose_image;
            this.n = object = (ShapeableImageView)((Dialog)callback).findViewById(n8);
            n8 = R$id.iv_selected_image;
            this.o = object = (ShapeableImageView)((Dialog)callback).findViewById(n8);
            n8 = R$id.icon_delete_image;
            this.p = object = (AppCompatImageView)((Dialog)callback).findViewById(n8);
            this.p(bl);
        }
        if ((object = this.c) != null) {
            ((View)object).setEnabled(bl);
            boolean n10 = bl ^ true;
            ((TextView)object).setSingleLine(n10);
            boolean bl2 = bl ^ true;
            ((View)object).setClickable(bl2);
            boolean bl3 = ((View)object).isEnabled();
            if (bl3) {
                int n11 = 4;
                ((TextView)object).setMaxLines(n11);
            }
        }
        n8 = 0;
        object = null;
        if (bl) {
            callback = this.d;
            if (callback != null) {
                ((View)callback).setVisibility(0);
            }
        } else {
            callback = this.d;
            if (callback != null) {
                n9 = 8;
                ((View)callback).setVisibility(n9);
            }
        }
        if (bl && (callback = this.f) != null) {
            ((View)callback).setVisibility(0);
        }
        this.s = object = new m$a();
    }

    public /* synthetic */ m(View view, Dialog dialog, SocialStatus socialStatus, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9) {
            view = null;
        }
        if (n9 = n8 & 2) {
            dialog = null;
        }
        if (n9 = n8 & 4) {
            n9 = 1;
            socialStatus = new SocialStatus(n9 != 0, n9 != 0, n9 != 0, n9 != 0);
        }
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        this(view, dialog, socialStatus, bl);
    }

    private final void A(int n8) {
        this.D(n8);
        this.C(n8);
    }

    private final void C(int n8) {
        int n9;
        TextView textView = this.d;
        if (textView != null) {
            int n10 = this.b;
            if (n10 != 0 && n8 >= 0) {
                textView.setVisibility(0);
                n10 = this.q();
                Appendable appendable = new StringBuilder();
                appendable.append(n8);
                String string2 = "/";
                appendable.append(string2);
                appendable.append(n10);
                String string3 = appendable.toString();
                appendable = new SpannableStringBuilder(string3);
                textView.setText((CharSequence)((Object)appendable));
            } else {
                n10 = 8;
                textView.setVisibility(n10);
            }
        }
        if (n8 > (n9 = this.q())) {
            b$a b$a = uh.b.a;
            n9 = R$string.comment_max_tips;
            b$a.d(n9);
        }
    }

    private final void D(int n8) {
        View view = this.f;
        if (view != null) {
            Collection collection;
            int n9;
            int n10 = 1;
            if ((n10 > n8 || n8 > (n9 = this.q())) && (n8 = (int)((collection = (Collection)this.r).isEmpty() ? 1 : 0)) != 0) {
                n10 = 0;
            }
            if ((n8 = (int)(view.isEnabled() ? 1 : 0)) != n10) {
                view.setEnabled(n10 != 0);
            }
        }
    }

    public static /* synthetic */ void a(m m8, View view) {
        com.transsion.postdetail.comment.m.o(m8, view);
    }

    public static /* synthetic */ void b(m m8, View view) {
        com.transsion.postdetail.comment.m.n(m8, view);
    }

    public static /* synthetic */ void c(m m8, View view) {
        com.transsion.postdetail.comment.m.l(m8, view);
    }

    public static /* synthetic */ void d(m m8, View view) {
        com.transsion.postdetail.comment.m.m(m8, view);
    }

    private final i0 e() {
        Object object = this.q;
        object = object != null ? ((a)object).a() : null;
        return object;
    }

    private final void f() {
        int n8;
        Object object = this.o;
        if (object != null) {
            int n9 = 8;
            ((View)object).setVisibility(n9);
        }
        this.r.clear();
        object = this.c;
        if (object != null && (object = ((AppCompatEditText)object).getText()) != null && (object = StringsKt.n1((CharSequence)object)) != null) {
            n8 = object.length();
        } else {
            n8 = 0;
            object = null;
        }
        this.D(n8);
    }

    private static final void l(m m8, View object) {
        object = m8.c;
        object = object != null ? ((AppCompatEditText)object).getText() : null;
        m8.r((Editable)object);
    }

    private static final void m(m m8, View view) {
        m8.s();
    }

    private static final void n(m m8, View view) {
        m8.f();
    }

    private static final void o(m m8, View object) {
        object = com.transsion.publish.n.b.a();
        List list2 = m8.r;
        ((n)object).f(list2);
        GalleryActivity$a galleryActivity$a = GalleryActivity.f;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        List list3 = m8.r;
        galleryActivity$a.a(application, list3, 0, 4, 1);
    }

    private final void p(boolean bl) {
        if (bl) {
            View view = this.i;
            if (view != null) {
                jg.c.g(view);
            }
            if ((view = this.j) != null) {
                jg.c.g(view);
            }
            if ((view = this.l) != null) {
                jg.c.g(view);
            }
            if ((view = this.m) != null) {
                jg.c.g(view);
            }
            if ((view = this.c) != null) {
                jg.c.k(view);
            }
        } else {
            boolean bl2;
            SocialStatus socialStatus;
            View view = this.i;
            if (view != null) {
                socialStatus = this.a;
                bl2 = socialStatus.getShowTint();
                jg.c.j(view, bl2);
            }
            if ((view = this.j) != null) {
                socialStatus = this.a;
                bl2 = socialStatus.getShowLike();
                jg.c.j(view, bl2);
            }
            if ((view = this.l) != null) {
                socialStatus = this.a;
                bl2 = socialStatus.getShowShare();
                jg.c.j(view, bl2);
            }
            if ((view = this.m) != null) {
                socialStatus = this.a;
                bl2 = socialStatus.getShowDownload();
                jg.c.j(view, bl2);
            }
            if ((view = this.c) != null) {
                jg.c.g(view);
            }
        }
    }

    private final int q() {
        a a9 = this.q;
        int n8 = a9 != null ? a9.c() : 10;
        return n8;
    }

    private final void r(Editable editable) {
        i0 i02 = this.e();
        if (i02 != null) {
            Object object = this.q;
            object = object != null ? ((a)object).d() : null;
            i02.S(editable, (CommentBean)object);
        }
    }

    private final void s() {
        i0 i02 = this.e();
        if (i02 != null) {
            i02.E();
        }
    }

    public final void B() {
        AppCompatEditText appCompatEditText = this.c;
        if (appCompatEditText != null) {
            int n8 = this.q() * 2;
            appCompatEditText.setMaxEms(n8);
        }
    }

    public void afterTextChanged(Editable object) {
        int n8;
        Object object2 = this.e();
        if (object2 != null) {
            object2.afterTextChanged((Editable)object);
        }
        object2 = this.e;
        int n9 = 0;
        if (object2 != null) {
            int n10;
            n10 = object != null && (n10 = object.length()) != 0 ? 8 : 0;
            ((View)object2).setVisibility(n10);
        }
        if (object != null) {
            n9 = object.length();
        }
        if (n9 >= (n8 = 295)) {
            object = this.d;
            if (object != null) {
                int n11 = com.blankj.utilcode.util.h.a(R$color.error_50);
                ((TextView)object).setTextColor(n11);
            }
        } else {
            object = this.d;
            if (object != null) {
                int n12 = com.blankj.utilcode.util.h.a(R$color.text_02);
                ((TextView)object).setTextColor(n12);
            }
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        i0 i02 = this.e();
        if (i02 != null) {
            i02.beforeTextChanged(charSequence, n8, n9, n10);
        }
    }

    public final void g() {
        int n8;
        View view = this.h;
        if (view != null) {
            n8 = 8;
            view.setVisibility(n8);
        }
        if ((view = this.f) != null) {
            n8 = 0;
            view.setVisibility(0);
        }
    }

    public final Editable h() {
        Object object = this.c;
        object = object != null ? ((AppCompatEditText)object).getText() : null;
        return object;
    }

    public final CommentBean i() {
        Object object = this.q;
        object = object != null ? ((a)object).d() : null;
        return object;
    }

    public final List j() {
        return this.r;
    }

    public final void k(a object) {
        Object object2;
        int n8 = 1;
        InputFilter[] inputFilterArray = null;
        this.q = object;
        object = this.c;
        if (object != null) {
            int n9;
            Object object3;
            int n10;
            ((TextView)object).addTextChangedListener(this);
            Object object4 = this.q;
            if (object4 != null) {
                object4 = ((a)object4).d();
            } else {
                n10 = 0;
                object4 = null;
            }
            Object object5 = "";
            if (object4 == null) {
                ((TextView)object).setText((CharSequence)object5);
                ((EditText)object).setSelection(0);
                this.A(0);
                object4 = this.c;
                if (object4 != null) {
                    object3 = ((View)object).getContext();
                    n9 = R$string.comment_hint_add;
                    object3 = ((Context)object3).getString(n9);
                    ((TextView)object4).setHint((CharSequence)object3);
                }
            }
            if ((object4 = this.q) != null && (object4 = ((a)object4).d()) != null) {
                ((TextView)object).setText((CharSequence)object5);
                ((EditText)object).setSelection(0);
                this.A(0);
                object5 = this.c;
                if (object5 != null) {
                    object3 = ((View)object).getContext();
                    n9 = R$string.comment_reply_to;
                    object4 = ((CommentBean)object4).getNickName();
                    Object[] objectArray = new Object[n8];
                    objectArray[0] = object4;
                    object4 = ((Context)object3).getString(n9, objectArray);
                    ((TextView)object5).setHint((CharSequence)object4);
                }
            }
            if ((object4 = this.q) != null && (object4 = ((a)object4).b()) != null) {
                ((TextView)object).setText((CharSequence)object4);
                int n11 = object4.length();
                ((EditText)object).setSelection(n11);
                n10 = object4.length();
                this.A(n10);
            }
            n10 = this.q() * 2;
            ((TextView)object).setMaxEms(n10);
            n10 = this.b ? 1 : 0;
            if (n10 != 0) {
                ((View)object).requestFocus();
                ((TextView)object).setCursorVisible(n8 != 0);
                n8 = Build.VERSION.SDK_INT;
                n10 = 29;
                if (n8 >= n10) {
                    object2 = ((View)object).getContext();
                    n10 = R$drawable.comment_edit_cursor;
                    object2 = androidx.core.content.b.getDrawable((Context)object2, n10);
                    com.transsion.postdetail.comment.h.a((AppCompatEditText)object, (Drawable)object2);
                }
            }
            object2 = ((TextView)object).getFilters();
            Intrinsics.g(object2, "getFilters(...)");
            object2 = ArraysKt.O0((Object[])object2);
            object4 = this.s;
            object2.add(0, object4);
            object2 = (Collection)object2;
            inputFilterArray = new InputFilter[]{};
            object2 = object2.toArray(inputFilterArray);
            ((TextView)object).setFilters((InputFilter[])object2);
        }
        if ((object = this.f) != null) {
            object2 = new i(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.n) != null) {
            object2 = new j(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.p) != null) {
            object2 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.o) != null) {
            object2 = new l(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void onTextChanged(CharSequence object, int n8, int n9, int n10) {
        int n11 = 0;
        i0 i02 = null;
        int n12 = object != null ? object.length() : 0;
        this.A(n12);
        n12 = this.b ? 1 : 0;
        if (n12 != 0) {
            i02 = this.e();
            if (i02 != null) {
                i02.onTextChanged((CharSequence)object, n8, n9, n10);
            }
        } else {
            View view = this.f;
            if (view != null) {
                int n13;
                if (object != null) {
                    n13 = object.length();
                } else {
                    n13 = 0;
                    object = null;
                }
                if (n13 <= 0) {
                    n11 = 8;
                }
                view.setVisibility(n11);
            }
        }
        if ((object = this.c) != null) {
            n8 = 1;
            Linkify.addLinks((TextView)object, n8);
        }
    }

    public final void t() {
        this.x("");
        a a9 = this.q;
        if (a9 != null) {
            a9.e();
        }
        this.p(false);
    }

    public final void u() {
        this.r.clear();
        ShapeableImageView shapeableImageView = this.o;
        if (shapeableImageView != null) {
            int n8 = 8;
            ((View)shapeableImageView).setVisibility(n8);
        }
    }

    public final void v(CommentBean commentBean) {
        a a9 = this.q;
        if (a9 != null) {
            a9.i(commentBean);
        }
    }

    public final void w(PhotoEntity object) {
        Intrinsics.h(object, "photoEntity");
        Object object2 = this.o;
        if (object2 != null) {
            int n8 = 0;
            ((View)object2).setVisibility(0);
            this.r.add(object);
            object2 = Glide.with((View)object2);
            object = ((PhotoEntity)object).getLocalPath();
            if (object == null) {
                object = "";
            }
            File file = new File((String)object);
            object = ((RequestManager)object2).load(file);
            object2 = this.o;
            Intrinsics.e(object2);
            ((RequestBuilder)object).into((ImageView)object2);
            object = this.c;
            if (object != null && (object = ((AppCompatEditText)object).getText()) != null && (object = StringsKt.n1((CharSequence)object)) != null) {
                n8 = object.length();
            }
            this.D(n8);
        }
    }

    public final void x(CharSequence charSequence) {
        boolean bl = this.b;
        if (bl) {
            return;
        }
        AppCompatEditText appCompatEditText = this.c;
        if (appCompatEditText != null) {
            appCompatEditText.setText(charSequence);
        }
    }

    public final void y() {
        int n8;
        View view = this.h;
        if (view != null) {
            n8 = 0;
            view.setVisibility(0);
        }
        if ((view = this.f) != null) {
            n8 = 4;
            view.setVisibility(n8);
        }
    }

    public final void z() {
        View view = this.c;
        if (view != null) {
            ((TextView)view).removeTextChangedListener(this);
        }
        if ((view = this.f) != null) {
            view.setOnClickListener(null);
        }
    }
}

