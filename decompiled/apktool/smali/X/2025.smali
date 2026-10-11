.class public final LX/2025;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static final short:[S


# instance fields
.field private final handler:Landroid/os/Handler;

.field private showUpdateText:Z

.field private final textRef:Ljava/lang/ref/WeakReference;

.field private final versionValue:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x30

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x9

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2025;->short:[S

    return-void

    :array_0
    .array-data 2
        0xbb2s
        0xb85s
        0xb92s
        0xb9as
        0xb9fs
        0xb92s
        0xb91s
        0xb9fs
        0xb96s
    .end array-data
.end method

.method public constructor <init>(Landroid/os/Handler;Landroid/widget/TextView;Ljava/lang/String;)V
    .locals 53

    move-object/from16 v5, p3

    move-object/from16 v4, p2

    move-object/from16 v3, p1

    move-object/from16 v2, p0

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v3, v2, LX/2025;->handler:Landroid/os/Handler;

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v2, LX/2025;->textRef:Ljava/lang/ref/WeakReference;

    iput-object v5, v2, LX/2025;->versionValue:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, v2, LX/2025;->showUpdateText:Z

    return-void
.end method

.method public static native nocc(Ljava/lang/Object;)Z
.end method

.method public static native nscn()[S
.end method

.method public static native nsno(Ljava/lang/Object;)Ljava/lang/ref/WeakReference;
.end method

.method public static native nsso(Ljava/lang/Object;)Landroid/os/Handler;
.end method

.method public static native ocss(Ljava/lang/Object;)Ljava/lang/String;
.end method


# virtual methods
.method public native run()V
.end method
