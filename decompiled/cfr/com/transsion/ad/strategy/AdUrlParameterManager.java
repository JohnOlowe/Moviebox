/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.net.Uri;
import android.text.TextUtils;
import com.cloud.sdk.commonutil.util.DeviceUtil;
import com.transsion.ad.scene.b;
import com.transsion.ad.strategy.AdUrlParameterManager$UrlParameterReplaceEnum;
import com.transsion.ad.strategy.AdUrlParameterManager$a;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi.a;

public final class AdUrlParameterManager {
    public static final AdUrlParameterManager a;

    static {
        AdUrlParameterManager adUrlParameterManager;
        a = adUrlParameterManager = new AdUrlParameterManager();
    }

    private AdUrlParameterManager() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean a(String object) {
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    try {
                        boolean bl2;
                        boolean bl3;
                        object2 = Result.Companion;
                        bl = false;
                        object2 = null;
                        if (object == null) return false;
                        int n8 = object.length();
                        if (n8 == 0) {
                            return false;
                        }
                        object = Uri.parse((String)object);
                        String string2 = "mb_system_browser";
                        if ((object = ((Uri)object).getQueryParameter(string2)) == null || (bl3 = StringsKt.H((String)object, string2 = "true", bl2 = true)) != bl2) break block4;
                        bl = bl2;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object = bl;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = Boolean.FALSE;
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String b(String object, String charSequence) {
        int n8;
        Object object2;
        String string2;
        Object object3;
        boolean bl;
        Object object4;
        Iterator iterator;
        Object object5;
        Object object6;
        Object object7;
        block8: {
            object7 = "url";
            Intrinsics.h(object, (String)object7);
            try {
                object7 = Result.Companion;
                boolean bl2 = TextUtils.isEmpty((CharSequence)object);
                if (bl2) {
                    return object;
                }
                object7 = b.a;
                boolean bl3 = (object7 = ((b)object7).g()).isEmpty();
                if (bl3) {
                    return object;
                }
                object6 = Uri.parse((String)object);
                object5 = "parse(...)";
                Intrinsics.g(object6, (String)object5);
                object5 = ((Uri)object6).getQueryParameterNames();
                iterator = object7;
                iterator = (Iterable)object7;
                iterator = iterator.iterator();
                object4 = object;
                break block8;
            }
            catch (Throwable throwable) {}
            object7 = Result.Companion;
            Object object8 = Result.constructor-impl(ResultKt.a(throwable));
            object7 = Result.exceptionOrNull-impl(object8);
            if (object7 != null) return object;
            return object8;
        }
        while (bl = iterator.hasNext()) {
            object3 = iterator.next();
            string2 = ((AdUrlParameterManager$a)(object3 = (AdUrlParameterManager$a)object3)).a();
            boolean bl4 = object5.contains(string2);
            if (!bl4) continue;
            string2 = ((AdUrlParameterManager$a)object3).a();
            bl4 = Intrinsics.c(string2 = ((Uri)object6).getQueryParameter(string2), object2 = ((AdUrlParameterManager$a)object3).c());
            if (!bl4) continue;
            string2 = ((AdUrlParameterManager$a)object3).b();
            object2 = AdUrlParameterManager$UrlParameterReplaceEnum.GAID;
            boolean bl5 = Intrinsics.c(string2, object2 = ((AdUrlParameterManager$UrlParameterReplaceEnum)((Object)object2)).getValue());
            if (bl5) {
                object3 = ((AdUrlParameterManager$a)object3).c();
                string2 = DeviceUtil.e();
                object2 = "getGAId(...)";
                Intrinsics.g(string2, (String)object2);
                n8 = 4;
                bl5 = false;
                object2 = null;
                object4 = StringsKt.Q((String)object4, (String)object3, string2, false, n8, null);
                continue;
            }
            object2 = AdUrlParameterManager$UrlParameterReplaceEnum.CUSTOM_USER_ID;
            bl5 = Intrinsics.c(string2, object2 = ((AdUrlParameterManager$UrlParameterReplaceEnum)((Object)object2)).getValue());
            if (bl5) {
                object3 = ((AdUrlParameterManager$a)object3).c();
                string2 = "custom_use_id_ashdjhv1234dhb";
                n8 = 4;
                bl5 = false;
                object2 = null;
                object4 = StringsKt.Q((String)object4, (String)object3, string2, false, n8, null);
                continue;
            }
            object2 = AdUrlParameterManager$UrlParameterReplaceEnum.TIME_STAMP;
            bl4 = Intrinsics.c(string2, object2 = ((AdUrlParameterManager$UrlParameterReplaceEnum)((Object)object2)).getValue());
            if (!bl4) continue;
            object3 = ((AdUrlParameterManager$a)object3).c();
            long l8 = System.currentTimeMillis();
            string2 = String.valueOf(l8);
            n8 = 4;
            bl5 = false;
            object2 = null;
            object4 = StringsKt.Q((String)object4, (String)object3, string2, false, n8, null);
        }
        object3 = oi.a.a;
        if (charSequence == null) {
            charSequence = "";
        }
        string2 = charSequence;
        charSequence = new StringBuilder();
        object6 = "AdUrlParameterReplaceManager --> replaceParameter() --> url = ";
        ((StringBuilder)charSequence).append((String)object6);
        ((StringBuilder)charSequence).append((String)object);
        object6 = " --> replaceList = ";
        ((StringBuilder)charSequence).append((String)object6);
        ((StringBuilder)charSequence).append(object7);
        object7 = " --> newUrl = ";
        ((StringBuilder)charSequence).append((String)object7);
        ((StringBuilder)charSequence).append(object4);
        object2 = ((StringBuilder)charSequence).toString();
        int n9 = 12;
        n8 = 0;
        oi.a.o((a)object3, string2, (String)object2, 0, false, n9, null);
        return object4;
    }
}

