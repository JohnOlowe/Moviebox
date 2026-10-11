/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.lottery;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.bean.lottery.LotteryUserInfoEntity;
import com.transsnet.downloader.lottery.LotteryTipView$a;
import com.transsnet.downloader.lottery.LotteryTipView$getLotteryUserInfoEntity$1;
import com.transsnet.downloader.lottery.a;
import com.transsnet.downloader.lottery.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import ok.c;
import py.i1;
import ti.p;

public final class LotteryTipView
extends FrameLayout {
    public static final LotteryTipView$a Companion;
    private LotteryUserInfoEntity a;
    private boolean b;
    private boolean c;
    private final i1 d;

    static {
        LotteryTipView$a lotteryTipView$a;
        Companion = lotteryTipView$a = new LotteryTipView$a(null);
    }

    public LotteryTipView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public LotteryTipView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public LotteryTipView(Context object, AttributeSet object2, int n8) {
        boolean bl;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.c = bl = true;
        object = i1.c(LayoutInflater.from((Context)object), this, bl);
        Intrinsics.g(object, "inflate(...)");
        this.d = object;
        object2 = ((i1)object).b;
        a a9 = new a(this);
        ((View)object2).setOnClickListener(a9);
        object = ((i1)object).c;
        object2 = new b(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public /* synthetic */ LotteryTipView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(LotteryTipView lotteryTipView, View view) {
        LotteryTipView.d(lotteryTipView, view);
    }

    public static final /* synthetic */ i1 access$getBinding$p(LotteryTipView lotteryTipView) {
        return lotteryTipView.d;
    }

    public static final /* synthetic */ String access$getClassTag(LotteryTipView lotteryTipView) {
        return lotteryTipView.getClassTag();
    }

    public static final /* synthetic */ LotteryUserInfoEntity access$getLotteryUserInfoEntity$p(LotteryTipView lotteryTipView) {
        return lotteryTipView.a;
    }

    public static final /* synthetic */ void access$setCountryEnable$p(LotteryTipView lotteryTipView, boolean bl) {
        lotteryTipView.c = bl;
    }

    public static final /* synthetic */ void access$setLotteryUserInfoEntity$p(LotteryTipView lotteryTipView, LotteryUserInfoEntity lotteryUserInfoEntity) {
        lotteryTipView.a = lotteryUserInfoEntity;
    }

    public static final /* synthetic */ void access$setRequesting$p(LotteryTipView lotteryTipView, boolean bl) {
        lotteryTipView.b = bl;
    }

    public static /* synthetic */ void b(LotteryTipView lotteryTipView, View view) {
        LotteryTipView.c(lotteryTipView, view);
    }

    private static final void c(LotteryTipView object, View object2) {
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object2 = ((LotteryTipView)object).a;
        if (object2 != null && (object2 = ((LotteryUserInfoEntity)object2).getPriceItems()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 <= 0) {
            object2 = Calendar.getInstance();
            int n9 = 6;
            int n10 = 7;
            ((Calendar)object2).add(n9, n10);
            Locale locale = Locale.US;
            Object object3 = new SimpleDateFormat("yyyy-MM-dd", locale);
            object2 = ((Calendar)object2).getTime();
            object2 = ((DateFormat)object3).format((Date)object2);
            object3 = com.transsion.baselib.report.launch.b.a.b();
            String string2 = "lottery_tip_close_7day_expire_date";
            ((MMKV)object3).putString(string2, (String)object2);
            object2 = ok.c.a;
            object = super.getClassTag();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append(" --> ivClose \u70b9\u51fb\uff0c\u65e0\u672a\u9886\u53d6\u5956\u54c1\uff0c7\u5929\u5185\u4e0d\u518d\u5c55\u793a");
            object = ((StringBuilder)object3).toString();
            ((c)object2).a((String)object);
        } else {
            object2 = com.transsion.baselib.report.launch.b.a.b();
            CharSequence charSequence = p.a.c();
            String string3 = "lottery_tip_close_date";
            ((MMKV)object2).putString(string3, (String)charSequence);
            object2 = ok.c.a;
            object = ((LotteryTipView)object).getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append(" --> ivClose \u70b9\u51fb\uff0c\u6709\u672a\u9886\u53d6\u5956\u54c1\uff0c\u5f53\u5929\u4e0d\u518d\u5c55\u793a");
            object = ((StringBuilder)charSequence).toString();
            ((c)object2).a((String)object);
        }
    }

    private static final void d(LotteryTipView lotteryTipView, View object) {
        Navigator.x(TheRouter.c("/rewards/center").K("source", "LotteryTipView"), null, null, 3, null);
        object = ok.c.a;
        String string2 = lotteryTipView.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> \u70b9\u51fb\u4e4b\u540e\u7f6e\u7a7a\u6570\u636e\uff0c\u56e0\u4e3a\u4e0d\u786e\u5b9a\u7528\u6237\u662f\u5426\u4f1a\u9886\u53d6\u5956\u54c1\uff0c\u91cd\u65b0\u8fdb\u5165\u9700\u8981\u91cd\u65b0\u52a0\u8f7d\u6570\u636e");
        string2 = stringBuilder.toString();
        ((c)object).a(string2);
        lotteryTipView.a = null;
    }

    private final boolean e() {
        Object object;
        boolean bl;
        int n8 = this.c;
        if (n8 == 0) {
            c c9 = ok.c.a;
            String string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> isRequest() --> \u5f53\u524d\u56fd\u5bb6\u4e0d\u652f\u6301");
            string2 = stringBuilder.toString();
            c9.a(string2);
            return false;
        }
        Object object2 = this.a;
        if (object2 != null && (object2 = ((LotteryUserInfoEntity)object2).getPriceItems()) != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (n8 > 0) {
            object2 = ok.c.a;
            String string3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> isRequest() --> \u5df2\u7ecf\u6709\u6570\u636e\u4e86");
            string3 = stringBuilder.toString();
            ((c)object2).a(string3);
            return false;
        }
        object2 = com.transsion.baselib.report.launch.b.a;
        Object object3 = ((com.transsion.baselib.report.launch.b)object2).b();
        CharSequence charSequence = "lottery_tip_close_7day_expire_date";
        String string4 = "";
        object3 = ((MMKV)object3).getString((String)charSequence, string4);
        boolean bl2 = true;
        if (object3 != null && (bl = object3.length())) {
            bl = false;
            object = null;
        } else {
            bl = bl2;
        }
        if (!bl) {
            Locale locale = Locale.US;
            object = new SimpleDateFormat("yyyy-MM-dd", locale);
            Date date = Calendar.getInstance().getTime();
            int n9 = ((String)(object = ((DateFormat)object).format(date))).compareTo((String)object3);
            if (n9 < 0) {
                object2 = ok.c.a;
                object3 = this.getClassTag();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object3);
                ((StringBuilder)charSequence).append(" --> isRequest() --> 7\u5929\u81ea\u7136\u65e5\u5185\u4e0d\u518d\u5c55\u793a");
                object3 = ((StringBuilder)charSequence).toString();
                ((c)object2).a((String)object3);
                return false;
            }
        }
        object2 = ((com.transsion.baselib.report.launch.b)object2).b().getString("lottery_tip_close_date", string4);
        object3 = p.a.c();
        n8 = TextUtils.equals((CharSequence)object3, (CharSequence)object2) ? 1 : 0;
        if (n8 != 0) {
            object2 = ok.c.a;
            object3 = this.getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(" --> onFragmentResume() --> 1\u5929\u6700\u591a\u5c55\u793a\u4e00\u6b21");
            object3 = ((StringBuilder)charSequence).toString();
            ((c)object2).a((String)object3);
            return false;
        }
        n8 = this.b ? 1 : 0;
        if (n8 != 0) {
            object2 = ok.c.a;
            object3 = this.getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(" --> isRequest() --> \u6b63\u5728\u8bf7\u6c42\u4e2d");
            object3 = ((StringBuilder)charSequence).toString();
            ((c)object2).a((String)object3);
            return false;
        }
        this.b = bl2;
        return bl2;
    }

    private final String getClassTag() {
        String string2 = LotteryTipView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final void getLotteryUserInfoEntity() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null && (lifecycleCoroutineScope = v.a((u)((Object)context))) != null) {
            LotteryTipView$getLotteryUserInfoEntity$1 lotteryTipView$getLotteryUserInfoEntity$1 = new LotteryTipView$getLotteryUserInfoEntity$1(this, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, lotteryTipView$getLotteryUserInfoEntity$1, n8, null);
        }
    }

    public final void onFragmentResume() {
        c c9 = ok.c.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onFragmentResume() --> \u8bf7\u6c42\u672a\u9886\u53d6\u5956\u54c1\u6570\u636e");
        string2 = stringBuilder.toString();
        c9.a(string2);
        boolean bl = this.e();
        if (!bl) {
            return;
        }
        this.getLotteryUserInfoEntity();
    }
}

