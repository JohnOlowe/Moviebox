package com.transsion.usercenter;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$color;
import com.transsion.baseui.activity.BaseActivity;
import fw.j;
import jg.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/transsion/usercenter/ProfileSettingAboutUsActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/j;", "<init>", "()V", "", "f0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "e0", "()Lfw/j;", "", "isTranslucent", "()Z", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileSettingAboutUsActivity extends BaseActivity<j> {

    /* compiled from: source */
    public static final class a extends ClickableSpan {
        a() {
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            h.f33286a.a("H5 Privacy Policy");
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(Utils.a(), R$color.base_color_395CFF));
            textPaint.setUnderlineText(false);
        }
    }

    /* compiled from: source */
    public static final class b extends ClickableSpan {
        b() {
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            h.f33286a.a(" H5 User Agreement");
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(androidx.core.content.b.getColor(Utils.a(), R$color.base_color_395CFF));
            textPaint.setUnderlineText(false);
        }
    }

    private final void f0() {
        String obj = ((j) getMViewBinding()).f73326d.getText().toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(obj);
        int o02 = StringsKt.o0(obj, "Privacy Policy", 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new a(), o02, o02 + 14, 0);
        int v02 = StringsKt.v0(obj, "User Agreement", 0, false, 6, (Object) null);
        spannableStringBuilder.setSpan(new b(), v02, v02 + 14, 0);
        ((j) getMViewBinding()).f73326d.setMovementMethod(LinkMovementMethod.getInstance());
        ((j) getMViewBinding()).f73326d.setHighlightColor(0);
        ((j) getMViewBinding()).f73326d.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
    }

    /* renamed from: e0 */
    public j getViewBinding() {
        j c11 = j.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ConstraintLayout b11 = ((j) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        c.e(b11);
        ((j) getMViewBinding()).f73325c.goneRightViewLayout();
        f0();
        ((j) getMViewBinding()).f73328f.setText("V 1.0  todo 这里通过工具类获取");
        ((j) getMViewBinding()).f73327e.setText("Oneroom   todo 这里通过工具类获取");
    }
}
