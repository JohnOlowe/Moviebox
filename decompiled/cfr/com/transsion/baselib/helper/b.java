/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import ak.g;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.base.p;
import com.transsion.baselib.helper.ReferrerBean;
import com.transsion.core.utils.ToastUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    private final String a(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            String string3 = "/search/activity/search_manager";
            n8 = Intrinsics.c(string2, string3) ? 1 : 0;
            if (n8 != 0) {
                return "/ugc_search/search_manager";
            }
            string3 = "/download/panel_activity";
            n8 = Intrinsics.c(string2, string3) ? 1 : 0;
            if (n8 != 0) {
                string2 = "/download/ugc_my_downloads";
            }
        }
        return string2;
    }

    private final Uri b(Uri uri) {
        return uri;
    }

    private final boolean f(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            return CollectionsKt.o("/rank/all", "/home/movieFilter", "/home/playlist", "/movie/staff", "/home/category").contains(string2);
        }
        return false;
    }

    public final ReferrerBean c(Uri object) {
        ReferrerBean referrerBean;
        int n8 = 31;
        boolean bl = false;
        String string2 = null;
        String string3 = null;
        int n9 = 0;
        Object object2 = null;
        int n10 = 0;
        String string4 = null;
        String string5 = null;
        Object object3 = referrerBean;
        referrerBean = new ReferrerBean(null, null, null, null, null, n8, null);
        object3 = null;
        if (object != null) {
            string2 = ((Uri)object).getPath();
        } else {
            bl = false;
            string2 = null;
        }
        string2 = String.valueOf(string2);
        string3 = "/share";
        n9 = 0;
        object2 = null;
        n10 = 2;
        bl = StringsKt.c0(string2, string3, false, n10, null);
        if (bl) {
            object = "share";
            referrerBean.setUtmSource((String)object);
        } else {
            String string6;
            string2 = "utm_campaign";
            string3 = "utm_content";
            string5 = "utm_source";
            if (object != null && (string6 = ((Uri)object).toString()) != null && (n9 = StringsKt.c0(string6, string5, false, n10, null)) == (n10 = 1)) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("?");
                ((StringBuilder)object2).append(object);
                object2 = Uri.parse(((StringBuilder)object2).toString());
                string4 = String.valueOf(((Uri)object2).getQueryParameter(string5));
                string6 = ((Uri)object2).getQueryParameter(string3);
                referrerBean.setUtmContent(string6);
                object2 = ((Uri)object2).getQueryParameter(string2);
                referrerBean.setUtmCampaign((String)object2);
                n9 = TextUtils.isEmpty(string4) ? 1 : 0;
                if (n9 == 0) {
                    referrerBean.setUtmSource(string4);
                    return referrerBean;
                }
            }
            if (object != null) {
                object2 = ((Uri)object).getQueryParameter(string5);
            } else {
                n9 = 0;
                object2 = null;
            }
            n9 = TextUtils.isEmpty((CharSequence)object2);
            string4 = "";
            if (!(n9 != 0 ? object == null || (object2 = ((Uri)object).getQueryParameter("channel")) == null : object == null || (object2 = ((Uri)object).getQueryParameter(string5)) == null)) {
                string4 = object2;
            }
            referrerBean.setUtmSource(string4);
            string3 = object != null ? ((Uri)object).getQueryParameter(string3) : null;
            referrerBean.setUtmContent(string3);
            if (object != null) {
                object3 = ((Uri)object).getQueryParameter(string2);
            }
            referrerBean.setUtmCampaign((String)object3);
        }
        return referrerBean;
    }

    public final ReferrerBean d(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            object = Uri.parse((String)object);
            return this.c((Uri)object);
        }
        object = new ReferrerBean(null, null, null, null, null, 31, null);
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean e(Uri object) {
        boolean bl;
        boolean bl2;
        String string2;
        boolean bl3 = false;
        String string3 = null;
        if (object != null) {
            string2 = ((Uri)object).getScheme();
        } else {
            bl2 = false;
            string2 = null;
        }
        String string4 = "https";
        bl2 = Intrinsics.c(string2, string4);
        if (!bl2) {
            if (object != null) {
                string3 = ((Uri)object).getScheme();
            }
            if (!(bl3 = Intrinsics.c(string3, string2 = "http"))) return false;
        }
        if (!(bl = p.b((String)(object = ((Uri)object).getQuery())))) return false;
        return true;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    public final Uri g(Uri uri) {
        Throwable throwable2;
        Object object;
        Uri uri2;
        block39: {
            int n8;
            boolean bl;
            int n9;
            String string2;
            String string3;
            String string4;
            String string5;
            String string6;
            String string7;
            String string8;
            int n10;
            Object object2;
            Object object3;
            Object object4;
            int n11;
            int n12;
            block40: {
                Object object5;
                block41: {
                    boolean bl2;
                    block42: {
                        uri2 = uri;
                        n12 = 1;
                        object = "type";
                        n11 = 0;
                        object4 = null;
                        if (uri == null) {
                            return null;
                        }
                        object3 = Result.Companion;
                        object3 = uri.getQueryParameter((String)object);
                        object2 = "";
                        if (object3 == null) {
                            object3 = object2;
                        }
                        n10 = object3.length();
                        string8 = "/";
                        string7 = "getQueryParameterNames(...)";
                        string6 = "/main/tab";
                        string5 = "subject_id";
                        string4 = "/ugc_video/detail";
                        string3 = "id";
                        string2 = "/movie/detail";
                        if (n10 <= 0) break block40;
                        object5 = g.a;
                        n12 = ((g)object5).b();
                        if (n12 == 0) break block41;
                        object5 = a;
                        bl2 = super.f((String)object3);
                        if (bl2) {
                            object5 = new Uri.Builder();
                            object5 = ((Uri.Builder)object5).encodedPath(string6);
                            return ((Uri.Builder)object5).build();
                        }
                        break block42;
                        catch (Throwable throwable2) {
                            break block39;
                        }
                    }
                    bl2 = Intrinsics.c(object5 = super.a((String)object3), object3);
                    if (!bl2) {
                        object4 = uri.buildUpon();
                        object4 = ((Uri.Builder)object4).path((String)object5);
                        object4 = ((Uri.Builder)object4).clearQuery();
                        object3 = uri.getQueryParameterNames();
                        Intrinsics.g(object3, string7);
                        object3 = (Iterable)object3;
                        object3 = object3.iterator();
                        while (bl2 = object3.hasNext()) {
                            object2 = object3.next();
                            n10 = Intrinsics.c(object2 = (String)object2, object) ? 1 : 0;
                            if (n10 != 0) {
                                ((Uri.Builder)object4).appendQueryParameter((String)object, (String)object5);
                                continue;
                            }
                            String string9 = uri2.getQueryParameter((String)object2);
                            if (string9 == null) continue;
                            ((Uri.Builder)object4).appendQueryParameter((String)object2, string9);
                        }
                        object = a;
                        object5 = ((Uri.Builder)object4).build();
                        uri2 = super.b((Uri)object5);
                        if (uri2 != null) {
                            object5 = uri2;
                        }
                        return object5;
                    }
                    n12 = Intrinsics.c(object3, string2);
                    if (n12 != 0) {
                        object5 = uri2.getQueryParameter(string3);
                        object3 = uri.buildUpon();
                        object3 = object3.path(string4);
                        object3 = object3.clearQuery();
                        object2 = uri.getQueryParameterNames();
                        Intrinsics.g(object2, string7);
                        object2 = (Iterable)object2;
                        object2 = object2.iterator();
                        while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                            Object object6 = object2.next();
                            boolean bl3 = Intrinsics.c(object6 = (String)object6, string3);
                            if (bl3) {
                                if (object5 == null) continue;
                                object3.appendQueryParameter(string5, (String)object5);
                                continue;
                            }
                            bl3 = Intrinsics.c(object6, object);
                            if (bl3) {
                                object3.appendQueryParameter((String)object, string4);
                                continue;
                            }
                            string7 = uri2.getQueryParameter((String)object6);
                            if (string7 == null) continue;
                            object3.appendQueryParameter((String)object6, string7);
                        }
                        if (object5 == null) {
                            string2 = uri.getPath();
                            if (string2 != null) {
                                String[] stringArray = new String[]{string8};
                                int n13 = 6;
                                boolean bl4 = false;
                                boolean bl5 = false;
                                Object var25_37 = null;
                                object5 = StringsKt.S0(string2, stringArray, false, 0, n13, null);
                                if (object5 != null) {
                                    object4 = object5 = CollectionsKt.v0((List)object5);
                                    object4 = (String)object5;
                                }
                            }
                            if (object4 != null) {
                                object3.appendQueryParameter(string5, (String)object4);
                            }
                        }
                        return object3.build();
                    }
                }
                object5 = uri.buildUpon();
                object5 = ((Uri.Builder)object5).path((String)object3);
                object = a;
                uri2 = super.b((Uri)(object5 = ((Uri.Builder)object5).build()));
                if (uri2 != null) {
                    object5 = uri2;
                }
                return object5;
            }
            object = new HashMap();
            object3 = "subject";
            ((HashMap)object).put(object3, string2);
            object3 = "post";
            String string10 = "/post/detail";
            ((HashMap)object).put(object3, string10);
            Object object7 = uri.toString();
            object3 = "toString(...)";
            Intrinsics.g(object7, (String)object3);
            int n14 = TextUtils.isEmpty((CharSequence)object7);
            n10 = 2;
            int n15 = 0;
            String[] stringArray = null;
            if (n14 == 0) {
                object3 = "-";
                object3 = new String[]{object3};
                n9 = 6;
                bl = false;
                n11 = 0;
                object4 = null;
                stringArray = object3;
                int n16 = (object3 = StringsKt.S0((CharSequence)object7, object3, false, 0, n9, null)).size();
                if (n16 >= n10) {
                    object7 = object3.get(0);
                    object = ((HashMap)object).get(object7);
                    object = (String)object;
                    object3 = object3.get(n12);
                    object3 = (String)object3;
                    if (object != null) {
                        Object object8 = g.a;
                        n12 = ((g)object8).b() ? 1 : 0;
                        object4 = "id=";
                        if (n12 != 0) {
                            object8 = a;
                            boolean bl6 = super.f((String)object);
                            if (bl6) {
                                object8 = new Uri.Builder();
                                object8 = ((Uri.Builder)object8).encodedPath(string6);
                                return ((Uri.Builder)object8).build();
                            }
                            if ((object8 = super.a((String)object)) != null && !(bl6 = Intrinsics.c(object8, object))) {
                                object = new Uri.Builder();
                                object8 = ((Uri.Builder)object).encodedPath((String)object8);
                                object = new StringBuilder();
                                ((StringBuilder)object).append((String)object4);
                                ((StringBuilder)object).append((String)object3);
                                object = ((StringBuilder)object).toString();
                                object8 = ((Uri.Builder)object8).encodedQuery((String)object);
                                return ((Uri.Builder)object8).build();
                            }
                            n12 = Intrinsics.c(object, string2) ? 1 : 0;
                            if (n12 != 0) {
                                object8 = new Uri.Builder();
                                object8 = ((Uri.Builder)object8).encodedPath(string4);
                                object = new StringBuilder();
                                object4 = "subject_id=";
                                ((StringBuilder)object).append((String)object4);
                                ((StringBuilder)object).append((String)object3);
                                object = ((StringBuilder)object).toString();
                                object8 = ((Uri.Builder)object8).encodedQuery((String)object);
                                return ((Uri.Builder)object8).build();
                            }
                        }
                        object8 = new Uri.Builder();
                        object8 = ((Uri.Builder)object8).encodedPath((String)object);
                        object = new StringBuilder();
                        ((StringBuilder)object).append((String)object4);
                        ((StringBuilder)object).append((String)object3);
                        object = ((StringBuilder)object).toString();
                        object8 = ((Uri.Builder)object8).encodedQuery((String)object);
                        return ((Uri.Builder)object8).build();
                    }
                }
            } else {
                n11 = 0;
                object4 = null;
            }
            object7 = (object = uri.getPath()) == null ? object2 : object;
            stringArray = null;
            for (n15 = 0; n15 < (n8 = object7.length()); n15 += n12) {
                n8 = object7.charAt(n15);
                if (n8 != (n14 = 47)) continue;
                n11 += n12;
            }
            if (n11 < n10) {
                return null;
            }
            Object object9 = g.a;
            n12 = ((g)object9).b();
            if (n12 != 0) {
                object9 = a;
                n8 = super.f((String)object7) ? 1 : 0;
                if (n8 != 0) {
                    object9 = new Uri.Builder();
                    object9 = ((Uri.Builder)object9).encodedPath(string6);
                    return ((Uri.Builder)object9).build();
                }
                object = super.a((String)object7);
                n11 = Intrinsics.c(object, object7) ? 1 : 0;
                if (n11 == 0) {
                    object4 = uri.buildUpon();
                    if ((object9 = super.b((Uri)(object4 = ((Uri.Builder)(object = ((Uri.Builder)object4).path((String)object))).build()))) == null) {
                        object9 = ((Uri.Builder)object).build();
                    }
                    return object9;
                }
                n12 = Intrinsics.c(object7, string2) ? 1 : 0;
                if (n12 != 0) {
                    object9 = uri2.getQueryParameter(string3);
                    object = uri.buildUpon();
                    object = ((Uri.Builder)object).path(string4);
                    object = ((Uri.Builder)object).clearQuery();
                    object4 = uri.getQueryParameterNames();
                    Intrinsics.g(object4, string7);
                    object4 = (Iterable)object4;
                    object4 = object4.iterator();
                    while ((n14 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                        object3 = object4.next();
                        boolean bl7 = Intrinsics.c(object3 = (String)object3, string3);
                        if (bl7) {
                            if (object9 == null) continue;
                            ((Uri.Builder)object).appendQueryParameter(string5, (String)object9);
                            continue;
                        }
                        object2 = uri2.getQueryParameter((String)object3);
                        if (object2 == null) continue;
                        ((Uri.Builder)object).appendQueryParameter((String)object3, (String)object2);
                    }
                    if (object9 == null) {
                        stringArray = new String[]{string8};
                        n9 = 6;
                        bl = false;
                        object9 = StringsKt.S0((CharSequence)object7, stringArray, false, 0, n9, null);
                        object9 = CollectionsKt.v0((List)object9);
                        if ((object9 = (String)object9) != null) {
                            ((Uri.Builder)object).appendQueryParameter(string5, (String)object9);
                        }
                    }
                    return ((Uri.Builder)object).build();
                }
            }
            object9 = a;
            if ((object9 = super.b(uri2)) == null) {
                object9 = uri2;
            }
            return object9;
        }
        object = Result.Companion;
        Object object10 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(throwable2)));
        if (object10 != null) {
            object10 = "\u8bf7\u5347\u7ea7\u6700\u65b0\u7248\u672c";
            ToastUtil.f((String)object10);
        }
        return uri2;
    }
}

