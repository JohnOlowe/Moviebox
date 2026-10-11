package com.transsion.subtitle.helper;

import android.os.Build;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: source */
public abstract class e {
    public static final Locale a() {
        Locale locale;
        String string = b.f1681a.b().getString("k_language_short_name", (String) null);
        if (Build.VERSION.SDK_INT >= 24) {
            locale = Utils.a().getResources().getConfiguration().getLocales().get(0);
        } else {
            locale = Utils.a().getResources().getConfiguration().locale;
        }
        if (!Intrinsics.c(locale.getLanguage(), string) && string != null && string.length() > 0) {
            return new Locale(string, locale.getCountry());
        }
        Intrinsics.e(locale);
        return locale;
    }

    public static final String b(a aVar) {
        SubtitleDownloadTable b11;
        String fileCharsetName;
        if (aVar != null && (b11 = aVar.b()) != null && (fileCharsetName = b11.getFileCharsetName()) != null) {
            return fileCharsetName;
        }
        String name = Charsets.f74831b.name();
        Intrinsics.g(name, "name(...)");
        return name;
    }

    public static final boolean c(String str, List list) {
        String str2;
        Intrinsics.h(str, TmcConstants.KEY_LANGUAGE);
        Intrinsics.h(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String lan = ((SubtitleBean) it.next()).getLan();
            if (lan != null) {
                str2 = lan.toUpperCase(Locale.ROOT);
                Intrinsics.g(str2, "toUpperCase(...)");
            } else {
                str2 = null;
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.g(upperCase, "toUpperCase(...)");
            if (Intrinsics.c(str2, upperCase)) {
                return true;
            }
        }
        return false;
    }

    public static final void d(List list) {
        Locale locale;
        String str;
        Intrinsics.h(list, "list");
        if (Build.VERSION.SDK_INT >= 24) {
            locale = Utils.a().getResources().getConfiguration().getLocales().get(0);
        } else {
            locale = Utils.a().getResources().getConfiguration().locale;
        }
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            }
            SubtitleLanguageMapBean subtitleLanguageMapBean = (SubtitleLanguageMapBean) list.get(i11);
            if (Intrinsics.c(subtitleLanguageMapBean.getLan(), "in_id")) {
                str = "in";
            } else {
                str = subtitleLanguageMapBean.getLan();
            }
            if (Intrinsics.c(str, locale.getLanguage())) {
                break;
            }
            i11++;
        }
        if (i11 > 0) {
            list.add(0, (SubtitleLanguageMapBean) list.remove(i11));
        }
    }
}
