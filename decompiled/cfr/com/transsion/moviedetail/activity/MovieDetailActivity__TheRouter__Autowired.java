/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.moviedetail.activity.MovieDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class MovieDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        Object object2 = object;
        Object object3 = "boolean";
        String string2 = "int";
        String string3 = "java.lang.String";
        boolean bl = object instanceof MovieDetailActivity;
        if (bl) {
            int n8;
            Object object4 = object;
            object4 = (MovieDetailActivity)object;
            object2 = TheRouter.g();
            Iterator iterator = ((AbstractCollection)object2).iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                String string4;
                block79: {
                    String string5;
                    Object object5;
                    String string6;
                    String string7;
                    Object object6;
                    String string8;
                    String string9;
                    String string10;
                    String string11;
                    Object object7;
                    Object object8;
                    block78: {
                        boolean bl2;
                        block77: {
                            block76: {
                                block75: {
                                    block74: {
                                        block73: {
                                            block72: {
                                                block71: {
                                                    block70: {
                                                        object8 = object2 = iterator.next();
                                                        object8 = (a)object2;
                                                        object7 = "boolean";
                                                        string11 = "autoDownload";
                                                        string10 = "";
                                                        string9 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                                        string8 = "autoDownload";
                                                        object6 = "No desc.";
                                                        string7 = null;
                                                        string6 = null;
                                                        object5 = object2;
                                                        object2 = new b((String)object7, string11, 0, string10, string9, string8, false, (String)object6);
                                                        object2 = object8.a((String)object3, object4, (b)object2);
                                                        object2 = (Boolean)object2;
                                                        if (object2 == null) break block70;
                                                        n8 = ((Boolean)object2).booleanValue();
                                                        try {
                                                            ((MovieDetailActivity)object4).k = n8;
                                                        }
                                                        catch (Exception exception) {
                                                            bl2 = TheRouter.m();
                                                            if (!bl2) break block70;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string11 = "boolean";
                                                    string7 = "autoPlay";
                                                    string9 = "";
                                                    string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                                    string6 = "autoPlay";
                                                    string5 = "No desc.";
                                                    string10 = null;
                                                    object6 = null;
                                                    object7 = object2;
                                                    object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                                    object2 = object8.a((String)object3, object4, (b)object2);
                                                    object2 = (Boolean)object2;
                                                    if (object2 == null) break block71;
                                                    n8 = ((Boolean)object2).booleanValue();
                                                    try {
                                                        ((MovieDetailActivity)object4).l = n8;
                                                    }
                                                    catch (Exception exception) {
                                                        bl2 = TheRouter.m();
                                                        if (!bl2) break block71;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string11 = "int";
                                                string7 = "season";
                                                string9 = "";
                                                string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                                string6 = "curSeason";
                                                string5 = "No desc.";
                                                string10 = null;
                                                object6 = null;
                                                object7 = object2;
                                                object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                                object2 = object8.a(string2, object4, (b)object2);
                                                object2 = (Integer)object2;
                                                if (object2 == null) break block72;
                                                n8 = (Integer)object2;
                                                try {
                                                    ((MovieDetailActivity)object4).p = n8;
                                                }
                                                catch (Exception exception) {
                                                    bl2 = TheRouter.m();
                                                    if (!bl2) break block72;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            string11 = "int";
                                            string7 = "subject_type";
                                            string9 = "";
                                            string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                            string6 = "subjectYpe";
                                            string5 = "No desc.";
                                            string10 = null;
                                            object6 = null;
                                            object7 = object2;
                                            object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                            object2 = object8.a(string2, object4, (b)object2);
                                            object2 = (Integer)object2;
                                            if (object2 == null) break block73;
                                            n8 = (Integer)object2;
                                            try {
                                                ((MovieDetailActivity)object4).q = n8;
                                            }
                                            catch (Exception exception) {
                                                bl2 = TheRouter.m();
                                                if (!bl2) break block73;
                                                exception.printStackTrace();
                                            }
                                        }
                                        string11 = "int";
                                        string7 = "yy_preload_id";
                                        string9 = "";
                                        string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                        string6 = "preloadId";
                                        string5 = "No desc.";
                                        string10 = null;
                                        object6 = null;
                                        object7 = object2;
                                        object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                        object2 = object8.a(string2, object4, (b)object2);
                                        object2 = (Integer)object2;
                                        if (object2 == null) break block74;
                                        n8 = (Integer)object2;
                                        try {
                                            ((MovieDetailActivity)object4).o = n8;
                                        }
                                        catch (Exception exception) {
                                            bl2 = TheRouter.m();
                                            if (!bl2) break block74;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string11 = "java.lang.String";
                                    string7 = "id";
                                    string9 = "";
                                    string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                    string6 = "id";
                                    string5 = "No desc.";
                                    string10 = null;
                                    object6 = null;
                                    object7 = object2;
                                    object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                    object2 = object8.a(string3, object4, (b)object2);
                                    object2 = (String)object2;
                                    if (object2 == null) break block75;
                                    try {
                                        ((MovieDetailActivity)object4).i = object2;
                                    }
                                    catch (Exception exception) {
                                        bl2 = TheRouter.m();
                                        if (!bl2) break block75;
                                        exception.printStackTrace();
                                    }
                                }
                                string11 = "java.lang.String";
                                string7 = "module_name";
                                string9 = "";
                                string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                                string6 = "moduleName";
                                string5 = "No desc.";
                                string10 = null;
                                object6 = null;
                                object7 = object2;
                                object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                                object2 = object8.a(string3, object4, (b)object2);
                                object2 = (String)object2;
                                if (object2 == null) break block76;
                                try {
                                    ((MovieDetailActivity)object4).n = object2;
                                }
                                catch (Exception exception) {
                                    bl2 = TheRouter.m();
                                    if (!bl2) break block76;
                                    exception.printStackTrace();
                                }
                            }
                            string11 = "java.lang.String";
                            string7 = "ops";
                            string9 = "";
                            string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                            string6 = "ops";
                            string5 = "No desc.";
                            string10 = null;
                            object6 = null;
                            object7 = object2;
                            object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                            object2 = object8.a(string3, object4, (b)object2);
                            object2 = (String)object2;
                            if (object2 == null) break block77;
                            try {
                                ((MovieDetailActivity)object4).j = object2;
                            }
                            catch (Exception exception) {
                                bl2 = TheRouter.m();
                                if (!bl2) break block77;
                                exception.printStackTrace();
                            }
                        }
                        string11 = "java.lang.String";
                        string7 = "resourceId";
                        string9 = "";
                        string8 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                        string6 = "autoPlayResourceId";
                        string5 = "No desc.";
                        string10 = null;
                        object6 = null;
                        object7 = object2;
                        object2 = new b(string11, string7, 0, string9, string8, string6, false, string5);
                        object2 = object8.a(string3, object4, (b)object2);
                        object2 = (String)object2;
                        if (object2 == null) break block78;
                        try {
                            ((MovieDetailActivity)object4).m = object2;
                        }
                        catch (Exception exception) {
                            bl2 = TheRouter.m();
                            if (!bl2) break block78;
                            exception.printStackTrace();
                        }
                    }
                    object2 = "long";
                    object7 = "long";
                    string11 = "ts_enter";
                    string10 = "";
                    string9 = "com.transsion.moviedetail.activity.MovieDetailActivity";
                    string8 = "tsEnter";
                    string5 = "No desc.";
                    string7 = null;
                    string6 = null;
                    object5 = object6;
                    string4 = object3;
                    object3 = object6;
                    object6 = string5;
                    try {
                        ((b)object5)((String)object7, string11, 0, string10, string9, string8, false, string5);
                    }
                    catch (Exception exception) {}
                    object2 = object8.a((String)object2, object4, (b)object5);
                    object2 = (Long)object2;
                    if (object2 == null) break block79;
                    long l8 = (Long)object2;
                    ((MovieDetailActivity)object4).r = l8;
                    break block79;
                    boolean bl3 = TheRouter.m();
                    if (bl3) {
                        ((Throwable)object2).printStackTrace();
                    }
                }
                object3 = string4;
            }
        }
    }
}

