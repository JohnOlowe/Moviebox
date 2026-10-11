package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.util.c;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.helper.a;
import com.transsion.postdetail.util.n;
import ej.f;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ)\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010'\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/postdetail/ui/view/PostDetailHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "m", "()V", "j", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "postSubjectItem", "Lkotlin/Function0;", "onGroupClick", "showData", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlin/jvm/functions/Function0;", "mOnGroupClick", "b", "Landroidx/constraintlayout/widget/ConstraintLayout;", "llHeaderRootView", "c", "llSubject", "Landroidx/appcompat/widget/AppCompatTextView;", "d", "Landroidx/appcompat/widget/AppCompatTextView;", "tvSubject", "e", "tvTip", "f", "tvPostTime", "g", "tvName", "Lcom/google/android/material/imageview/ShapeableImageView;", "h", "Lcom/google/android/material/imageview/ShapeableImageView;", "ivAvatar", "i", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "mPostSubjectItem", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class PostDetailHeaderView extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private Function0 f58858a;

    /* renamed from: b  reason: collision with root package name */
    private ConstraintLayout f58859b;

    /* renamed from: c  reason: collision with root package name */
    private ConstraintLayout f58860c;

    /* renamed from: d  reason: collision with root package name */
    private AppCompatTextView f58861d;

    /* renamed from: e  reason: collision with root package name */
    private AppCompatTextView f58862e;

    /* renamed from: f  reason: collision with root package name */
    private AppCompatTextView f58863f;

    /* renamed from: g  reason: collision with root package name */
    private AppCompatTextView f58864g;

    /* renamed from: h  reason: collision with root package name */
    private ShapeableImageView f58865h;

    /* renamed from: i  reason: collision with root package name */
    private PostSubjectItem f58866i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostDetailHeaderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        View.inflate(context, R$layout.view_post_detail_header_layout, this);
        m();
        j();
    }

    private final void j() {
        ConstraintLayout constraintLayout = this.f58859b;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new b1(this));
        }
        ConstraintLayout constraintLayout2 = this.f58860c;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(new c1(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void k(PostDetailHeaderView postDetailHeaderView, View view) {
        String str;
        User user;
        if (!c.f52699a.a(view.getId(), 2000)) {
            Navigator c11 = TheRouter.c("/profile/user_profile");
            PostSubjectItem postSubjectItem = postDetailHeaderView.f58866i;
            if (postSubjectItem == null || (user = postSubjectItem.getUser()) == null) {
                str = null;
            } else {
                str = user.getUserId();
            }
            Navigator.x(c11.K("userId", str), postDetailHeaderView.getContext(), (bg.c) null, 2, (Object) null);
            a.d(a.f57755a, postDetailHeaderView.f58866i, (String) null, (String) null, 6, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void l(PostDetailHeaderView postDetailHeaderView, View view) {
        Function0 function0 = postDetailHeaderView.f58858a;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
    }

    private final void m() {
        this.f58865h = (ShapeableImageView) findViewById(R$id.ivAvatar);
        this.f58864g = (AppCompatTextView) findViewById(R$id.tvName);
        this.f58863f = (AppCompatTextView) findViewById(R$id.tvPostTime);
        this.f58862e = (AppCompatTextView) findViewById(R$id.tvTip);
        this.f58861d = (AppCompatTextView) findViewById(R$id.tvSubject);
        this.f58860c = (ConstraintLayout) findViewById(R$id.llSubject);
        this.f58859b = (ConstraintLayout) findViewById(R$id.llHeaderRootView);
    }

    public static /* synthetic */ void showData$default(PostDetailHeaderView postDetailHeaderView, PostSubjectItem postSubjectItem, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        postDetailHeaderView.showData(postSubjectItem, function0);
    }

    public final void showData(PostSubjectItem postSubjectItem, Function0<Unit> function0) {
        long j11;
        String str;
        String str2;
        Intrinsics.h(postSubjectItem, "postSubjectItem");
        this.f58866i = postSubjectItem;
        this.f58858a = function0;
        AppCompatTextView appCompatTextView = this.f58864g;
        String str3 = null;
        if (appCompatTextView != null) {
            User user = postSubjectItem.getUser();
            if (user != null) {
                str2 = user.getNickname();
            } else {
                str2 = null;
            }
            appCompatTextView.setText(str2);
        }
        ShapeableImageView shapeableImageView = this.f58865h;
        if (shapeableImageView != null) {
            int a11 = a0.a(32.0f);
            f.a aVar = f.f61182a;
            Context context = shapeableImageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar.m(context);
            User user2 = postSubjectItem.getUser();
            if (user2 == null || (str = user2.getAvatar()) == null) {
                str = "";
            }
            m11.g(str).m(a11).c(a11).d(shapeableImageView);
        }
        AppCompatTextView appCompatTextView2 = this.f58863f;
        if (appCompatTextView2 != null) {
            if (postSubjectItem.getCreatedAt() == null) {
                jg.c.g(appCompatTextView2);
            } else {
                jg.c.k(appCompatTextView2);
                String createdAt = postSubjectItem.getCreatedAt();
                if (createdAt != null) {
                    j11 = Long.parseLong(createdAt);
                } else {
                    j11 = 0;
                }
                appCompatTextView2.setText(n.a(j11));
            }
        }
        if (postSubjectItem.getGroup() != null) {
            ConstraintLayout constraintLayout = this.f58860c;
            if (constraintLayout != null) {
                jg.c.k(constraintLayout);
            }
            AppCompatTextView appCompatTextView3 = this.f58862e;
            if (appCompatTextView3 != null) {
                jg.c.k(appCompatTextView3);
            }
            AppCompatTextView appCompatTextView4 = this.f58861d;
            if (appCompatTextView4 != null) {
                Group group = postSubjectItem.getGroup();
                if (group != null) {
                    str3 = group.getName();
                }
                appCompatTextView4.setText(str3);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.f58860c;
        if (constraintLayout2 != null) {
            jg.c.g(constraintLayout2);
        }
        AppCompatTextView appCompatTextView5 = this.f58862e;
        if (appCompatTextView5 != null) {
            jg.c.g(appCompatTextView5);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostDetailHeaderView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostDetailHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
