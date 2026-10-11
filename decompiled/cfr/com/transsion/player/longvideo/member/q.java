/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.mb.config.manager.ConfigBean;
import go.b;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import sm.f;
import sm.f$a;

public final class q {
    public static final q a;

    static {
        q q8;
        a = q8 = new q();
    }

    private q() {
    }

    /*
     * Enabled aggressive block sorting
     */
    public final b a(List object) {
        String string2 = "resolutionList";
        Intrinsics.h(object, string2);
        object = ((Iterable)object).iterator();
        boolean bl = object.hasNext();
        if (!bl) {
            object = null;
            return (b)object;
        }
        string2 = object.next();
        int n8 = object.hasNext();
        if (n8 != 0) {
            boolean bl2;
            Object object2 = string2;
            object2 = (b)((Object)string2);
            q q8 = a;
            object2 = ((b)object2).d();
            n8 = q8.e((String)object2);
            do {
                Object e9 = object.next();
                Object object3 = e9;
                object3 = (b)e9;
                q q9 = a;
                int n9 = q9.e((String)(object3 = ((b)object3).d()));
                if (n8 >= n9) continue;
                string2 = e9;
                n8 = n9;
            } while (bl2 = object.hasNext());
        }
        object = string2;
        return (b)object;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final b b(List object) {
        String string2 = "resolutionList";
        Intrinsics.h(object, string2);
        object = ((Iterable)object).iterator();
        boolean bl = object.hasNext();
        if (!bl) {
            object = null;
            return (b)object;
        }
        string2 = object.next();
        int n8 = object.hasNext();
        if (n8 != 0) {
            boolean bl2;
            Object object2 = string2;
            object2 = (b)((Object)string2);
            q q8 = a;
            object2 = ((b)object2).d();
            n8 = q8.e((String)object2);
            do {
                Object e9 = object.next();
                Object object3 = e9;
                object3 = (b)e9;
                q q9 = a;
                int n9 = q9.e((String)(object3 = ((b)object3).d()));
                if (n8 <= n9) continue;
                string2 = e9;
                n8 = n9;
            } while (bl2 = object.hasNext());
        }
        object = string2;
        return (b)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int c() {
        int n8;
        Object object;
        Object object2;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    try {
                        object2 = Result.Companion;
                        object2 = f.c;
                        object2 = ((f$a)object2).a();
                        object = "stream_resolution_ratio";
                        boolean bl = true;
                        object2 = ((f)object2).c((String)object, bl);
                        if (object2 != null && (object2 = ((ConfigBean)object2).getValue()) != null) break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                    object2 = "";
                }
                object = new JSONObject((String)object2);
                object2 = "vipResolutionRatio";
                n8 = ((JSONObject)object).optInt((String)object2);
                object2 = n8;
                object2 = Result.constructor-impl(object2);
                break block5;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object == null) {
            return ((Number)object2).intValue();
        }
        n8 = 1080;
        object2 = n8;
        return ((Number)object2).intValue();
    }

    public final String d() {
        Object object;
        Object object2 = Result.Companion;
        int n8 = this.c();
        object2 = this.f(n8);
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object != null) {
            n8 = a.c();
            object2 = String.valueOf(n8);
        }
        return (String)object2;
    }

    /*
     * Unable to fully structure code
     */
    public final int e(String var1_1) {
        block4: {
            block8: {
                block5: {
                    block6: {
                        block7: {
                            var2_2 = 0;
                            if (var1_1 == null || (var3_3 = StringsKt.q0((CharSequence)var1_1)) != 0) break block4;
                            var1_1 = StringsKt.n1((CharSequence)var1_1).toString();
                            var4_4 = Locale.ROOT;
                            var1_1 = var1_1.toUpperCase((Locale)var4_4);
                            var4_4 = "toUpperCase(...)";
                            Intrinsics.g(var1_1, (String)var4_4);
                            var3_3 = var1_1.hashCode();
                            var5_5 = 1625;
                            if (var3_3 == var5_5) break block5;
                            var5_5 = 1687;
                            if (var3_3 == var5_5) break block6;
                            var5_5 = 1718;
                            if (var3_3 == var5_5) break block7;
                            var5_5 = 1811;
                            if (var3_3 != var5_5 || (var3_3 = (int)var1_1.equals(var4_4 = "8K")) == 0) ** GOTO lbl-1000
                            var3_3 = 4320;
                            var4_4 = var3_3;
                            break block8;
                        }
                        var4_4 = "5K";
                        var3_3 = (int)var1_1.equals(var4_4);
                        if (var3_3 == 0) ** GOTO lbl-1000
                        var3_3 = 2880;
                        var4_4 = var3_3;
                        break block8;
                    }
                    var4_4 = "4K";
                    var3_3 = (int)var1_1.equals(var4_4);
                    if (var3_3 == 0) ** GOTO lbl-1000
                    var3_3 = 2160;
                    var4_4 = var3_3;
                    break block8;
                }
                var4_4 = "2K";
                var3_3 = (int)var1_1.equals(var4_4);
                if (var3_3 != 0) {
                    var3_3 = 1440;
                    var4_4 = var3_3;
                } else lbl-1000:
                // 4 sources

                {
                    var3_3 = 0;
                    var4_4 = null;
                }
            }
            if (var4_4 != null) {
                return var4_4.intValue();
            }
            var4_4 = "P";
            if ((var1_1 = StringsKt.v(StringsKt.J0((String)var1_1, (CharSequence)var4_4))) != null) {
                var2_2 = var1_1.intValue();
            }
        }
        return var2_2;
    }

    public final String f(int n8) {
        String string2;
        int n9 = 4320;
        if (n8 >= n9) {
            string2 = "8K";
        } else {
            n9 = 2880;
            if (n8 >= n9) {
                string2 = "5K";
            } else {
                n9 = 2160;
                if (n8 >= n9) {
                    string2 = "4K";
                } else {
                    n9 = 1440;
                    if (n8 >= n9) {
                        string2 = "2K";
                    } else {
                        n9 = 1080;
                        if (n8 >= n9) {
                            string2 = "1080P";
                        } else {
                            n9 = 720;
                            if (n8 >= n9) {
                                string2 = "720P";
                            } else {
                                n9 = 576;
                                if (n8 >= n9) {
                                    string2 = "576P";
                                } else {
                                    n9 = 480;
                                    if (n8 >= n9) {
                                        string2 = "480P";
                                    } else {
                                        n9 = 360;
                                        if (n8 >= n9) {
                                            string2 = "360P";
                                        } else {
                                            n9 = 240;
                                            if (n8 >= n9) {
                                                string2 = "240P";
                                            } else {
                                                StringBuilder stringBuilder = new StringBuilder();
                                                stringBuilder.append(n8);
                                                stringBuilder.append("P");
                                                string2 = stringBuilder.toString();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return string2;
    }
}

