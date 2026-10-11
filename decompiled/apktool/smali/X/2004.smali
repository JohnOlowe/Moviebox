.class final LX/2004;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x44

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 51

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2004;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2004;->url:Ljava/lang/String;

    return-void
.end method

.method public static native cnos(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native nsoc(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public static native oncs()V
.end method

.method public static native scno(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native snoc(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native snon(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native sono(Ljava/lang/Object;Ljava/lang/Object;)Z
.end method


# virtual methods
.method public native run()V
.end method
