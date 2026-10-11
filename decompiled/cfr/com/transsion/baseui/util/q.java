/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import androidx.core.content.b;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.k;
import com.transsion.baseui.util.k$a;
import com.transsion.baseui.util.k$b;
import com.transsion.baseui.util.p;
import com.transsion.baseui.util.q$a;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public abstract class q {
    public static /* synthetic */ boolean a(String string2) {
        return q.h(string2);
    }

    private static final void b(SpannableStringBuilder spannableStringBuilder, Context object, int n8) {
        spannableStringBuilder.append("\ufffc");
        object = q.d((Context)object, n8);
        n8 = spannableStringBuilder.length() + -1;
        int n9 = spannableStringBuilder.length();
        spannableStringBuilder.setSpan(object, n8, n9, 33);
    }

    public static final void c(View view, float f9) {
        Intrinsics.h(view, "<this>");
        q$a q$a = new q$a(f9);
        view.setOutlineProvider(q$a);
        view.setClipToOutline(true);
    }

    private static final ImageSpan d(Context context, int n8) {
        ImageSpan imageSpan;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 29;
        if (n9 >= n10) {
            n10 = 2;
            imageSpan = new ImageSpan(context, n8, n10);
        } else {
            n10 = 1;
            imageSpan = new ImageSpan(context, n8, n10);
        }
        return imageSpan;
    }

    public static final SpannableStringBuilder e(List list2, Context context) {
        int n8;
        Intrinsics.h(list2, "array");
        Intrinsics.h(context, "context");
        Object object = new p();
        CollectionsKt.I(list2, (Function1)object);
        object = new SpannableStringBuilder();
        Object object2 = list2;
        object2 = ((Iterable)list2).iterator();
        int n9 = 0;
        Integer n10 = null;
        while ((n8 = object2.hasNext()) != 0) {
            Object object3 = object2.next();
            int n11 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object3 = (String)object3;
            String string2 = "special_#shorts_icon";
            boolean bl = Intrinsics.c(object3, string2);
            String string3 = " ";
            if (bl) {
                n9 = R$drawable.ic_tag_ugc_shorts;
                q.b((SpannableStringBuilder)object, context, n9);
                ((SpannableStringBuilder)object).append(string3);
            } else {
                string2 = "special_#user_icon";
                bl = Intrinsics.c(object3, string2);
                if (bl) {
                    n9 = R$drawable.ic_ugc_creator;
                    q.b((SpannableStringBuilder)object, context, n9);
                    ((SpannableStringBuilder)object).append(string3);
                } else {
                    String string4 = "dynamic_icon_#";
                    bl = StringsKt.W(object3, string4, false, 2, null);
                    if (bl) {
                        n10 = StringsKt.v(StringsKt.I0(object3, string4));
                        if (n10 != null) {
                            n9 = n10;
                            q.b((SpannableStringBuilder)object, context, n9);
                            ((SpannableStringBuilder)object).append(string3);
                        }
                    } else {
                        ((SpannableStringBuilder)object).append((CharSequence)object3);
                        n8 = list2.size() + -1;
                        if (n9 < n8) {
                            n9 = R$mipmap.ic_subtitle_split;
                            q.b((SpannableStringBuilder)object, context, n9);
                        }
                    }
                }
            }
            n9 = n11;
        }
        return object;
    }

    public static final SpannableStringBuilder f(List object, Context context, boolean bl) {
        int n8;
        int n9;
        Object object2;
        Object object3;
        boolean bl2;
        Intrinsics.h(object, "items");
        Intrinsics.h(context, "context");
        object = (Iterable)object;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object = object.iterator();
        while (bl2 = object.hasNext()) {
            object2 = object3 = object.next();
            object2 = (k)object3;
            n9 = object2 instanceof k$b;
            if (n9 != 0 && (n8 = (object2 = ((k$b)object2).a()).length()) <= 0) continue;
            arrayList.add(object3);
        }
        object = new SpannableStringBuilder();
        object3 = arrayList.iterator();
        n8 = 0;
        object2 = null;
        while ((n9 = object3.hasNext()) != 0) {
            block12: {
                int n10;
                block11: {
                    int n11;
                    Object object4;
                    block10: {
                        object4 = object3.next();
                        n10 = n8 + 1;
                        if (n8 < 0) {
                            CollectionsKt.u();
                        }
                        if ((n11 = (object4 = (k)object4) instanceof k$a) == 0) break block10;
                        object4 = (k$a)object4;
                        n8 = ((k$a)object4).a();
                        q.b((SpannableStringBuilder)object, context, n8);
                        if (bl) {
                            object2 = " ";
                            ((SpannableStringBuilder)object).append((CharSequence)object2);
                        }
                        break block11;
                    }
                    n11 = object4 instanceof k$b;
                    if (n11 == 0) break block12;
                    n11 = ((SpannableStringBuilder)object).length();
                    object4 = (k$b)object4;
                    Object object5 = ((k$b)object4).a();
                    ((SpannableStringBuilder)object).append((CharSequence)object5);
                    object4 = ((k$b)object4).b();
                    if (object4 != null) {
                        n9 = ((Number)object4).intValue();
                        n9 = b.getColor(context, n9);
                        object5 = new ForegroundColorSpan(n9);
                        n9 = ((SpannableStringBuilder)object).length();
                        int n12 = 33;
                        ((SpannableStringBuilder)object).setSpan(object5, n11, n9, n12);
                    }
                    if (n8 < (n9 = arrayList.size() + -1)) {
                        n8 = R$mipmap.ic_subtitle_split;
                        q.b((SpannableStringBuilder)object, context, n8);
                    }
                }
                n8 = n10;
                continue;
            }
            object = new NoWhenBranchMatchedException();
            throw object;
        }
        return object;
    }

    public static /* synthetic */ SpannableStringBuilder g(List list2, Context context, boolean bl, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            bl = true;
        }
        return q.f(list2, context, bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean h(String string2) {
        void var2_5;
        String string3 = "it";
        Intrinsics.h(string2, string3);
        int bl = string2.length();
        if (bl == 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            string2 = null;
        }
        return (boolean)var2_5;
    }
}

