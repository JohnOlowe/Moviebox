/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.SubtitleLanguageMapBean;
import com.transsion.baselib.report.a;
import com.transsion.subtitle.helper.SubtitleSearchHelper$a;
import com.transsion.subtitle.helper.SubtitleSearchHelper$initLocalLanguage$1;
import com.transsion.subtitle.helper.SubtitleSearchHelper$updateLanguageList$1;
import com.transsion.subtitle.helper.g;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.d1;
import okio.Okio;
import okio.Source;

public final class SubtitleSearchHelper {
    public static final SubtitleSearchHelper$a c;
    private static final String d;
    private static final Lazy e;
    private boolean a = true;
    private boolean b;

    static {
        Object object = new SubtitleSearchHelper$a(null);
        c = object;
        d = com.transsion.baselib.report.a.a.a();
        object = new g();
        e = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ SubtitleSearchHelper a() {
        return SubtitleSearchHelper.h();
    }

    public static final /* synthetic */ Lazy b() {
        return e;
    }

    public static final /* synthetic */ Object c(SubtitleSearchHelper subtitleSearchHelper, Continuation continuation) {
        return subtitleSearchHelper.f(continuation);
    }

    public static final /* synthetic */ Object d(SubtitleSearchHelper subtitleSearchHelper, Continuation continuation) {
        return subtitleSearchHelper.g(continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object f(Continuation var1_1) {
        block12: {
            block10: {
                block11: {
                    block7: {
                        block8: {
                            block9: {
                                var2_2 = var1_1 instanceof SubtitleSearchHelper$initLocalLanguage$1;
                                if (!var2_2) ** GOTO lbl-1000
                                var3_3 = var1_1;
                                var3_3 = (SubtitleSearchHelper$initLocalLanguage$1)var1_1;
                                var4_4 = var3_3.label;
                                var5_5 = -1 << -1;
                                var6_6 = var4_4 & var5_5;
                                if (var6_6 != 0) {
                                    var3_3.label = var4_4 -= var5_5;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var3_3 = new SubtitleSearchHelper$initLocalLanguage$1(this, (Continuation)var1_1);
                                }
                                var1_1 = var3_3.result;
                                var7_7 = IntrinsicsKt.f();
                                var5_5 = var3_3.label;
                                var6_6 = 2;
                                var8_8 = 1;
                                if (var5_5 == 0) break block7;
                                if (var5_5 == var8_8) break block8;
                                if (var5_5 != var6_6) break block9;
                                var9_9 = (Iterator)var3_3.L$1;
                                var10_10 = (d1)var3_3.L$0;
                                ResultKt.b(var1_1);
                                break block10;
                            }
                            var1_1 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        var9_9 = (d1)var3_3.L$0;
                        ResultKt.b(var1_1);
                        break block11;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = AppDatabase.p;
                    var9_9 = Utils.a();
                    var11_11 = "getApp(...)";
                    Intrinsics.g(var9_9, var11_11);
                    var9_9 = var1_1.b((Context)var9_9).A1();
                    var3_3.L$0 = var9_9;
                    var3_3.label = var8_8;
                    var1_1 = var9_9.a(var3_3);
                    if (var1_1 == var7_7) {
                        return var7_7;
                    }
                }
                var1_1 = (List)var1_1;
                if (var1_1 != null && !(var12_12 = var1_1.isEmpty())) break block12;
                var1_1 = new Iterator<T>();
                var1_1 = var1_1.getType();
                var1_1 = (List)o.e(this.i(), (Type)var1_1);
                var10_10 = lg.a.a;
                var11_11 = SubtitleSearchHelper.d;
                var13_13 = var1_1.size();
                var14_14 = new StringBuilder();
                var15_15 = "initLocalLanguage, localListSize:";
                var14_14.append(var15_15);
                var14_14.append(var13_13);
                var14_14.append(", insert ");
                var16_16 = var14_14.toString();
                var16_16 = new String[]{var16_16};
                var17_17 = 4;
                var14_14 = null;
                a$a.r((a$a)var10_10, var11_11, var16_16, false, var17_17, null);
                Intrinsics.e(var1_1);
                var1_1 = ((Iterable)var1_1).iterator();
                var10_10 = var9_9;
                var9_9 = var1_1;
            }
            while (var12_12 = var9_9.hasNext()) {
                var1_1 = (SubtitleLanguageMapBean)var9_9.next();
                var3_3.L$0 = var10_10;
                var3_3.L$1 = var9_9;
                var3_3.label = var6_6;
                if ((var1_1 = var10_10.c((SubtitleLanguageMapBean)var1_1, var3_3)) != var7_7) continue;
                return var7_7;
            }
        }
        return Unit.a;
    }

    /*
     * Exception decompiling
     */
    private final Object g(Continuation var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 240->247)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static final SubtitleSearchHelper h() {
        SubtitleSearchHelper subtitleSearchHelper = new SubtitleSearchHelper();
        return subtitleSearchHelper;
    }

    private final String i() {
        Object object;
        try {
            object = Utils.a();
        }
        catch (Exception exception) {
            return null;
        }
        object = ((Context)object).getResources();
        object = ((Resources)object).getAssets();
        String string2 = "sub_def_la.json";
        object = ((AssetManager)object).open(string2);
        Intrinsics.e(object);
        object = Okio.source((InputStream)object);
        object = Okio.buffer((Source)object);
        return object.readUtf8();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String e(DownloadBean object) {
        int n8;
        int n9;
        Object object2;
        if (object == null || (object2 = ((DownloadBean)object).getTitleName()) == null) {
            if (object != null) {
                object2 = ((DownloadBean)object).getName();
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 == null) {
                object2 = "";
            }
        }
        String string2 = object2;
        if (object != null) {
            n9 = ((DownloadBean)object).getResolution();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(object2);
        object2 = "P";
        stringBuilder.append((String)object2);
        String string3 = stringBuilder.toString();
        if (object != null) {
            n8 = ((DownloadBean)object).getResolution();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(object);
        stringBuilder2.append((String)object2);
        object = stringBuilder2.toString();
        n9 = 0;
        object2 = null;
        int n10 = 2;
        n8 = StringsKt.c0(string2, (CharSequence)object, false, n10, null) ? 1 : 0;
        if (n8 != 0) {
            int n11 = 4;
            String string4 = "";
            string2 = StringsKt.Q(string2, string3, string4, false, n11, null);
        }
        object = new Regex("[\\\\/:#*?\"<>|&]_-");
        return ((Regex)object).replace((CharSequence)string2, " ");
    }

    public final void j() {
        n0 n02 = o0.a(y0.b());
        SubtitleSearchHelper$updateLanguageList$1 subtitleSearchHelper$updateLanguageList$1 = new SubtitleSearchHelper$updateLanguageList$1(this, null);
        i.d(n02, null, null, subtitleSearchHelper$updateLanguageList$1, 3, null);
    }
}

