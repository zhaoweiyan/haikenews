package com.lcworld.haiwainet.framework.gson;

import java.util.Calendar;
import java.util.Collection;
import java.util.Map;

public class ReflectHelp<T> {
    private Class<T> tClass;

    private ReflectHelp(Class<T> tClass) {
        this.tClass = tClass;
    }

    public static <T> ReflectHelp<T> me(Class<T> tClass) {
        if (tClass == null) {
            return null;
        }
        return new ReflectHelp<>(tClass);
    }

    public boolean isByte() {
        return is(byte.class) || is(Byte.class);
    }

    public boolean isShort() {
        return is(short.class) || is(Short.class);
    }

    public boolean isChar() {
        return is(char.class) || is(Character.class);
    }

    public boolean isInt() {
        return is(int.class) || is(Integer.class);
    }

    public boolean isLong() {
        return is(long.class) || is(Long.class);
    }

    public boolean isFloat() {
        return is(float.class) || is(Float.class);
    }

    public boolean isDouble() {
        return is(double.class) || is(Double.class);
    }

    public boolean isBoolean() {
        return is(boolean.class) || is(Boolean.class);
    }

    public boolean isString() {
        return is(String.class);
    }

    public boolean isArray() {
        return tClass.isArray();
    }

    public boolean isCollection() {
        return isFrom(Collection.class);
    }

    public boolean isMap() {
        return isFrom(Map.class);
    }

    /**
     * 判断当前类型是否为容器，包括 Map，Collection, 以及数组
     *
     * @return true of false
     */
    public boolean isContainer() {
        return isColl() || isMap();
    }

    /**
     * @return 当前类型是否是数组或者集合
     */
    public boolean isColl() {
        return isArray() || isCollection();
    }

    public boolean isObject() {
        return isMap() || isPojo();
    }

    /**
     * @return 当前对象是否为枚举
     */
    public boolean isEnum() {
        return tClass.isEnum();
    }

    /**
     * @return 当前对象是否为CharSequence的子类
     */
    public boolean isStringLike() {
        return isFrom(CharSequence.class);
    }

    /**
     * @return 当前对象是否在表示日期或时间
     */
    public boolean isDateTimeLike() {
        return isFrom(Calendar.class)
                || isFrom(java.util.Date.class)
                || isFrom(java.sql.Date.class)
                || isFrom(java.sql.Time.class);
    }

    /**
     * @return 当前对象是否为原生的数字类型 （即不包括 boolean 和 char）
     */
    public boolean isPrimitiveNumber() {
        return isInt() || isLong() || isFloat() || isDouble() || isByte() || isShort();
    }

    public boolean isPrimitive() {
        return isInt() || isLong() || isFloat() || isDouble() || isByte() || isShort() || isString() || isChar() || isBoolean();
    }

    /**
     * 判断当前类型是否为POJO。 除了下面的类型，其他均为 POJO
     * <ul>
     * <li>原生以及所有包裹类
     * <li>类字符串
     * <li>类日期
     * <li>非容器
     * </ul>
     *
     * @return true or false
     */
    private boolean isPojo() {
        if (tClass.isPrimitive() || isEnum()) {
            return false;
        }

        if (isStringLike() || isDateTimeLike()) {
            return false;
        }

        if (isPrimitiveNumber() || isBoolean() || isChar()) {
            return false;
        }

        return !isContainer();
    }

    /**
     * 判断当前对象是否为一个类型。精确匹配，即使是父类和接口，也不相等
     *
     * @param tClass 类型
     * @return 是否相等
     */
    public boolean is(Class<?> tClass) {
        return null != tClass && this.tClass == tClass;
    }

    /**
     * @param tClass 类型或接口名
     * @return 当前对象是否为一个类型的子类，或者一个接口的实现类
     */
    private boolean isFrom(Class<?> tClass) {
        return tClass.isAssignableFrom(this.tClass);
    }

}