/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.config;

import android.app.Application;
import com.transsion.baselib.config.CrashHandler;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;
import mg.c;
import mg.c$a;

final class CrashHandler$dumpExceptionsToSDCard$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Throwable $e;
    int label;
    final /* synthetic */ CrashHandler this$0;

    CrashHandler$dumpExceptionsToSDCard$1(CrashHandler crashHandler, Throwable throwable, Continuation continuation) {
        this.this$0 = crashHandler;
        this.$e = throwable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        CrashHandler crashHandler = this.this$0;
        Throwable throwable = this.$e;
        object = new CrashHandler$dumpExceptionsToSDCard$1(crashHandler, throwable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CrashHandler$dumpExceptionsToSDCard$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CrashHandler$dumpExceptionsToSDCard$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable3;
        block7: {
            block8: {
                Exception exception2;
                block6: {
                    IntrinsicsKt.f();
                    int n8 = this.label;
                    if (n8 != 0) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    object = new Ref$ObjectRef();
                    try {
                        Object object2 = this.this$0;
                        object2 = CrashHandler.d((CrashHandler)object2);
                        if (object2 == null) break block6;
                        Throwable throwable2 = this.$e;
                        Object object3 = c.a;
                        object2 = ((c$a)object3).c((Application)object2);
                        object3 = new File((String)object2);
                        boolean bl = ((File)object3).exists();
                        if (!bl) {
                            ((File)object3).mkdirs();
                        }
                        long l8 = System.currentTimeMillis();
                        object3 = new Date(l8);
                        Object object4 = "yyyy-MM-dd";
                        Object object5 = Locale.getDefault();
                        Object object6 = new SimpleDateFormat((String)object4, (Locale)object5);
                        object6 = ((DateFormat)object6).format((Date)object3);
                        object5 = File.separator;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object2);
                        stringBuilder.append((String)object5);
                        object2 = "crash";
                        stringBuilder.append((String)object2);
                        stringBuilder.append((String)object6);
                        object2 = ".txt";
                        stringBuilder.append((String)object2);
                        object2 = stringBuilder.toString();
                        object4 = new File((String)object2);
                        boolean bl2 = true;
                        object5 = new FileWriter((File)object4, bl2);
                        object6 = new BufferedWriter((Writer)object5);
                        ((Ref$ObjectRef)object).element = object2 = new PrintWriter((Writer)object6);
                        object4 = "yyyy-MM-dd HH:mm:ss";
                        object5 = Locale.getDefault();
                        object6 = new SimpleDateFormat((String)object4, (Locale)object5);
                        object3 = ((DateFormat)object6).format((Date)object3);
                        object6 = new StringBuilder();
                        object4 = "begin crash ";
                        ((StringBuilder)object6).append((String)object4);
                        ((StringBuilder)object6).append((String)object3);
                        object3 = ((StringBuilder)object6).toString();
                        ((PrintWriter)object2).println((String)object3);
                        object2 = ((Ref$ObjectRef)object).element;
                        object2 = (PrintWriter)object2;
                        throwable2.printStackTrace((PrintWriter)object2);
                    }
                    catch (Throwable throwable3) {
                        break block7;
                    }
                    catch (Exception exception2) {}
                }
                if ((object = (PrintWriter)((Ref$ObjectRef)object).element) == null) return Unit.a;
                break block8;
                exception2.printStackTrace();
                object = (PrintWriter)((Ref$ObjectRef)object).element;
                if (object == null) return Unit.a;
            }
            ((PrintWriter)object).close();
            return Unit.a;
        }
        object = (PrintWriter)((Ref$ObjectRef)object).element;
        if (object == null) throw throwable3;
        ((PrintWriter)object).close();
        throw throwable3;
    }
}

