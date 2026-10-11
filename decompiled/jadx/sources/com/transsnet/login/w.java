package com.transsnet.login;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import bg.c;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.web.api.WebPageIdentity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public static final w f72508a = new w();

    /* compiled from: source */
    public static final class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f72509a;

        a(Context context) {
            this.f72509a = context;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-privacy-policy.html"), view.getContext(), (c) null, 2, (Object) null);
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(this.f72509a, R$color.login_color_policy_link));
            textPaint.setUnderlineText(true);
            textPaint.clearShadowLayer();
        }
    }

    /* compiled from: source */
    public static final class b extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f72510a;

        b(Context context) {
            this.f72510a = context;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", "https://h5-static.aoneroom.com/spa/html/moviebox-terms-of-use.html"), view.getContext(), (c) null, 2, (Object) null);
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(this.f72510a, R$color.login_color_policy_link));
            textPaint.setUnderlineText(true);
            textPaint.clearShadowLayer();
        }
    }

    private w() {
    }

    public final void a(Context context, AppCompatTextView appCompatTextView) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appCompatTextView, "tvPrivacy");
        String string = context.getString(R$string.login_sign_up_privacy);
        Intrinsics.g(string, "getString(...)");
        String string2 = context.getString(R$string.login_privacy);
        Intrinsics.g(string2, "getString(...)");
        String string3 = context.getString(R$string.login_user_agreement);
        Intrinsics.g(string3, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        a aVar = new a(context);
        b bVar = new b(context);
        int i11 = 0;
        int k02 = StringsKt.k0(string, string2, 0, true);
        int k03 = StringsKt.k0(string, string3, 0, true);
        if (k02 < 0) {
            k02 = 0;
        }
        if (k03 >= 0) {
            i11 = k03;
        }
        spannableString.setSpan(aVar, k02, string2.length() + k02, 33);
        spannableString.setSpan(bVar, i11, string3.length() + i11, 33);
        appCompatTextView.setText(spannableString);
        appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
