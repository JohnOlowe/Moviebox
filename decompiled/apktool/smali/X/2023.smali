.class LX/2023;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX/2014;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "FetchUpdateDataTask"
.end annotation


# static fields
.field private static final short:[S


# instance fields
.field private final contextRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private volatile phase:I

.field private result:Ljava/lang/String;

.field private url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x37

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0xef

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2023;->short:[S

    return-void

    :array_0
    .array-data 2
        0x226s
        0x227s
        0x265s
        0x23bs
        0x23cs
        0x227s
        0x23as
        0x22ds
        0x264s
        0x268s
        0x226s
        0x227s
        0x265s
        0x22bs
        0x229s
        0x22bs
        0x220s
        0x22ds
        0x264s
        0x268s
        0x225s
        0x23ds
        0x23bs
        0x23cs
        0x265s
        0x23as
        0x22ds
        0x23es
        0x229s
        0x224s
        0x221s
        0x22cs
        0x229s
        0x23cs
        0x22ds
        0x264s
        0x268s
        0x225s
        0x229s
        0x230s
        0x265s
        0x229s
        0x22fs
        0x22ds
        0x275s
        0x278s
        0x677s
        0x617s
        0x62fs
        0x62ds
        0x63cs
        0x625s
        0x627s
        0x62cs
        0x638s
        0x62bs
        0x617s
        0x63cs
        0x63bs
        0x675s
        0x680s
        0x682s
        0x693s
        0x8d4s
        0x8f6s
        0x8f4s
        0x8ffs
        0x8f2s
        0x8bas
        0x8d4s
        0x8f8s
        0x8f9s
        0x8e3s
        0x8e5s
        0x8f8s
        0x8fbs
        0x398s
        0x3bas
        0x3a9s
        0x3afs
        0x3a5s
        0x3a9s
        0x201s
        0x200s
        0x242s
        0x20cs
        0x20es
        0x20cs
        0x207s
        0x20as
        0x3des
        0x3e3s
        0x3ebs
        0x3f2s
        0x3e9s
        0x3fes
        0x3e8s
        0x236s
        0xba6s
        0xb91s
        0xb91s
        0xb8cs
        0xb91s
        0xbc3s
        0xb85s
        0xb86s
        0xb97s
        0xb80s
        0xb8bs
        0xb8as
        0xb8ds
        0xb84s
        0xbc3s
        0xb96s
        0xb93s
        0xb87s
        0xb82s
        0xb97s
        0xb86s
        0xbc3s
        0xb87s
        0xb82s
        0xb97s
        0xb82s
        0xbd9s
        0xbc3s
        0x64fs
        0x679s
        0x67fs
        0x678s
        0x663s
        0x661s
        0x659s
        0x67cs
        0x668s
        0x66ds
        0x678s
        0x669s
        0x648s
        0x665s
        0x66ds
        0x660s
        0x663s
        0x66bs
        0x5e4s
        0x5e9s
        0x5fcs
        0x5eds
        0x5fbs
        0x5fcs
        0x5des
        0x5eds
        0x5fas
        0x5fbs
        0x5e1s
        0x5e7s
        0x5e6s
        0x5cbs
        0x5e7s
        0x5ecs
        0x5eds
        0x9a4s
        0x9a9s
        0x9bcs
        0x9ads
        0x9bbs
        0x9bcs
        0x99es
        0x9ads
        0x9bas
        0x9bbs
        0x9a1s
        0x9a7s
        0x9a6s
        0x986s
        0x9a9s
        0x9a5s
        0x9ads
        0x261s
        0x256s
        0x256s
        0x24bs
        0x256s
        0x204s
        0x254s
        0x245s
        0x256s
        0x257s
        0x24ds
        0x24as
        0x243s
        0x204s
        0x251s
        0x254s
        0x240s
        0x245s
        0x250s
        0x241s
        0x204s
        0x26es
        0x277s
        0x26bs
        0x26as
        0x21es
        0x204s
        0x9f5s
        0x9c3s
        0x9c5s
        0x9c2s
        0x9d9s
        0x9dbs
        0x9e3s
        0x9c6s
        0x9d2s
        0x9d7s
        0x9c2s
        0x9d3s
        0x9f2s
        0x9dfs
        0x9d7s
        0x9das
        0x9d9s
        0x9d1s
        0x486s
        0x48cs
        0x491s
        0x4ecs
        0x494s
        0x4b1s
        0x4a5s
        0x4a0s
        0x4b5s
        0x4a4s
        0x4ecs
        0x487s
        0x4a4s
        0x4b5s
        0x4a2s
        0x4a9s
    .end array-data
.end method

.method constructor <init>(Landroid/content/Context;)V
    .locals 52

    move-object/from16 v2, p1

    move-object/from16 v1, p0

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {v2}, LX/2107;->scco(Ljava/lang/Object;)Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object v2, v0

    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v1, LX/2023;->contextRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public static native cnsn(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native cocc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native coos(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;
.end method

.method public static native nnos(Ljava/lang/Object;)I
.end method

.method public static native noos()[S
.end method

.method public static native nsno(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public static native ocoo(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native oooo(Ljava/lang/Object;Ljava/lang/Object;)V
.end method


# virtual methods
.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    check-cast v1, [Ljava/lang/String;

    invoke-static {v0, v1}, LX/2023;->cocc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method

.method protected varargs native doInBackground([Ljava/lang/String;)Ljava/lang/String;
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, LX/2023;->oooo(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method protected native onPostExecute(Ljava/lang/String;)V
.end method

.method public native run()V
.end method

.method public native start(Ljava/lang/String;)V
.end method
