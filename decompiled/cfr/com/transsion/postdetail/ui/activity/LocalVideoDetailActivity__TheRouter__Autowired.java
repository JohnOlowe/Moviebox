/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.postdetail.ui.activity.LocalVideoDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class LocalVideoDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        Object object2 = object;
        String string2 = "java.lang.Boolean";
        String string3 = "java.lang.Integer";
        String string4 = "java.lang.String";
        boolean bl = object instanceof LocalVideoDetailActivity;
        if (bl) {
            boolean bl2;
            Object object3 = object;
            object3 = (LocalVideoDetailActivity)object;
            object2 = TheRouter.g();
            Iterator iterator = ((AbstractCollection)object2).iterator();
            while (bl2 = iterator.hasNext()) {
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                String string10;
                String string11;
                String string12;
                Object object4;
                Object object5;
                block98: {
                    boolean bl3;
                    block97: {
                        block96: {
                            block95: {
                                block94: {
                                    block93: {
                                        block92: {
                                            block91: {
                                                block90: {
                                                    block89: {
                                                        block88: {
                                                            block87: {
                                                                block86: {
                                                                    object5 = object2 = iterator.next();
                                                                    object5 = (a)object2;
                                                                    object4 = "java.lang.Boolean";
                                                                    string12 = "extra_completed";
                                                                    string11 = "";
                                                                    string10 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                                    string9 = "completed";
                                                                    string8 = "No desc.";
                                                                    string7 = null;
                                                                    string6 = null;
                                                                    object2 = new b((String)object4, string12, 0, string11, string10, string9, false, string8);
                                                                    object2 = object5.a(string2, object3, (b)object2);
                                                                    object2 = (Boolean)object2;
                                                                    if (object2 == null) break block86;
                                                                    try {
                                                                        ((LocalVideoDetailActivity)object3).h = object2;
                                                                    }
                                                                    catch (Exception exception) {
                                                                        bl3 = TheRouter.m();
                                                                        if (!bl3) break block86;
                                                                        exception.printStackTrace();
                                                                    }
                                                                }
                                                                string12 = "java.lang.Boolean";
                                                                string7 = "extra_is_series";
                                                                string10 = "";
                                                                string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                                string6 = "isSeries";
                                                                string5 = "No desc.";
                                                                string11 = null;
                                                                string8 = null;
                                                                object4 = object2;
                                                                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                                object2 = object5.a(string2, object3, (b)object2);
                                                                object2 = (Boolean)object2;
                                                                if (object2 == null) break block87;
                                                                try {
                                                                    ((LocalVideoDetailActivity)object3).i = object2;
                                                                }
                                                                catch (Exception exception) {
                                                                    bl3 = TheRouter.m();
                                                                    if (!bl3) break block87;
                                                                    exception.printStackTrace();
                                                                }
                                                            }
                                                            string12 = "java.lang.Integer";
                                                            string7 = "extra_height";
                                                            string10 = "";
                                                            string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                            string6 = "videoHeight";
                                                            string5 = "No desc.";
                                                            string11 = null;
                                                            string8 = null;
                                                            object4 = object2;
                                                            object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                            object2 = object5.a(string3, object3, (b)object2);
                                                            object2 = (Integer)object2;
                                                            if (object2 == null) break block88;
                                                            try {
                                                                ((LocalVideoDetailActivity)object3).k = object2;
                                                            }
                                                            catch (Exception exception) {
                                                                bl3 = TheRouter.m();
                                                                if (!bl3) break block88;
                                                                exception.printStackTrace();
                                                            }
                                                        }
                                                        string12 = "java.lang.Integer";
                                                        string7 = "extra_parent_position";
                                                        string10 = "";
                                                        string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                        string6 = "parentPosition";
                                                        string5 = "No desc.";
                                                        string11 = null;
                                                        string8 = null;
                                                        object4 = object2;
                                                        object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                        object2 = object5.a(string3, object3, (b)object2);
                                                        object2 = (Integer)object2;
                                                        if (object2 == null) break block89;
                                                        try {
                                                            ((LocalVideoDetailActivity)object3).m = object2;
                                                        }
                                                        catch (Exception exception) {
                                                            bl3 = TheRouter.m();
                                                            if (!bl3) break block89;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string12 = "java.lang.Integer";
                                                    string7 = "extra_position";
                                                    string10 = "";
                                                    string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                    string6 = "position";
                                                    string5 = "No desc.";
                                                    string11 = null;
                                                    string8 = null;
                                                    object4 = object2;
                                                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                    object2 = object5.a(string3, object3, (b)object2);
                                                    object2 = (Integer)object2;
                                                    if (object2 == null) break block90;
                                                    try {
                                                        ((LocalVideoDetailActivity)object3).n = object2;
                                                    }
                                                    catch (Exception exception) {
                                                        bl3 = TheRouter.m();
                                                        if (!bl3) break block90;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string12 = "java.lang.Integer";
                                                string7 = "extra_width";
                                                string10 = "";
                                                string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                                string6 = "videoWidth";
                                                string5 = "No desc.";
                                                string11 = null;
                                                string8 = null;
                                                object4 = object2;
                                                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                object2 = object5.a(string3, object3, (b)object2);
                                                object2 = (Integer)object2;
                                                if (object2 == null) break block91;
                                                try {
                                                    ((LocalVideoDetailActivity)object3).l = object2;
                                                }
                                                catch (Exception exception) {
                                                    bl3 = TheRouter.m();
                                                    if (!bl3) break block91;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            string12 = "java.lang.String";
                                            string7 = "extra_local_path";
                                            string10 = "";
                                            string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                            string6 = "path";
                                            string5 = "No desc.";
                                            string11 = null;
                                            string8 = null;
                                            object4 = object2;
                                            object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                            object2 = object5.a(string4, object3, (b)object2);
                                            object2 = (String)object2;
                                            if (object2 == null) break block92;
                                            try {
                                                ((LocalVideoDetailActivity)object3).a = object2;
                                            }
                                            catch (Exception exception) {
                                                bl3 = TheRouter.m();
                                                if (!bl3) break block92;
                                                exception.printStackTrace();
                                            }
                                        }
                                        string12 = "java.lang.String";
                                        string7 = "extra_name";
                                        string10 = "";
                                        string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                        string6 = "name";
                                        string5 = "No desc.";
                                        string11 = null;
                                        string8 = null;
                                        object4 = object2;
                                        object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                        object2 = object5.a(string4, object3, (b)object2);
                                        object2 = (String)object2;
                                        if (object2 == null) break block93;
                                        try {
                                            ((LocalVideoDetailActivity)object3).d = object2;
                                        }
                                        catch (Exception exception) {
                                            bl3 = TheRouter.m();
                                            if (!bl3) break block93;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string12 = "java.lang.String";
                                    string7 = "extra_page_from";
                                    string10 = "";
                                    string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                    string6 = "pageFrom";
                                    string5 = "No desc.";
                                    string11 = null;
                                    string8 = null;
                                    object4 = object2;
                                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                    object2 = object5.a(string4, object3, (b)object2);
                                    object2 = (String)object2;
                                    if (object2 == null) break block94;
                                    try {
                                        ((LocalVideoDetailActivity)object3).j = object2;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block94;
                                        exception.printStackTrace();
                                    }
                                }
                                string12 = "java.lang.String";
                                string7 = "extra_post_id";
                                string10 = "";
                                string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                                string6 = "postId";
                                string5 = "No desc.";
                                string11 = null;
                                string8 = null;
                                object4 = object2;
                                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                object2 = object5.a(string4, object3, (b)object2);
                                object2 = (String)object2;
                                if (object2 == null) break block95;
                                try {
                                    ((LocalVideoDetailActivity)object3).f = object2;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block95;
                                    exception.printStackTrace();
                                }
                            }
                            string12 = "java.lang.String";
                            string7 = "extra_proxy_url";
                            string10 = "";
                            string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                            string6 = "proxyUrl";
                            string5 = "No desc.";
                            string11 = null;
                            string8 = null;
                            object4 = object2;
                            object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                            object2 = object5.a(string4, object3, (b)object2);
                            object2 = (String)object2;
                            if (object2 == null) break block96;
                            try {
                                ((LocalVideoDetailActivity)object3).c = object2;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block96;
                                exception.printStackTrace();
                            }
                        }
                        string12 = "java.lang.String";
                        string7 = "extra_resource_id";
                        string10 = "";
                        string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                        string6 = "resourceId";
                        string5 = "No desc.";
                        string11 = null;
                        string8 = null;
                        object4 = object2;
                        object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                        object2 = object5.a(string4, object3, (b)object2);
                        object2 = (String)object2;
                        if (object2 == null) break block97;
                        try {
                            ((LocalVideoDetailActivity)object3).e = object2;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block97;
                            exception.printStackTrace();
                        }
                    }
                    string12 = "java.lang.String";
                    string7 = "extra_subject_id";
                    string10 = "";
                    string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                    string6 = "subjectId";
                    string5 = "No desc.";
                    string11 = null;
                    string8 = null;
                    object4 = object2;
                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                    object2 = object5.a(string4, object3, (b)object2);
                    object2 = (String)object2;
                    if (object2 == null) break block98;
                    try {
                        ((LocalVideoDetailActivity)object3).g = object2;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block98;
                        exception.printStackTrace();
                    }
                }
                string12 = "java.lang.String";
                string7 = "extra_url";
                string10 = "";
                string9 = "com.transsion.postdetail.ui.activity.LocalVideoDetailActivity";
                string6 = "url";
                string5 = "No desc.";
                string11 = null;
                string8 = null;
                object4 = object2;
                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                object2 = object5.a(string4, object3, (b)object2);
                if ((object2 = (String)object2) == null) continue;
                try {
                    ((LocalVideoDetailActivity)object3).b = object2;
                }
                catch (Exception exception) {
                    boolean bl4 = TheRouter.m();
                    if (!bl4) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

