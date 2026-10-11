/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.api.GroupBean;
import com.transsion.publish.ui.FilmReviewFragment;
import com.transsion.publish.ui.FilmReviewFragment$a;
import com.transsion.publish.ui.e;
import com.transsion.publish.ui.f;
import com.transsion.publish.ui.g;
import com.transsion.publish.view.CustomPublishHeader;
import com.transsion.room.api.IFloatingApi;
import hj.b;
import kotlin.jvm.internal.Intrinsics;
import np.a;
import np.a$a;

public final class FilmReviewActivity
extends BaseActivity
implements a {
    private FilmReviewFragment a;
    private int b;
    private Subject c;

    public static /* synthetic */ void e0(FilmReviewActivity filmReviewActivity, View view) {
        FilmReviewActivity.j0(filmReviewActivity, view);
    }

    public static /* synthetic */ void f0(FilmReviewActivity filmReviewActivity, View view) {
        FilmReviewActivity.i0(filmReviewActivity, view);
    }

    public static /* synthetic */ void g0() {
        FilmReviewActivity.k0();
    }

    private static final void i0(FilmReviewActivity e9, View view) {
        e9 = ((FilmReviewActivity)e9).a;
        if (e9 != null) {
            ((FilmReviewFragment)e9).closeAffirm();
        }
    }

    private final void initData() {
    }

    private final void initView() {
        boolean bl;
        int n8;
        Object object = ((hp.b)this.getMViewBinding()).c;
        Object object2 = new f(this);
        ((CustomPublishHeader)object).setOnBackClick((View.OnClickListener)object2);
        object = ((hp.b)this.getMViewBinding()).c;
        object2 = new g(this);
        ((CustomPublishHeader)object).setOnEditClick((View.OnClickListener)object2);
        object = this.getIntent();
        boolean bl2 = true;
        this.b = n8 = ((Intent)object).getIntExtra("sourceType", bl2 ? 1 : 0);
        object = this.getIntent();
        int n9 = 0;
        n8 = ((Intent)object).getIntExtra("sourceMode", 0);
        object2 = this.getIntent();
        Object object3 = "subject";
        boolean n10 = ((Intent)object2).hasExtra((String)object3);
        if (n10) {
            object2 = this.getIntent().getSerializableExtra((String)object3);
            object3 = "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Subject";
            Intrinsics.f(object2, (String)object3);
            this.c = object2 = (Subject)object2;
        }
        if (bl = ((Intent)(object2 = this.getIntent())).hasExtra((String)(object3 = "group"))) {
            object2 = this.getIntent().getSerializableExtra((String)object3);
            object3 = "null cannot be cast to non-null type com.transsion.publish.api.GroupBean";
            Intrinsics.f(object2, (String)object3);
            object2 = (GroupBean)object2;
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        n9 = this.b;
        int n11 = 2;
        if (n9 == n11) {
            object3 = this.c;
            this.l0((Subject)object3, (GroupBean)object2);
        } else {
            object3 = ((hp.b)this.getMViewBinding()).c;
            n11 = R$string.film_review_title;
            String string2 = this.getString(n11);
            ((CustomPublishHeader)object3).setTitle(string2);
        }
        object3 = FilmReviewFragment.Companion;
        n11 = this.b;
        Subject subject = this.c;
        this.a = object = ((FilmReviewFragment$a)object3).a(n11, subject, n8, (GroupBean)object2);
        object = this.getSupportFragmentManager().p();
        int n12 = R$id.fl_content;
        object3 = this.a;
        Intrinsics.e(object3);
        ((w)object).s(n12, (Fragment)object3).j();
        object = this.getLogViewConfig();
        if (object != null) {
            ((b)object).k(bl2);
        }
    }

    private static final void j0(FilmReviewActivity e9, View view) {
        e9 = ((FilmReviewActivity)e9).a;
        if (e9 != null) {
            ((FilmReviewFragment)e9).checkPost();
        }
    }

    private static final void k0() {
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        if ((object = (IFloatingApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.c();
        }
    }

    private final void l0(Subject object, GroupBean object2) {
        Object object3;
        if (object != null) {
            object3 = ((hp.b)this.getMViewBinding()).c;
            String string2 = ((Subject)object).getTitle();
            object = (object = ((Subject)object).getCover()) != null ? ((Cover)object).getUrl() : null;
            ((CustomPublishHeader)object3).setHeader(string2, (String)object);
        }
        if (object2 != null) {
            object = ((hp.b)this.getMViewBinding()).c;
            object3 = ((GroupBean)object2).getName();
            object2 = ((GroupBean)object2).getAvatar();
            ((CustomPublishHeader)object).setHeader((String)object3, (String)object2);
        }
    }

    public void afterTextChanged(Editable editable) {
        a$a.a(this, editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        a$a.b(this, charSequence, n8, n9, n10);
    }

    public String getPageName() {
        int n8 = this.b;
        int n9 = 2;
        String string2 = n8 == n9 ? "create_post" : "create_review";
        return string2;
    }

    public hp.b h0() {
        hp.b b9 = hp.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public final void m0(boolean bl) {
        CustomPublishHeader customPublishHeader = ((hp.b)this.getMViewBinding()).c;
        if (customPublishHeader != null) {
            customPublishHeader.setPostEnable(bl);
        }
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void onBackPressed() {
        FilmReviewFragment filmReviewFragment = this.a;
        if (filmReviewFragment != null) {
            filmReviewFragment.closeAffirm();
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.initView();
        this.initData();
        object = ((hp.b)this.getMViewBinding()).b;
        e e9 = new e();
        ((View)object).postDelayed(e9, 100);
    }

    protected void onDestroy() {
        super.onDestroy();
        Object object = new Object[]{};
        Class<IFloatingApi> clazz = IFloatingApi.class;
        object = (IFloatingApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.e();
        }
    }

    public void onResume() {
        super.onResume();
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

