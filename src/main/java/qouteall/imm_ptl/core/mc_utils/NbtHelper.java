package qouteall.imm_ptl.core.mc_utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.lang.reflect.Method;
import java.util.Optional;

public class NbtHelper {
    private static Method mGetDouble;
    private static Method mGetFloat;
    private static Method mGetBoolean;
    private static Method mGetString;
    private static Method mGetCompound;
    private static Method mGetList;
    private static Method mGetInt;
    private static Method mGetLong;
    private static Method mHasUUID;
    private static Method mGetUUID;
    private static Method mPutUUID;

    static {
        try {
            mGetDouble = CompoundTag.class.getMethod("getDouble", String.class);
        }
        catch (Throwable ignored) {
            mGetDouble = null;
        }
        try {
            mGetFloat = CompoundTag.class.getMethod("getFloat", String.class);
        }
        catch (Throwable ignored) {
            mGetFloat = null;
        }
        try {
            mGetBoolean = CompoundTag.class.getMethod("getBoolean", String.class);
        }
        catch (Throwable ignored) {
            mGetBoolean = null;
        }
        try {
            mGetString = CompoundTag.class.getMethod("getString", String.class);
        }
        catch (Throwable ignored) {
            mGetString = null;
        }
        try {
            mGetCompound = CompoundTag.class.getMethod("getCompound", String.class);
        }
        catch (Throwable ignored) {
            mGetCompound = null;
        }
        try {
            mGetList = CompoundTag.class.getMethod("getList", String.class, int.class);
        }
        catch (Throwable ignored) {
            mGetList = null;
        }
        try {
            mGetInt = CompoundTag.class.getMethod("getInt", String.class);
        }
        catch (Throwable ignored) {
            mGetInt = null;
        }
        try {
            mGetLong = CompoundTag.class.getMethod("getLong", String.class);
        }
        catch (Throwable ignored) {
            mGetLong = null;
        }
        try {
            mHasUUID = CompoundTag.class.getMethod("hasUUID", String.class);
        }
        catch (Throwable ignored) {
            mHasUUID = null;
        }
        try {
            mGetUUID = CompoundTag.class.getMethod("getUUID", String.class);
        }
        catch (Throwable ignored) {
            mGetUUID = null;
        }
        try {
            mPutUUID = CompoundTag.class.getMethod("putUUID", String.class, java.util.UUID.class);
        }
        catch (Throwable ignored) {
            mPutUUID = null;
        }
    }

    public static double getDouble(CompoundTag tag, String key, double def) {
        try {
            if (mGetDouble != null) {
                Object r = mGetDouble.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof Number) {
                        return ((Number) o.get()).doubleValue();
                    }
                    return def;
                }
                if (r instanceof Number) {
                    return ((Number) r).doubleValue();
                }
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static float getFloat(CompoundTag tag, String key, float def) {
        try {
            if (mGetFloat != null) {
                Object r = mGetFloat.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof Number) {
                        return ((Number) o.get()).floatValue();
                    }
                    return def;
                }
                if (r instanceof Number) {
                    return ((Number) r).floatValue();
                }
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static boolean getBoolean(CompoundTag tag, String key, boolean def) {
        try {
            if (mGetBoolean != null) {
                Object r = mGetBoolean.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof Boolean) {
                        return (Boolean) o.get();
                    }
                    return def;
                }
                if (r instanceof Boolean) {
                    return (Boolean) r;
                }
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static String getString(CompoundTag tag, String key, String def) {
        try {
            if (mGetString != null) {
                Object r = mGetString.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent()) return String.valueOf(o.get());
                    return def;
                }
                if (r != null) return String.valueOf(r);
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static CompoundTag getCompound(CompoundTag tag, String key, CompoundTag def) {
        try {
            if (mGetCompound != null) {
                Object r = mGetCompound.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof CompoundTag) return (CompoundTag) o.get();
                    return def;
                }
                if (r instanceof CompoundTag) return (CompoundTag) r;
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static ListTag getList(CompoundTag tag, String key, int type) {
        try {
            if (mGetList != null) {
                Object r = mGetList.invoke(tag, key, type);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof ListTag) return (ListTag) o.get();
                    return new ListTag();
                }
                if (r instanceof ListTag) return (ListTag) r;
            }
        }
        catch (Throwable ignored) {}
        return new ListTag();
    }

    public static int getInt(CompoundTag tag, String key, int def) {
        try {
            if (mGetInt != null) {
                Object r = mGetInt.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof Number) {
                        return ((Number) o.get()).intValue();
                    }
                    return def;
                }
                if (r instanceof Number) {
                    return ((Number) r).intValue();
                }
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static long getLong(CompoundTag tag, String key, long def) {
        try {
            if (mGetLong != null) {
                Object r = mGetLong.invoke(tag, key);
                if (r instanceof Optional) {
                    Optional<?> o = (Optional<?>) r;
                    if (o.isPresent() && o.get() instanceof Number) {
                        return ((Number) o.get()).longValue();
                    }
                    return def;
                }
                if (r instanceof Number) {
                    return ((Number) r).longValue();
                }
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static boolean hasUUID(CompoundTag tag, String key) {
        try {
            if (mHasUUID != null) {
                Object r = mHasUUID.invoke(tag, key);
                if (r instanceof Boolean) return (Boolean) r;
            }
        }
        catch (Throwable ignored) {}
        return false;
    }

    public static java.util.UUID getUUID(CompoundTag tag, String key, java.util.UUID def) {
        try {
            if (mGetUUID != null) {
                Object r = mGetUUID.invoke(tag, key);
                if (r instanceof java.util.UUID) return (java.util.UUID) r;
            }
        }
        catch (Throwable ignored) {}
        return def;
    }

    public static void putUUID(CompoundTag tag, String key, java.util.UUID uuid) {
        try {
            if (mPutUUID != null) {
                mPutUUID.invoke(tag, key, uuid);
                return;
            }
        }
        catch (Throwable ignored) {}
        // fallback: try putLongs
        try {
            if (uuid == null) return;
            tag.putLong(key + "_most", uuid.getMostSignificantBits());
            tag.putLong(key + "_least", uuid.getLeastSignificantBits());
        }
        catch (Throwable ignored) {}
    }

    public static String getStringFromTag(Tag t) {
        if (t == null) return null;
        try {
            Method m = t.getClass().getMethod("getAsString");
            Object r = m.invoke(t);
            if (r != null) return String.valueOf(r);
        }
        catch (Throwable ignored) {}
        try {
            Method m = t.getClass().getMethod("getString");
            Object r = m.invoke(t);
            if (r != null) return String.valueOf(r);
        }
        catch (Throwable ignored) {}
        try {
            Method m = t.getClass().getMethod("asString");
            Object r = m.invoke(t);
            if (r != null) return String.valueOf(r);
        }
        catch (Throwable ignored) {}
        // last resort
        return t.asString();
    }
}
