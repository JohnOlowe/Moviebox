/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.h;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import n0.d;

public abstract class e {
    public static final Locale a() {
        Object object = b.a.b();
        Object object2 = "k_language_short_name";
        Object object3 = null;
        object = ((MMKV)object).getString((String)object2, null);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            object2 = h.a(((Context)Utils.a()).getResources().getConfiguration());
            n9 = 0;
            object3 = null;
            object2 = d.a((LocaleList)object2, 0);
        } else {
            object2 = ((Context)Utils.a()).getResources().getConfiguration().locale;
        }
        object3 = ((Locale)object2).getLanguage();
        n9 = Intrinsics.c(object3, object) ? 1 : 0;
        if (n9 == 0 && object != null && (n9 = object.length()) > 0) {
            object2 = ((Locale)object2).getCountry();
            object2 = object3 = new Locale((String)object, (String)object2);
        } else {
            Intrinsics.e(object2);
        }
        return object2;
    }

    public static final String b(a object) {
        if (object == null || (object = ((a)object).b()) == null || (object = ((SubtitleDownloadTable)object).getFileCharsetName()) == null) {
            object = Charsets.b.name();
            String string2 = "name(...)";
            Intrinsics.g(object, string2);
        }
        return object;
    }

    public static final boolean c(String string2, List object) {
        boolean bl;
        Intrinsics.h(string2, "language");
        String string3 = "list";
        Intrinsics.h(object, string3);
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object object2;
            string3 = ((SubtitleBean)object.next()).getLan();
            String string4 = "toUpperCase(...)";
            if (string3 != null) {
                object2 = Locale.ROOT;
                string3 = string3.toUpperCase((Locale)object2);
                Intrinsics.g(string3, string4);
            } else {
                bl = false;
                string3 = null;
            }
            object2 = Locale.ROOT;
            object2 = string2.toUpperCase((Locale)object2);
            Intrinsics.g(object2, string4);
            bl = Intrinsics.c(string3, object2);
            if (!bl) continue;
            return true;
        }
        return false;
    }

    public static final void d(List list2) {
        int n8;
        Object object;
        block3: {
            object = "list";
            Intrinsics.h(list2, (String)object);
            int n9 = Build.VERSION.SDK_INT;
            int n10 = 24;
            object = n9 >= n10 ? d.a(h.a(((Context)Utils.a()).getResources().getConfiguration()), 0) : ((Context)Utils.a()).getResources().getConfiguration().locale;
            Collection collection = list2;
            collection = list2;
            n10 = collection.size();
            for (n8 = 0; n8 < n10; ++n8) {
                String string2;
                Object object2 = (SubtitleLanguageMapBean)list2.get(n8);
                String string3 = ((SubtitleLanguageMapBean)object2).getLan();
                boolean bl = Intrinsics.c(string3, string2 = "in_id");
                object2 = bl ? "in" : ((SubtitleLanguageMapBean)object2).getLan();
                boolean bl2 = Intrinsics.c(object2, string3 = ((Locale)object).getLanguage());
                if (!bl2) {
                    continue;
                }
                break block3;
            }
            n8 = -1;
        }
        if (n8 > 0) {
            object = (SubtitleLanguageMapBean)list2.remove(n8);
            list2.add(0, object);
        }
    }
}

