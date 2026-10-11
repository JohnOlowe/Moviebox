/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone.widget;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import bz.a;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.widget.LoginPwdEditText$a;
import com.transsnet.login.phone.widget.LoginPwdEditText$b;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

public final class LoginPwdEditText
extends AppCompatEditText {
    private Function2 a;
    private final Pattern b;
    private final Pattern c;
    private final Pattern d;

    public LoginPwdEditText(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.b = object = Pattern.compile("^[0-9a-zA-Z]*$");
        this.c = object = Pattern.compile("^[0-9a-zA-Z]{6,18}$");
        this.d = object = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{6,18}$");
        this.c();
    }

    public LoginPwdEditText(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        this.b = object = Pattern.compile("^[0-9a-zA-Z]*$");
        this.c = object = Pattern.compile("^[0-9a-zA-Z]{6,18}$");
        this.d = object = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{6,18}$");
        this.c();
    }

    public LoginPwdEditText(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = object = Pattern.compile("^[0-9a-zA-Z]*$");
        this.c = object = Pattern.compile("^[0-9a-zA-Z]{6,18}$");
        this.d = object = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{6,18}$");
        this.c();
    }

    private final void a(String string2) {
        if (string2 == null) {
            return;
        }
        int n8 = this.b();
        if (n8 != 0) {
            int n9 = string2.length();
            if (n9 > (n8 = 18)) {
                this.e();
            } else {
                this.d();
            }
        } else {
            this.f();
        }
    }

    public static final /* synthetic */ void access$autoCheckStatus(LoginPwdEditText loginPwdEditText, String string2) {
        loginPwdEditText.a(string2);
    }

    public static final /* synthetic */ void access$outOfLengthLimit(LoginPwdEditText loginPwdEditText) {
        loginPwdEditText.e();
    }

    private final boolean b() {
        boolean bl;
        Object object = this.getText();
        if (object != null) {
            Pattern pattern = this.b;
            object = pattern.matcher((CharSequence)object);
            bl = ((Matcher)object).matches();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private final void c() {
        this.g();
        TextWatcher textWatcher = new LoginPwdEditText$a(this);
        this.addTextChangedListener(textWatcher);
        textWatcher = new a();
        this.setTransformationMethod((TransformationMethod)((Object)textWatcher));
    }

    private final void d() {
        this.enableStatusChange(true, null);
    }

    private final void e() {
        Object object = this.getContext();
        int n8 = R$string.login_pwd_max_len_tips;
        object = ((Context)object).getString(n8);
        this.enableStatusChange(false, (String)object);
    }

    private final void f() {
        Object object = this.getContext();
        int n8 = R$string.login_pwd_rule;
        object = ((Context)object).getString(n8);
        this.enableStatusChange(false, (String)object);
    }

    private final void g() {
        boolean bl;
        int n8;
        Object object = this.getFilters();
        Intrinsics.g(object, "getFilters(...)");
        object = ArraysKt.O0((Object[])object);
        InputFilter[] inputFilterArray = new Ref$IntRef();
        inputFilterArray.element = n8 = 18;
        Object object2 = object.iterator();
        while (bl = object2.hasNext()) {
            InputFilter inputFilter = (InputFilter)object2.next();
            boolean bl2 = inputFilter instanceof InputFilter.LengthFilter;
            if (!bl2) continue;
            inputFilter = (InputFilter.LengthFilter)inputFilter;
            inputFilterArray.element = n8 = ((InputFilter.LengthFilter)inputFilter).getMax();
            break;
        }
        object2 = new LoginPwdEditText$b((Ref$IntRef)inputFilterArray, this);
        object.add(0, object2);
        object = (Collection)object;
        inputFilterArray = new InputFilter[]{};
        object = object.toArray(inputFilterArray);
        this.setFilters((InputFilter[])object);
    }

    public final void enableStatusChange(boolean bl, String string2) {
        Function2 function2 = this.a;
        if (function2 != null) {
            Boolean bl2 = bl;
            function2.invoke(bl2, string2);
        }
    }

    public final Function2 getMListener() {
        return this.a;
    }

    public final boolean isCanClickNext() {
        boolean bl;
        Object object = this.getText();
        if (object != null) {
            Pattern pattern = this.c;
            object = pattern.matcher((CharSequence)object);
            bl = ((Matcher)object).matches();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final boolean isCharNumRuleLength() {
        boolean bl;
        Object object = this.getText();
        if (object != null) {
            Pattern pattern = this.d;
            object = pattern.matcher((CharSequence)object);
            bl = ((Matcher)object).matches();
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void setEnableStatusChangeListener(Function2 function2) {
        Intrinsics.h(function2, "listener");
        this.a = function2;
    }

    public final void setMListener(Function2 function2) {
        this.a = function2;
    }
}

